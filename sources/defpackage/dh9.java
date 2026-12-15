package defpackage;

import android.view.View;
import android.view.accessibility.AccessibilityEvent;
import androidx.recyclerview.widget.RecyclerView;
public final class dh9 extends r4 {
    public final RecyclerView d;
    public final ch9 e = new ch9(this);

    public dh9(RecyclerView recyclerView) {
        this.d = recyclerView;
    }

    @Override
    public final void b(View view, AccessibilityEvent accessibilityEvent) {
        super.b(view, accessibilityEvent);
        if ((view instanceof RecyclerView) && !e()) {
            RecyclerView recyclerView = (RecyclerView) view;
            if (recyclerView.getLayoutManager() != null) {
                lb6 lb6Var = (lb6) recyclerView.getLayoutManager();
                RecyclerView recyclerView2 = lb6Var.b;
                yj2 yj2Var = recyclerView2.b;
                if (accessibilityEvent != null) {
                    boolean z = true;
                    if (!recyclerView2.canScrollVertically(1) && !lb6Var.b.canScrollVertically(-1) && !lb6Var.b.canScrollHorizontally(-1) && !lb6Var.b.canScrollHorizontally(1)) {
                        z = false;
                    }
                    accessibilityEvent.setScrollable(z);
                    fg9 fg9Var = lb6Var.b.x;
                    if (fg9Var != null) {
                        accessibilityEvent.setItemCount(fg9Var.b());
                    }
                }
                if (lb6Var.r() > 0) {
                    accessibilityEvent.setFromIndex(lb6Var.K0());
                    accessibilityEvent.setToIndex(lb6Var.M0());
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
                mg9 layoutManager = recyclerView.getLayoutManager();
                RecyclerView recyclerView2 = layoutManager.b;
                layoutManager.R(recyclerView2.b, recyclerView2.v0, v4Var);
            }
        }
    }

    @Override
    public final boolean d(android.view.View r3, int r4, android.os.Bundle r5) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.dh9.d(android.view.View, int, android.os.Bundle):boolean");
    }

    public final boolean e() {
        RecyclerView recyclerView = this.d;
        if (!recyclerView.c0() && !recyclerView.v0.g) {
            return false;
        }
        return true;
    }
}
