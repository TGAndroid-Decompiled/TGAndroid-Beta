package defpackage;

import android.os.Bundle;
import android.view.View;
import android.view.accessibility.AccessibilityNodeInfo;
import androidx.recyclerview.widget.RecyclerView;
public final class di9 extends r4 {
    public final byte d = 1;
    public final Object e;

    public di9(ei9 ei9Var) {
        this.e = ei9Var;
    }

    @Override
    public final void b(android.view.View r2, android.view.accessibility.AccessibilityEvent r3) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.di9.b(android.view.View, android.view.accessibility.AccessibilityEvent):void");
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
                ei9 ei9Var = (ei9) obj;
                boolean e = ei9Var.e();
                RecyclerView recyclerView = ei9Var.d;
                if (!e && recyclerView.getLayoutManager() != null) {
                    recyclerView.getLayoutManager().T(view, v4Var);
                    return;
                }
                return;
            default:
                AccessibilityNodeInfo accessibilityNodeInfo = v4Var.a;
                accessibilityDelegate.onInitializeAccessibilityNodeInfo(view, accessibilityNodeInfo);
                v4Var.i(ajf.class.getName());
                ajf ajfVar = (ajf) obj;
                i58 i58Var = ajfVar.e;
                if (i58Var != null && i58Var.b() > 1) {
                    z = true;
                } else {
                    z = false;
                }
                accessibilityNodeInfo.setScrollable(z);
                if (ajfVar.canScrollHorizontally(1)) {
                    v4Var.a(4096);
                }
                if (ajfVar.canScrollHorizontally(-1)) {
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
                ei9 ei9Var = (ei9) obj;
                if (super.d(view, i, bundle)) {
                    return true;
                }
                boolean e = ei9Var.e();
                RecyclerView recyclerView = ei9Var.d;
                if (!e && recyclerView.getLayoutManager() != null) {
                    jj2 jj2Var = recyclerView.getLayoutManager().b.b;
                }
                return false;
            default:
                ajf ajfVar = (ajf) obj;
                if (super.d(view, i, bundle)) {
                    return true;
                }
                if (i != 4096) {
                    if (i == 8192 && ajfVar.canScrollHorizontally(-1)) {
                        ajfVar.setCurrentItem(ajfVar.f - 1);
                        return true;
                    }
                } else if (ajfVar.canScrollHorizontally(1)) {
                    ajfVar.setCurrentItem(ajfVar.f + 1);
                    return true;
                }
                return false;
        }
    }

    public di9(ajf ajfVar) {
        this.e = ajfVar;
    }
}
