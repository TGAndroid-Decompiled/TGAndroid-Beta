package defpackage;

import android.view.View;
import android.view.accessibility.AccessibilityEvent;
import androidx.recyclerview.widget.RecyclerView;
public final class rp9 extends r4 {
    public final RecyclerView d;
    public final qp9 e = new qp9(this);

    public rp9(RecyclerView recyclerView) {
        this.d = recyclerView;
    }

    @Override
    public final void b(View view, AccessibilityEvent accessibilityEvent) {
        super.b(view, accessibilityEvent);
        if ((view instanceof RecyclerView) && !e()) {
            RecyclerView recyclerView = (RecyclerView) view;
            if (recyclerView.getLayoutManager() != null) {
                xh6 xh6Var = (xh6) recyclerView.getLayoutManager();
                RecyclerView recyclerView2 = xh6Var.b;
                vl2 vl2Var = recyclerView2.b;
                if (accessibilityEvent != null) {
                    boolean z = true;
                    if (!recyclerView2.canScrollVertically(1) && !xh6Var.b.canScrollVertically(-1) && !xh6Var.b.canScrollHorizontally(-1) && !xh6Var.b.canScrollHorizontally(1)) {
                        z = false;
                    }
                    accessibilityEvent.setScrollable(z);
                    to9 to9Var = xh6Var.b.x;
                    if (to9Var != null) {
                        accessibilityEvent.setItemCount(to9Var.b());
                    }
                }
                if (xh6Var.r() > 0) {
                    accessibilityEvent.setFromIndex(xh6Var.K0());
                    accessibilityEvent.setToIndex(xh6Var.M0());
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
                ap9 layoutManager = recyclerView.getLayoutManager();
                RecyclerView recyclerView2 = layoutManager.b;
                layoutManager.R(recyclerView2.b, recyclerView2.y0, v4Var);
            }
        }
    }

    @Override
    public final boolean d(android.view.View r3, int r4, android.os.Bundle r5) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.rp9.d(android.view.View, int, android.os.Bundle):boolean");
    }

    public final boolean e() {
        RecyclerView recyclerView = this.d;
        if (!recyclerView.d0() && !recyclerView.y0.g) {
            return false;
        }
        return true;
    }
}
