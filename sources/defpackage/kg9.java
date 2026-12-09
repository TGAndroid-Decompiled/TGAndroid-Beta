package defpackage;

import android.view.View;
import android.view.accessibility.AccessibilityEvent;
import androidx.recyclerview.widget.RecyclerView;
public final class kg9 extends r4 {
    public final RecyclerView d;
    public final jg9 e = new jg9(this);

    public kg9(RecyclerView recyclerView) {
        this.d = recyclerView;
    }

    @Override
    public final void b(View view, AccessibilityEvent accessibilityEvent) {
        super.b(view, accessibilityEvent);
        if ((view instanceof RecyclerView) && !e()) {
            RecyclerView recyclerView = (RecyclerView) view;
            if (recyclerView.getLayoutManager() != null) {
                ra6 ra6Var = (ra6) recyclerView.getLayoutManager();
                RecyclerView recyclerView2 = ra6Var.b;
                mj2 mj2Var = recyclerView2.b;
                if (accessibilityEvent != null) {
                    boolean z = true;
                    if (!recyclerView2.canScrollVertically(1) && !ra6Var.b.canScrollVertically(-1) && !ra6Var.b.canScrollHorizontally(-1) && !ra6Var.b.canScrollHorizontally(1)) {
                        z = false;
                    }
                    accessibilityEvent.setScrollable(z);
                    mf9 mf9Var = ra6Var.b.x;
                    if (mf9Var != null) {
                        accessibilityEvent.setItemCount(mf9Var.b());
                    }
                }
                if (ra6Var.r() > 0) {
                    accessibilityEvent.setFromIndex(ra6Var.K0());
                    accessibilityEvent.setToIndex(ra6Var.M0());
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
                tf9 layoutManager = recyclerView.getLayoutManager();
                RecyclerView recyclerView2 = layoutManager.b;
                layoutManager.R(recyclerView2.b, recyclerView2.v0, v4Var);
            }
        }
    }

    @Override
    public final boolean d(android.view.View r3, int r4, android.os.Bundle r5) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.kg9.d(android.view.View, int, android.os.Bundle):boolean");
    }

    public final boolean e() {
        RecyclerView recyclerView = this.d;
        if (!recyclerView.b0() && !recyclerView.v0.g) {
            return false;
        }
        return true;
    }
}
