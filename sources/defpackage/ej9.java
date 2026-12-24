package defpackage;

import android.view.View;
import android.view.accessibility.AccessibilityEvent;
import androidx.recyclerview.widget.RecyclerView;
public final class ej9 extends r4 {
    public final RecyclerView d;
    public final dj9 e = new dj9(this);

    public ej9(RecyclerView recyclerView) {
        this.d = recyclerView;
    }

    @Override
    public final void b(View view, AccessibilityEvent accessibilityEvent) {
        super.b(view, accessibilityEvent);
        if ((view instanceof RecyclerView) && !e()) {
            RecyclerView recyclerView = (RecyclerView) view;
            if (recyclerView.getLayoutManager() != null) {
                cc6 cc6Var = (cc6) recyclerView.getLayoutManager();
                RecyclerView recyclerView2 = cc6Var.b;
                yj2 yj2Var = recyclerView2.b;
                if (accessibilityEvent != null) {
                    boolean z = true;
                    if (!recyclerView2.canScrollVertically(1) && !cc6Var.b.canScrollVertically(-1) && !cc6Var.b.canScrollHorizontally(-1) && !cc6Var.b.canScrollHorizontally(1)) {
                        z = false;
                    }
                    accessibilityEvent.setScrollable(z);
                    gi9 gi9Var = cc6Var.b.x;
                    if (gi9Var != null) {
                        accessibilityEvent.setItemCount(gi9Var.b());
                    }
                }
                if (cc6Var.r() > 0) {
                    accessibilityEvent.setFromIndex(cc6Var.K0());
                    accessibilityEvent.setToIndex(cc6Var.M0());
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
                ni9 layoutManager = recyclerView.getLayoutManager();
                RecyclerView recyclerView2 = layoutManager.b;
                layoutManager.R(recyclerView2.b, recyclerView2.v0, v4Var);
            }
        }
    }

    @Override
    public final boolean d(android.view.View r3, int r4, android.os.Bundle r5) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ej9.d(android.view.View, int, android.os.Bundle):boolean");
    }

    public final boolean e() {
        RecyclerView recyclerView = this.d;
        if (!recyclerView.d0() && !recyclerView.v0.g) {
            return false;
        }
        return true;
    }
}
