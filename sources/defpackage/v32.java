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
public final class v32 extends uo9 {
    public final fp0 i3;
    public final fp0 j3;
    public final Paint k3;
    public final Paint l3;
    public boolean m3;
    public boolean n3;
    public final a52 o3;

    public v32(a52 a52Var, Context context) {
        super(context, null);
        this.o3 = a52Var;
        m93 m93Var = m93.h;
        this.i3 = new fp0(320L, this, m93Var);
        this.j3 = new fp0(320L, this, m93Var);
        Shader.TileMode tileMode = Shader.TileMode.CLAMP;
        LinearGradient linearGradient = new LinearGradient(0.0f, 0.0f, cn.M(8.0f), 0.0f, new int[]{0, -16777216}, (float[]) null, tileMode);
        LinearGradient linearGradient2 = new LinearGradient(0.0f, 0.0f, cn.M(8.0f), 0.0f, new int[]{-16777216, 0}, (float[]) null, tileMode);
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
        if (x < cn.M(10.0f)) {
            z = true;
        } else {
            z = false;
        }
        if (width > getMeasuredWidth() - cn.M(10.0f)) {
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
            canvas.clipRect(cn.M(19.0f), 0, getMeasuredWidth() - cn.M(19.0f), getMeasuredHeight());
        }
        boolean drawChild = super.drawChild(canvas, view, j);
        canvas.restore();
        if (z) {
            float M = cn.M(11.0f);
            canvas.saveLayer(M, getPaddingTop(), cn.M(19.0f), getMeasuredHeight() - getPaddingBottom(), null);
            super.drawChild(canvas, view, j);
            canvas.save();
            canvas.translate(dg9.d(1.0f, this.i3.e, cn.M(8.0f), M), 0.0f);
            canvas.drawPaint(this.k3);
            canvas.restore();
            canvas.restore();
        }
        if (z2) {
            float measuredWidth = getMeasuredWidth() - cn.M(19.0f);
            canvas.saveLayer(measuredWidth, getPaddingTop(), getMeasuredWidth() - cn.M(11.0f), getMeasuredHeight() - getPaddingBottom(), null);
            super.drawChild(canvas, view, j);
            canvas.save();
            canvas.translate(rl4.z(1.0f, this.j3.e, cn.M(8.0f), measuredWidth), 0.0f);
            canvas.drawPaint(this.l3);
            canvas.restore();
            canvas.restore();
        }
        return drawChild;
    }

    @Override
    public final void onMeasure(int i, int i2) {
        int size = (View.MeasureSpec.getSize(i) - getPaddingLeft()) - getPaddingRight();
        t42 t42Var = this.o3.H2;
        if (t42Var != null) {
            int b = t42Var.b();
            int i3 = 0;
            for (int i4 = 0; i4 < b; i4++) {
                a52 a52Var = t42Var.T;
                int i5 = a52Var.Q2;
                SparseIntArray sparseIntArray = t42Var.O;
                int i6 = sparseIntArray.get(i4, -1);
                if (i6 < 0) {
                    q42 q42Var = t42Var.P;
                    if (q42Var == null) {
                        q42Var = new q42(a52Var, t42Var.c);
                        t42Var.P = q42Var;
                    }
                    ob5 ob5Var = q42Var.a;
                    String str = "";
                    TLRPC.User user = null;
                    if (t42Var.d(i4) == 1) {
                        int i7 = t42Var.e;
                        if (i4 >= i7 && i4 < t42Var.f) {
                            str = ((TLRPC.TL_attachMenuBot) t42Var.h.get(i4 - i7)).short_name;
                        } else {
                            int i8 = i4 - t42Var.N;
                            ArrayList arrayList = x57.e0(i5).n1;
                            if (i8 >= 0 && i8 < arrayList.size()) {
                                user = pq7.v1(i5).a2(Long.valueOf(((TLRPC.TL_topPeer) arrayList.get(i8)).peer.user_id));
                            }
                            if (user != null) {
                                str = j03.m(0, user.first_name, user.last_name);
                            }
                        }
                    } else if (i4 == t42Var.d) {
                        str = xo6.M0(2131752162, null);
                    } else if (i4 == t42Var.r) {
                        str = xo6.M0(2131742635, null);
                    } else if (i4 == t42Var.n) {
                        str = xo6.M0(2131752164, null);
                    } else if (i4 == t42Var.I) {
                        str = xo6.M0(2131752144, null);
                    } else if (i4 == t42Var.s) {
                        str = xo6.M0(2131753905, null);
                    } else if (i4 == t42Var.w) {
                        str = xo6.M0(2131746746, null);
                    } else if (i4 == t42Var.y) {
                        str = xo6.M0(2131753932, null);
                    } else if (i4 == t42Var.H) {
                        str = xo6.M0(2131753895, null);
                    } else if (i4 == t42Var.x) {
                        str = xo6.M0(2131743553, null);
                    } else if (i4 == t42Var.J) {
                        str = xo6.M0(2131752132, null);
                    } else if (i4 == t42Var.L) {
                        str = xo6.M0(2131752150, null);
                    } else if (i4 == t42Var.K) {
                        str = xo6.M0(2131752163, null);
                    } else if (i4 == t42Var.M) {
                        str = xo6.M0(2131753936, null);
                    }
                    ob5Var.setText(str);
                    i6 = (int) t42Var.P.a.d();
                    sparseIntArray.put(i4, i6);
                }
                i3 += i6;
            }
            t42Var.S = b;
            if (b > 0 && i3 < size) {
                int i9 = size - i3;
                int i10 = i9 / b;
                t42Var.Q = i10;
                t42Var.R = i9 - (i10 * b);
            } else {
                t42Var.Q = 0;
                t42Var.R = 0;
            }
            int childCount = getChildCount();
            for (int i11 = 0; i11 < childCount; i11++) {
                View childAt = getChildAt(i11);
                if (childAt instanceof r42) {
                    ((r42) childAt).a.setAdditionalWidth(t42Var.E(RecyclerView.U(childAt)));
                }
            }
        }
        super.onMeasure(i, i2);
    }
}
