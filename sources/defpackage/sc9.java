package defpackage;

import android.os.Bundle;
import android.view.View;
import android.view.accessibility.AccessibilityNodeInfo;
import androidx.recyclerview.widget.RecyclerView;
public final class sc9 extends t4 {
    public final byte d = 1;
    public final Object e;

    public sc9(tc9 tc9Var) {
        this.e = tc9Var;
    }

    @Override
    public final void b(android.view.View r2, android.view.accessibility.AccessibilityEvent r3) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.sc9.b(android.view.View, android.view.accessibility.AccessibilityEvent):void");
    }

    @Override
    public final void c(View view, x4 x4Var) {
        boolean z;
        byte b = this.d;
        Object obj = this.e;
        View.AccessibilityDelegate accessibilityDelegate = this.a;
        switch (b) {
            case 0:
                accessibilityDelegate.onInitializeAccessibilityNodeInfo(view, x4Var.a);
                tc9 tc9Var = (tc9) obj;
                boolean e = tc9Var.e();
                RecyclerView recyclerView = tc9Var.d;
                if (!e && recyclerView.getLayoutManager() != null) {
                    recyclerView.getLayoutManager().T(view, x4Var);
                    return;
                }
                return;
            default:
                AccessibilityNodeInfo accessibilityNodeInfo = x4Var.a;
                accessibilityDelegate.onInitializeAccessibilityNodeInfo(view, accessibilityNodeInfo);
                x4Var.i(erf.class.getName());
                erf erfVar = (erf) obj;
                y08 y08Var = erfVar.e;
                if (y08Var != null && y08Var.b() > 1) {
                    z = true;
                } else {
                    z = false;
                }
                accessibilityNodeInfo.setScrollable(z);
                if (erfVar.canScrollHorizontally(1)) {
                    x4Var.a(4096);
                }
                if (erfVar.canScrollHorizontally(-1)) {
                    x4Var.a(8192);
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
                tc9 tc9Var = (tc9) obj;
                if (super.d(view, i, bundle)) {
                    return true;
                }
                boolean e = tc9Var.e();
                RecyclerView recyclerView = tc9Var.d;
                if (!e && recyclerView.getLayoutManager() != null) {
                    xh2 xh2Var = recyclerView.getLayoutManager().b.b;
                }
                return false;
            default:
                erf erfVar = (erf) obj;
                if (super.d(view, i, bundle)) {
                    return true;
                }
                if (i != 4096) {
                    if (i == 8192 && erfVar.canScrollHorizontally(-1)) {
                        erfVar.setCurrentItem(erfVar.f - 1);
                        return true;
                    }
                } else if (erfVar.canScrollHorizontally(1)) {
                    erfVar.setCurrentItem(erfVar.f + 1);
                    return true;
                }
                return false;
        }
    }

    public sc9(erf erfVar) {
        this.e = erfVar;
    }
}
