package defpackage;

import android.os.Bundle;
import android.view.View;
import android.view.accessibility.AccessibilityNodeInfo;
import androidx.recyclerview.widget.RecyclerView;
public final class vb9 extends r4 {
    public final byte d = 1;
    public final Object e;

    public vb9(wb9 wb9Var) {
        this.e = wb9Var;
    }

    @Override
    public final void b(android.view.View r2, android.view.accessibility.AccessibilityEvent r3) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.vb9.b(android.view.View, android.view.accessibility.AccessibilityEvent):void");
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
                wb9 wb9Var = (wb9) obj;
                boolean e = wb9Var.e();
                RecyclerView recyclerView = wb9Var.d;
                if (!e && recyclerView.getLayoutManager() != null) {
                    recyclerView.getLayoutManager().T(view, v4Var);
                    return;
                }
                return;
            default:
                AccessibilityNodeInfo accessibilityNodeInfo = v4Var.a;
                accessibilityDelegate.onInitializeAccessibilityNodeInfo(view, accessibilityNodeInfo);
                v4Var.i(emc.class.getName());
                emc emcVar = (emc) obj;
                yx7 yx7Var = emcVar.e;
                if (yx7Var != null && yx7Var.b() > 1) {
                    z = true;
                } else {
                    z = false;
                }
                accessibilityNodeInfo.setScrollable(z);
                if (emcVar.canScrollHorizontally(1)) {
                    v4Var.a(4096);
                }
                if (emcVar.canScrollHorizontally(-1)) {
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
                wb9 wb9Var = (wb9) obj;
                if (super.d(view, i, bundle)) {
                    return true;
                }
                boolean e = wb9Var.e();
                RecyclerView recyclerView = wb9Var.d;
                if (!e && recyclerView.getLayoutManager() != null) {
                    xh2 xh2Var = recyclerView.getLayoutManager().b.b;
                }
                return false;
            default:
                emc emcVar = (emc) obj;
                if (super.d(view, i, bundle)) {
                    return true;
                }
                if (i != 4096) {
                    if (i == 8192 && emcVar.canScrollHorizontally(-1)) {
                        emcVar.setCurrentItem(emcVar.f - 1);
                        return true;
                    }
                } else if (emcVar.canScrollHorizontally(1)) {
                    emcVar.setCurrentItem(emcVar.f + 1);
                    return true;
                }
                return false;
        }
    }

    public vb9(emc emcVar) {
        this.e = emcVar;
    }
}
