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
public final class scb extends FrameLayout {
    public int a;
    public final RectF b;
    public boolean c;
    public Boolean d;
    public final adb e;

    public scb(adb adbVar, Context context) {
        super(context);
        this.e = adbVar;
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
        adb adbVar = this.e;
        int M = am.M(6.0f) + (adbVar.U1 - adbVar.r0);
        int M2 = (adbVar.U1 - adbVar.r0) - am.M(13.0f);
        int i2 = am.m;
        int i3 = M2 + i2;
        int i4 = M + i2;
        boolean z3 = true;
        if (this.c) {
            int i5 = adbVar.r0;
            int i6 = i2 << 1;
            if (i3 + i5 < i6) {
                i3 -= Math.min(i2, (i6 - i3) - i5);
                f = 1.0f - Math.min(1.0f, (min << 1) / am.m);
            } else {
                f = 1.0f;
            }
            int i7 = adbVar.r0;
            int i8 = i3 + i7;
            int i9 = am.m;
            if (i8 < i9) {
                i = Math.min(i9, (i9 - i3) - i7);
            } else {
                i = 0;
            }
        } else {
            i = 0;
            f = 1.0f;
        }
        adbVar.q0.setBounds(0, i3, getMeasuredWidth(), getMeasuredHeight());
        adbVar.q0.draw(canvas);
        int i10 = (f > 1.0f ? 1 : (f == 1.0f ? 0 : -1));
        RectF rectF = this.b;
        if (i10 != 0) {
            jwb.s0.setColor(jwb.w0(jwb.h5, adbVar.H0));
            rectF.set(adbVar.s0, adbVar.r0 + i3, getMeasuredWidth() - adbVar.s0, am.M(24.0f) + adbVar.r0 + i3);
            canvas.drawRoundRect(rectF, am.M(12.0f) * f, am.M(12.0f) * f, jwb.s0);
        }
        int M3 = am.M(36.0f);
        rectF.set((getMeasuredWidth() - M3) / 2, i4, (getMeasuredWidth() + M3) / 2, am.M(4.0f) + i4);
        jwb.s0.setColor(jwb.w0(jwb.xj, adbVar.H0));
        jwb.s0.setAlpha((int) (Math.max(0.0f, Math.min(1.0f, (i4 - am.m) / am.M(16.0f))) * paint.getAlpha()));
        canvas.drawRoundRect(rectF, am.M(2.0f), am.M(2.0f), jwb.s0);
        if (i > am.m / 2) {
            z = true;
        } else {
            z = false;
        }
        Boolean bool = this.d;
        if (bool == null || bool.booleanValue() != z) {
            if (am.B(jwb.w0(jwb.h5, adbVar.H0)) > 0.721f) {
                z2 = true;
            } else {
                z2 = false;
            }
            if (am.B(jwb.v(jwb.w0(jwb.s8, adbVar.H0), 855638016)) <= 0.721f) {
                z3 = false;
            }
            this.d = Boolean.valueOf(z);
            if (!z) {
                z2 = z3;
            }
            am.q3(adbVar.getWindow(), z2);
        }
        if (i > 0) {
            jwb.s0.setColor(jwb.w0(jwb.h5, adbVar.H0));
            canvas.drawRect(adbVar.s0, am.m - i, getMeasuredWidth() - adbVar.s0, am.m, jwb.s0);
        }
    }

    @Override
    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        if (motionEvent.getAction() == 0) {
            adb adbVar = this.e;
            if (adbVar.U1 != 0 && motionEvent.getY() < adbVar.U1) {
                adbVar.dismiss();
                return true;
            }
        }
        return super.onInterceptTouchEvent(motionEvent);
    }

    @Override
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        int i5 = this.a;
        int i6 = i3 - i;
        adb adbVar = this.e;
        if (i5 != i6) {
            this.a = i6;
            wcb wcbVar = adbVar.j1;
            if (wcbVar != null && adbVar.M1 != null) {
                wcbVar.f();
            }
        }
        super.onLayout(z, i, i2, i3, i4);
        adbVar.P0();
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
        adb adbVar = this.e;
        ArrayList arrayList = adbVar.N1;
        boolean z = true;
        adbVar.W1 = true;
        int i7 = adbVar.s0;
        setPadding(i7, am.m, i7, 0);
        adbVar.W1 = false;
        if (adbVar.F0()) {
            int measuredWidth = adbVar.i1.getMeasuredWidth();
            if (measuredWidth == 0) {
                measuredWidth = am.q.x;
            }
            wcb wcbVar = adbVar.j1;
            if (am.R1()) {
                f = 60.0f;
            } else {
                f = 45.0f;
            }
            wcbVar.d = Math.max(1, measuredWidth / am.M(f));
            int size2 = (View.MeasureSpec.getSize(i) - am.M(36.0f)) / adbVar.j1.d;
            adbVar.E1 = size2;
            adbVar.F1 = size2;
        } else {
            adbVar.j1.d = 5;
            adbVar.E1 = (View.MeasureSpec.getSize(i) - am.M(36.0f)) / adbVar.j1.d;
            adbVar.F1 = am.M(82.0f);
        }
        float f2 = adbVar.j1.d;
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) adbVar.i1.getLayoutParams();
        int i8 = 3;
        if (arrayList != null) {
            i5 = (Math.max(3, (int) Math.ceil(arrayList.size() / f2)) * adbVar.F1) + am.M(48.0f) + marginLayoutParams.bottomMargin + adbVar.r0 + am.m;
        } else {
            if (adbVar.M1 != null) {
                i4 = (adbVar.j1.n * adbVar.F1) + (adbVar.M1.size() * am.M(60.0f)) + am.M(8.0f) + marginLayoutParams.bottomMargin + adbVar.r0;
                max = am.M(24.0f);
            } else {
                int M = am.M(48.0f) + marginLayoutParams.bottomMargin;
                if (adbVar.F0()) {
                    i8 = 2;
                }
                if (adbVar.I1 != null) {
                    i3 = (int) Math.ceil(tL_messages_stickerSet.documents.size() / f2);
                } else {
                    i3 = 0;
                }
                max = (Math.max(i8, i3) * adbVar.F1) + M + adbVar.r0;
                i4 = am.m;
            }
            i5 = i4 + max;
        }
        if (adbVar.F0()) {
            i5 = (int) ((adbVar.F1 * 0.15f) + i5);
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
            i6 = adbVar.r0;
        }
        if (adbVar.M1 != null) {
            i6 += am.M(8.0f);
        }
        if (adbVar.i1.getPaddingTop() != i6) {
            adbVar.W1 = true;
            adbVar.i1.setPadding(am.M(10.0f), i6, am.M(10.0f), am.M(8.0f));
            adbVar.A1.setPadding(0, i6, 0, 0);
            adbVar.W1 = false;
        }
        if (i5 < size) {
            z = false;
        }
        this.c = z;
        super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(Math.min(i5, size), 1073741824));
    }

    @Override
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        if (!this.e.I && super.onTouchEvent(motionEvent)) {
            return true;
        }
        return false;
    }

    @Override
    public final void requestLayout() {
        if (this.e.W1) {
            return;
        }
        super.requestLayout();
    }
}
