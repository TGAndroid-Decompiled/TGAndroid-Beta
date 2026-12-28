package defpackage;

import android.os.Bundle;
import android.view.View;
import android.view.accessibility.AccessibilityNodeInfo;
import androidx.recyclerview.widget.RecyclerView;
public final class lg9 extends r4 {
    public final byte d = 1;
    public final Object e;

    public lg9(mg9 mg9Var) {
        this.e = mg9Var;
    }

    @Override
    public final void b(android.view.View r2, android.view.accessibility.AccessibilityEvent r3) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.lg9.b(android.view.View, android.view.accessibility.AccessibilityEvent):void");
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
                mg9 mg9Var = (mg9) obj;
                boolean e = mg9Var.e();
                RecyclerView recyclerView = mg9Var.d;
                if (!e && recyclerView.getLayoutManager() != null) {
                    recyclerView.getLayoutManager().T(view, v4Var);
                    return;
                }
                return;
            default:
                AccessibilityNodeInfo accessibilityNodeInfo = v4Var.a;
                accessibilityDelegate.onInitializeAccessibilityNodeInfo(view, accessibilityNodeInfo);
                v4Var.i(dff.class.getName());
                dff dffVar = (dff) obj;
                p38 p38Var = dffVar.e;
                if (p38Var != null && p38Var.b() > 1) {
                    z = true;
                } else {
                    z = false;
                }
                accessibilityNodeInfo.setScrollable(z);
                if (dffVar.canScrollHorizontally(1)) {
                    v4Var.a(4096);
                }
                if (dffVar.canScrollHorizontally(-1)) {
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
                mg9 mg9Var = (mg9) obj;
                if (super.d(view, i, bundle)) {
                    return true;
                }
                boolean e = mg9Var.e();
                RecyclerView recyclerView = mg9Var.d;
                if (!e && recyclerView.getLayoutManager() != null) {
                    ij2 ij2Var = recyclerView.getLayoutManager().b.b;
                }
                return false;
            default:
                dff dffVar = (dff) obj;
                if (super.d(view, i, bundle)) {
                    return true;
                }
                if (i != 4096) {
                    if (i == 8192 && dffVar.canScrollHorizontally(-1)) {
                        dffVar.setCurrentItem(dffVar.f - 1);
                        return true;
                    }
                } else if (dffVar.canScrollHorizontally(1)) {
                    dffVar.setCurrentItem(dffVar.f + 1);
                    return true;
                }
                return false;
        }
    }

    public lg9(dff dffVar) {
        this.e = dffVar;
    }
}
