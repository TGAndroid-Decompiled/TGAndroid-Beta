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
public final class s12 extends mc9 {
    public final dn0 f3;
    public final dn0 g3;
    public final Paint h3;
    public final Paint i3;
    public boolean j3;
    public boolean k3;
    public final x22 l3;

    public s12(x22 x22Var, Context context) {
        super(context, null);
        this.l3 = x22Var;
        k63 k63Var = k63.h;
        this.f3 = new dn0(320L, this, k63Var);
        this.g3 = new dn0(320L, this, k63Var);
        Shader.TileMode tileMode = Shader.TileMode.CLAMP;
        LinearGradient linearGradient = new LinearGradient(0.0f, 0.0f, pl.M(8.0f), 0.0f, new int[]{0, -16777216}, (float[]) null, tileMode);
        LinearGradient linearGradient2 = new LinearGradient(0.0f, 0.0f, pl.M(8.0f), 0.0f, new int[]{-16777216, 0}, (float[]) null, tileMode);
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
        if (x < pl.M(10.0f)) {
            z = true;
        } else {
            z = false;
        }
        if (width > getMeasuredWidth() - pl.M(10.0f)) {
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
            canvas.clipRect(pl.M(19.0f), 0, getMeasuredWidth() - pl.M(19.0f), getMeasuredHeight());
        }
        boolean drawChild = super.drawChild(canvas, view, j);
        canvas.restore();
        if (z) {
            float M = pl.M(11.0f);
            canvas.saveLayer(M, getPaddingTop(), pl.M(19.0f), getMeasuredHeight() - getPaddingBottom(), null);
            super.drawChild(canvas, view, j);
            canvas.save();
            canvas.translate(x07.z(1.0f, this.f3.e, pl.M(8.0f), M), 0.0f);
            canvas.drawPaint(this.h3);
            canvas.restore();
            canvas.restore();
        }
        if (z2) {
            float measuredWidth = getMeasuredWidth() - pl.M(19.0f);
            canvas.saveLayer(measuredWidth, getPaddingTop(), getMeasuredWidth() - pl.M(11.0f), getMeasuredHeight() - getPaddingBottom(), null);
            super.drawChild(canvas, view, j);
            canvas.save();
            canvas.translate(en4.z(1.0f, this.g3.e, pl.M(8.0f), measuredWidth), 0.0f);
            canvas.drawPaint(this.i3);
            canvas.restore();
            canvas.restore();
        }
        return drawChild;
    }

    @Override
    public final void onMeasure(int i, int i2) {
        int size = (View.MeasureSpec.getSize(i) - getPaddingLeft()) - getPaddingRight();
        q22 q22Var = this.l3.E2;
        if (q22Var != null) {
            int b = q22Var.b();
            int i3 = 0;
            for (int i4 = 0; i4 < b; i4++) {
                x22 x22Var = q22Var.Q;
                int i5 = x22Var.N2;
                SparseIntArray sparseIntArray = q22Var.L;
                int i6 = sparseIntArray.get(i4, -1);
                if (i6 < 0) {
                    n22 n22Var = q22Var.M;
                    if (n22Var == null) {
                        n22Var = new n22(x22Var, q22Var.c);
                        q22Var.M = n22Var;
                    }
                    f35 f35Var = n22Var.a;
                    String str = "";
                    TLRPC.User user = null;
                    if (q22Var.d(i4) == 1) {
                        int i7 = q22Var.e;
                        if (i4 >= i7 && i4 < q22Var.f) {
                            str = ((TLRPC.TL_attachMenuBot) q22Var.h.get(i4 - i7)).short_name;
                        } else {
                            int i8 = i4 - q22Var.K;
                            ArrayList arrayList = iw6.d0(i5).k1;
                            if (i8 >= 0 && i8 < arrayList.size()) {
                                user = ah7.s1(i5).X1(Long.valueOf(((TLRPC.TL_topPeer) arrayList.get(i8)).peer.user_id));
                            }
                            if (user != null) {
                                str = jx2.m(0, user.first_name, user.last_name);
                            }
                        }
                    } else if (i4 == q22Var.d) {
                        str = qf6.M0(2131752195, null);
                    } else if (i4 == q22Var.r) {
                        str = qf6.M0(2131742829, null);
                    } else if (i4 == q22Var.n) {
                        str = qf6.M0(2131752197, null);
                    } else if (i4 == q22Var.F) {
                        str = qf6.M0(2131752177, null);
                    } else if (i4 == q22Var.s) {
                        str = qf6.M0(2131753937, null);
                    } else if (i4 == q22Var.w) {
                        str = qf6.M0(2131746899, null);
                    } else if (i4 == q22Var.y) {
                        str = qf6.M0(2131753964, null);
                    } else if (i4 == q22Var.E) {
                        str = qf6.M0(2131753927, null);
                    } else if (i4 == q22Var.x) {
                        str = qf6.M0(2131743746, null);
                    } else if (i4 == q22Var.G) {
                        str = qf6.M0(2131752166, null);
                    } else if (i4 == q22Var.I) {
                        str = qf6.M0(2131752183, null);
                    } else if (i4 == q22Var.H) {
                        str = qf6.M0(2131752196, null);
                    } else if (i4 == q22Var.J) {
                        str = qf6.M0(2131753968, null);
                    }
                    f35Var.setText(str);
                    i6 = (int) q22Var.M.a.d();
                    sparseIntArray.put(i4, i6);
                }
                i3 += i6;
            }
            q22Var.P = b;
            if (b > 0 && i3 < size) {
                int i9 = size - i3;
                int i10 = i9 / b;
                q22Var.N = i10;
                q22Var.O = i9 - (i10 * b);
            } else {
                q22Var.N = 0;
                q22Var.O = 0;
            }
            int childCount = getChildCount();
            for (int i11 = 0; i11 < childCount; i11++) {
                View childAt = getChildAt(i11);
                if (childAt instanceof o22) {
                    ((o22) childAt).a.setAdditionalWidth(q22Var.E(RecyclerView.S(childAt)));
                }
            }
        }
        super.onMeasure(i, i2);
    }
}
