package defpackage;

import android.os.Bundle;
import android.view.View;
import android.view.accessibility.AccessibilityNodeInfo;
import androidx.recyclerview.widget.RecyclerView;
public final class fh9 extends r4 {
    public final byte d = 0;
    public final Object e;

    public fh9(gh9 gh9Var) {
        this.e = gh9Var;
    }

    @Override
    public final void b(android.view.View r2, android.view.accessibility.AccessibilityEvent r3) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.fh9.b(android.view.View, android.view.accessibility.AccessibilityEvent):void");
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
                gh9 gh9Var = (gh9) obj;
                boolean e = gh9Var.e();
                RecyclerView recyclerView = gh9Var.d;
                if (!e && recyclerView.getLayoutManager() != null) {
                    recyclerView.getLayoutManager().T(view, v4Var);
                    return;
                }
                return;
            default:
                AccessibilityNodeInfo accessibilityNodeInfo = v4Var.a;
                accessibilityDelegate.onInitializeAccessibilityNodeInfo(view, accessibilityNodeInfo);
                v4Var.i(nsc.class.getName());
                nsc nscVar = (nsc) obj;
                g38 g38Var = nscVar.e;
                if (g38Var != null && g38Var.b() > 1) {
                    z = true;
                } else {
                    z = false;
                }
                accessibilityNodeInfo.setScrollable(z);
                if (nscVar.canScrollHorizontally(1)) {
                    v4Var.a(4096);
                }
                if (nscVar.canScrollHorizontally(-1)) {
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
                gh9 gh9Var = (gh9) obj;
                if (super.d(view, i, bundle)) {
                    return true;
                }
                boolean e = gh9Var.e();
                RecyclerView recyclerView = gh9Var.d;
                if (!e && recyclerView.getLayoutManager() != null) {
                    yj2 yj2Var = recyclerView.getLayoutManager().b.b;
                }
                return false;
            default:
                nsc nscVar = (nsc) obj;
                if (super.d(view, i, bundle)) {
                    return true;
                }
                if (i != 4096) {
                    if (i == 8192 && nscVar.canScrollHorizontally(-1)) {
                        nscVar.setCurrentItem(nscVar.f - 1);
                        return true;
                    }
                } else if (nscVar.canScrollHorizontally(1)) {
                    nscVar.setCurrentItem(nscVar.f + 1);
                    return true;
                }
                return false;
        }
    }

    public fh9(nsc nscVar) {
        this.e = nscVar;
    }
}
