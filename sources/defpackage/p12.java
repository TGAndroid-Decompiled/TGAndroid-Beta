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
public final class p12 extends bi9 {
    public final mn0 f3;
    public final mn0 g3;
    public final Paint h3;
    public final Paint i3;
    public boolean j3;
    public boolean k3;
    public final u22 l3;

    public p12(u22 u22Var, Context context) {
        super(context, null);
        this.l3 = u22Var;
        a73 a73Var = a73.h;
        this.f3 = new mn0(320L, this, a73Var);
        this.g3 = new mn0(320L, this, a73Var);
        Shader.TileMode tileMode = Shader.TileMode.CLAMP;
        LinearGradient linearGradient = new LinearGradient(0.0f, 0.0f, bm.M(8.0f), 0.0f, new int[]{0, -16777216}, (float[]) null, tileMode);
        LinearGradient linearGradient2 = new LinearGradient(0.0f, 0.0f, bm.M(8.0f), 0.0f, new int[]{-16777216, 0}, (float[]) null, tileMode);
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
        if (x < bm.M(10.0f)) {
            z = true;
        } else {
            z = false;
        }
        if (width > getMeasuredWidth() - bm.M(10.0f)) {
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
            canvas.clipRect(bm.M(19.0f), 0, getMeasuredWidth() - bm.M(19.0f), getMeasuredHeight());
        }
        boolean drawChild = super.drawChild(canvas, view, j);
        canvas.restore();
        if (z) {
            float M = bm.M(11.0f);
            canvas.saveLayer(M, getPaddingTop(), bm.M(19.0f), getMeasuredHeight() - getPaddingBottom(), null);
            super.drawChild(canvas, view, j);
            canvas.save();
            canvas.translate(j47.z(1.0f, this.f3.e, bm.M(8.0f), M), 0.0f);
            canvas.drawPaint(this.h3);
            canvas.restore();
            canvas.restore();
        }
        if (z2) {
            float measuredWidth = getMeasuredWidth() - bm.M(19.0f);
            canvas.saveLayer(measuredWidth, getPaddingTop(), getMeasuredWidth() - bm.M(11.0f), getMeasuredHeight() - getPaddingBottom(), null);
            super.drawChild(canvas, view, j);
            canvas.save();
            canvas.translate(ho4.z(1.0f, this.g3.e, bm.M(8.0f), measuredWidth), 0.0f);
            canvas.drawPaint(this.i3);
            canvas.restore();
            canvas.restore();
        }
        return drawChild;
    }

    @Override
    public final void onMeasure(int i, int i2) {
        int size = (View.MeasureSpec.getSize(i) - getPaddingLeft()) - getPaddingRight();
        n22 n22Var = this.l3.E2;
        if (n22Var != null) {
            int b = n22Var.b();
            int i3 = 0;
            for (int i4 = 0; i4 < b; i4++) {
                u22 u22Var = n22Var.Q;
                int i5 = u22Var.N2;
                SparseIntArray sparseIntArray = n22Var.L;
                int i6 = sparseIntArray.get(i4, -1);
                if (i6 < 0) {
                    k22 k22Var = n22Var.M;
                    if (k22Var == null) {
                        k22Var = new k22(u22Var, n22Var.c);
                        n22Var.M = k22Var;
                    }
                    b65 b65Var = k22Var.a;
                    String str = "";
                    TLRPC.User user = null;
                    if (n22Var.d(i4) == 1) {
                        int i7 = n22Var.e;
                        if (i4 >= i7 && i4 < n22Var.f) {
                            str = ((TLRPC.TL_attachMenuBot) n22Var.h.get(i4 - i7)).short_name;
                        } else {
                            int i8 = i4 - n22Var.K;
                            ArrayList arrayList = uz6.e0(i5).k1;
                            if (i8 >= 0 && i8 < arrayList.size()) {
                                user = pk7.u1(i5).Z1(Long.valueOf(((TLRPC.TL_topPeer) arrayList.get(i8)).peer.user_id));
                            }
                            if (user != null) {
                                str = yx2.m(0, user.first_name, user.last_name);
                            }
                        }
                    } else if (i4 == n22Var.d) {
                        str = wi6.M0(2131752194, null);
                    } else if (i4 == n22Var.r) {
                        str = wi6.M0(2131742666, null);
                    } else if (i4 == n22Var.n) {
                        str = wi6.M0(2131752196, null);
                    } else if (i4 == n22Var.F) {
                        str = wi6.M0(2131752176, null);
                    } else if (i4 == n22Var.s) {
                        str = wi6.M0(2131753937, null);
                    } else if (i4 == n22Var.w) {
                        str = wi6.M0(2131746777, null);
                    } else if (i4 == n22Var.y) {
                        str = wi6.M0(2131753964, null);
                    } else if (i4 == n22Var.E) {
                        str = wi6.M0(2131753927, null);
                    } else if (i4 == n22Var.x) {
                        str = wi6.M0(2131743584, null);
                    } else if (i4 == n22Var.G) {
                        str = wi6.M0(2131752165, null);
                    } else if (i4 == n22Var.I) {
                        str = wi6.M0(2131752182, null);
                    } else if (i4 == n22Var.H) {
                        str = wi6.M0(2131752195, null);
                    } else if (i4 == n22Var.J) {
                        str = wi6.M0(2131753968, null);
                    }
                    b65Var.setText(str);
                    i6 = (int) n22Var.M.a.d();
                    sparseIntArray.put(i4, i6);
                }
                i3 += i6;
            }
            n22Var.P = b;
            if (b > 0 && i3 < size) {
                int i9 = size - i3;
                int i10 = i9 / b;
                n22Var.N = i10;
                n22Var.O = i9 - (i10 * b);
            } else {
                n22Var.N = 0;
                n22Var.O = 0;
            }
            int childCount = getChildCount();
            for (int i11 = 0; i11 < childCount; i11++) {
                View childAt = getChildAt(i11);
                if (childAt instanceof l22) {
                    ((l22) childAt).a.setAdditionalWidth(n22Var.E(RecyclerView.U(childAt)));
                }
            }
        }
        super.onMeasure(i, i2);
    }
}
