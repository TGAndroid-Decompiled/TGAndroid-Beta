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
import org.telegram.tgnet.TLRPC;
public final class r12 extends lc9 {
    public final cn0 f3;
    public final cn0 g3;
    public final Paint h3;
    public final Paint i3;
    public boolean j3;
    public boolean k3;
    public final w22 l3;

    public r12(w22 w22Var, Context context) {
        super(context, null);
        this.l3 = w22Var;
        j63 j63Var = j63.h;
        this.f3 = new cn0(320L, this, j63Var);
        this.g3 = new cn0(320L, this, j63Var);
        Shader.TileMode tileMode = Shader.TileMode.CLAMP;
        LinearGradient linearGradient = new LinearGradient(0.0f, 0.0f, ol.M(8.0f), 0.0f, new int[]{0, -16777216}, (float[]) null, tileMode);
        LinearGradient linearGradient2 = new LinearGradient(0.0f, 0.0f, ol.M(8.0f), 0.0f, new int[]{-16777216, 0}, (float[]) null, tileMode);
        Paint paint = new Paint(1);
        this.h3 = paint;
        Paint paint2 = new Paint(1);
        this.i3 = paint2;
        paint.setShader(linearGradient);
        PorterDuff.Mode mode = PorterDuff.Mode.DST_IN;
        paint.setXfermode(new PorterDuffXfermode(mode));
        paint2.setShader(linearGradient2);
        paint2.setXfermode(new PorterDuffXfermode(mode));
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        this.k3 = false;
        this.j3 = false;
        super.dispatchDraw(canvas);
        this.f3.a(this.j3, true);
        this.g3.a(this.k3, true);
    }

    @Override
    public final boolean drawChild(Canvas canvas, View view, long j) {
        boolean z;
        boolean z2;
        float x = view.getX();
        float width = view.getWidth() + x;
        boolean z3 = true;
        if (x < ol.M(10.0f)) {
            z = true;
        } else {
            z = false;
        }
        if (width > getMeasuredWidth() - ol.M(10.0f)) {
            z2 = true;
        } else {
            z2 = false;
        }
        if (!z && !z2) {
            z3 = false;
        }
        this.j3 |= z;
        this.k3 |= z2;
        canvas.save();
        if (z3) {
            canvas.clipRect(ol.M(19.0f), 0, getMeasuredWidth() - ol.M(19.0f), getMeasuredHeight());
        }
        boolean drawChild = super.drawChild(canvas, view, j);
        canvas.restore();
        if (z) {
            float M = ol.M(11.0f);
            canvas.saveLayer(M, getPaddingTop(), ol.M(19.0f), getMeasuredHeight() - getPaddingBottom(), null);
            super.drawChild(canvas, view, j);
            canvas.save();
            canvas.translate(my6.B(1.0f, this.f3.e, ol.M(8.0f), M), 0.0f);
            canvas.drawPaint(this.h3);
            canvas.restore();
            canvas.restore();
        }
        if (z2) {
            float measuredWidth = getMeasuredWidth() - ol.M(19.0f);
            canvas.saveLayer(measuredWidth, getPaddingTop(), getMeasuredWidth() - ol.M(11.0f), getMeasuredHeight() - getPaddingBottom(), null);
            super.drawChild(canvas, view, j);
            canvas.save();
            canvas.translate(ig4.A(1.0f, this.g3.e, ol.M(8.0f), measuredWidth), 0.0f);
            canvas.drawPaint(this.i3);
            canvas.restore();
            canvas.restore();
        }
        return drawChild;
    }

    @Override
    public final void onMeasure(int i, int i2) {
        int size = (View.MeasureSpec.getSize(i) - getPaddingLeft()) - getPaddingRight();
        p22 p22Var = this.l3.E2;
        if (p22Var != null) {
            int b = p22Var.b();
            int i3 = 0;
            for (int i4 = 0; i4 < b; i4++) {
                w22 w22Var = p22Var.Q;
                int i5 = w22Var.N2;
                SparseIntArray sparseIntArray = p22Var.L;
                int i6 = sparseIntArray.get(i4, -1);
                if (i6 < 0) {
                    m22 m22Var = p22Var.M;
                    if (m22Var == null) {
                        m22Var = new m22(w22Var, p22Var.c);
                        p22Var.M = m22Var;
                    }
                    d35 d35Var = m22Var.a;
                    String str = "";
                    TLRPC.User user = null;
                    if (p22Var.d(i4) == 1) {
                        int i7 = p22Var.e;
                        if (i4 >= i7 && i4 < p22Var.f) {
                            str = ((TLRPC.TL_attachMenuBot) p22Var.h.get(i4 - i7)).short_name;
                        } else {
                            int i8 = i4 - p22Var.K;
                            ArrayList arrayList = gw6.d0(i5).k1;
                            if (i8 >= 0 && i8 < arrayList.size()) {
                                user = yg7.s1(i5).X1(Long.valueOf(((TLRPC.TL_topPeer) arrayList.get(i8)).peer.user_id));
                            }
                            if (user != null) {
                                str = ix2.m(0, user.first_name, user.last_name);
                            }
                        }
                    } else if (i4 == p22Var.d) {
                        str = of6.M0(2131752195, null);
                    } else if (i4 == p22Var.r) {
                        str = of6.M0(2131742831, null);
                    } else if (i4 == p22Var.n) {
                        str = of6.M0(2131752197, null);
                    } else if (i4 == p22Var.F) {
                        str = of6.M0(2131752177, null);
                    } else if (i4 == p22Var.s) {
                        str = of6.M0(2131753937, null);
                    } else if (i4 == p22Var.w) {
                        str = of6.M0(2131746899, null);
                    } else if (i4 == p22Var.y) {
                        str = of6.M0(2131753964, null);
                    } else if (i4 == p22Var.E) {
                        str = of6.M0(2131753927, null);
                    } else if (i4 == p22Var.x) {
                        str = of6.M0(2131743748, null);
                    } else if (i4 == p22Var.G) {
                        str = of6.M0(2131752166, null);
                    } else if (i4 == p22Var.I) {
                        str = of6.M0(2131752183, null);
                    } else if (i4 == p22Var.H) {
                        str = of6.M0(2131752196, null);
                    } else if (i4 == p22Var.J) {
                        str = of6.M0(2131753968, null);
                    }
                    d35Var.setText(str);
                    i6 = (int) p22Var.M.a.d();
                    sparseIntArray.put(i4, i6);
                }
                i3 += i6;
            }
            p22Var.P = b;
            if (b > 0 && i3 < size) {
                int i9 = size - i3;
                int i10 = i9 / b;
                p22Var.N = i10;
                p22Var.O = i9 - (i10 * b);
            } else {
                p22Var.N = 0;
                p22Var.O = 0;
            }
            int childCount = getChildCount();
            for (int i11 = 0; i11 < childCount; i11++) {
                View childAt = getChildAt(i11);
                if (childAt instanceof n22) {
                    ((n22) childAt).a.setAdditionalWidth(p22Var.E(RecyclerView.S(childAt)));
                }
            }
        }
        super.onMeasure(i, i2);
    }
}
