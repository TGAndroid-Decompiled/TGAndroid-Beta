package defpackage;

import android.view.View;
import android.view.accessibility.AccessibilityEvent;
import androidx.recyclerview.widget.RecyclerView;
public final class tc9 extends t4 {
    public final RecyclerView d;
    public final sc9 e = new sc9(this);

    public tc9(RecyclerView recyclerView) {
        this.d = recyclerView;
    }

    @Override
    public final void b(View view, AccessibilityEvent accessibilityEvent) {
        super.b(view, accessibilityEvent);
        if ((view instanceof RecyclerView) && !e()) {
            RecyclerView recyclerView = (RecyclerView) view;
            if (recyclerView.getLayoutManager() != null) {
                l86 l86Var = (l86) recyclerView.getLayoutManager();
                RecyclerView recyclerView2 = l86Var.b;
                xh2 xh2Var = recyclerView2.b;
                if (accessibilityEvent != null) {
                    boolean z = true;
                    if (!recyclerView2.canScrollVertically(1) && !l86Var.b.canScrollVertically(-1) && !l86Var.b.canScrollHorizontally(-1) && !l86Var.b.canScrollHorizontally(1)) {
                        z = false;
                    }
                    accessibilityEvent.setScrollable(z);
                    vb9 vb9Var = l86Var.b.x;
                    if (vb9Var != null) {
                        accessibilityEvent.setItemCount(vb9Var.b());
                    }
                }
                if (l86Var.r() > 0) {
                    accessibilityEvent.setFromIndex(l86Var.K0());
                    accessibilityEvent.setToIndex(l86Var.M0());
                }
            }
        }
    }

    @Override
    public final void c(View view, x4 x4Var) {
        this.a.onInitializeAccessibilityNodeInfo(view, x4Var.a);
        if (!e()) {
            RecyclerView recyclerView = this.d;
            if (recyclerView.getLayoutManager() != null) {
                cc9 layoutManager = recyclerView.getLayoutManager();
                RecyclerView recyclerView2 = layoutManager.b;
                layoutManager.R(recyclerView2.b, recyclerView2.y0, x4Var);
            }
        }
    }

    @Override
    public final boolean d(android.view.View r3, int r4, android.os.Bundle r5) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.tc9.d(android.view.View, int, android.os.Bundle):boolean");
    }

    public final boolean e() {
        RecyclerView recyclerView = this.d;
        if (!recyclerView.d0() && !recyclerView.y0.g) {
            return false;
        }
        return true;
    }
}
