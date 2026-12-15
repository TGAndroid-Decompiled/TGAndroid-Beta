package defpackage;

import android.os.Bundle;
import android.view.View;
import android.view.accessibility.AccessibilityNodeInfo;
import androidx.recyclerview.widget.RecyclerView;
public final class ch9 extends r4 {
    public final byte d = 0;
    public final Object e;

    public ch9(dh9 dh9Var) {
        this.e = dh9Var;
    }

    @Override
    public final void b(android.view.View r2, android.view.accessibility.AccessibilityEvent r3) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ch9.b(android.view.View, android.view.accessibility.AccessibilityEvent):void");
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
                dh9 dh9Var = (dh9) obj;
                boolean e = dh9Var.e();
                RecyclerView recyclerView = dh9Var.d;
                if (!e && recyclerView.getLayoutManager() != null) {
                    recyclerView.getLayoutManager().T(view, v4Var);
                    return;
                }
                return;
            default:
                AccessibilityNodeInfo accessibilityNodeInfo = v4Var.a;
                accessibilityDelegate.onInitializeAccessibilityNodeInfo(view, accessibilityNodeInfo);
                v4Var.i(fsc.class.getName());
                fsc fscVar = (fsc) obj;
                c38 c38Var = fscVar.e;
                if (c38Var != null && c38Var.b() > 1) {
                    z = true;
                } else {
                    z = false;
                }
                accessibilityNodeInfo.setScrollable(z);
                if (fscVar.canScrollHorizontally(1)) {
                    v4Var.a(4096);
                }
                if (fscVar.canScrollHorizontally(-1)) {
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
                dh9 dh9Var = (dh9) obj;
                if (super.d(view, i, bundle)) {
                    return true;
                }
                boolean e = dh9Var.e();
                RecyclerView recyclerView = dh9Var.d;
                if (!e && recyclerView.getLayoutManager() != null) {
                    yj2 yj2Var = recyclerView.getLayoutManager().b.b;
                }
                return false;
            default:
                fsc fscVar = (fsc) obj;
                if (super.d(view, i, bundle)) {
                    return true;
                }
                if (i != 4096) {
                    if (i == 8192 && fscVar.canScrollHorizontally(-1)) {
                        fscVar.setCurrentItem(fscVar.f - 1);
                        return true;
                    }
                } else if (fscVar.canScrollHorizontally(1)) {
                    fscVar.setCurrentItem(fscVar.f + 1);
                    return true;
                }
                return false;
        }
    }

    public ch9(fsc fscVar) {
        this.e = fscVar;
    }
}
