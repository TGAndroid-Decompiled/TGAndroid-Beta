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
public final class dmb extends FrameLayout {
    public int a;
    public final RectF b;
    public boolean c;
    public Boolean d;
    public final lmb e;

    public dmb(lmb lmbVar, Context context) {
        super(context);
        this.e = lmbVar;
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
        lmb lmbVar = this.e;
        int M = cm.M(6.0f) + (lmbVar.X1 - lmbVar.u0);
        int M2 = (lmbVar.X1 - lmbVar.u0) - cm.M(13.0f);
        int i2 = cm.m;
        int i3 = M2 + i2;
        int i4 = M + i2;
        boolean z3 = true;
        if (this.c) {
            int i5 = lmbVar.u0;
            int i6 = i2 << 1;
            if (i3 + i5 < i6) {
                i3 -= Math.min(i2, (i6 - i3) - i5);
                f = 1.0f - Math.min(1.0f, (min << 1) / cm.m);
            } else {
                f = 1.0f;
            }
            int i7 = lmbVar.u0;
            int i8 = i3 + i7;
            int i9 = cm.m;
            if (i8 < i9) {
                i = Math.min(i9, (i9 - i3) - i7);
            } else {
                i = 0;
            }
        } else {
            i = 0;
            f = 1.0f;
        }
        lmbVar.t0.setBounds(0, i3, getMeasuredWidth(), getMeasuredHeight());
        lmbVar.t0.draw(canvas);
        int i10 = (f > 1.0f ? 1 : (f == 1.0f ? 0 : -1));
        RectF rectF = this.b;
        if (i10 != 0) {
            j6c.q0.setColor(j6c.u0(j6c.b5, lmbVar.K0));
            rectF.set(lmbVar.v0, lmbVar.u0 + i3, getMeasuredWidth() - lmbVar.v0, cm.M(24.0f) + lmbVar.u0 + i3);
            canvas.drawRoundRect(rectF, cm.M(12.0f) * f, cm.M(12.0f) * f, j6c.q0);
        }
        int M3 = cm.M(36.0f);
        rectF.set((getMeasuredWidth() - M3) / 2, i4, (getMeasuredWidth() + M3) / 2, cm.M(4.0f) + i4);
        j6c.q0.setColor(j6c.u0(j6c.rj, lmbVar.K0));
        j6c.q0.setAlpha((int) (Math.max(0.0f, Math.min(1.0f, (i4 - cm.m) / cm.M(16.0f))) * paint.getAlpha()));
        canvas.drawRoundRect(rectF, cm.M(2.0f), cm.M(2.0f), j6c.q0);
        if (i > cm.m / 2) {
            z = true;
        } else {
            z = false;
        }
        Boolean bool = this.d;
        if (bool == null || bool.booleanValue() != z) {
            if (cm.B(j6c.u0(j6c.b5, lmbVar.K0)) > 0.721f) {
                z2 = true;
            } else {
                z2 = false;
            }
            if (cm.B(j6c.s(j6c.u0(j6c.m8, lmbVar.K0), 855638016)) <= 0.721f) {
                z3 = false;
            }
            this.d = Boolean.valueOf(z);
            if (!z) {
                z2 = z3;
            }
            cm.q3(lmbVar.getWindow(), z2);
        }
        if (i > 0) {
            j6c.q0.setColor(j6c.u0(j6c.b5, lmbVar.K0));
            canvas.drawRect(lmbVar.v0, cm.m - i, getMeasuredWidth() - lmbVar.v0, cm.m, j6c.q0);
        }
    }

    @Override
    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        if (motionEvent.getAction() == 0) {
            lmb lmbVar = this.e;
            if (lmbVar.X1 != 0 && motionEvent.getY() < lmbVar.X1) {
                lmbVar.dismiss();
                return true;
            }
        }
        return super.onInterceptTouchEvent(motionEvent);
    }

    @Override
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        int i5 = this.a;
        int i6 = i3 - i;
        lmb lmbVar = this.e;
        if (i5 != i6) {
            this.a = i6;
            hmb hmbVar = lmbVar.m1;
            if (hmbVar != null && lmbVar.P1 != null) {
                hmbVar.f();
            }
        }
        super.onLayout(z, i, i2, i3, i4);
        lmbVar.P0();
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
        lmb lmbVar = this.e;
        ArrayList arrayList = lmbVar.Q1;
        boolean z = true;
        lmbVar.Z1 = true;
        int i7 = lmbVar.v0;
        setPadding(i7, cm.m, i7, 0);
        lmbVar.Z1 = false;
        if (lmbVar.F0()) {
            int measuredWidth = lmbVar.l1.getMeasuredWidth();
            if (measuredWidth == 0) {
                measuredWidth = cm.q.x;
            }
            hmb hmbVar = lmbVar.m1;
            if (cm.R1()) {
                f = 60.0f;
            } else {
                f = 45.0f;
            }
            hmbVar.d = Math.max(1, measuredWidth / cm.M(f));
            int size2 = (View.MeasureSpec.getSize(i) - cm.M(36.0f)) / lmbVar.m1.d;
            lmbVar.H1 = size2;
            lmbVar.I1 = size2;
        } else {
            lmbVar.m1.d = 5;
            lmbVar.H1 = (View.MeasureSpec.getSize(i) - cm.M(36.0f)) / lmbVar.m1.d;
            lmbVar.I1 = cm.M(82.0f);
        }
        float f2 = lmbVar.m1.d;
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) lmbVar.l1.getLayoutParams();
        int i8 = 3;
        if (arrayList != null) {
            i5 = (Math.max(3, (int) Math.ceil(arrayList.size() / f2)) * lmbVar.I1) + cm.M(48.0f) + marginLayoutParams.bottomMargin + lmbVar.u0 + cm.m;
        } else {
            if (lmbVar.P1 != null) {
                i4 = (lmbVar.m1.n * lmbVar.I1) + (lmbVar.P1.size() * cm.M(60.0f)) + cm.M(8.0f) + marginLayoutParams.bottomMargin + lmbVar.u0;
                max = cm.M(24.0f);
            } else {
                int M = cm.M(48.0f) + marginLayoutParams.bottomMargin;
                if (lmbVar.F0()) {
                    i8 = 2;
                }
                if (lmbVar.L1 != null) {
                    i3 = (int) Math.ceil(tL_messages_stickerSet.documents.size() / f2);
                } else {
                    i3 = 0;
                }
                max = (Math.max(i8, i3) * lmbVar.I1) + M + lmbVar.u0;
                i4 = cm.m;
            }
            i5 = i4 + max;
        }
        if (lmbVar.F0()) {
            i5 = (int) ((lmbVar.I1 * 0.15f) + i5);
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
            i6 = lmbVar.u0;
        }
        if (lmbVar.P1 != null) {
            i6 += cm.M(8.0f);
        }
        if (lmbVar.l1.getPaddingTop() != i6) {
            lmbVar.Z1 = true;
            lmbVar.l1.setPadding(cm.M(10.0f), i6, cm.M(10.0f), cm.M(8.0f));
            lmbVar.D1.setPadding(0, i6, 0, 0);
            lmbVar.Z1 = false;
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
