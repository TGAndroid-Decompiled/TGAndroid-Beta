package defpackage;

import android.view.View;
import android.view.ViewGroup;
import android.view.animation.OvershootInterpolator;
import java.util.LinkedHashMap;
import java.util.Map;
import org.telegram.ui.LaunchActivity;
public final class te5 extends ViewGroup {
    public int a;
    public int b;
    public final LinkedHashMap c;
    public final OvershootInterpolator d;
    public int e;
    public final og5 f;

    public te5(og5 og5Var, LaunchActivity launchActivity) {
        super(launchActivity);
        this.f = og5Var;
        this.c = new LinkedHashMap(16);
        this.d = new OvershootInterpolator(1.5f);
    }

    public final void a(hnf hnfVar) {
        addView(hnfVar);
        this.c.put(hnfVar, new pg5(hnfVar, new s45(this, (byte) 13)));
    }

    public final void b(boolean z, boolean z2) {
        boolean z3;
        int min;
        int i;
        boolean z4;
        mc4 mc4Var;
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
            for (pg5 pg5Var : linkedHashMap.values()) {
                if (pg5Var.h) {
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
                pg5 pg5Var2 = (pg5) entry.getValue();
                boolean z5 = pg5Var2.h;
                hnf hnfVar = pg5Var2.e;
                mc4 mc4Var2 = pg5Var2.b;
                fo0 fo0Var = pg5Var2.c;
                mc4 mc4Var3 = pg5Var2.a;
                if (z5) {
                    if (!z3) {
                        measuredWidth = ((measuredWidth2 - hnfVar.getMeasuredWidth()) / 2) + (measuredWidth2 * i4) + i;
                        i2 = getMeasuredHeight() - nm.M(76.0f);
                    } else {
                        measuredWidth = ((measuredWidth2 - hnfVar.getMeasuredWidth()) / 2) + (getMeasuredWidth() - measuredWidth2);
                        i2 = (min * i4) + i;
                    }
                    if (!z2 && ((z || mc4Var3.h) && fo0Var.f)) {
                        mc4Var3.a(measuredWidth);
                    } else {
                        mc4Var3.c(measuredWidth);
                    }
                    if (!z2 && ((z || mc4Var2.h) && fo0Var.f)) {
                        mc4Var2.a(i2);
                    } else {
                        mc4Var2.c(i2);
                    }
                    i4++;
                }
                boolean z6 = pg5Var2.h;
                if (!z2 && (z || ((mc4Var = fo0Var.h) != null && mc4Var.h))) {
                    z4 = true;
                } else {
                    z4 = false;
                }
                fo0Var.a(z6, z4);
            }
            invalidate();
        }
    }

    public final void c(hnf hnfVar, boolean z, boolean z2) {
        pg5 pg5Var = (pg5) this.c.get(hnfVar);
        if (pg5Var != null && pg5Var.h != z) {
            pg5Var.h = z;
            b(z2, false);
        }
    }

    @Override
    public final void dispatchDraw(android.graphics.Canvas r43) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.te5.dispatchDraw(android.graphics.Canvas):void");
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
