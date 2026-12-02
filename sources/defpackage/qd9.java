package defpackage;

import android.os.Bundle;
import android.view.View;
import android.view.accessibility.AccessibilityNodeInfo;
import androidx.recyclerview.widget.RecyclerView;
public final class qd9 extends r4 {
    public final byte d = 1;
    public final Object e;

    public qd9(rd9 rd9Var) {
        this.e = rd9Var;
    }

    @Override
    public final void b(android.view.View r2, android.view.accessibility.AccessibilityEvent r3) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.qd9.b(android.view.View, android.view.accessibility.AccessibilityEvent):void");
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
                rd9 rd9Var = (rd9) obj;
                boolean e = rd9Var.e();
                RecyclerView recyclerView = rd9Var.d;
                if (!e && recyclerView.getLayoutManager() != null) {
                    recyclerView.getLayoutManager().T(view, v4Var);
                    return;
                }
                return;
            default:
                AccessibilityNodeInfo accessibilityNodeInfo = v4Var.a;
                accessibilityDelegate.onInitializeAccessibilityNodeInfo(view, accessibilityNodeInfo);
                v4Var.i(goc.class.getName());
                goc gocVar = (goc) obj;
                tz7 tz7Var = gocVar.e;
                if (tz7Var != null && tz7Var.b() > 1) {
                    z = true;
                } else {
                    z = false;
                }
                accessibilityNodeInfo.setScrollable(z);
                if (gocVar.canScrollHorizontally(1)) {
                    v4Var.a(4096);
                }
                if (gocVar.canScrollHorizontally(-1)) {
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
                rd9 rd9Var = (rd9) obj;
                if (super.d(view, i, bundle)) {
                    return true;
                }
                boolean e = rd9Var.e();
                RecyclerView recyclerView = rd9Var.d;
                if (!e && recyclerView.getLayoutManager() != null) {
                    dj2 dj2Var = recyclerView.getLayoutManager().b.b;
                }
                return false;
            default:
                goc gocVar = (goc) obj;
                if (super.d(view, i, bundle)) {
                    return true;
                }
                if (i != 4096) {
                    if (i == 8192 && gocVar.canScrollHorizontally(-1)) {
                        gocVar.setCurrentItem(gocVar.f - 1);
                        return true;
                    }
                } else if (gocVar.canScrollHorizontally(1)) {
                    gocVar.setCurrentItem(gocVar.f + 1);
                    return true;
                }
                return false;
        }
    }

    public qd9(goc gocVar) {
        this.e = gocVar;
    }
}
