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
public final class eab extends FrameLayout {
    public int a;
    public final RectF b;
    public boolean c;
    public Boolean d;
    public final mab e;

    public eab(mab mabVar, Context context) {
        super(context);
        this.e = mabVar;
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
        mab mabVar = this.e;
        int M = ol.M(6.0f) + (mabVar.U1 - mabVar.r0);
        int M2 = (mabVar.U1 - mabVar.r0) - ol.M(13.0f);
        int i2 = ol.m;
        int i3 = M2 + i2;
        int i4 = M + i2;
        boolean z3 = true;
        if (this.c) {
            int i5 = mabVar.r0;
            int i6 = i2 << 1;
            if (i3 + i5 < i6) {
                i3 -= Math.min(i2, (i6 - i3) - i5);
                f = 1.0f - Math.min(1.0f, (min << 1) / ol.m);
            } else {
                f = 1.0f;
            }
            int i7 = mabVar.r0;
            int i8 = i3 + i7;
            int i9 = ol.m;
            if (i8 < i9) {
                i = Math.min(i9, (i9 - i3) - i7);
            } else {
                i = 0;
            }
        } else {
            i = 0;
            f = 1.0f;
        }
        mabVar.q0.setBounds(0, i3, getMeasuredWidth(), getMeasuredHeight());
        mabVar.q0.draw(canvas);
        int i10 = (f > 1.0f ? 1 : (f == 1.0f ? 0 : -1));
        RectF rectF = this.b;
        if (i10 != 0) {
            wtb.s0.setColor(wtb.v0(wtb.h5, mabVar.H0));
            rectF.set(mabVar.s0, mabVar.r0 + i3, getMeasuredWidth() - mabVar.s0, ol.M(24.0f) + mabVar.r0 + i3);
            canvas.drawRoundRect(rectF, ol.M(12.0f) * f, ol.M(12.0f) * f, wtb.s0);
        }
        int M3 = ol.M(36.0f);
        rectF.set((getMeasuredWidth() - M3) / 2, i4, (getMeasuredWidth() + M3) / 2, ol.M(4.0f) + i4);
        wtb.s0.setColor(wtb.v0(wtb.zj, mabVar.H0));
        wtb.s0.setAlpha((int) (Math.max(0.0f, Math.min(1.0f, (i4 - ol.m) / ol.M(16.0f))) * paint.getAlpha()));
        canvas.drawRoundRect(rectF, ol.M(2.0f), ol.M(2.0f), wtb.s0);
        if (i > ol.m / 2) {
            z = true;
        } else {
            z = false;
        }
        Boolean bool = this.d;
        if (bool == null || bool.booleanValue() != z) {
            if (ol.B(wtb.v0(wtb.h5, mabVar.H0)) > 0.721f) {
                z2 = true;
            } else {
                z2 = false;
            }
            if (ol.B(wtb.v(wtb.v0(wtb.s8, mabVar.H0), 855638016)) <= 0.721f) {
                z3 = false;
            }
            this.d = Boolean.valueOf(z);
            if (!z) {
                z2 = z3;
            }
            ol.o3(mabVar.getWindow(), z2);
        }
        if (i > 0) {
            wtb.s0.setColor(wtb.v0(wtb.h5, mabVar.H0));
            canvas.drawRect(mabVar.s0, ol.m - i, getMeasuredWidth() - mabVar.s0, ol.m, wtb.s0);
        }
    }

    @Override
    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        if (motionEvent.getAction() == 0) {
            mab mabVar = this.e;
            if (mabVar.U1 != 0 && motionEvent.getY() < mabVar.U1) {
                mabVar.dismiss();
                return true;
            }
        }
        return super.onInterceptTouchEvent(motionEvent);
    }

    @Override
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        int i5 = this.a;
        int i6 = i3 - i;
        mab mabVar = this.e;
        if (i5 != i6) {
            this.a = i6;
            iab iabVar = mabVar.j1;
            if (iabVar != null && mabVar.M1 != null) {
                iabVar.f();
            }
        }
        super.onLayout(z, i, i2, i3, i4);
        mabVar.P0();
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
        mab mabVar = this.e;
        ArrayList arrayList = mabVar.N1;
        boolean z = true;
        mabVar.W1 = true;
        int i7 = mabVar.s0;
        setPadding(i7, ol.m, i7, 0);
        mabVar.W1 = false;
        if (mabVar.F0()) {
            int measuredWidth = mabVar.i1.getMeasuredWidth();
            if (measuredWidth == 0) {
                measuredWidth = ol.q.x;
            }
            iab iabVar = mabVar.j1;
            if (ol.P1()) {
                f = 60.0f;
            } else {
                f = 45.0f;
            }
            iabVar.d = Math.max(1, measuredWidth / ol.M(f));
            int size2 = (View.MeasureSpec.getSize(i) - ol.M(36.0f)) / mabVar.j1.d;
            mabVar.E1 = size2;
            mabVar.F1 = size2;
        } else {
            mabVar.j1.d = 5;
            mabVar.E1 = (View.MeasureSpec.getSize(i) - ol.M(36.0f)) / mabVar.j1.d;
            mabVar.F1 = ol.M(82.0f);
        }
        float f2 = mabVar.j1.d;
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) mabVar.i1.getLayoutParams();
        int i8 = 3;
        if (arrayList != null) {
            i5 = (Math.max(3, (int) Math.ceil(arrayList.size() / f2)) * mabVar.F1) + ol.M(48.0f) + marginLayoutParams.bottomMargin + mabVar.r0 + ol.m;
        } else {
            if (mabVar.M1 != null) {
                i4 = (mabVar.j1.n * mabVar.F1) + (mabVar.M1.size() * ol.M(60.0f)) + ol.M(8.0f) + marginLayoutParams.bottomMargin + mabVar.r0;
                max = ol.M(24.0f);
            } else {
                int M = ol.M(48.0f) + marginLayoutParams.bottomMargin;
                if (mabVar.F0()) {
                    i8 = 2;
                }
                if (mabVar.I1 != null) {
                    i3 = (int) Math.ceil(tL_messages_stickerSet.documents.size() / f2);
                } else {
                    i3 = 0;
                }
                max = (Math.max(i8, i3) * mabVar.F1) + M + mabVar.r0;
                i4 = ol.m;
            }
            i5 = i4 + max;
        }
        if (mabVar.F0()) {
            i5 = (int) ((mabVar.F1 * 0.15f) + i5);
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
            i6 = mabVar.r0;
        }
        if (mabVar.M1 != null) {
            i6 += ol.M(8.0f);
        }
        if (mabVar.i1.getPaddingTop() != i6) {
            mabVar.W1 = true;
            mabVar.i1.setPadding(ol.M(10.0f), i6, ol.M(10.0f), ol.M(8.0f));
            mabVar.A1.setPadding(0, i6, 0, 0);
            mabVar.W1 = false;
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
