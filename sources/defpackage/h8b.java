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
public final class h8b extends FrameLayout {
    public int a;
    public final RectF b;
    public boolean c;
    public Boolean d;
    public final p8b e;

    public h8b(p8b p8bVar, Context context) {
        super(context);
        this.e = p8bVar;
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
        p8b p8bVar = this.e;
        int M = hl.M(6.0f) + (p8bVar.Y1 - p8bVar.t0);
        int M2 = (p8bVar.Y1 - p8bVar.t0) - hl.M(13.0f);
        int i2 = hl.m;
        int i3 = M2 + i2;
        int i4 = M + i2;
        boolean z3 = true;
        if (this.c) {
            int i5 = p8bVar.t0;
            int i6 = i2 << 1;
            if (i3 + i5 < i6) {
                i3 -= Math.min(i2, (i6 - i3) - i5);
                f = 1.0f - Math.min(1.0f, (min << 1) / hl.m);
            } else {
                f = 1.0f;
            }
            int i7 = p8bVar.t0;
            int i8 = i3 + i7;
            int i9 = hl.m;
            if (i8 < i9) {
                i = Math.min(i9, (i9 - i3) - i7);
            } else {
                i = 0;
            }
        } else {
            i = 0;
            f = 1.0f;
        }
        p8bVar.s0.setBounds(0, i3, getMeasuredWidth(), getMeasuredHeight());
        p8bVar.s0.draw(canvas);
        int i10 = (f > 1.0f ? 1 : (f == 1.0f ? 0 : -1));
        RectF rectF = this.b;
        if (i10 != 0) {
            xrb.s0.setColor(xrb.v0(xrb.h5, p8bVar.J0));
            rectF.set(p8bVar.u0, p8bVar.t0 + i3, getMeasuredWidth() - p8bVar.u0, hl.M(24.0f) + p8bVar.t0 + i3);
            canvas.drawRoundRect(rectF, hl.M(12.0f) * f, hl.M(12.0f) * f, xrb.s0);
        }
        int M3 = hl.M(36.0f);
        rectF.set((getMeasuredWidth() - M3) / 2, i4, (getMeasuredWidth() + M3) / 2, hl.M(4.0f) + i4);
        xrb.s0.setColor(xrb.v0(xrb.zj, p8bVar.J0));
        xrb.s0.setAlpha((int) (Math.max(0.0f, Math.min(1.0f, (i4 - hl.m) / hl.M(16.0f))) * paint.getAlpha()));
        canvas.drawRoundRect(rectF, hl.M(2.0f), hl.M(2.0f), xrb.s0);
        if (i > hl.m / 2) {
            z = true;
        } else {
            z = false;
        }
        Boolean bool = this.d;
        if (bool == null || bool.booleanValue() != z) {
            if (hl.B(xrb.v0(xrb.h5, p8bVar.J0)) > 0.721f) {
                z2 = true;
            } else {
                z2 = false;
            }
            if (hl.B(xrb.v(xrb.v0(xrb.s8, p8bVar.J0), 855638016)) <= 0.721f) {
                z3 = false;
            }
            this.d = Boolean.valueOf(z);
            if (!z) {
                z2 = z3;
            }
            hl.o3(p8bVar.getWindow(), z2);
        }
        if (i > 0) {
            xrb.s0.setColor(xrb.v0(xrb.h5, p8bVar.J0));
            canvas.drawRect(p8bVar.u0, hl.m - i, getMeasuredWidth() - p8bVar.u0, hl.m, xrb.s0);
        }
    }

    @Override
    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        if (motionEvent.getAction() == 0) {
            p8b p8bVar = this.e;
            if (p8bVar.Y1 != 0 && motionEvent.getY() < p8bVar.Y1) {
                p8bVar.dismiss();
                return true;
            }
        }
        return super.onInterceptTouchEvent(motionEvent);
    }

    @Override
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        int i5 = this.a;
        int i6 = i3 - i;
        p8b p8bVar = this.e;
        if (i5 != i6) {
            this.a = i6;
            l8b l8bVar = p8bVar.n1;
            if (l8bVar != null && p8bVar.Q1 != null) {
                l8bVar.f();
            }
        }
        super.onLayout(z, i, i2, i3, i4);
        p8bVar.V0();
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
        p8b p8bVar = this.e;
        ArrayList arrayList = p8bVar.R1;
        boolean z = true;
        p8bVar.a2 = true;
        int i7 = p8bVar.u0;
        setPadding(i7, hl.m, i7, 0);
        p8bVar.a2 = false;
        if (p8bVar.L0()) {
            int measuredWidth = p8bVar.m1.getMeasuredWidth();
            if (measuredWidth == 0) {
                measuredWidth = hl.q.x;
            }
            l8b l8bVar = p8bVar.n1;
            if (hl.P1()) {
                f = 60.0f;
            } else {
                f = 45.0f;
            }
            l8bVar.d = Math.max(1, measuredWidth / hl.M(f));
            int size2 = (View.MeasureSpec.getSize(i) - hl.M(36.0f)) / p8bVar.n1.d;
            p8bVar.I1 = size2;
            p8bVar.J1 = size2;
        } else {
            p8bVar.n1.d = 5;
            p8bVar.I1 = (View.MeasureSpec.getSize(i) - hl.M(36.0f)) / p8bVar.n1.d;
            p8bVar.J1 = hl.M(82.0f);
        }
        float f2 = p8bVar.n1.d;
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) p8bVar.m1.getLayoutParams();
        int i8 = 3;
        if (arrayList != null) {
            i5 = (Math.max(3, (int) Math.ceil(arrayList.size() / f2)) * p8bVar.J1) + hl.M(48.0f) + marginLayoutParams.bottomMargin + p8bVar.t0 + hl.m;
        } else {
            if (p8bVar.Q1 != null) {
                i4 = (p8bVar.n1.n * p8bVar.J1) + (p8bVar.Q1.size() * hl.M(60.0f)) + hl.M(8.0f) + marginLayoutParams.bottomMargin + p8bVar.t0;
                max = hl.M(24.0f);
            } else {
                int M = hl.M(48.0f) + marginLayoutParams.bottomMargin;
                if (p8bVar.L0()) {
                    i8 = 2;
                }
                if (p8bVar.M1 != null) {
                    i3 = (int) Math.ceil(tL_messages_stickerSet.documents.size() / f2);
                } else {
                    i3 = 0;
                }
                max = (Math.max(i8, i3) * p8bVar.J1) + M + p8bVar.t0;
                i4 = hl.m;
            }
            i5 = i4 + max;
        }
        if (p8bVar.L0()) {
            i5 = (int) ((p8bVar.J1 * 0.15f) + i5);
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
            i6 = p8bVar.t0;
        }
        if (p8bVar.Q1 != null) {
            i6 += hl.M(8.0f);
        }
        if (p8bVar.m1.getPaddingTop() != i6) {
            p8bVar.a2 = true;
            p8bVar.m1.setPadding(hl.M(10.0f), i6, hl.M(10.0f), hl.M(8.0f));
            p8bVar.E1.setPadding(0, i6, 0, 0);
            p8bVar.a2 = false;
        }
        if (i5 < size) {
            z = false;
        }
        this.c = z;
        super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(Math.min(i5, size), 1073741824));
    }

    @Override
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        if (!this.e.J && super.onTouchEvent(motionEvent)) {
            return true;
        }
        return false;
    }

    @Override
    public final void requestLayout() {
        if (this.e.a2) {
            return;
        }
        super.requestLayout();
    }
}
