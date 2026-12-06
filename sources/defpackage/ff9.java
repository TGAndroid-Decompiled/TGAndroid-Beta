package defpackage;

import android.os.Bundle;
import android.view.View;
import android.view.accessibility.AccessibilityNodeInfo;
import androidx.recyclerview.widget.RecyclerView;
public final class ff9 extends r4 {
    public final byte d = 1;
    public final Object e;

    public ff9(gf9 gf9Var) {
        this.e = gf9Var;
    }

    @Override
    public final void b(android.view.View r2, android.view.accessibility.AccessibilityEvent r3) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ff9.b(android.view.View, android.view.accessibility.AccessibilityEvent):void");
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
                gf9 gf9Var = (gf9) obj;
                boolean e = gf9Var.e();
                RecyclerView recyclerView = gf9Var.d;
                if (!e && recyclerView.getLayoutManager() != null) {
                    recyclerView.getLayoutManager().T(view, v4Var);
                    return;
                }
                return;
            default:
                AccessibilityNodeInfo accessibilityNodeInfo = v4Var.a;
                accessibilityDelegate.onInitializeAccessibilityNodeInfo(view, accessibilityNodeInfo);
                v4Var.i(cqc.class.getName());
                cqc cqcVar = (cqc) obj;
                h18 h18Var = cqcVar.e;
                if (h18Var != null && h18Var.b() > 1) {
                    z = true;
                } else {
                    z = false;
                }
                accessibilityNodeInfo.setScrollable(z);
                if (cqcVar.canScrollHorizontally(1)) {
                    v4Var.a(4096);
                }
                if (cqcVar.canScrollHorizontally(-1)) {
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
                gf9 gf9Var = (gf9) obj;
                if (super.d(view, i, bundle)) {
                    return true;
                }
                boolean e = gf9Var.e();
                RecyclerView recyclerView = gf9Var.d;
                if (!e && recyclerView.getLayoutManager() != null) {
                    ij2 ij2Var = recyclerView.getLayoutManager().b.b;
                }
                return false;
            default:
                cqc cqcVar = (cqc) obj;
                if (super.d(view, i, bundle)) {
                    return true;
                }
                if (i != 4096) {
                    if (i == 8192 && cqcVar.canScrollHorizontally(-1)) {
                        cqcVar.setCurrentItem(cqcVar.f - 1);
                        return true;
                    }
                } else if (cqcVar.canScrollHorizontally(1)) {
                    cqcVar.setCurrentItem(cqcVar.f + 1);
                    return true;
                }
                return false;
        }
    }

    public ff9(cqc cqcVar) {
        this.e = cqcVar;
    }
}
