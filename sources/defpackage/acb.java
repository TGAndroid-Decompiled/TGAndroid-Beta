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
public final class acb extends FrameLayout {
    public int a;
    public final RectF b;
    public boolean c;
    public Boolean d;
    public final icb e;

    public acb(icb icbVar, Context context) {
        super(context);
        this.e = icbVar;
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
        icb icbVar = this.e;
        int M = ul.M(6.0f) + (icbVar.U1 - icbVar.r0);
        int M2 = (icbVar.U1 - icbVar.r0) - ul.M(13.0f);
        int i2 = ul.m;
        int i3 = M2 + i2;
        int i4 = M + i2;
        boolean z3 = true;
        if (this.c) {
            int i5 = icbVar.r0;
            int i6 = i2 << 1;
            if (i3 + i5 < i6) {
                i3 -= Math.min(i2, (i6 - i3) - i5);
                f = 1.0f - Math.min(1.0f, (min << 1) / ul.m);
            } else {
                f = 1.0f;
            }
            int i7 = icbVar.r0;
            int i8 = i3 + i7;
            int i9 = ul.m;
            if (i8 < i9) {
                i = Math.min(i9, (i9 - i3) - i7);
            } else {
                i = 0;
            }
        } else {
            i = 0;
            f = 1.0f;
        }
        icbVar.q0.setBounds(0, i3, getMeasuredWidth(), getMeasuredHeight());
        icbVar.q0.draw(canvas);
        int i10 = (f > 1.0f ? 1 : (f == 1.0f ? 0 : -1));
        RectF rectF = this.b;
        if (i10 != 0) {
            svb.s0.setColor(svb.w0(svb.h5, icbVar.H0));
            rectF.set(icbVar.s0, icbVar.r0 + i3, getMeasuredWidth() - icbVar.s0, ul.M(24.0f) + icbVar.r0 + i3);
            canvas.drawRoundRect(rectF, ul.M(12.0f) * f, ul.M(12.0f) * f, svb.s0);
        }
        int M3 = ul.M(36.0f);
        rectF.set((getMeasuredWidth() - M3) / 2, i4, (getMeasuredWidth() + M3) / 2, ul.M(4.0f) + i4);
        svb.s0.setColor(svb.w0(svb.xj, icbVar.H0));
        svb.s0.setAlpha((int) (Math.max(0.0f, Math.min(1.0f, (i4 - ul.m) / ul.M(16.0f))) * paint.getAlpha()));
        canvas.drawRoundRect(rectF, ul.M(2.0f), ul.M(2.0f), svb.s0);
        if (i > ul.m / 2) {
            z = true;
        } else {
            z = false;
        }
        Boolean bool = this.d;
        if (bool == null || bool.booleanValue() != z) {
            if (ul.B(svb.w0(svb.h5, icbVar.H0)) > 0.721f) {
                z2 = true;
            } else {
                z2 = false;
            }
            if (ul.B(svb.v(svb.w0(svb.s8, icbVar.H0), 855638016)) <= 0.721f) {
                z3 = false;
            }
            this.d = Boolean.valueOf(z);
            if (!z) {
                z2 = z3;
            }
            ul.p3(icbVar.getWindow(), z2);
        }
        if (i > 0) {
            svb.s0.setColor(svb.w0(svb.h5, icbVar.H0));
            canvas.drawRect(icbVar.s0, ul.m - i, getMeasuredWidth() - icbVar.s0, ul.m, svb.s0);
        }
    }

    @Override
    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        if (motionEvent.getAction() == 0) {
            icb icbVar = this.e;
            if (icbVar.U1 != 0 && motionEvent.getY() < icbVar.U1) {
                icbVar.dismiss();
                return true;
            }
        }
        return super.onInterceptTouchEvent(motionEvent);
    }

    @Override
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        int i5 = this.a;
        int i6 = i3 - i;
        icb icbVar = this.e;
        if (i5 != i6) {
            this.a = i6;
            ecb ecbVar = icbVar.j1;
            if (ecbVar != null && icbVar.M1 != null) {
                ecbVar.f();
            }
        }
        super.onLayout(z, i, i2, i3, i4);
        icbVar.P0();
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
        icb icbVar = this.e;
        ArrayList arrayList = icbVar.N1;
        boolean z = true;
        icbVar.W1 = true;
        int i7 = icbVar.s0;
        setPadding(i7, ul.m, i7, 0);
        icbVar.W1 = false;
        if (icbVar.F0()) {
            int measuredWidth = icbVar.i1.getMeasuredWidth();
            if (measuredWidth == 0) {
                measuredWidth = ul.q.x;
            }
            ecb ecbVar = icbVar.j1;
            if (ul.Q1()) {
                f = 60.0f;
            } else {
                f = 45.0f;
            }
            ecbVar.d = Math.max(1, measuredWidth / ul.M(f));
            int size2 = (View.MeasureSpec.getSize(i) - ul.M(36.0f)) / icbVar.j1.d;
            icbVar.E1 = size2;
            icbVar.F1 = size2;
        } else {
            icbVar.j1.d = 5;
            icbVar.E1 = (View.MeasureSpec.getSize(i) - ul.M(36.0f)) / icbVar.j1.d;
            icbVar.F1 = ul.M(82.0f);
        }
        float f2 = icbVar.j1.d;
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) icbVar.i1.getLayoutParams();
        int i8 = 3;
        if (arrayList != null) {
            i5 = (Math.max(3, (int) Math.ceil(arrayList.size() / f2)) * icbVar.F1) + ul.M(48.0f) + marginLayoutParams.bottomMargin + icbVar.r0 + ul.m;
        } else {
            if (icbVar.M1 != null) {
                i4 = (icbVar.j1.n * icbVar.F1) + (icbVar.M1.size() * ul.M(60.0f)) + ul.M(8.0f) + marginLayoutParams.bottomMargin + icbVar.r0;
                max = ul.M(24.0f);
            } else {
                int M = ul.M(48.0f) + marginLayoutParams.bottomMargin;
                if (icbVar.F0()) {
                    i8 = 2;
                }
                if (icbVar.I1 != null) {
                    i3 = (int) Math.ceil(tL_messages_stickerSet.documents.size() / f2);
                } else {
                    i3 = 0;
                }
                max = (Math.max(i8, i3) * icbVar.F1) + M + icbVar.r0;
                i4 = ul.m;
            }
            i5 = i4 + max;
        }
        if (icbVar.F0()) {
            i5 = (int) ((icbVar.F1 * 0.15f) + i5);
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
            i6 = icbVar.r0;
        }
        if (icbVar.M1 != null) {
            i6 += ul.M(8.0f);
        }
        if (icbVar.i1.getPaddingTop() != i6) {
            icbVar.W1 = true;
            icbVar.i1.setPadding(ul.M(10.0f), i6, ul.M(10.0f), ul.M(8.0f));
            icbVar.A1.setPadding(0, i6, 0, 0);
            icbVar.W1 = false;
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
