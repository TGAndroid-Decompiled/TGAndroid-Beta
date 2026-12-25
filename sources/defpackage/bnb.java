package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.RectF;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
public final class bnb extends FrameLayout {
    public int a;
    public final RectF b;
    public boolean c;
    public Boolean d;
    public final jnb e;

    public bnb(jnb jnbVar, Context context) {
        super(context);
        this.e = jnbVar;
        this.b = new RectF();
    }

    @Override
    public final void onDraw(Canvas canvas) {
        int i;
        float f;
        Paint paint;
        boolean z;
        boolean z2;
        int min;
        jnb jnbVar = this.e;
        int M = cn.M(6.0f) + (jnbVar.X1 - jnbVar.u0);
        int M2 = (jnbVar.X1 - jnbVar.u0) - cn.M(13.0f);
        int i2 = cn.m;
        int i3 = M2 + i2;
        int i4 = M + i2;
        boolean z3 = true;
        if (this.c) {
            int i5 = jnbVar.u0;
            int i6 = i2 << 1;
            if (i3 + i5 < i6) {
                i3 -= Math.min(i2, (i6 - i3) - i5);
                f = 1.0f - Math.min(1.0f, (min << 1) / cn.m);
            } else {
                f = 1.0f;
            }
            int i7 = jnbVar.u0;
            int i8 = i3 + i7;
            int i9 = cn.m;
            if (i8 < i9) {
                i = Math.min(i9, (i9 - i3) - i7);
            } else {
                i = 0;
            }
        } else {
            i = 0;
            f = 1.0f;
        }
        jnbVar.t0.setBounds(0, i3, getMeasuredWidth(), getMeasuredHeight());
        jnbVar.t0.draw(canvas);
        int i10 = (f > 1.0f ? 1 : (f == 1.0f ? 0 : -1));
        RectF rectF = this.b;
        if (i10 != 0) {
            d7c.q0.setColor(d7c.u0(d7c.b5, jnbVar.K0));
            rectF.set(jnbVar.v0, jnbVar.u0 + i3, getMeasuredWidth() - jnbVar.v0, cn.M(24.0f) + jnbVar.u0 + i3);
            canvas.drawRoundRect(rectF, cn.M(12.0f) * f, cn.M(12.0f) * f, d7c.q0);
        }
        int M3 = cn.M(36.0f);
        rectF.set((getMeasuredWidth() - M3) / 2, i4, (getMeasuredWidth() + M3) / 2, cn.M(4.0f) + i4);
        d7c.q0.setColor(d7c.u0(d7c.rj, jnbVar.K0));
        d7c.q0.setAlpha((int) (Math.max(0.0f, Math.min(1.0f, (i4 - cn.m) / cn.M(16.0f))) * paint.getAlpha()));
        canvas.drawRoundRect(rectF, cn.M(2.0f), cn.M(2.0f), d7c.q0);
        if (i > cn.m / 2) {
            z = true;
        } else {
            z = false;
        }
        Boolean bool = this.d;
        if (bool == null || bool.booleanValue() != z) {
            if (cn.B(d7c.u0(d7c.b5, jnbVar.K0)) > 0.721f) {
                z2 = true;
            } else {
                z2 = false;
            }
            if (cn.B(d7c.s(d7c.u0(d7c.m8, jnbVar.K0), 855638016)) <= 0.721f) {
                z3 = false;
            }
            this.d = Boolean.valueOf(z);
            if (!z) {
                z2 = z3;
            }
            cn.r3(jnbVar.getWindow(), z2);
        }
        if (i > 0) {
            d7c.q0.setColor(d7c.u0(d7c.b5, jnbVar.K0));
            canvas.drawRect(jnbVar.v0, cn.m - i, getMeasuredWidth() - jnbVar.v0, cn.m, d7c.q0);
        }
    }

