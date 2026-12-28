package defpackage;

import android.view.View;
import android.view.ViewGroup;
import android.view.animation.OvershootInterpolator;
import java.util.LinkedHashMap;
import java.util.Map;
import org.telegram.ui.LaunchActivity;
public final class re5 extends ViewGroup {
    public int a;
    public int b;
    public final LinkedHashMap c;
    public final OvershootInterpolator d;
    public int e;
    public final mg5 f;

    public re5(mg5 mg5Var, LaunchActivity launchActivity) {
        super(launchActivity);
        this.f = mg5Var;
        this.c = new LinkedHashMap(16);
        this.d = new OvershootInterpolator(1.5f);
    }

    public final void a(mjf mjfVar) {
        addView(mjfVar);
        this.c.put(mjfVar, new ng5(mjfVar, new r45(this, (byte) 13)));
    }

    public final void b(boolean z, boolean z2) {
        boolean z3;
        int min;
        int i;
        boolean z4;
        lc4 lc4Var;
        int measuredWidth;
        int i2;
        int measuredWidth2 = getMeasuredWidth();
        int measuredHeight = getMeasuredHeight();
        if (measuredWidth2 > measuredHeight) {
            z3 = false;
        } else {
            z3 = true;
        }
        if (measuredWidth2 > 0 && measuredHeight > 0) {
            LinkedHashMap linkedHashMap = this.c;
            int i3 = 0;
            for (ng5 ng5Var : linkedHashMap.values()) {
                if (ng5Var.h) {
                    i3++;
                }
            }
            if (i3 == 0) {
                i3 = 1;
            }
            if (!z3) {
                int min2 = Math.min(nm.M(50.0f) + Math.max((int) ((measuredWidth2 - (nm.M(50.0f) * i3)) / (i3 + 0.333f)), 0), measuredWidth2 / i3);
                min = nm.M(76.0f);
                i = (measuredWidth2 - (i3 * min2)) / 2;
                measuredWidth2 = min2;
            } else {
                min = Math.min(nm.M(50.0f) + Math.max((int) ((measuredHeight - (nm.M(50.0f) * i3)) / (i3 + 0.333f)), 0), measuredHeight / i3);
                i = (measuredHeight - (i3 * min)) / 2;
            }
            int i4 = 0;
            for (Map.Entry entry : linkedHashMap.entrySet()) {
                ng5 ng5Var2 = (ng5) entry.getValue();
                boolean z5 = ng5Var2.h;
                mjf mjfVar = ng5Var2.e;
                lc4 lc4Var2 = ng5Var2.b;
                fo0 fo0Var = ng5Var2.c;
                lc4 lc4Var3 = ng5Var2.a;
                if (z5) {
                    if (!z3) {
                        measuredWidth = ((measuredWidth2 - mjfVar.getMeasuredWidth()) / 2) + (measuredWidth2 * i4) + i;
                        i2 = getMeasuredHeight() - nm.M(76.0f);
                    } else {
                        measuredWidth = ((measuredWidth2 - mjfVar.getMeasuredWidth()) / 2) + (getMeasuredWidth() - measuredWidth2);
                        i2 = (min * i4) + i;
                    }
                    if (!z2 && ((z || lc4Var3.h) && fo0Var.f)) {
                        lc4Var3.a(measuredWidth);
                    } else {
                        lc4Var3.c(measuredWidth);
                    }
                    if (!z2 && ((z || lc4Var2.h) && fo0Var.f)) {
                        lc4Var2.a(i2);
                    } else {
                        lc4Var2.c(i2);
                    }
                    i4++;
                }
                boolean z6 = ng5Var2.h;
                if (!z2 && (z || ((lc4Var = fo0Var.h) != null && lc4Var.h))) {
                    z4 = true;
                } else {
                    z4 = false;
                }
                fo0Var.a(z6, z4);
            }
            invalidate();
        }
    }

    public final void c(mjf mjfVar, boolean z, boolean z2) {
        ng5 ng5Var = (ng5) this.c.get(mjfVar);
        if (ng5Var != null && ng5Var.h != z) {
            ng5Var.h = z;
            b(z2, false);
        }
    }

    @Override
    public final void dispatchDraw(android.graphics.Canvas r43) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.re5.dispatchDraw(android.graphics.Canvas):void");
    }

    @Override
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        int childCount = getChildCount();
        for (int i5 = 0; i5 < childCount; i5++) {
            View childAt = getChildAt(i5);
            childAt.layout(0, 0, childAt.getMeasuredWidth(), childAt.getMeasuredHeight());
        }
    }

    @Override
    public final void onMeasure(int i, int i2) {
        int size = View.MeasureSpec.getSize(i);
        int size2 = View.MeasureSpec.getSize(i2);
        setMeasuredDimension(size, size2);
        int makeMeasureSpec = View.MeasureSpec.makeMeasureSpec(nm.M(76.0f), 1073741824);
        int makeMeasureSpec2 = View.MeasureSpec.makeMeasureSpec(nm.M(76.0f), 1073741824);
        int childCount = getChildCount();
        for (int i3 = 0; i3 < childCount; i3++) {
            getChildAt(i3).measure(makeMeasureSpec, makeMeasureSpec2);
        }
        if (this.a == size && this.b == size2) {
            b(true, false);
            return;
        }
        b(false, true);
        this.a = size;
        this.b = size2;
    }
}
