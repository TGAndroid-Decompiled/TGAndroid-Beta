package defpackage;

import android.os.Bundle;
import android.view.View;
import android.view.accessibility.AccessibilityNodeInfo;
import androidx.recyclerview.widget.RecyclerView;
public final class ad9 extends r4 {
    public final byte d = 0;
    public final Object e;

    public ad9(bd9 bd9Var) {
        this.e = bd9Var;
    }

    @Override
    public final void b(android.view.View r2, android.view.accessibility.AccessibilityEvent r3) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ad9.b(android.view.View, android.view.accessibility.AccessibilityEvent):void");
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
                bd9 bd9Var = (bd9) obj;
                boolean e = bd9Var.e();
                RecyclerView recyclerView = bd9Var.d;
                if (!e && recyclerView.getLayoutManager() != null) {
                    recyclerView.getLayoutManager().T(view, v4Var);
                    return;
                }
                return;
            default:
                AccessibilityNodeInfo accessibilityNodeInfo = v4Var.a;
                accessibilityDelegate.onInitializeAccessibilityNodeInfo(view, accessibilityNodeInfo);
                v4Var.i(lnc.class.getName());
                lnc lncVar = (lnc) obj;
                dz7 dz7Var = lncVar.e;
                if (dz7Var != null && dz7Var.b() > 1) {
                    z = true;
                } else {
                    z = false;
                }
                accessibilityNodeInfo.setScrollable(z);
                if (lncVar.canScrollHorizontally(1)) {
                    v4Var.a(4096);
                }
                if (lncVar.canScrollHorizontally(-1)) {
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
                bd9 bd9Var = (bd9) obj;
                if (super.d(view, i, bundle)) {
                    return true;
                }
                boolean e = bd9Var.e();
                RecyclerView recyclerView = bd9Var.d;
                if (!e && recyclerView.getLayoutManager() != null) {
                    qi2 qi2Var = recyclerView.getLayoutManager().b.b;
                }
                return false;
            default:
                lnc lncVar = (lnc) obj;
                if (super.d(view, i, bundle)) {
                    return true;
                }
                if (i != 4096) {
                    if (i == 8192 && lncVar.canScrollHorizontally(-1)) {
                        lncVar.setCurrentItem(lncVar.f - 1);
                        return true;
                    }
                } else if (lncVar.canScrollHorizontally(1)) {
                    lncVar.setCurrentItem(lncVar.f + 1);
                    return true;
                }
                return false;
        }
    }

    public ad9(lnc lncVar) {
        this.e = lncVar;
    }
}
