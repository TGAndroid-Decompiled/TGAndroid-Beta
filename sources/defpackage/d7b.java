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
public final class d7b extends FrameLayout {
    public int a;
    public final RectF b;
    public boolean c;
    public Boolean d;
    public final l7b e;

    public d7b(l7b l7bVar, Context context) {
        super(context);
        this.e = l7bVar;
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
        l7b l7bVar = this.e;
        int M = pm.M(6.0f) + (l7bVar.X1 - l7bVar.u0);
        int M2 = (l7bVar.X1 - l7bVar.u0) - pm.M(13.0f);
        int i2 = pm.m;
        int i3 = M2 + i2;
        int i4 = M + i2;
        boolean z3 = true;
        if (this.c) {
            int i5 = l7bVar.u0;
            int i6 = i2 << 1;
            if (i3 + i5 < i6) {
                i3 -= Math.min(i2, (i6 - i3) - i5);
                f = 1.0f - Math.min(1.0f, (min << 1) / pm.m);
            } else {
                f = 1.0f;
            }
            int i7 = l7bVar.u0;
            int i8 = i3 + i7;
            int i9 = pm.m;
            if (i8 < i9) {
                i = Math.min(i9, (i9 - i3) - i7);
            } else {
                i = 0;
            }
        } else {
            i = 0;
            f = 1.0f;
        }
        l7bVar.t0.setBounds(0, i3, getMeasuredWidth(), getMeasuredHeight());
        l7bVar.t0.draw(canvas);
        int i10 = (f > 1.0f ? 1 : (f == 1.0f ? 0 : -1));
        RectF rectF = this.b;
        if (i10 != 0) {
            ave.q0.setColor(ave.u0(ave.b5, l7bVar.K0));
            rectF.set(l7bVar.v0, l7bVar.u0 + i3, getMeasuredWidth() - l7bVar.v0, pm.M(24.0f) + l7bVar.u0 + i3);
            canvas.drawRoundRect(rectF, pm.M(12.0f) * f, pm.M(12.0f) * f, ave.q0);
        }
        int M3 = pm.M(36.0f);
        rectF.set((getMeasuredWidth() - M3) / 2, i4, (getMeasuredWidth() + M3) / 2, pm.M(4.0f) + i4);
        ave.q0.setColor(ave.u0(ave.rj, l7bVar.K0));
        ave.q0.setAlpha((int) (Math.max(0.0f, Math.min(1.0f, (i4 - pm.m) / pm.M(16.0f))) * paint.getAlpha()));
        canvas.drawRoundRect(rectF, pm.M(2.0f), pm.M(2.0f), ave.q0);
        if (i > pm.m / 2) {
            z = true;
        } else {
            z = false;
        }
        Boolean bool = this.d;
        if (bool == null || bool.booleanValue() != z) {
            if (pm.B(ave.u0(ave.b5, l7bVar.K0)) > 0.721f) {
                z2 = true;
            } else {
                z2 = false;
            }
            if (pm.B(ave.s(ave.u0(ave.m8, l7bVar.K0), 855638016)) <= 0.721f) {
                z3 = false;
            }
            this.d = Boolean.valueOf(z);
            if (!z) {
                z2 = z3;
            }
            pm.s3(l7bVar.getWindow(), z2);
        }
        if (i > 0) {
            ave.q0.setColor(ave.u0(ave.b5, l7bVar.K0));
            canvas.drawRect(l7bVar.v0, pm.m - i, getMeasuredWidth() - l7bVar.v0, pm.m, ave.q0);
        }
    }

    @Override
    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        if (motionEvent.getAction() == 0) {
            l7b l7bVar = this.e;
            if (l7bVar.X1 != 0 && motionEvent.getY() < l7bVar.X1) {
                l7bVar.dismiss();
                return true;
            }
        }
        return super.onInterceptTouchEvent(motionEvent);
    }

    @Override
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        int i5 = this.a;
        int i6 = i3 - i;
        l7b l7bVar = this.e;
        if (i5 != i6) {
            this.a = i6;
            h7b h7bVar = l7bVar.m1;
            if (h7bVar != null && l7bVar.P1 != null) {
                h7bVar.f();
            }
        }
        super.onLayout(z, i, i2, i3, i4);
        l7bVar.Q0();
    }

    @Override
    public final void onMeasure(int i, int i2) {
        dpd dpdVar;
        int i3;
        int max;
        int i4;
        int i5;
        int i6;
        float f;
        int size = View.MeasureSpec.getSize(i2);
        l7b l7bVar = this.e;
        ArrayList arrayList = l7bVar.Q1;
        boolean z = true;
        l7bVar.Z1 = true;
        int i7 = l7bVar.v0;
        setPadding(i7, pm.m, i7, 0);
        l7bVar.Z1 = false;
        if (l7bVar.F0()) {
            int measuredWidth = l7bVar.l1.getMeasuredWidth();
            if (measuredWidth == 0) {
                measuredWidth = pm.q.x;
            }
            h7b h7bVar = l7bVar.m1;
            if (pm.S1()) {
                f = 60.0f;
            } else {
                f = 45.0f;
            }
            h7bVar.d = Math.max(1, measuredWidth / pm.M(f));
            int size2 = (View.MeasureSpec.getSize(i) - pm.M(36.0f)) / l7bVar.m1.d;
            l7bVar.H1 = size2;
            l7bVar.I1 = size2;
        } else {
            l7bVar.m1.d = 5;
            l7bVar.H1 = (View.MeasureSpec.getSize(i) - pm.M(36.0f)) / l7bVar.m1.d;
            l7bVar.I1 = pm.M(82.0f);
        }
        float f2 = l7bVar.m1.d;
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) l7bVar.l1.getLayoutParams();
        int i8 = 3;
        if (arrayList != null) {
            i5 = (Math.max(3, (int) Math.ceil(arrayList.size() / f2)) * l7bVar.I1) + pm.M(48.0f) + marginLayoutParams.bottomMargin + l7bVar.u0 + pm.m;
        } else {
            if (l7bVar.P1 != null) {
                i4 = (l7bVar.m1.n * l7bVar.I1) + (l7bVar.P1.size() * pm.M(60.0f)) + pm.M(8.0f) + marginLayoutParams.bottomMargin + l7bVar.u0;
                max = pm.M(24.0f);
            } else {
                int M = pm.M(48.0f) + marginLayoutParams.bottomMargin;
                if (l7bVar.F0()) {
                    i8 = 2;
                }
                if (l7bVar.L1 != null) {
                    i3 = (int) Math.ceil(dpdVar.documents.size() / f2);
                } else {
                    i3 = 0;
                }
                max = (Math.max(i8, i3) * l7bVar.I1) + M + l7bVar.u0;
                i4 = pm.m;
            }
            i5 = i4 + max;
        }
        if (l7bVar.F0()) {
            i5 = (int) ((l7bVar.I1 * 0.15f) + i5);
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
            i6 = l7bVar.u0;
        }
        if (l7bVar.P1 != null) {
            i6 += pm.M(8.0f);
        }
        if (l7bVar.l1.getPaddingTop() != i6) {
            l7bVar.Z1 = true;
            l7bVar.l1.setPadding(pm.M(10.0f), i6, pm.M(10.0f), pm.M(8.0f));
            l7bVar.D1.setPadding(0, i6, 0, 0);
            l7bVar.Z1 = false;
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
