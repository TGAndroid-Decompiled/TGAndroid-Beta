package defpackage;

import android.os.Bundle;
import android.view.View;
import android.view.accessibility.AccessibilityManager;
import android.view.accessibility.AccessibilityNodeInfo;
import java.util.WeakHashMap;
public final class t94 extends no6 {
    public final u94 e;

    public t94(u94 u94Var) {
        super((byte) 2);
        this.e = u94Var;
    }

    @Override
    public final v4 N0(int i) {
        return new v4(AccessibilityNodeInfo.obtain(this.e.j(i).a));
    }

    @Override
    public final v4 O0(int i) {
        int i2;
        u94 u94Var = this.e;
        if (i == 2) {
            i2 = u94Var.k;
        } else {
            i2 = u94Var.l;
        }
        if (i2 == Integer.MIN_VALUE) {
            return null;
        }
        return N0(i2);
    }

    @Override
    public final boolean S0(int i, int i2, Bundle bundle) {
        int i3;
        int i4;
        u94 u94Var = this.e;
        View view = u94Var.i;
        if (i != -1) {
            if (i2 != 1) {
                if (i2 != 2) {
                    if (i2 != 64) {
                        if (i2 != 128) {
                            return u94Var.k(i, i2);
                        }
                        if (u94Var.k != i) {
                            return false;
                        }
                        u94Var.k = Integer.MIN_VALUE;
                        view.invalidate();
                        u94Var.m(i, 65536);
                        return true;
                    }
                    AccessibilityManager accessibilityManager = u94Var.h;
                    if (accessibilityManager.isEnabled() && accessibilityManager.isTouchExplorationEnabled() && (i4 = u94Var.k) != i) {
                        if (i4 != Integer.MIN_VALUE) {
                            u94Var.k = Integer.MIN_VALUE;
                            view.invalidate();
                            u94Var.m(i4, 65536);
                        }
                        u94Var.k = i;
                        view.invalidate();
                        u94Var.m(i, 32768);
                        return true;
                    }
                } else if (u94Var.l != i) {
                    return false;
                } else {
                    u94Var.l = Integer.MIN_VALUE;
                    u94Var.m(i, 8);
                    return true;
                }
            } else if ((view.isFocused() || view.requestFocus()) && (i3 = u94Var.l) != i) {
                if (i3 != Integer.MIN_VALUE) {
                    u94Var.l = Integer.MIN_VALUE;
                    u94Var.m(i3, 8);
                }
                u94Var.l = i;
                u94Var.m(i, 8);
                return true;
            }
            return false;
        }
        WeakHashMap weakHashMap = qpc.a;
        return view.performAccessibilityAction(i2, bundle);
    }
}
