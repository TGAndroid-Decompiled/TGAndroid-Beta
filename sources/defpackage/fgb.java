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
public final class fgb extends FrameLayout {
    public int a;
    public final RectF b;
    public boolean c;
    public Boolean d;
    public final ngb e;

    public fgb(ngb ngbVar, Context context) {
        super(context);
        this.e = ngbVar;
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
        ngb ngbVar = this.e;
        int M = bm.M(6.0f) + (ngbVar.U1 - ngbVar.r0);
        int M2 = (ngbVar.U1 - ngbVar.r0) - bm.M(13.0f);
        int i2 = bm.m;
        int i3 = M2 + i2;
        int i4 = M + i2;
        boolean z3 = true;
        if (this.c) {
            int i5 = ngbVar.r0;
            int i6 = i2 << 1;
            if (i3 + i5 < i6) {
                i3 -= Math.min(i2, (i6 - i3) - i5);
                f = 1.0f - Math.min(1.0f, (min << 1) / bm.m);
            } else {
                f = 1.0f;
            }
            int i7 = ngbVar.r0;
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
        ngbVar.q0.setBounds(0, i3, getMeasuredWidth(), getMeasuredHeight());
        ngbVar.q0.draw(canvas);
        int i10 = (f > 1.0f ? 1 : (f == 1.0f ? 0 : -1));
        RectF rectF = this.b;
        if (i10 != 0) {
            p0c.q0.setColor(p0c.u0(p0c.b5, ngbVar.H0));
            rectF.set(ngbVar.s0, ngbVar.r0 + i3, getMeasuredWidth() - ngbVar.s0, bm.M(24.0f) + ngbVar.r0 + i3);
            canvas.drawRoundRect(rectF, bm.M(12.0f) * f, bm.M(12.0f) * f, p0c.q0);
        }
        int M3 = bm.M(36.0f);
        rectF.set((getMeasuredWidth() - M3) / 2, i4, (getMeasuredWidth() + M3) / 2, bm.M(4.0f) + i4);
        p0c.q0.setColor(p0c.u0(p0c.rj, ngbVar.H0));
        p0c.q0.setAlpha((int) (Math.max(0.0f, Math.min(1.0f, (i4 - bm.m) / bm.M(16.0f))) * paint.getAlpha()));
        canvas.drawRoundRect(rectF, bm.M(2.0f), bm.M(2.0f), p0c.q0);
        if (i > bm.m / 2) {
            z = true;
        } else {
            z = false;
        }
        Boolean bool = this.d;
        if (bool == null || bool.booleanValue() != z) {
            if (bm.B(p0c.u0(p0c.b5, ngbVar.H0)) > 0.721f) {
                z2 = true;
            } else {
                z2 = false;
            }
            if (bm.B(p0c.s(p0c.u0(p0c.m8, ngbVar.H0), 855638016)) <= 0.721f) {
                z3 = false;
            }
            this.d = Boolean.valueOf(z);
            if (!z) {
                z2 = z3;
            }
            bm.r3(ngbVar.getWindow(), z2);
        }
        if (i > 0) {
            p0c.q0.setColor(p0c.u0(p0c.b5, ngbVar.H0));
            canvas.drawRect(ngbVar.s0, bm.m - i, getMeasuredWidth() - ngbVar.s0, bm.m, p0c.q0);
        }
    }

    @Override
    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        if (motionEvent.getAction() == 0) {
            ngb ngbVar = this.e;
            if (ngbVar.U1 != 0 && motionEvent.getY() < ngbVar.U1) {
                ngbVar.dismiss();
                return true;
            }
        }
        return super.onInterceptTouchEvent(motionEvent);
    }

    @Override
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        int i5 = this.a;
        int i6 = i3 - i;
        ngb ngbVar = this.e;
        if (i5 != i6) {
            this.a = i6;
            jgb jgbVar = ngbVar.j1;
            if (jgbVar != null && ngbVar.M1 != null) {
                jgbVar.f();
            }
        }
        super.onLayout(z, i, i2, i3, i4);
        ngbVar.Q0();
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
        ngb ngbVar = this.e;
        ArrayList arrayList = ngbVar.N1;
        boolean z = true;
        ngbVar.W1 = true;
        int i7 = ngbVar.s0;
        setPadding(i7, bm.m, i7, 0);
        ngbVar.W1 = false;
        if (ngbVar.G0()) {
            int measuredWidth = ngbVar.i1.getMeasuredWidth();
            if (measuredWidth == 0) {
                measuredWidth = bm.q.x;
            }
            jgb jgbVar = ngbVar.j1;
            if (bm.S1()) {
                f = 60.0f;
            } else {
                f = 45.0f;
            }
            jgbVar.d = Math.max(1, measuredWidth / bm.M(f));
            int size2 = (View.MeasureSpec.getSize(i) - bm.M(36.0f)) / ngbVar.j1.d;
            ngbVar.E1 = size2;
            ngbVar.F1 = size2;
        } else {
            ngbVar.j1.d = 5;
            ngbVar.E1 = (View.MeasureSpec.getSize(i) - bm.M(36.0f)) / ngbVar.j1.d;
            ngbVar.F1 = bm.M(82.0f);
        }
        float f2 = ngbVar.j1.d;
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) ngbVar.i1.getLayoutParams();
        int i8 = 3;
        if (arrayList != null) {
            i5 = (Math.max(3, (int) Math.ceil(arrayList.size() / f2)) * ngbVar.F1) + bm.M(48.0f) + marginLayoutParams.bottomMargin + ngbVar.r0 + bm.m;
        } else {
            if (ngbVar.M1 != null) {
                i4 = (ngbVar.j1.n * ngbVar.F1) + (ngbVar.M1.size() * bm.M(60.0f)) + bm.M(8.0f) + marginLayoutParams.bottomMargin + ngbVar.r0;
                max = bm.M(24.0f);
            } else {
                int M = bm.M(48.0f) + marginLayoutParams.bottomMargin;
                if (ngbVar.G0()) {
                    i8 = 2;
                }
                if (ngbVar.I1 != null) {
                    i3 = (int) Math.ceil(tL_messages_stickerSet.documents.size() / f2);
                } else {
                    i3 = 0;
                }
                max = (Math.max(i8, i3) * ngbVar.F1) + M + ngbVar.r0;
                i4 = bm.m;
            }
            i5 = i4 + max;
        }
        if (ngbVar.G0()) {
            i5 = (int) ((ngbVar.F1 * 0.15f) + i5);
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
            i6 = ngbVar.r0;
        }
        if (ngbVar.M1 != null) {
            i6 += bm.M(8.0f);
        }
        if (ngbVar.i1.getPaddingTop() != i6) {
            ngbVar.W1 = true;
            ngbVar.i1.setPadding(bm.M(10.0f), i6, bm.M(10.0f), bm.M(8.0f));
            ngbVar.A1.setPadding(0, i6, 0, 0);
            ngbVar.W1 = false;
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
