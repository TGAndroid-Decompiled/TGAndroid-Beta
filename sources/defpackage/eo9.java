package defpackage;

import android.view.View;
import android.view.accessibility.AccessibilityEvent;
import androidx.recyclerview.widget.RecyclerView;
public final class eo9 extends r4 {
    public final RecyclerView d;
    public final do9 e = new do9(this);

    public eo9(RecyclerView recyclerView) {
        this.d = recyclerView;
    }

    @Override
    public final void b(View view, AccessibilityEvent accessibilityEvent) {
        super.b(view, accessibilityEvent);
        if ((view instanceof RecyclerView) && !e()) {
            RecyclerView recyclerView = (RecyclerView) view;
            if (recyclerView.getLayoutManager() != null) {
                ug6 ug6Var = (ug6) recyclerView.getLayoutManager();
                RecyclerView recyclerView2 = ug6Var.b;
                bl2 bl2Var = recyclerView2.b;
                if (accessibilityEvent != null) {
                    boolean z = true;
                    if (!recyclerView2.canScrollVertically(1) && !ug6Var.b.canScrollVertically(-1) && !ug6Var.b.canScrollHorizontally(-1) && !ug6Var.b.canScrollHorizontally(1)) {
                        z = false;
                    }
                    accessibilityEvent.setScrollable(z);
                    gn9 gn9Var = ug6Var.b.x;
                    if (gn9Var != null) {
                        accessibilityEvent.setItemCount(gn9Var.b());
                    }
                }
                if (ug6Var.r() > 0) {
                    accessibilityEvent.setFromIndex(ug6Var.K0());
                    accessibilityEvent.setToIndex(ug6Var.M0());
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
                nn9 layoutManager = recyclerView.getLayoutManager();
                RecyclerView recyclerView2 = layoutManager.b;
                layoutManager.R(recyclerView2.b, recyclerView2.y0, v4Var);
            }
        }
    }

    @Override
    public final boolean d(android.view.View r3, int r4, android.os.Bundle r5) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.eo9.d(android.view.View, int, android.os.Bundle):boolean");
    }

    public final boolean e() {
        RecyclerView recyclerView = this.d;
        if (!recyclerView.d0() && !recyclerView.y0.g) {
            return false;
        }
        return true;
    }
}
