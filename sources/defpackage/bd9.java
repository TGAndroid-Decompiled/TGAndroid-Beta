package defpackage;

import android.view.View;
import android.view.accessibility.AccessibilityEvent;
import androidx.recyclerview.widget.RecyclerView;
public final class bd9 extends r4 {
    public final RecyclerView d;
    public final ad9 e = new ad9(this);

    public bd9(RecyclerView recyclerView) {
        this.d = recyclerView;
    }

    @Override
    public final void b(View view, AccessibilityEvent accessibilityEvent) {
        super.b(view, accessibilityEvent);
        if ((view instanceof RecyclerView) && !e()) {
            RecyclerView recyclerView = (RecyclerView) view;
            if (recyclerView.getLayoutManager() != null) {
                a86 a86Var = (a86) recyclerView.getLayoutManager();
                RecyclerView recyclerView2 = a86Var.b;
                qi2 qi2Var = recyclerView2.b;
                if (accessibilityEvent != null) {
                    boolean z = true;
                    if (!recyclerView2.canScrollVertically(1) && !a86Var.b.canScrollVertically(-1) && !a86Var.b.canScrollHorizontally(-1) && !a86Var.b.canScrollHorizontally(1)) {
                        z = false;
                    }
                    accessibilityEvent.setScrollable(z);
                    cc9 cc9Var = a86Var.b.x;
                    if (cc9Var != null) {
                        accessibilityEvent.setItemCount(cc9Var.b());
                    }
                }
                if (a86Var.r() > 0) {
                    accessibilityEvent.setFromIndex(a86Var.K0());
                    accessibilityEvent.setToIndex(a86Var.M0());
                }
            }
        }
    }

    @Override
    public final void c(View view, v4 v4Var) {
        this.a.onInitializeAccessibilityNodeInfo(view, v4Var.a);
        if (!e()) {
            RecyclerView recyclerView = this.d;
            if (recyclerView.getLayoutManager() != null) {
                kc9 layoutManager = recyclerView.getLayoutManager();
                RecyclerView recyclerView2 = layoutManager.b;
                layoutManager.R(recyclerView2.b, recyclerView2.v0, v4Var);
            }
        }
    }

    @Override
    public final boolean d(android.view.View r3, int r4, android.os.Bundle r5) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.bd9.d(android.view.View, int, android.os.Bundle):boolean");
    }

    public final boolean e() {
        RecyclerView recyclerView = this.d;
        if (!recyclerView.b0() && !recyclerView.v0.g) {
            return false;
        }
        return true;
    }
}
