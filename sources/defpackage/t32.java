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
public final class t32 extends un9 {
    public final ep0 i3;
    public final ep0 j3;
    public final Paint k3;
    public final Paint l3;
    public boolean m3;
    public boolean n3;
    public final y42 o3;

    public t32(y42 y42Var, Context context) {
        super(context, null);
        this.o3 = y42Var;
        k93 k93Var = k93.h;
        this.i3 = new ep0(320L, this, k93Var);
        this.j3 = new ep0(320L, this, k93Var);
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
            canvas.translate(hd9.d(1.0f, this.i3.e, cn.M(8.0f), M), 0.0f);
            canvas.drawPaint(this.k3);
            canvas.restore();
            canvas.restore();
        }
        if (z2) {
            float measuredWidth = getMeasuredWidth() - cn.M(19.0f);
            canvas.saveLayer(measuredWidth, getPaddingTop(), getMeasuredWidth() - cn.M(11.0f), getMeasuredHeight() - getPaddingBottom(), null);
            super.drawChild(canvas, view, j);
            canvas.save();
            canvas.translate(pl4.z(1.0f, this.j3.e, cn.M(8.0f), measuredWidth), 0.0f);
            canvas.drawPaint(this.l3);
            canvas.restore();
            canvas.restore();
        }
        return drawChild;
    }

    @Override
    public final void onMeasure(int i, int i2) {
        int size = (View.MeasureSpec.getSize(i) - getPaddingLeft()) - getPaddingRight();
        r42 r42Var = this.o3.H2;
        if (r42Var != null) {
            int b = r42Var.b();
            int i3 = 0;
            for (int i4 = 0; i4 < b; i4++) {
                y42 y42Var = r42Var.T;
                int i5 = y42Var.Q2;
                SparseIntArray sparseIntArray = r42Var.O;
                int i6 = sparseIntArray.get(i4, -1);
                if (i6 < 0) {
                    o42 o42Var = r42Var.P;
                    if (o42Var == null) {
                        o42Var = new o42(y42Var, r42Var.c);
                        r42Var.P = o42Var;
                    }
                    mb5 mb5Var = o42Var.a;
                    String str = "";
                    TLRPC.User user = null;
                    if (r42Var.d(i4) == 1) {
                        int i7 = r42Var.e;
                        if (i4 >= i7 && i4 < r42Var.f) {
                            str = ((TLRPC.TL_attachMenuBot) r42Var.h.get(i4 - i7)).short_name;
                        } else {
                            int i8 = i4 - r42Var.N;
                            ArrayList arrayList = i57.e0(i5).n1;
                            if (i8 >= 0 && i8 < arrayList.size()) {
                                user = cq7.w1(i5).b2(Long.valueOf(((TLRPC.TL_topPeer) arrayList.get(i8)).peer.user_id));
                            }
                            if (user != null) {
                                str = h03.m(0, user.first_name, user.last_name);
                            }
                        }
                    } else if (i4 == r42Var.d) {
                        str = uo6.M0(2131752162, null);
                    } else if (i4 == r42Var.r) {
                        str = uo6.M0(2131742638, null);
                    } else if (i4 == r42Var.n) {
                        str = uo6.M0(2131752164, null);
                    } else if (i4 == r42Var.I) {
                        str = uo6.M0(2131752144, null);
                    } else if (i4 == r42Var.s) {
                        str = uo6.M0(2131753905, null);
                    } else if (i4 == r42Var.w) {
                        str = uo6.M0(2131746749, null);
                    } else if (i4 == r42Var.y) {
                        str = uo6.M0(2131753932, null);
                    } else if (i4 == r42Var.H) {
                        str = uo6.M0(2131753895, null);
                    } else if (i4 == r42Var.x) {
                        str = uo6.M0(2131743556, null);
                    } else if (i4 == r42Var.J) {
                        str = uo6.M0(2131752132, null);
                    } else if (i4 == r42Var.L) {
                        str = uo6.M0(2131752150, null);
                    } else if (i4 == r42Var.K) {
                        str = uo6.M0(2131752163, null);
                    } else if (i4 == r42Var.M) {
                        str = uo6.M0(2131753936, null);
                    }
                    mb5Var.setText(str);
                    i6 = (int) r42Var.P.a.d();
                    sparseIntArray.put(i4, i6);
                }
                i3 += i6;
            }
            r42Var.S = b;
            if (b > 0 && i3 < size) {
                int i9 = size - i3;
                int i10 = i9 / b;
                r42Var.Q = i10;
                r42Var.R = i9 - (i10 * b);
            } else {
                r42Var.Q = 0;
                r42Var.R = 0;
            }
            int childCount = getChildCount();
            for (int i11 = 0; i11 < childCount; i11++) {
                View childAt = getChildAt(i11);
                if (childAt instanceof p42) {
                    ((p42) childAt).a.setAdditionalWidth(r42Var.E(RecyclerView.U(childAt)));
                }
            }
        }
        super.onMeasure(i, i2);
    }
}
