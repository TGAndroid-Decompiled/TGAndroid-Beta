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
public final class q02 extends rb9 {
    public final zn0 i3;
    public final zn0 j3;
    public final Paint k3;
    public final Paint l3;
    public boolean m3;
    public boolean n3;
    public final s12 o3;

    public q02(s12 s12Var, Context context) {
        super(context, null);
        this.o3 = s12Var;
        t43 t43Var = t43.h;
        this.i3 = new zn0(320L, this, t43Var);
        this.j3 = new zn0(320L, this, t43Var);
        Shader.TileMode tileMode = Shader.TileMode.CLAMP;
        LinearGradient linearGradient = new LinearGradient(0.0f, 0.0f, pm.M(8.0f), 0.0f, new int[]{0, -16777216}, (float[]) null, tileMode);
        LinearGradient linearGradient2 = new LinearGradient(0.0f, 0.0f, pm.M(8.0f), 0.0f, new int[]{-16777216, 0}, (float[]) null, tileMode);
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
        if (x < pm.M(10.0f)) {
            z = true;
        } else {
            z = false;
        }
        if (width > getMeasuredWidth() - pm.M(10.0f)) {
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
            canvas.clipRect(pm.M(19.0f), 0, getMeasuredWidth() - pm.M(19.0f), getMeasuredHeight());
        }
        boolean drawChild = super.drawChild(canvas, view, j);
        canvas.restore();
        if (z) {
            float M = pm.M(11.0f);
            canvas.saveLayer(M, getPaddingTop(), pm.M(19.0f), getMeasuredHeight() - getPaddingBottom(), null);
            super.drawChild(canvas, view, j);
            canvas.save();
            canvas.translate(dd8.u(1.0f, this.i3.e, pm.M(8.0f), M), 0.0f);
            canvas.drawPaint(this.k3);
            canvas.restore();
            canvas.restore();
        }
        if (z2) {
            float measuredWidth = getMeasuredWidth() - pm.M(19.0f);
            canvas.saveLayer(measuredWidth, getPaddingTop(), getMeasuredWidth() - pm.M(11.0f), getMeasuredHeight() - getPaddingBottom(), null);
            super.drawChild(canvas, view, j);
            canvas.save();
            canvas.translate(of4.A(1.0f, this.j3.e, pm.M(8.0f), measuredWidth), 0.0f);
            canvas.drawPaint(this.l3);
            canvas.restore();
            canvas.restore();
        }
        return drawChild;
    }

    @Override
    public final void onMeasure(int i, int i2) {
        int size = (View.MeasureSpec.getSize(i) - getPaddingLeft()) - getPaddingRight();
        l12 l12Var = this.o3.H2;
        if (l12Var != null) {
            int b = l12Var.b();
            int i3 = 0;
            for (int i4 = 0; i4 < b; i4++) {
                s12 s12Var = l12Var.T;
                int i5 = s12Var.Q2;
                SparseIntArray sparseIntArray = l12Var.O;
                int i6 = sparseIntArray.get(i4, -1);
                if (i6 < 0) {
                    i12 i12Var = l12Var.P;
                    if (i12Var == null) {
                        i12Var = new i12(s12Var, l12Var.c);
                        l12Var.P = i12Var;
                    }
                    n45 n45Var = i12Var.a;
                    String str = "";
                    s8d s8dVar = null;
                    if (l12Var.d(i4) == 1) {
                        int i7 = l12Var.e;
                        if (i4 >= i7 && i4 < l12Var.f) {
                            str = ((mkb) l12Var.h.get(i4 - i7)).short_name;
                        } else {
                            int i8 = i4 - l12Var.N;
                            ArrayList arrayList = cw6.e0(i5).n1;
                            if (i8 >= 0 && i8 < arrayList.size()) {
                                s8dVar = gg7.w1(i5).b2(Long.valueOf(((v1d) arrayList.get(i8)).peer.user_id));
                            }
                            if (s8dVar != null) {
                                str = uv2.m(0, s8dVar.first_name, s8dVar.last_name);
                            }
                        }
                    } else if (i4 == l12Var.d) {
                        str = rf6.M0(2131752162, null);
                    } else if (i4 == l12Var.r) {
                        str = rf6.M0(2131742601, null);
                    } else if (i4 == l12Var.n) {
                        str = rf6.M0(2131752164, null);
                    } else if (i4 == l12Var.I) {
                        str = rf6.M0(2131752144, null);
                    } else if (i4 == l12Var.s) {
                        str = rf6.M0(2131753905, null);
                    } else if (i4 == l12Var.w) {
                        str = rf6.M0(2131746716, null);
                    } else if (i4 == l12Var.y) {
                        str = rf6.M0(2131753932, null);
                    } else if (i4 == l12Var.H) {
                        str = rf6.M0(2131753895, null);
                    } else if (i4 == l12Var.x) {
                        str = rf6.M0(2131743520, null);
                    } else if (i4 == l12Var.J) {
                        str = rf6.M0(2131752132, null);
                    } else if (i4 == l12Var.L) {
                        str = rf6.M0(2131752150, null);
                    } else if (i4 == l12Var.K) {
                        str = rf6.M0(2131752163, null);
                    } else if (i4 == l12Var.M) {
                        str = rf6.M0(2131753936, null);
                    }
                    n45Var.setText(str);
                    i6 = (int) l12Var.P.a.d();
                    sparseIntArray.put(i4, i6);
                }
                i3 += i6;
            }
            l12Var.S = b;
            if (b > 0 && i3 < size) {
                int i9 = size - i3;
                int i10 = i9 / b;
                l12Var.Q = i10;
                l12Var.R = i9 - (i10 * b);
            } else {
                l12Var.Q = 0;
                l12Var.R = 0;
            }
            int childCount = getChildCount();
            for (int i11 = 0; i11 < childCount; i11++) {
                View childAt = getChildAt(i11);
                if (childAt instanceof j12) {
                    ((j12) childAt).a.setAdditionalWidth(l12Var.E(RecyclerView.U(childAt)));
                }
            }
        }
        super.onMeasure(i, i2);
    }
}
