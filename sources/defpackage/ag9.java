package defpackage;

import android.os.Bundle;
import android.view.View;
import android.view.accessibility.AccessibilityNodeInfo;
import androidx.recyclerview.widget.RecyclerView;
public final class ag9 extends r4 {
    public final byte d = 0;
    public final Object e;

    public ag9(bg9 bg9Var) {
        this.e = bg9Var;
    }

    @Override
    public final void b(android.view.View r2, android.view.accessibility.AccessibilityEvent r3) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ag9.b(android.view.View, android.view.accessibility.AccessibilityEvent):void");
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
                bg9 bg9Var = (bg9) obj;
                boolean e = bg9Var.e();
                RecyclerView recyclerView = bg9Var.d;
                if (!e && recyclerView.getLayoutManager() != null) {
                    recyclerView.getLayoutManager().T(view, v4Var);
                    return;
                }
                return;
            default:
                AccessibilityNodeInfo accessibilityNodeInfo = v4Var.a;
                accessibilityDelegate.onInitializeAccessibilityNodeInfo(view, accessibilityNodeInfo);
                v4Var.i(mqc.class.getName());
                mqc mqcVar = (mqc) obj;
                b28 b28Var = mqcVar.e;
                if (b28Var != null && b28Var.b() > 1) {
                    z = true;
                } else {
                    z = false;
                }
                accessibilityNodeInfo.setScrollable(z);
                if (mqcVar.canScrollHorizontally(1)) {
                    v4Var.a(4096);
                }
                if (mqcVar.canScrollHorizontally(-1)) {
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
                bg9 bg9Var = (bg9) obj;
                if (super.d(view, i, bundle)) {
                    return true;
                }
                boolean e = bg9Var.e();
                RecyclerView recyclerView = bg9Var.d;
                if (!e && recyclerView.getLayoutManager() != null) {
                    mj2 mj2Var = recyclerView.getLayoutManager().b.b;
                }
                return false;
            default:
                mqc mqcVar = (mqc) obj;
                if (super.d(view, i, bundle)) {
                    return true;
                }
                if (i != 4096) {
                    if (i == 8192 && mqcVar.canScrollHorizontally(-1)) {
                        mqcVar.setCurrentItem(mqcVar.f - 1);
                        return true;
                    }
                } else if (mqcVar.canScrollHorizontally(1)) {
                    mqcVar.setCurrentItem(mqcVar.f + 1);
                    return true;
                }
                return false;
        }
    }

    public ag9(mqc mqcVar) {
        this.e = mqcVar;
    }
}
