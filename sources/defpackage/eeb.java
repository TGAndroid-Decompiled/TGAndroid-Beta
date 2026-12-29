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
public final class eeb extends FrameLayout {
    public int a;
    public final RectF b;
    public boolean c;
    public Boolean d;
    public final meb e;

    public eeb(meb mebVar, Context context) {
        super(context);
        this.e = mebVar;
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
        meb mebVar = this.e;
        int M = nm.M(6.0f) + (mebVar.X1 - mebVar.u0);
        int M2 = (mebVar.X1 - mebVar.u0) - nm.M(13.0f);
        int i2 = nm.m;
        int i3 = M2 + i2;
        int i4 = M + i2;
        boolean z3 = true;
        if (this.c) {
            int i5 = mebVar.u0;
            int i6 = i2 << 1;
            if (i3 + i5 < i6) {
                i3 -= Math.min(i2, (i6 - i3) - i5);
                f = 1.0f - Math.min(1.0f, (min << 1) / nm.m);
            } else {
                f = 1.0f;
            }
            int i7 = mebVar.u0;
            int i8 = i3 + i7;
            int i9 = nm.m;
            if (i8 < i9) {
                i = Math.min(i9, (i9 - i3) - i7);
            } else {
                i = 0;
            }
        } else {
            i = 0;
            f = 1.0f;
        }
        mebVar.t0.setBounds(0, i3, getMeasuredWidth(), getMeasuredHeight());
        mebVar.t0.draw(canvas);
        int i10 = (f > 1.0f ? 1 : (f == 1.0f ? 0 : -1));
        RectF rectF = this.b;
        if (i10 != 0) {
            yle.q0.setColor(yle.u0(yle.b5, mebVar.K0));
            rectF.set(mebVar.v0, mebVar.u0 + i3, getMeasuredWidth() - mebVar.v0, nm.M(24.0f) + mebVar.u0 + i3);
            canvas.drawRoundRect(rectF, nm.M(12.0f) * f, nm.M(12.0f) * f, yle.q0);
        }
        int M3 = nm.M(36.0f);
        rectF.set((getMeasuredWidth() - M3) / 2, i4, (getMeasuredWidth() + M3) / 2, nm.M(4.0f) + i4);
        yle.q0.setColor(yle.u0(yle.rj, mebVar.K0));
        yle.q0.setAlpha((int) (Math.max(0.0f, Math.min(1.0f, (i4 - nm.m) / nm.M(16.0f))) * paint.getAlpha()));
        canvas.drawRoundRect(rectF, nm.M(2.0f), nm.M(2.0f), yle.q0);
        if (i > nm.m / 2) {
            z = true;
        } else {
            z = false;
        }
        Boolean bool = this.d;
        if (bool == null || bool.booleanValue() != z) {
            if (nm.B(yle.u0(yle.b5, mebVar.K0)) > 0.721f) {
                z2 = true;
            } else {
                z2 = false;
            }
            if (nm.B(yle.s(yle.u0(yle.m8, mebVar.K0), 855638016)) <= 0.721f) {
                z3 = false;
            }
            this.d = Boolean.valueOf(z);
            if (!z) {
                z2 = z3;
            }
            nm.s3(mebVar.getWindow(), z2);
        }
        if (i > 0) {
            yle.q0.setColor(yle.u0(yle.b5, mebVar.K0));
            canvas.drawRect(mebVar.v0, nm.m - i, getMeasuredWidth() - mebVar.v0, nm.m, yle.q0);
        }
    }

    @Override
    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        if (motionEvent.getAction() == 0) {
            meb mebVar = this.e;
            if (mebVar.X1 != 0 && motionEvent.getY() < mebVar.X1) {
                mebVar.dismiss();
                return true;
            }
        }
        return super.onInterceptTouchEvent(motionEvent);
    }

    @Override
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        int i5 = this.a;
        int i6 = i3 - i;
        meb mebVar = this.e;
        if (i5 != i6) {
            this.a = i6;
            ieb iebVar = mebVar.m1;
            if (iebVar != null && mebVar.P1 != null) {
                iebVar.f();
            }
        }
        super.onLayout(z, i, i2, i3, i4);
        mebVar.Q0();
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
        meb mebVar = this.e;
        ArrayList arrayList = mebVar.Q1;
        boolean z = true;
        mebVar.Z1 = true;
        int i7 = mebVar.v0;
        setPadding(i7, nm.m, i7, 0);
        mebVar.Z1 = false;
        if (mebVar.G0()) {
            int measuredWidth = mebVar.l1.getMeasuredWidth();
            if (measuredWidth == 0) {
                measuredWidth = nm.q.x;
            }
            ieb iebVar = mebVar.m1;
            if (nm.S1()) {
                f = 60.0f;
            } else {
                f = 45.0f;
            }
            iebVar.d = Math.max(1, measuredWidth / nm.M(f));
            int size2 = (View.MeasureSpec.getSize(i) - nm.M(36.0f)) / mebVar.m1.d;
            mebVar.H1 = size2;
            mebVar.I1 = size2;
        } else {
            mebVar.m1.d = 5;
            mebVar.H1 = (View.MeasureSpec.getSize(i) - nm.M(36.0f)) / mebVar.m1.d;
            mebVar.I1 = nm.M(82.0f);
        }
        float f2 = mebVar.m1.d;
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) mebVar.l1.getLayoutParams();
        int i8 = 3;
        if (arrayList != null) {
            i5 = (Math.max(3, (int) Math.ceil(arrayList.size() / f2)) * mebVar.I1) + nm.M(48.0f) + marginLayoutParams.bottomMargin + mebVar.u0 + nm.m;
        } else {
            if (mebVar.P1 != null) {
                i4 = (mebVar.m1.n * mebVar.I1) + (mebVar.P1.size() * nm.M(60.0f)) + nm.M(8.0f) + marginLayoutParams.bottomMargin + mebVar.u0;
                max = nm.M(24.0f);
            } else {
                int M = nm.M(48.0f) + marginLayoutParams.bottomMargin;
                if (mebVar.G0()) {
                    i8 = 2;
                }
                if (mebVar.L1 != null) {
                    i3 = (int) Math.ceil(tL_messages_stickerSet.documents.size() / f2);
                } else {
                    i3 = 0;
                }
                max = (Math.max(i8, i3) * mebVar.I1) + M + mebVar.u0;
                i4 = nm.m;
            }
            i5 = i4 + max;
        }
        if (mebVar.G0()) {
            i5 = (int) ((mebVar.I1 * 0.15f) + i5);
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
            i6 = mebVar.u0;
        }
        if (mebVar.P1 != null) {
            i6 += nm.M(8.0f);
        }
        if (mebVar.l1.getPaddingTop() != i6) {
            mebVar.Z1 = true;
            mebVar.l1.setPadding(nm.M(10.0f), i6, nm.M(10.0f), nm.M(8.0f));
            mebVar.D1.setPadding(0, i6, 0, 0);
            mebVar.Z1 = false;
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
