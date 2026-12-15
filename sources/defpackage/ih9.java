package defpackage;

import android.os.Bundle;
import android.view.View;
import android.view.accessibility.AccessibilityNodeInfo;
import androidx.recyclerview.widget.RecyclerView;
public final class ih9 extends r4 {
    public final byte d = 0;
    public final Object e;

    public ih9(jh9 jh9Var) {
        this.e = jh9Var;
    }

    @Override
    public final void b(android.view.View r2, android.view.accessibility.AccessibilityEvent r3) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ih9.b(android.view.View, android.view.accessibility.AccessibilityEvent):void");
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
                jh9 jh9Var = (jh9) obj;
                boolean e = jh9Var.e();
                RecyclerView recyclerView = jh9Var.d;
                if (!e && recyclerView.getLayoutManager() != null) {
                    recyclerView.getLayoutManager().T(view, v4Var);
                    return;
                }
                return;
            default:
                AccessibilityNodeInfo accessibilityNodeInfo = v4Var.a;
                accessibilityDelegate.onInitializeAccessibilityNodeInfo(view, accessibilityNodeInfo);
                v4Var.i(rsc.class.getName());
                rsc rscVar = (rsc) obj;
                k38 k38Var = rscVar.e;
                if (k38Var != null && k38Var.b() > 1) {
                    z = true;
                } else {
                    z = false;
                }
                accessibilityNodeInfo.setScrollable(z);
                if (rscVar.canScrollHorizontally(1)) {
                    v4Var.a(4096);
                }
                if (rscVar.canScrollHorizontally(-1)) {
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
                jh9 jh9Var = (jh9) obj;
                if (super.d(view, i, bundle)) {
                    return true;
                }
                boolean e = jh9Var.e();
                RecyclerView recyclerView = jh9Var.d;
                if (!e && recyclerView.getLayoutManager() != null) {
                    yj2 yj2Var = recyclerView.getLayoutManager().b.b;
                }
                return false;
            default:
                rsc rscVar = (rsc) obj;
                if (super.d(view, i, bundle)) {
                    return true;
                }
                if (i != 4096) {
                    if (i == 8192 && rscVar.canScrollHorizontally(-1)) {
                        rscVar.setCurrentItem(rscVar.f - 1);
                        return true;
                    }
                } else if (rscVar.canScrollHorizontally(1)) {
                    rscVar.setCurrentItem(rscVar.f + 1);
                    return true;
                }
                return false;
        }
    }

    public ih9(rsc rscVar) {
        this.e = rscVar;
    }
}
