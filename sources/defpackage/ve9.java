package defpackage;

import android.os.Bundle;
import android.view.View;
import android.view.accessibility.AccessibilityNodeInfo;
import androidx.recyclerview.widget.RecyclerView;
public final class ve9 extends r4 {
    public final byte d = 1;
    public final Object e;

    public ve9(we9 we9Var) {
        this.e = we9Var;
    }

    @Override
    public final void b(android.view.View r2, android.view.accessibility.AccessibilityEvent r3) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ve9.b(android.view.View, android.view.accessibility.AccessibilityEvent):void");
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
                we9 we9Var = (we9) obj;
                boolean e = we9Var.e();
                RecyclerView recyclerView = we9Var.d;
                if (!e && recyclerView.getLayoutManager() != null) {
                    recyclerView.getLayoutManager().T(view, v4Var);
                    return;
                }
                return;
            default:
                AccessibilityNodeInfo accessibilityNodeInfo = v4Var.a;
                accessibilityDelegate.onInitializeAccessibilityNodeInfo(view, accessibilityNodeInfo);
                v4Var.i(vpc.class.getName());
                vpc vpcVar = (vpc) obj;
                a18 a18Var = vpcVar.e;
                if (a18Var != null && a18Var.b() > 1) {
                    z = true;
                } else {
                    z = false;
                }
                accessibilityNodeInfo.setScrollable(z);
                if (vpcVar.canScrollHorizontally(1)) {
                    v4Var.a(4096);
                }
                if (vpcVar.canScrollHorizontally(-1)) {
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
                we9 we9Var = (we9) obj;
                if (super.d(view, i, bundle)) {
                    return true;
                }
                boolean e = we9Var.e();
                RecyclerView recyclerView = we9Var.d;
                if (!e && recyclerView.getLayoutManager() != null) {
                    dj2 dj2Var = recyclerView.getLayoutManager().b.b;
                }
                return false;
            default:
                vpc vpcVar = (vpc) obj;
                if (super.d(view, i, bundle)) {
                    return true;
                }
                if (i != 4096) {
                    if (i == 8192 && vpcVar.canScrollHorizontally(-1)) {
                        vpcVar.setCurrentItem(vpcVar.f - 1);
                        return true;
                    }
                } else if (vpcVar.canScrollHorizontally(1)) {
                    vpcVar.setCurrentItem(vpcVar.f + 1);
                    return true;
                }
                return false;
        }
    }

    public ve9(vpc vpcVar) {
        this.e = vpcVar;
    }
}
