package defpackage;

import android.os.Bundle;
import android.view.View;
import android.view.accessibility.AccessibilityNodeInfo;
import androidx.recyclerview.widget.RecyclerView;
public final class jg9 extends r4 {
    public final byte d = 0;
    public final Object e;

    public jg9(kg9 kg9Var) {
        this.e = kg9Var;
    }

    @Override
    public final void b(android.view.View r2, android.view.accessibility.AccessibilityEvent r3) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.jg9.b(android.view.View, android.view.accessibility.AccessibilityEvent):void");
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
                kg9 kg9Var = (kg9) obj;
                boolean e = kg9Var.e();
                RecyclerView recyclerView = kg9Var.d;
                if (!e && recyclerView.getLayoutManager() != null) {
                    recyclerView.getLayoutManager().T(view, v4Var);
                    return;
                }
                return;
            default:
                AccessibilityNodeInfo accessibilityNodeInfo = v4Var.a;
                accessibilityDelegate.onInitializeAccessibilityNodeInfo(view, accessibilityNodeInfo);
                v4Var.i(wqc.class.getName());
                wqc wqcVar = (wqc) obj;
                m28 m28Var = wqcVar.e;
                if (m28Var != null && m28Var.b() > 1) {
                    z = true;
                } else {
                    z = false;
                }
                accessibilityNodeInfo.setScrollable(z);
                if (wqcVar.canScrollHorizontally(1)) {
                    v4Var.a(4096);
                }
                if (wqcVar.canScrollHorizontally(-1)) {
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
                kg9 kg9Var = (kg9) obj;
                if (super.d(view, i, bundle)) {
                    return true;
                }
                boolean e = kg9Var.e();
                RecyclerView recyclerView = kg9Var.d;
                if (!e && recyclerView.getLayoutManager() != null) {
                    mj2 mj2Var = recyclerView.getLayoutManager().b.b;
                }
                return false;
            default:
                wqc wqcVar = (wqc) obj;
                if (super.d(view, i, bundle)) {
                    return true;
                }
                if (i != 4096) {
                    if (i == 8192 && wqcVar.canScrollHorizontally(-1)) {
                        wqcVar.setCurrentItem(wqcVar.f - 1);
                        return true;
                    }
                } else if (wqcVar.canScrollHorizontally(1)) {
                    wqcVar.setCurrentItem(wqcVar.f + 1);
                    return true;
                }
                return false;
        }
    }

    public jg9(wqc wqcVar) {
        this.e = wqcVar;
    }
}
