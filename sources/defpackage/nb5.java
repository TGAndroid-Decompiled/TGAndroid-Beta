package defpackage;

import android.view.View;
import android.view.ViewGroup;
import java.util.LinkedHashMap;
import java.util.Map;
import org.telegram.ui.LaunchActivity;
public abstract class nb5 extends ViewGroup {
    public int a;
    public int b;
    public final LinkedHashMap c;

    public nb5(LaunchActivity launchActivity) {
        super(launchActivity);
        this.c = new LinkedHashMap(16);
    }

    public final void a(nqc nqcVar) {
        addView(nqcVar);
        this.c.put(nqcVar, new mb5(nqcVar, new qm4(this, (byte) 29)));
    }

    public final void b(boolean z, boolean z2) {
        boolean z3;
        int min;
        int i;
        boolean z4;
        e94 e94Var;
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
            for (mb5 mb5Var : linkedHashMap.values()) {
                if (mb5Var.h) {
                    i3++;
                }
            }
            if (i3 == 0) {
                i3 = 1;
            }
            if (!z3) {
                int min2 = Math.min(hl.M(50.0f) + Math.max((int) ((measuredWidth2 - (hl.M(50.0f) * i3)) / (i3 + 0.333f)), 0), measuredWidth2 / i3);
                min = hl.M(76.0f);
                i = (measuredWidth2 - (i3 * min2)) / 2;
                measuredWidth2 = min2;
            } else {
                min = Math.min(hl.M(50.0f) + Math.max((int) ((measuredHeight - (hl.M(50.0f) * i3)) / (i3 + 0.333f)), 0), measuredHeight / i3);
                i = (measuredHeight - (i3 * min)) / 2;
            }
            int i4 = 0;
            for (Map.Entry entry : linkedHashMap.entrySet()) {
                mb5 mb5Var2 = (mb5) entry.getValue();
                boolean z5 = mb5Var2.h;
                nqc nqcVar = mb5Var2.e;
                e94 e94Var2 = mb5Var2.b;
                fm0 fm0Var = mb5Var2.c;
                e94 e94Var3 = mb5Var2.a;
                if (z5) {
                    if (!z3) {
                        measuredWidth = ((measuredWidth2 - nqcVar.getMeasuredWidth()) / 2) + (measuredWidth2 * i4) + i;
                        i2 = getMeasuredHeight() - hl.M(76.0f);
                    } else {
                        measuredWidth = ((measuredWidth2 - nqcVar.getMeasuredWidth()) / 2) + (getMeasuredWidth() - measuredWidth2);
                        i2 = (min * i4) + i;
                    }
                    if (!z2 && ((z || e94Var3.h) && fm0Var.f)) {
                        e94Var3.a(measuredWidth);
                    } else {
                        e94Var3.c(measuredWidth);
                    }
                    if (!z2 && ((z || e94Var2.h) && fm0Var.f)) {
                        e94Var2.a(i2);
                    } else {
                        e94Var2.c(i2);
                    }
                    i4++;
                }
                boolean z6 = mb5Var2.h;
                if (!z2 && (z || ((e94Var = fm0Var.h) != null && e94Var.h))) {
                    z4 = true;
                } else {
                    z4 = false;
                }
                fm0Var.a(z6, z4);
            }
            invalidate();
        }
    }

    public final void c(nqc nqcVar, boolean z, boolean z2) {
        mb5 mb5Var = (mb5) this.c.get(nqcVar);
        if (mb5Var != null && mb5Var.h != z) {
            mb5Var.h = z;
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
        int makeMeasureSpec = View.MeasureSpec.makeMeasureSpec(hl.M(76.0f), 1073741824);
        int makeMeasureSpec2 = View.MeasureSpec.makeMeasureSpec(hl.M(76.0f), 1073741824);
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
