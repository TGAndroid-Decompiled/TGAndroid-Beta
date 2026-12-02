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
public final class e12 extends ub9 {
    public final qm0 f3;
    public final qm0 g3;
    public final Paint h3;
    public final Paint i3;
    public boolean j3;
    public boolean k3;
    public final j22 l3;

    public e12(j22 j22Var, Context context) {
        super(context, null);
        this.l3 = j22Var;
        q53 q53Var = q53.h;
        this.f3 = new qm0(320L, this, q53Var);
        this.g3 = new qm0(320L, this, q53Var);
        Shader.TileMode tileMode = Shader.TileMode.CLAMP;
        LinearGradient linearGradient = new LinearGradient(0.0f, 0.0f, gl.M(8.0f), 0.0f, new int[]{0, -16777216}, (float[]) null, tileMode);
        LinearGradient linearGradient2 = new LinearGradient(0.0f, 0.0f, gl.M(8.0f), 0.0f, new int[]{-16777216, 0}, (float[]) null, tileMode);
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
        if (x < gl.M(10.0f)) {
            z = true;
        } else {
            z = false;
        }
        if (width > getMeasuredWidth() - gl.M(10.0f)) {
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
            canvas.clipRect(gl.M(19.0f), 0, getMeasuredWidth() - gl.M(19.0f), getMeasuredHeight());
        }
        boolean drawChild = super.drawChild(canvas, view, j);
        canvas.restore();
        if (z) {
            float M = gl.M(11.0f);
            canvas.saveLayer(M, getPaddingTop(), gl.M(19.0f), getMeasuredHeight() - getPaddingBottom(), null);
            super.drawChild(canvas, view, j);
            canvas.save();
            canvas.translate(rw6.B(1.0f, this.f3.e, gl.M(8.0f), M), 0.0f);
            canvas.drawPaint(this.h3);
            canvas.restore();
            canvas.restore();
        }
        if (z2) {
            float measuredWidth = getMeasuredWidth() - gl.M(19.0f);
            canvas.saveLayer(measuredWidth, getPaddingTop(), getMeasuredWidth() - gl.M(11.0f), getMeasuredHeight() - getPaddingBottom(), null);
            super.drawChild(canvas, view, j);
            canvas.save();
            canvas.translate(nf4.A(1.0f, this.g3.e, gl.M(8.0f), measuredWidth), 0.0f);
            canvas.drawPaint(this.i3);
            canvas.restore();
            canvas.restore();
        }
        return drawChild;
    }

    @Override
    public final void onMeasure(int i, int i2) {
        int size = (View.MeasureSpec.getSize(i) - getPaddingLeft()) - getPaddingRight();
        c22 c22Var = this.l3.E2;
        if (c22Var != null) {
            int b = c22Var.b();
            int i3 = 0;
            for (int i4 = 0; i4 < b; i4++) {
                j22 j22Var = c22Var.Q;
                int i5 = j22Var.N2;
                SparseIntArray sparseIntArray = c22Var.L;
                int i6 = sparseIntArray.get(i4, -1);
                if (i6 < 0) {
                    z12 z12Var = c22Var.M;
                    if (z12Var == null) {
                        z12Var = new z12(j22Var, c22Var.c);
                        c22Var.M = z12Var;
                    }
                    j25 j25Var = z12Var.a;
                    String str = "";
                    TLRPC.User user = null;
                    if (c22Var.d(i4) == 1) {
                        int i7 = c22Var.e;
                        if (i4 >= i7 && i4 < c22Var.f) {
                            str = ((TLRPC.TL_attachMenuBot) c22Var.h.get(i4 - i7)).short_name;
                        } else {
                            int i8 = i4 - c22Var.K;
                            ArrayList arrayList = nv6.d0(i5).k1;
                            if (i8 >= 0 && i8 < arrayList.size()) {
                                user = fg7.s1(i5).X1(Long.valueOf(((TLRPC.TL_topPeer) arrayList.get(i8)).peer.user_id));
                            }
                            if (user != null) {
                                str = pw2.m(0, user.first_name, user.last_name);
                            }
                        }
                    } else if (i4 == c22Var.d) {
                        str = ue6.M0(2131752195, null);
                    } else if (i4 == c22Var.r) {
                        str = ue6.M0(2131742832, null);
                    } else if (i4 == c22Var.n) {
                        str = ue6.M0(2131752197, null);
                    } else if (i4 == c22Var.F) {
                        str = ue6.M0(2131752177, null);
                    } else if (i4 == c22Var.s) {
                        str = ue6.M0(2131753937, null);
                    } else if (i4 == c22Var.w) {
                        str = ue6.M0(2131746899, null);
                    } else if (i4 == c22Var.y) {
                        str = ue6.M0(2131753964, null);
                    } else if (i4 == c22Var.E) {
                        str = ue6.M0(2131753927, null);
                    } else if (i4 == c22Var.x) {
                        str = ue6.M0(2131743749, null);
                    } else if (i4 == c22Var.G) {
                        str = ue6.M0(2131752166, null);
                    } else if (i4 == c22Var.I) {
                        str = ue6.M0(2131752183, null);
                    } else if (i4 == c22Var.H) {
                        str = ue6.M0(2131752196, null);
                    } else if (i4 == c22Var.J) {
                        str = ue6.M0(2131753968, null);
                    }
                    j25Var.setText(str);
                    i6 = (int) c22Var.M.a.d();
                    sparseIntArray.put(i4, i6);
                }
                i3 += i6;
            }
            c22Var.P = b;
            if (b > 0 && i3 < size) {
                int i9 = size - i3;
                int i10 = i9 / b;
                c22Var.N = i10;
                c22Var.O = i9 - (i10 * b);
            } else {
                c22Var.N = 0;
                c22Var.O = 0;
            }
            int childCount = getChildCount();
            for (int i11 = 0; i11 < childCount; i11++) {
                View childAt = getChildAt(i11);
                if (childAt instanceof a22) {
                    ((a22) childAt).a.setAdditionalWidth(c22Var.E(RecyclerView.S(childAt)));
                }
            }
        }
        super.onMeasure(i, i2);
    }
}
