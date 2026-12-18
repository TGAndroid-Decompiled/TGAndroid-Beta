package defpackage;

import android.os.Bundle;
import android.view.View;
import android.view.accessibility.AccessibilityNodeInfo;
import androidx.recyclerview.widget.RecyclerView;
public final class do9 extends r4 {
    public final byte d = 0;
    public final Object e;

    public do9(eo9 eo9Var) {
        this.e = eo9Var;
    }

    @Override
    public final void b(android.view.View r2, android.view.accessibility.AccessibilityEvent r3) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.do9.b(android.view.View, android.view.accessibility.AccessibilityEvent):void");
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
                eo9 eo9Var = (eo9) obj;
                boolean e = eo9Var.e();
                RecyclerView recyclerView = eo9Var.d;
                if (!e && recyclerView.getLayoutManager() != null) {
                    recyclerView.getLayoutManager().T(view, v4Var);
                    return;
                }
                return;
            default:
                AccessibilityNodeInfo accessibilityNodeInfo = v4Var.a;
                accessibilityDelegate.onInitializeAccessibilityNodeInfo(view, accessibilityNodeInfo);
                v4Var.i(z2d.class.getName());
                z2d z2dVar = (z2d) obj;
                x98 x98Var = z2dVar.e;
                if (x98Var != null && x98Var.b() > 1) {
                    z = true;
                } else {
                    z = false;
                }
                accessibilityNodeInfo.setScrollable(z);
                if (z2dVar.canScrollHorizontally(1)) {
                    v4Var.a(4096);
                }
                if (z2dVar.canScrollHorizontally(-1)) {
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
                eo9 eo9Var = (eo9) obj;
                if (super.d(view, i, bundle)) {
                    return true;
                }
                boolean e = eo9Var.e();
                RecyclerView recyclerView = eo9Var.d;
                if (!e && recyclerView.getLayoutManager() != null) {
                    bl2 bl2Var = recyclerView.getLayoutManager().b.b;
                }
                return false;
            default:
                z2d z2dVar = (z2d) obj;
                if (super.d(view, i, bundle)) {
                    return true;
                }
                if (i != 4096) {
                    if (i == 8192 && z2dVar.canScrollHorizontally(-1)) {
                        z2dVar.setCurrentItem(z2dVar.f - 1);
                        return true;
                    }
                } else if (z2dVar.canScrollHorizontally(1)) {
                    z2dVar.setCurrentItem(z2dVar.f + 1);
                    return true;
                }
                return false;
        }
    }

    public do9(z2d z2dVar) {
        this.e = z2dVar;
    }
}
