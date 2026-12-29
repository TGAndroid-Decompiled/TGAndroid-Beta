package defpackage;

import android.view.View;
import android.view.accessibility.AccessibilityEvent;
import androidx.recyclerview.widget.RecyclerView;
public final class ei9 extends r4 {
    public final RecyclerView d;
    public final di9 e = new di9(this);

    public ei9(RecyclerView recyclerView) {
        this.d = recyclerView;
    }

    @Override
    public final void b(View view, AccessibilityEvent accessibilityEvent) {
        super.b(view, accessibilityEvent);
        if ((view instanceof RecyclerView) && !e()) {
            RecyclerView recyclerView = (RecyclerView) view;
            if (recyclerView.getLayoutManager() != null) {
                xb6 xb6Var = (xb6) recyclerView.getLayoutManager();
                RecyclerView recyclerView2 = xb6Var.b;
                jj2 jj2Var = recyclerView2.b;
                if (accessibilityEvent != null) {
                    boolean z = true;
                    if (!recyclerView2.canScrollVertically(1) && !xb6Var.b.canScrollVertically(-1) && !xb6Var.b.canScrollHorizontally(-1) && !xb6Var.b.canScrollHorizontally(1)) {
                        z = false;
                    }
                    accessibilityEvent.setScrollable(z);
                    gh9 gh9Var = xb6Var.b.x;
                    if (gh9Var != null) {
                        accessibilityEvent.setItemCount(gh9Var.b());
                    }
                }
                if (xb6Var.r() > 0) {
                    accessibilityEvent.setFromIndex(xb6Var.K0());
                    accessibilityEvent.setToIndex(xb6Var.M0());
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
                nh9 layoutManager = recyclerView.getLayoutManager();
                RecyclerView recyclerView2 = layoutManager.b;
                layoutManager.R(recyclerView2.b, recyclerView2.y0, v4Var);
            }
        }
    }

    @Override
    public final boolean d(android.view.View r3, int r4, android.os.Bundle r5) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ei9.d(android.view.View, int, android.os.Bundle):boolean");
    }

    public final boolean e() {
        RecyclerView recyclerView = this.d;
        if (!recyclerView.d0() && !recyclerView.y0.g) {
            return false;
        }
        return true;
    }
}
