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
public final class o32 extends oo9 {
    public final bp0 i3;
    public final bp0 j3;
    public final Paint k3;
    public final Paint l3;
    public boolean m3;
    public boolean n3;
    public final t42 o3;

    public o32(t42 t42Var, Context context) {
        super(context, null);
        this.o3 = t42Var;
        d93 d93Var = d93.h;
        this.i3 = new bp0(320L, this, d93Var);
        this.j3 = new bp0(320L, this, d93Var);
        Shader.TileMode tileMode = Shader.TileMode.CLAMP;
        LinearGradient linearGradient = new LinearGradient(0.0f, 0.0f, an.M(8.0f), 0.0f, new int[]{0, -16777216}, (float[]) null, tileMode);
        LinearGradient linearGradient2 = new LinearGradient(0.0f, 0.0f, an.M(8.0f), 0.0f, new int[]{-16777216, 0}, (float[]) null, tileMode);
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
        if (x < an.M(10.0f)) {
            z = true;
        } else {
            z = false;
        }
        if (width > getMeasuredWidth() - an.M(10.0f)) {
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
            canvas.clipRect(an.M(19.0f), 0, getMeasuredWidth() - an.M(19.0f), getMeasuredHeight());
        }
        boolean drawChild = super.drawChild(canvas, view, j);
        canvas.restore();
        if (z) {
            float M = an.M(11.0f);
            canvas.saveLayer(M, getPaddingTop(), an.M(19.0f), getMeasuredHeight() - getPaddingBottom(), null);
            super.drawChild(canvas, view, j);
            canvas.save();
            canvas.translate(de9.d(1.0f, this.i3.e, an.M(8.0f), M), 0.0f);
            canvas.drawPaint(this.k3);
            canvas.restore();
            canvas.restore();
        }
        if (z2) {
            float measuredWidth = getMeasuredWidth() - an.M(19.0f);
            canvas.saveLayer(measuredWidth, getPaddingTop(), getMeasuredWidth() - an.M(11.0f), getMeasuredHeight() - getPaddingBottom(), null);
            super.drawChild(canvas, view, j);
            canvas.save();
            canvas.translate(kl4.z(1.0f, this.j3.e, an.M(8.0f), measuredWidth), 0.0f);
            canvas.drawPaint(this.l3);
            canvas.restore();
            canvas.restore();
        }
        return drawChild;
    }

    @Override
    public final void onMeasure(int i, int i2) {
        int size = (View.MeasureSpec.getSize(i) - getPaddingLeft()) - getPaddingRight();
        m42 m42Var = this.o3.H2;
        if (m42Var != null) {
            int b = m42Var.b();
            int i3 = 0;
            for (int i4 = 0; i4 < b; i4++) {
                t42 t42Var = m42Var.T;
                int i5 = t42Var.Q2;
                SparseIntArray sparseIntArray = m42Var.O;
                int i6 = sparseIntArray.get(i4, -1);
                if (i6 < 0) {
                    j42 j42Var = m42Var.P;
                    if (j42Var == null) {
                        j42Var = new j42(t42Var, m42Var.c);
                        m42Var.P = j42Var;
                    }
                    ib5 ib5Var = j42Var.a;
                    String str = "";
                    TLRPC.User user = null;
                    if (m42Var.d(i4) == 1) {
                        int i7 = m42Var.e;
                        if (i4 >= i7 && i4 < m42Var.f) {
                            str = ((TLRPC.TL_attachMenuBot) m42Var.h.get(i4 - i7)).short_name;
                        } else {
                            int i8 = i4 - m42Var.N;
                            ArrayList arrayList = q57.e0(i5).n1;
                            if (i8 >= 0 && i8 < arrayList.size()) {
                                user = kq7.w1(i5).b2(Long.valueOf(((t9c) arrayList.get(i8)).peer.user_id));
                            }
                            if (user != null) {
                                str = b03.m(0, user.first_name, user.last_name);
                            }
                        }
                    } else if (i4 == m42Var.d) {
                        str = qo6.M0(2131752162, null);
                    } else if (i4 == m42Var.r) {
                        str = qo6.M0(2131742638, null);
                    } else if (i4 == m42Var.n) {
                        str = qo6.M0(2131752164, null);
                    } else if (i4 == m42Var.I) {
                        str = qo6.M0(2131752144, null);
                    } else if (i4 == m42Var.s) {
                        str = qo6.M0(2131753905, null);
                    } else if (i4 == m42Var.w) {
                        str = qo6.M0(2131746749, null);
                    } else if (i4 == m42Var.y) {
                        str = qo6.M0(2131753932, null);
                    } else if (i4 == m42Var.H) {
                        str = qo6.M0(2131753895, null);
                    } else if (i4 == m42Var.x) {
                        str = qo6.M0(2131743556, null);
                    } else if (i4 == m42Var.J) {
                        str = qo6.M0(2131752132, null);
                    } else if (i4 == m42Var.L) {
                        str = qo6.M0(2131752150, null);
                    } else if (i4 == m42Var.K) {
                        str = qo6.M0(2131752163, null);
                    } else if (i4 == m42Var.M) {
                        str = qo6.M0(2131753936, null);
                    }
                    ib5Var.setText(str);
                    i6 = (int) m42Var.P.a.d();
                    sparseIntArray.put(i4, i6);
                }
                i3 += i6;
            }
            m42Var.S = b;
            if (b > 0 && i3 < size) {
                int i9 = size - i3;
                int i10 = i9 / b;
                m42Var.Q = i10;
                m42Var.R = i9 - (i10 * b);
            } else {
                m42Var.Q = 0;
                m42Var.R = 0;
            }
            int childCount = getChildCount();
            for (int i11 = 0; i11 < childCount; i11++) {
                View childAt = getChildAt(i11);
                if (childAt instanceof k42) {
                    ((k42) childAt).a.setAdditionalWidth(m42Var.E(RecyclerView.U(childAt)));
                }
            }
        }
        super.onMeasure(i, i2);
    }
}
