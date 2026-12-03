package defpackage;

import android.os.Bundle;
import android.view.View;
import android.view.accessibility.AccessibilityNodeInfo;
import androidx.recyclerview.widget.RecyclerView;
public final class pd9 extends r4 {
    public final byte d = 1;
    public final Object e;

    public pd9(qd9 qd9Var) {
        this.e = qd9Var;
    }

    @Override
    public final void b(android.view.View r2, android.view.accessibility.AccessibilityEvent r3) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.pd9.b(android.view.View, android.view.accessibility.AccessibilityEvent):void");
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
                qd9 qd9Var = (qd9) obj;
                boolean e = qd9Var.e();
                RecyclerView recyclerView = qd9Var.d;
                if (!e && recyclerView.getLayoutManager() != null) {
                    recyclerView.getLayoutManager().T(view, v4Var);
                    return;
                }
                return;
            default:
                AccessibilityNodeInfo accessibilityNodeInfo = v4Var.a;
                accessibilityDelegate.onInitializeAccessibilityNodeInfo(view, accessibilityNodeInfo);
                v4Var.i(foc.class.getName());
                foc focVar = (foc) obj;
                sz7 sz7Var = focVar.e;
                if (sz7Var != null && sz7Var.b() > 1) {
                    z = true;
                } else {
                    z = false;
                }
                accessibilityNodeInfo.setScrollable(z);
                if (focVar.canScrollHorizontally(1)) {
                    v4Var.a(4096);
                }
                if (focVar.canScrollHorizontally(-1)) {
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
                qd9 qd9Var = (qd9) obj;
                if (super.d(view, i, bundle)) {
                    return true;
                }
                boolean e = qd9Var.e();
                RecyclerView recyclerView = qd9Var.d;
                if (!e && recyclerView.getLayoutManager() != null) {
                    dj2 dj2Var = recyclerView.getLayoutManager().b.b;
                }
                return false;
            default:
                foc focVar = (foc) obj;
                if (super.d(view, i, bundle)) {
                    return true;
                }
                if (i != 4096) {
                    if (i == 8192 && focVar.canScrollHorizontally(-1)) {
                        focVar.setCurrentItem(focVar.f - 1);
                        return true;
                    }
                } else if (focVar.canScrollHorizontally(1)) {
                    focVar.setCurrentItem(focVar.f + 1);
                    return true;
                }
                return false;
        }
    }

    public pd9(foc focVar) {
        this.e = focVar;
    }
}
