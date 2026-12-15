package defpackage;

import android.os.Bundle;
import android.view.View;
import android.view.accessibility.AccessibilityNodeInfo;
import androidx.recyclerview.widget.RecyclerView;
public final class gh9 extends r4 {
    public final byte d = 0;
    public final Object e;

    public gh9(hh9 hh9Var) {
        this.e = hh9Var;
    }

    @Override
    public final void b(android.view.View r2, android.view.accessibility.AccessibilityEvent r3) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.gh9.b(android.view.View, android.view.accessibility.AccessibilityEvent):void");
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
                hh9 hh9Var = (hh9) obj;
                boolean e = hh9Var.e();
                RecyclerView recyclerView = hh9Var.d;
                if (!e && recyclerView.getLayoutManager() != null) {
                    recyclerView.getLayoutManager().T(view, v4Var);
                    return;
                }
                return;
            default:
                AccessibilityNodeInfo accessibilityNodeInfo = v4Var.a;
                accessibilityDelegate.onInitializeAccessibilityNodeInfo(view, accessibilityNodeInfo);
                v4Var.i(psc.class.getName());
                psc pscVar = (psc) obj;
                h38 h38Var = pscVar.e;
                if (h38Var != null && h38Var.b() > 1) {
                    z = true;
                } else {
                    z = false;
                }
                accessibilityNodeInfo.setScrollable(z);
                if (pscVar.canScrollHorizontally(1)) {
                    v4Var.a(4096);
                }
                if (pscVar.canScrollHorizontally(-1)) {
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
                hh9 hh9Var = (hh9) obj;
                if (super.d(view, i, bundle)) {
                    return true;
                }
                boolean e = hh9Var.e();
                RecyclerView recyclerView = hh9Var.d;
                if (!e && recyclerView.getLayoutManager() != null) {
                    yj2 yj2Var = recyclerView.getLayoutManager().b.b;
                }
                return false;
            default:
                psc pscVar = (psc) obj;
                if (super.d(view, i, bundle)) {
                    return true;
                }
                if (i != 4096) {
                    if (i == 8192 && pscVar.canScrollHorizontally(-1)) {
                        pscVar.setCurrentItem(pscVar.f - 1);
                        return true;
                    }
                } else if (pscVar.canScrollHorizontally(1)) {
                    pscVar.setCurrentItem(pscVar.f + 1);
                    return true;
                }
                return false;
        }
    }

    public gh9(psc pscVar) {
        this.e = pscVar;
    }
}
