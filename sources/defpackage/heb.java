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
public final class heb extends FrameLayout {
    public int a;
    public final RectF b;
    public boolean c;
    public Boolean d;
    public final peb e;

    public heb(peb pebVar, Context context) {
        super(context);
        this.e = pebVar;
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
        peb pebVar = this.e;
        int M = bm.M(6.0f) + (pebVar.U1 - pebVar.r0);
        int M2 = (pebVar.U1 - pebVar.r0) - bm.M(13.0f);
        int i2 = bm.m;
        int i3 = M2 + i2;
        int i4 = M + i2;
        boolean z3 = true;
        if (this.c) {
            int i5 = pebVar.r0;
            int i6 = i2 << 1;
            if (i3 + i5 < i6) {
                i3 -= Math.min(i2, (i6 - i3) - i5);
                f = 1.0f - Math.min(1.0f, (min << 1) / bm.m);
            } else {
                f = 1.0f;
            }
            int i7 = pebVar.r0;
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
        pebVar.q0.setBounds(0, i3, getMeasuredWidth(), getMeasuredHeight());
        pebVar.q0.draw(canvas);
        int i10 = (f > 1.0f ? 1 : (f == 1.0f ? 0 : -1));
        RectF rectF = this.b;
        if (i10 != 0) {
            cyb.q0.setColor(cyb.u0(cyb.b5, pebVar.H0));
            rectF.set(pebVar.s0, pebVar.r0 + i3, getMeasuredWidth() - pebVar.s0, bm.M(24.0f) + pebVar.r0 + i3);
            canvas.drawRoundRect(rectF, bm.M(12.0f) * f, bm.M(12.0f) * f, cyb.q0);
        }
        int M3 = bm.M(36.0f);
        rectF.set((getMeasuredWidth() - M3) / 2, i4, (getMeasuredWidth() + M3) / 2, bm.M(4.0f) + i4);
        cyb.q0.setColor(cyb.u0(cyb.rj, pebVar.H0));
        cyb.q0.setAlpha((int) (Math.max(0.0f, Math.min(1.0f, (i4 - bm.m) / bm.M(16.0f))) * paint.getAlpha()));
        canvas.drawRoundRect(rectF, bm.M(2.0f), bm.M(2.0f), cyb.q0);
        if (i > bm.m / 2) {
            z = true;
        } else {
            z = false;
        }
        Boolean bool = this.d;
        if (bool == null || bool.booleanValue() != z) {
            if (bm.B(cyb.u0(cyb.b5, pebVar.H0)) > 0.721f) {
                z2 = true;
            } else {
                z2 = false;
            }
            if (bm.B(cyb.s(cyb.u0(cyb.m8, pebVar.H0), 855638016)) <= 0.721f) {
                z3 = false;
            }
            this.d = Boolean.valueOf(z);
            if (!z) {
                z2 = z3;
            }
            bm.q3(pebVar.getWindow(), z2);
        }
        if (i > 0) {
            cyb.q0.setColor(cyb.u0(cyb.b5, pebVar.H0));
            canvas.drawRect(pebVar.s0, bm.m - i, getMeasuredWidth() - pebVar.s0, bm.m, cyb.q0);
        }
    }

    @Override
    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        if (motionEvent.getAction() == 0) {
            peb pebVar = this.e;
            if (pebVar.U1 != 0 && motionEvent.getY() < pebVar.U1) {
                pebVar.dismiss();
                return true;
            }
        }
        return super.onInterceptTouchEvent(motionEvent);
    }

    @Override
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        int i5 = this.a;
        int i6 = i3 - i;
        peb pebVar = this.e;
        if (i5 != i6) {
            this.a = i6;
            leb lebVar = pebVar.j1;
            if (lebVar != null && pebVar.M1 != null) {
                lebVar.f();
            }
        }
        super.onLayout(z, i, i2, i3, i4);
        pebVar.P0();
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
        peb pebVar = this.e;
        ArrayList arrayList = pebVar.N1;
        boolean z = true;
        pebVar.W1 = true;
        int i7 = pebVar.s0;
        setPadding(i7, bm.m, i7, 0);
        pebVar.W1 = false;
        if (pebVar.F0()) {
            int measuredWidth = pebVar.i1.getMeasuredWidth();
            if (measuredWidth == 0) {
                measuredWidth = bm.q.x;
            }
            leb lebVar = pebVar.j1;
            if (bm.R1()) {
                f = 60.0f;
            } else {
                f = 45.0f;
            }
            lebVar.d = Math.max(1, measuredWidth / bm.M(f));
            int size2 = (View.MeasureSpec.getSize(i) - bm.M(36.0f)) / pebVar.j1.d;
            pebVar.E1 = size2;
            pebVar.F1 = size2;
        } else {
            pebVar.j1.d = 5;
            pebVar.E1 = (View.MeasureSpec.getSize(i) - bm.M(36.0f)) / pebVar.j1.d;
            pebVar.F1 = bm.M(82.0f);
        }
        float f2 = pebVar.j1.d;
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) pebVar.i1.getLayoutParams();
        int i8 = 3;
        if (arrayList != null) {
            i5 = (Math.max(3, (int) Math.ceil(arrayList.size() / f2)) * pebVar.F1) + bm.M(48.0f) + marginLayoutParams.bottomMargin + pebVar.r0 + bm.m;
        } else {
            if (pebVar.M1 != null) {
                i4 = (pebVar.j1.n * pebVar.F1) + (pebVar.M1.size() * bm.M(60.0f)) + bm.M(8.0f) + marginLayoutParams.bottomMargin + pebVar.r0;
                max = bm.M(24.0f);
            } else {
                int M = bm.M(48.0f) + marginLayoutParams.bottomMargin;
                if (pebVar.F0()) {
                    i8 = 2;
                }
                if (pebVar.I1 != null) {
                    i3 = (int) Math.ceil(tL_messages_stickerSet.documents.size() / f2);
                } else {
                    i3 = 0;
                }
                max = (Math.max(i8, i3) * pebVar.F1) + M + pebVar.r0;
                i4 = bm.m;
            }
            i5 = i4 + max;
        }
        if (pebVar.F0()) {
            i5 = (int) ((pebVar.F1 * 0.15f) + i5);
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
            i6 = pebVar.r0;
        }
        if (pebVar.M1 != null) {
            i6 += bm.M(8.0f);
        }
        if (pebVar.i1.getPaddingTop() != i6) {
            pebVar.W1 = true;
            pebVar.i1.setPadding(bm.M(10.0f), i6, bm.M(10.0f), bm.M(8.0f));
            pebVar.A1.setPadding(0, i6, 0, 0);
            pebVar.W1 = false;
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
