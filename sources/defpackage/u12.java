package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.LinearGradient;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffXfermode;
import android.graphics.Shader;
import android.util.SparseIntArray;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
public final class u12 extends ch9 {
    public final fo0 i3;
    public final fo0 j3;
    public final Paint k3;
    public final Paint l3;
    public boolean m3;
    public boolean n3;
    public final w22 o3;

    public u12(w22 w22Var, Context context) {
        super(context, null);
        this.o3 = w22Var;
        i63 i63Var = i63.h;
        this.i3 = new fo0(320L, this, i63Var);
        this.j3 = new fo0(320L, this, i63Var);
        Shader.TileMode tileMode = Shader.TileMode.CLAMP;
        LinearGradient linearGradient = new LinearGradient(0.0f, 0.0f, nm.M(8.0f), 0.0f, new int[]{0, -16777216}, (float[]) null, tileMode);
        LinearGradient linearGradient2 = new LinearGradient(0.0f, 0.0f, nm.M(8.0f), 0.0f, new int[]{-16777216, 0}, (float[]) null, tileMode);
        Paint paint = new Paint(1);
        this.k3 = paint;
        Paint paint2 = new Paint(1);
        this.l3 = paint2;
        paint.setShader(linearGradient);
        PorterDuff.Mode mode = PorterDuff.Mode.DST_IN;
        paint.setXfermode(new PorterDuffXfermode(mode));
        paint2.setShader(linearGradient2);
        paint2.setXfermode(new PorterDuffXfermode(mode));
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        this.n3 = false;
        this.m3 = false;
        super.dispatchDraw(canvas);
        this.i3.a(this.m3, true);
        this.j3.a(this.n3, true);
    }

    @Override
    public final boolean drawChild(Canvas canvas, View view, long j) {
        boolean z;
        boolean z2;
        float x = view.getX();
        float width = view.getWidth() + x;
        boolean z3 = true;
        if (x < nm.M(10.0f)) {
            z = true;
        } else {
            z = false;
        }
        if (width > getMeasuredWidth() - nm.M(10.0f)) {
            z2 = true;
        } else {
            z2 = false;
        }
        if (!z && !z2) {
            z3 = false;
        }
        this.m3 |= z;
        this.n3 |= z2;
        canvas.save();
        if (z3) {
            canvas.clipRect(nm.M(19.0f), 0, getMeasuredWidth() - nm.M(19.0f), getMeasuredHeight());
        }
        boolean drawChild = super.drawChild(canvas, view, j);
        canvas.restore();
        if (z) {
            float M = nm.M(11.0f);
            canvas.saveLayer(M, getPaddingTop(), nm.M(19.0f), getMeasuredHeight() - getPaddingBottom(), null);
            super.drawChild(canvas, view, j);
            canvas.save();
            canvas.translate(y69.d(1.0f, this.i3.e, nm.M(8.0f), M), 0.0f);
            canvas.drawPaint(this.k3);
            canvas.restore();
            canvas.restore();
        }
        if (z2) {
            float measuredWidth = getMeasuredWidth() - nm.M(19.0f);
            canvas.saveLayer(measuredWidth, getPaddingTop(), getMeasuredWidth() - nm.M(11.0f), getMeasuredHeight() - getPaddingBottom(), null);
            super.drawChild(canvas, view, j);
            canvas.save();
            canvas.translate(sh4.z(1.0f, this.j3.e, nm.M(8.0f), measuredWidth), 0.0f);
            canvas.drawPaint(this.l3);
            canvas.restore();
            canvas.restore();
        }
        return drawChild;
    }

    @Override
    public final void onMeasure(int i, int i2) {
        int size = (View.MeasureSpec.getSize(i) - getPaddingLeft()) - getPaddingRight();
        p22 p22Var = this.o3.H2;
        if (p22Var != null) {
            int b = p22Var.b();
            int i3 = 0;
            for (int i4 = 0; i4 < b; i4++) {
                w22 w22Var = p22Var.T;
                int i5 = w22Var.Q2;
                SparseIntArray sparseIntArray = p22Var.O;
                int i6 = sparseIntArray.get(i4, -1);
                if (i6 < 0) {
                    m22 m22Var = p22Var.P;
                    if (m22Var == null) {
                        m22Var = new m22(w22Var, p22Var.c);
                        p22Var.P = m22Var;
                    }
                    h75 h75Var = m22Var.a;
                    String str = "";
                    k2d k2dVar = null;
                    if (p22Var.d(i4) == 1) {
                        int i7 = p22Var.e;
                        if (i4 >= i7 && i4 < p22Var.f) {
                            str = ((wrb) p22Var.h.get(i4 - i7)).short_name;
                        } else {
                            int i8 = i4 - p22Var.N;
                            ArrayList arrayList = zz6.e0(i5).n1;
                            if (i8 >= 0 && i8 < arrayList.size()) {
                                k2dVar = mk7.w1(i5).b2(Long.valueOf(((mvc) arrayList.get(i8)).peer.user_id));
                            }
                            if (k2dVar != null) {
                                str = jx2.m(0, k2dVar.first_name, k2dVar.last_name);
                            }
                        }
                    } else if (i4 == p22Var.d) {
                        str = fj6.M0(2131752162, null);
                    } else if (i4 == p22Var.r) {
                        str = fj6.M0(2131742603, null);
                    } else if (i4 == p22Var.n) {
                        str = fj6.M0(2131752164, null);
                    } else if (i4 == p22Var.I) {
                        str = fj6.M0(2131752144, null);
                    } else if (i4 == p22Var.s) {
                        str = fj6.M0(2131753905, null);
                    } else if (i4 == p22Var.w) {
                        str = fj6.M0(2131746716, null);
                    } else if (i4 == p22Var.y) {
                        str = fj6.M0(2131753932, null);
                    } else if (i4 == p22Var.H) {
                        str = fj6.M0(2131753895, null);
                    } else if (i4 == p22Var.x) {
                        str = fj6.M0(2131743522, null);
                    } else if (i4 == p22Var.J) {
                        str = fj6.M0(2131752132, null);
                    } else if (i4 == p22Var.L) {
                        str = fj6.M0(2131752150, null);
                    } else if (i4 == p22Var.K) {
                        str = fj6.M0(2131752163, null);
                    } else if (i4 == p22Var.M) {
                        str = fj6.M0(2131753936, null);
                    }
                    h75Var.setText(str);
                    i6 = (int) p22Var.P.a.d();
                    sparseIntArray.put(i4, i6);
                }
                i3 += i6;
            }
            p22Var.S = b;
            if (b > 0 && i3 < size) {
                int i9 = size - i3;
                int i10 = i9 / b;
                p22Var.Q = i10;
                p22Var.R = i9 - (i10 * b);
            } else {
                p22Var.Q = 0;
                p22Var.R = 0;
            }
            int childCount = getChildCount();
            for (int i11 = 0; i11 < childCount; i11++) {
                View childAt = getChildAt(i11);
                if (childAt instanceof n22) {
                    ((n22) childAt).a.setAdditionalWidth(p22Var.E(RecyclerView.U(childAt)));
                }
            }
        }
        super.onMeasure(i, i2);
    }
}
