package defpackage;

import android.view.View;
import android.view.accessibility.AccessibilityEvent;
import androidx.recyclerview.widget.RecyclerView;
public final class rd9 extends r4 {
    public final RecyclerView d;
    public final qd9 e = new qd9(this);

    public rd9(RecyclerView recyclerView) {
        this.d = recyclerView;
    }

    @Override
    public final void b(View view, AccessibilityEvent accessibilityEvent) {
        super.b(view, accessibilityEvent);
        if ((view instanceof RecyclerView) && !e()) {
            RecyclerView recyclerView = (RecyclerView) view;
            if (recyclerView.getLayoutManager() != null) {
                v86 v86Var = (v86) recyclerView.getLayoutManager();
                RecyclerView recyclerView2 = v86Var.b;
                dj2 dj2Var = recyclerView2.b;
                if (accessibilityEvent != null) {
                    boolean z = true;
                    if (!recyclerView2.canScrollVertically(1) && !v86Var.b.canScrollVertically(-1) && !v86Var.b.canScrollHorizontally(-1) && !v86Var.b.canScrollHorizontally(1)) {
                        z = false;
                    }
                    accessibilityEvent.setScrollable(z);
                    sc9 sc9Var = v86Var.b.x;
                    if (sc9Var != null) {
                        accessibilityEvent.setItemCount(sc9Var.b());
                    }
                }
                if (v86Var.r() > 0) {
                    accessibilityEvent.setFromIndex(v86Var.K0());
                    accessibilityEvent.setToIndex(v86Var.M0());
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
                ad9 layoutManager = recyclerView.getLayoutManager();
                RecyclerView recyclerView2 = layoutManager.b;
                layoutManager.R(recyclerView2.b, recyclerView2.v0, v4Var);
            }
        }
    }

    @Override
    public final boolean d(android.view.View r3, int r4, android.os.Bundle r5) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.rd9.d(android.view.View, int, android.os.Bundle):boolean");
    }

    public final boolean e() {
        RecyclerView recyclerView = this.d;
        if (!recyclerView.b0() && !recyclerView.v0.g) {
            return false;
        }
        return true;
    }
}
