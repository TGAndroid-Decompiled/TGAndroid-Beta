package defpackage;

import android.view.View;
import android.view.ViewGroup;
import java.util.LinkedHashMap;
import java.util.Map;
import org.telegram.ui.LaunchActivity;
public abstract class lg5 extends ViewGroup {
    public int a;
    public int b;
    public final LinkedHashMap c;

    public lg5(LaunchActivity launchActivity) {
        super(launchActivity);
        this.c = new LinkedHashMap(16);
    }

    public final void a(f0d f0dVar) {
        addView(f0dVar);
        this.c.put(f0dVar, new kg5(f0dVar, new ya5(this, (byte) 5)));
    }

    public final void b(boolean z, boolean z2) {
        boolean z3;
        int min;
        int i;
        boolean z4;
        ob4 ob4Var;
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
            for (kg5 kg5Var : linkedHashMap.values()) {
                if (kg5Var.h) {
                    i3++;
                }
            }
            if (i3 == 0) {
                i3 = 1;
            }
            if (!z3) {
                int min2 = Math.min(bm.M(50.0f) + Math.max((int) ((measuredWidth2 - (bm.M(50.0f) * i3)) / (i3 + 0.333f)), 0), measuredWidth2 / i3);
                min = bm.M(76.0f);
                i = (measuredWidth2 - (i3 * min2)) / 2;
                measuredWidth2 = min2;
            } else {
                min = Math.min(bm.M(50.0f) + Math.max((int) ((measuredHeight - (bm.M(50.0f) * i3)) / (i3 + 0.333f)), 0), measuredHeight / i3);
                i = (measuredHeight - (i3 * min)) / 2;
            }
            int i4 = 0;
            for (Map.Entry entry : linkedHashMap.entrySet()) {
                kg5 kg5Var2 = (kg5) entry.getValue();
                boolean z5 = kg5Var2.h;
                f0d f0dVar = kg5Var2.e;
                ob4 ob4Var2 = kg5Var2.b;
                mn0 mn0Var = kg5Var2.c;
                ob4 ob4Var3 = kg5Var2.a;
                if (z5) {
                    if (!z3) {
                        measuredWidth = ((measuredWidth2 - f0dVar.getMeasuredWidth()) / 2) + (measuredWidth2 * i4) + i;
                        i2 = getMeasuredHeight() - bm.M(76.0f);
                    } else {
                        measuredWidth = ((measuredWidth2 - f0dVar.getMeasuredWidth()) / 2) + (getMeasuredWidth() - measuredWidth2);
                        i2 = (min * i4) + i;
                    }
                    if (!z2 && ((z || ob4Var3.h) && mn0Var.f)) {
                        ob4Var3.a(measuredWidth);
                    } else {
                        ob4Var3.c(measuredWidth);
                    }
                    if (!z2 && ((z || ob4Var2.h) && mn0Var.f)) {
                        ob4Var2.a(i2);
                    } else {
                        ob4Var2.c(i2);
                    }
                    i4++;
                }
                boolean z6 = kg5Var2.h;
                if (!z2 && (z || ((ob4Var = mn0Var.h) != null && ob4Var.h))) {
                    z4 = true;
                } else {
                    z4 = false;
                }
                mn0Var.a(z6, z4);
            }
            invalidate();
        }
    }

    public final void c(f0d f0dVar, boolean z, boolean z2) {
        kg5 kg5Var = (kg5) this.c.get(f0dVar);
        if (kg5Var != null && kg5Var.h != z) {
            kg5Var.h = z;
            b(z2, false);
        }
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
        int makeMeasureSpec = View.MeasureSpec.makeMeasureSpec(bm.M(76.0f), 1073741824);
        int makeMeasureSpec2 = View.MeasureSpec.makeMeasureSpec(bm.M(76.0f), 1073741824);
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
