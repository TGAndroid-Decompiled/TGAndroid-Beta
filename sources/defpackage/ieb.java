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
public final class ieb extends FrameLayout {
    public int a;
    public final RectF b;
    public boolean c;
    public Boolean d;
    public final qeb e;

    public ieb(qeb qebVar, Context context) {
        super(context);
        this.e = qebVar;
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
        qeb qebVar = this.e;
        int M = bm.M(6.0f) + (qebVar.U1 - qebVar.r0);
        int M2 = (qebVar.U1 - qebVar.r0) - bm.M(13.0f);
        int i2 = bm.m;
        int i3 = M2 + i2;
        int i4 = M + i2;
        boolean z3 = true;
        if (this.c) {
            int i5 = qebVar.r0;
            int i6 = i2 << 1;
            if (i3 + i5 < i6) {
                i3 -= Math.min(i2, (i6 - i3) - i5);
                f = 1.0f - Math.min(1.0f, (min << 1) / bm.m);
            } else {
                f = 1.0f;
            }
            int i7 = qebVar.r0;
            int i8 = i3 + i7;
            int i9 = bm.m;
            if (i8 < i9) {
                i = Math.min(i9, (i9 - i3) - i7);
            } else {
                i = 0;
            }
        } else {
            i = 0;
            f = 1.0f;
        }
        qebVar.q0.setBounds(0, i3, getMeasuredWidth(), getMeasuredHeight());
        qebVar.q0.draw(canvas);
        int i10 = (f > 1.0f ? 1 : (f == 1.0f ? 0 : -1));
        RectF rectF = this.b;
        if (i10 != 0) {
            eyb.q0.setColor(eyb.u0(eyb.b5, qebVar.H0));
            rectF.set(qebVar.s0, qebVar.r0 + i3, getMeasuredWidth() - qebVar.s0, bm.M(24.0f) + qebVar.r0 + i3);
            canvas.drawRoundRect(rectF, bm.M(12.0f) * f, bm.M(12.0f) * f, eyb.q0);
        }
        int M3 = bm.M(36.0f);
        rectF.set((getMeasuredWidth() - M3) / 2, i4, (getMeasuredWidth() + M3) / 2, bm.M(4.0f) + i4);
        eyb.q0.setColor(eyb.u0(eyb.rj, qebVar.H0));
        eyb.q0.setAlpha((int) (Math.max(0.0f, Math.min(1.0f, (i4 - bm.m) / bm.M(16.0f))) * paint.getAlpha()));
        canvas.drawRoundRect(rectF, bm.M(2.0f), bm.M(2.0f), eyb.q0);
        if (i > bm.m / 2) {
            z = true;
        } else {
            z = false;
        }
        Boolean bool = this.d;
        if (bool == null || bool.booleanValue() != z) {
            if (bm.B(eyb.u0(eyb.b5, qebVar.H0)) > 0.721f) {
                z2 = true;
            } else {
                z2 = false;
            }
            if (bm.B(eyb.s(eyb.u0(eyb.m8, qebVar.H0), 855638016)) <= 0.721f) {
                z3 = false;
            }
            this.d = Boolean.valueOf(z);
            if (!z) {
                z2 = z3;
            }
            bm.q3(qebVar.getWindow(), z2);
        }
        if (i > 0) {
            eyb.q0.setColor(eyb.u0(eyb.b5, qebVar.H0));
            canvas.drawRect(qebVar.s0, bm.m - i, getMeasuredWidth() - qebVar.s0, bm.m, eyb.q0);
        }
    }

    @Override
    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        if (motionEvent.getAction() == 0) {
            qeb qebVar = this.e;
            if (qebVar.U1 != 0 && motionEvent.getY() < qebVar.U1) {
                qebVar.dismiss();
                return true;
            }
        }
        return super.onInterceptTouchEvent(motionEvent);
    }

    @Override
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        int i5 = this.a;
        int i6 = i3 - i;
        qeb qebVar = this.e;
        if (i5 != i6) {
            this.a = i6;
            meb mebVar = qebVar.j1;
            if (mebVar != null && qebVar.M1 != null) {
                mebVar.f();
            }
        }
        super.onLayout(z, i, i2, i3, i4);
        qebVar.P0();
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
        qeb qebVar = this.e;
        ArrayList arrayList = qebVar.N1;
        boolean z = true;
        qebVar.W1 = true;
        int i7 = qebVar.s0;
        setPadding(i7, bm.m, i7, 0);
        qebVar.W1 = false;
        if (qebVar.F0()) {
            int measuredWidth = qebVar.i1.getMeasuredWidth();
            if (measuredWidth == 0) {
                measuredWidth = bm.q.x;
            }
            meb mebVar = qebVar.j1;
            if (bm.R1()) {
                f = 60.0f;
            } else {
                f = 45.0f;
            }
            mebVar.d = Math.max(1, measuredWidth / bm.M(f));
            int size2 = (View.MeasureSpec.getSize(i) - bm.M(36.0f)) / qebVar.j1.d;
            qebVar.E1 = size2;
            qebVar.F1 = size2;
        } else {
            qebVar.j1.d = 5;
            qebVar.E1 = (View.MeasureSpec.getSize(i) - bm.M(36.0f)) / qebVar.j1.d;
            qebVar.F1 = bm.M(82.0f);
        }
        float f2 = qebVar.j1.d;
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) qebVar.i1.getLayoutParams();
        int i8 = 3;
        if (arrayList != null) {
            i5 = (Math.max(3, (int) Math.ceil(arrayList.size() / f2)) * qebVar.F1) + bm.M(48.0f) + marginLayoutParams.bottomMargin + qebVar.r0 + bm.m;
        } else {
            if (qebVar.M1 != null) {
                i4 = (qebVar.j1.n * qebVar.F1) + (qebVar.M1.size() * bm.M(60.0f)) + bm.M(8.0f) + marginLayoutParams.bottomMargin + qebVar.r0;
                max = bm.M(24.0f);
            } else {
                int M = bm.M(48.0f) + marginLayoutParams.bottomMargin;
                if (qebVar.F0()) {
                    i8 = 2;
                }
                if (qebVar.I1 != null) {
                    i3 = (int) Math.ceil(tL_messages_stickerSet.documents.size() / f2);
                } else {
                    i3 = 0;
                }
                max = (Math.max(i8, i3) * qebVar.F1) + M + qebVar.r0;
                i4 = bm.m;
            }
            i5 = i4 + max;
        }
        if (qebVar.F0()) {
            i5 = (int) ((qebVar.F1 * 0.15f) + i5);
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
            i6 = qebVar.r0;
        }
        if (qebVar.M1 != null) {
            i6 += bm.M(8.0f);
        }
        if (qebVar.i1.getPaddingTop() != i6) {
            qebVar.W1 = true;
            qebVar.i1.setPadding(bm.M(10.0f), i6, bm.M(10.0f), bm.M(8.0f));
            qebVar.A1.setPadding(0, i6, 0, 0);
            qebVar.W1 = false;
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
