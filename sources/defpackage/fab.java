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
public final class fab extends FrameLayout {
    public int a;
    public final RectF b;
    public boolean c;
    public Boolean d;
    public final nab e;

    public fab(nab nabVar, Context context) {
        super(context);
        this.e = nabVar;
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
        nab nabVar = this.e;
        int M = pl.M(6.0f) + (nabVar.U1 - nabVar.r0);
        int M2 = (nabVar.U1 - nabVar.r0) - pl.M(13.0f);
        int i2 = pl.m;
        int i3 = M2 + i2;
        int i4 = M + i2;
        boolean z3 = true;
        if (this.c) {
            int i5 = nabVar.r0;
            int i6 = i2 << 1;
            if (i3 + i5 < i6) {
                i3 -= Math.min(i2, (i6 - i3) - i5);
                f = 1.0f - Math.min(1.0f, (min << 1) / pl.m);
            } else {
                f = 1.0f;
            }
            int i7 = nabVar.r0;
            int i8 = i3 + i7;
            int i9 = pl.m;
            if (i8 < i9) {
                i = Math.min(i9, (i9 - i3) - i7);
            } else {
                i = 0;
            }
        } else {
            i = 0;
            f = 1.0f;
        }
        nabVar.q0.setBounds(0, i3, getMeasuredWidth(), getMeasuredHeight());
        nabVar.q0.draw(canvas);
        int i10 = (f > 1.0f ? 1 : (f == 1.0f ? 0 : -1));
        RectF rectF = this.b;
        if (i10 != 0) {
            wtb.s0.setColor(wtb.v0(wtb.h5, nabVar.H0));
            rectF.set(nabVar.s0, nabVar.r0 + i3, getMeasuredWidth() - nabVar.s0, pl.M(24.0f) + nabVar.r0 + i3);
            canvas.drawRoundRect(rectF, pl.M(12.0f) * f, pl.M(12.0f) * f, wtb.s0);
        }
        int M3 = pl.M(36.0f);
        rectF.set((getMeasuredWidth() - M3) / 2, i4, (getMeasuredWidth() + M3) / 2, pl.M(4.0f) + i4);
        wtb.s0.setColor(wtb.v0(wtb.zj, nabVar.H0));
        wtb.s0.setAlpha((int) (Math.max(0.0f, Math.min(1.0f, (i4 - pl.m) / pl.M(16.0f))) * paint.getAlpha()));
        canvas.drawRoundRect(rectF, pl.M(2.0f), pl.M(2.0f), wtb.s0);
        if (i > pl.m / 2) {
            z = true;
        } else {
            z = false;
        }
        Boolean bool = this.d;
        if (bool == null || bool.booleanValue() != z) {
            if (pl.B(wtb.v0(wtb.h5, nabVar.H0)) > 0.721f) {
                z2 = true;
            } else {
                z2 = false;
            }
            if (pl.B(wtb.v(wtb.v0(wtb.s8, nabVar.H0), 855638016)) <= 0.721f) {
                z3 = false;
            }
            this.d = Boolean.valueOf(z);
            if (!z) {
                z2 = z3;
            }
            pl.p3(nabVar.getWindow(), z2);
        }
        if (i > 0) {
            wtb.s0.setColor(wtb.v0(wtb.h5, nabVar.H0));
            canvas.drawRect(nabVar.s0, pl.m - i, getMeasuredWidth() - nabVar.s0, pl.m, wtb.s0);
        }
    }

    @Override
    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        if (motionEvent.getAction() == 0) {
            nab nabVar = this.e;
            if (nabVar.U1 != 0 && motionEvent.getY() < nabVar.U1) {
                nabVar.dismiss();
                return true;
            }
        }
        return super.onInterceptTouchEvent(motionEvent);
    }

    @Override
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        int i5 = this.a;
        int i6 = i3 - i;
        nab nabVar = this.e;
        if (i5 != i6) {
            this.a = i6;
            jab jabVar = nabVar.j1;
            if (jabVar != null && nabVar.M1 != null) {
                jabVar.f();
            }
        }
        super.onLayout(z, i, i2, i3, i4);
        nabVar.P0();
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
        nab nabVar = this.e;
        ArrayList arrayList = nabVar.N1;
        boolean z = true;
        nabVar.W1 = true;
        int i7 = nabVar.s0;
        setPadding(i7, pl.m, i7, 0);
        nabVar.W1 = false;
        if (nabVar.F0()) {
            int measuredWidth = nabVar.i1.getMeasuredWidth();
            if (measuredWidth == 0) {
                measuredWidth = pl.q.x;
            }
            jab jabVar = nabVar.j1;
            if (pl.Q1()) {
                f = 60.0f;
            } else {
                f = 45.0f;
            }
            jabVar.d = Math.max(1, measuredWidth / pl.M(f));
            int size2 = (View.MeasureSpec.getSize(i) - pl.M(36.0f)) / nabVar.j1.d;
            nabVar.E1 = size2;
            nabVar.F1 = size2;
        } else {
            nabVar.j1.d = 5;
            nabVar.E1 = (View.MeasureSpec.getSize(i) - pl.M(36.0f)) / nabVar.j1.d;
            nabVar.F1 = pl.M(82.0f);
        }
        float f2 = nabVar.j1.d;
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) nabVar.i1.getLayoutParams();
        int i8 = 3;
        if (arrayList != null) {
            i5 = (Math.max(3, (int) Math.ceil(arrayList.size() / f2)) * nabVar.F1) + pl.M(48.0f) + marginLayoutParams.bottomMargin + nabVar.r0 + pl.m;
        } else {
            if (nabVar.M1 != null) {
                i4 = (nabVar.j1.n * nabVar.F1) + (nabVar.M1.size() * pl.M(60.0f)) + pl.M(8.0f) + marginLayoutParams.bottomMargin + nabVar.r0;
                max = pl.M(24.0f);
            } else {
                int M = pl.M(48.0f) + marginLayoutParams.bottomMargin;
                if (nabVar.F0()) {
                    i8 = 2;
                }
                if (nabVar.I1 != null) {
                    i3 = (int) Math.ceil(tL_messages_stickerSet.documents.size() / f2);
                } else {
                    i3 = 0;
                }
                max = (Math.max(i8, i3) * nabVar.F1) + M + nabVar.r0;
                i4 = pl.m;
            }
            i5 = i4 + max;
        }
        if (nabVar.F0()) {
            i5 = (int) ((nabVar.F1 * 0.15f) + i5);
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
            i6 = nabVar.r0;
        }
        if (nabVar.M1 != null) {
            i6 += pl.M(8.0f);
        }
        if (nabVar.i1.getPaddingTop() != i6) {
            nabVar.W1 = true;
            nabVar.i1.setPadding(pl.M(10.0f), i6, pl.M(10.0f), pl.M(8.0f));
            nabVar.A1.setPadding(0, i6, 0, 0);
            nabVar.W1 = false;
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