    @Override
    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        if (motionEvent.getAction() == 0) {
            jnb jnbVar = this.e;
            if (jnbVar.X1 != 0 && motionEvent.getY() < jnbVar.X1) {
                jnbVar.dismiss();
                return true;
            }
        }
        return super.onInterceptTouchEvent(motionEvent);
    }

    @Override
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        int i5 = this.a;
        int i6 = i3 - i;
        jnb jnbVar = this.e;
        if (i5 != i6) {
            this.a = i6;
            fnb fnbVar = jnbVar.m1;
            if (fnbVar != null && jnbVar.P1 != null) {
                fnbVar.f();
            }
        }
        super.onLayout(z, i, i2, i3, i4);
        jnbVar.Q0();
    }

    @Override
    public final void onMeasure(int i, int i2) {
        TLRPC.TL_messages_stickerSet tL_messages_stickerSet;
        int i3;
        int max;
        int i4;
        int i5;
        int i6;
        float f;
        int size = View.MeasureSpec.getSize(i2);
        jnb jnbVar = this.e;
        ArrayList arrayList = jnbVar.Q1;
        boolean z = true;
        jnbVar.Z1 = true;
        int i7 = jnbVar.v0;
        setPadding(i7, cn.m, i7, 0);
        jnbVar.Z1 = false;
        if (jnbVar.G0()) {
            int measuredWidth = jnbVar.l1.getMeasuredWidth();
            if (measuredWidth == 0) {
                measuredWidth = cn.q.x;
            }
            fnb fnbVar = jnbVar.m1;
            if (cn.S1()) {
                f = 60.0f;
            } else {
                f = 45.0f;
            }
            fnbVar.d = Math.max(1, measuredWidth / cn.M(f));
            int size2 = (View.MeasureSpec.getSize(i) - cn.M(36.0f)) / jnbVar.m1.d;
            jnbVar.H1 = size2;
            jnbVar.I1 = size2;
        } else {
            jnbVar.m1.d = 5;
            jnbVar.H1 = (View.MeasureSpec.getSize(i) - cn.M(36.0f)) / jnbVar.m1.d;
            jnbVar.I1 = cn.M(82.0f);
        }
        float f2 = jnbVar.m1.d;
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) jnbVar.l1.getLayoutParams();
        int i8 = 3;
        if (arrayList != null) {
            i5 = (Math.max(3, (int) Math.ceil(arrayList.size() / f2)) * jnbVar.I1) + cn.M(48.0f) + marginLayoutParams.bottomMargin + jnbVar.u0 + cn.m;
        } else {
            if (jnbVar.P1 != null) {
                i4 = (jnbVar.m1.n * jnbVar.I1) + (jnbVar.P1.size() * cn.M(60.0f)) + cn.M(8.0f) + marginLayoutParams.bottomMargin + jnbVar.u0;
                max = cn.M(24.0f);
            } else {
                int M = cn.M(48.0f) + marginLayoutParams.bottomMargin;
                if (jnbVar.G0()) {
                    i8 = 2;
                }
                if (jnbVar.L1 != null) {
                    i3 = (int) Math.ceil(tL_messages_stickerSet.documents.size() / f2);
                } else {
                    i3 = 0;
                }
                max = (Math.max(i8, i3) * jnbVar.I1) + M + jnbVar.u0;
                i4 = cn.m;
            }
            i5 = i4 + max;
        }
        if (jnbVar.G0()) {
            i5 = (int) ((jnbVar.I1 * 0.15f) + i5);
        }
        float f3 = size / 5.0f;
        if (i5 < f3 * 3.2d) {
            i6 = 0;
        } else {
            i6 = (int) (f3 * 2.0f);
        }
        if (i6 != 0 && i5 < size) {
            i6 -= size - i5;
        }
        if (i6 == 0) {
            i6 = jnbVar.u0;
        }
        if (jnbVar.P1 != null) {
            i6 += cn.M(8.0f);
        }
        if (jnbVar.l1.getPaddingTop() != i6) {
            jnbVar.Z1 = true;
            jnbVar.l1.setPadding(cn.M(10.0f), i6, cn.M(10.0f), cn.M(8.0f));
            jnbVar.D1.setPadding(0, i6, 0, 0);
            jnbVar.Z1 = false;
        }
        if (i5 < size) {
            z = false;
        }
        this.c = z;
        super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(Math.min(i5, size), 1073741824));
    }

    @Override
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        if (!this.e.L && super.onTouchEvent(motionEvent)) {
            return true;
        }
        return false;
    }

    @Override
    public final void requestLayout() {
        if (this.e.Z1) {
            return;
        }
        super.requestLayout();
    }
}
