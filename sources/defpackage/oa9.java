package defpackage;

import android.os.Bundle;
import android.view.View;
import android.view.accessibility.AccessibilityNodeInfo;
import androidx.recyclerview.widget.RecyclerView;
public final class oa9 extends r4 {
    public final byte d = 0;
    public final Object e;

    public oa9(pa9 pa9Var) {
        this.e = pa9Var;
    }

    @Override
    public final void b(android.view.View r2, android.view.accessibility.AccessibilityEvent r3) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.oa9.b(android.view.View, android.view.accessibility.AccessibilityEvent):void");
    }

    @Override
    public final void c(View view, v4 v4Var) {
        boolean z;
        byte b = this.d;
        Object obj = this.e;
        View.AccessibilityDelegate accessibilityDelegate = this.a;
        switch (b) {
            case 0:
                accessibilityDelegate.onInitializeAccessibilityNodeInfo(view, v4Var.a);
                pa9 pa9Var = (pa9) obj;
                boolean e = pa9Var.e();
                RecyclerView recyclerView = pa9Var.d;
                if (!e && recyclerView.getLayoutManager() != null) {
                    recyclerView.getLayoutManager().T(view, v4Var);
                    return;
                }
                return;
            default:
                AccessibilityNodeInfo accessibilityNodeInfo = v4Var.a;
                accessibilityDelegate.onInitializeAccessibilityNodeInfo(view, accessibilityNodeInfo);
                v4Var.i(wkc.class.getName());
                wkc wkcVar = (wkc) obj;
                rw7 rw7Var = wkcVar.e;
                if (rw7Var != null && rw7Var.b() > 1) {
                    z = true;
                } else {
                    z = false;
                }
                accessibilityNodeInfo.setScrollable(z);
                if (wkcVar.canScrollHorizontally(1)) {
                    v4Var.a(4096);
                }
                if (wkcVar.canScrollHorizontally(-1)) {
                    v4Var.a(8192);
                    return;
                }
                return;
        }
    }

    @Override
    public final boolean d(View view, int i, Bundle bundle) {
        byte b = this.d;
        Object obj = this.e;
        switch (b) {
            case 0:
                pa9 pa9Var = (pa9) obj;
                if (super.d(view, i, bundle)) {
                    return true;
                }
                boolean e = pa9Var.e();
                RecyclerView recyclerView = pa9Var.d;
                if (!e && recyclerView.getLayoutManager() != null) {
                    wh2 wh2Var = recyclerView.getLayoutManager().b.b;
                }
                return false;
            default:
                wkc wkcVar = (wkc) obj;
                if (super.d(view, i, bundle)) {
                    return true;
                }
                if (i != 4096) {
                    if (i == 8192 && wkcVar.canScrollHorizontally(-1)) {
                        wkcVar.setCurrentItem(wkcVar.f - 1);
                        return true;
                    }
                } else if (wkcVar.canScrollHorizontally(1)) {
                    wkcVar.setCurrentItem(wkcVar.f + 1);
                    return true;
                }
                return false;
        }
    }

    public oa9(wkc wkcVar) {
        this.e = wkcVar;
    }
}
