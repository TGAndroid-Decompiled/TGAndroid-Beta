package defpackage;

import android.os.Bundle;
import android.view.View;
import android.view.accessibility.AccessibilityManager;
import android.view.accessibility.AccessibilityNodeInfo;
import java.util.WeakHashMap;
public final class m94 extends ng9 {
    public final n94 f;

    public m94(n94 n94Var) {
        super((byte) 3);
        this.f = n94Var;
    }

    @Override
    public final v4 G0(int i) {
        int i2;
        n94 n94Var = this.f;
        if (i == 2) {
            i2 = n94Var.k;
        } else {
            i2 = n94Var.l;
        }
        if (i2 == Integer.MIN_VALUE) {
            return null;
        }
        return x0(i2);
    }

    @Override
    public final boolean L0(int i, int i2, Bundle bundle) {
        int i3;
        int i4;
        n94 n94Var = this.f;
        View view = n94Var.i;
        if (i != -1) {
            if (i2 != 1) {
                if (i2 != 2) {
                    if (i2 != 64) {
                        if (i2 != 128) {
                            return n94Var.k(i, i2);
                        }
                        if (n94Var.k != i) {
                            return false;
                        }
                        n94Var.k = Integer.MIN_VALUE;
                        view.invalidate();
                        n94Var.m(i, 65536);
                        return true;
                    }
                    AccessibilityManager accessibilityManager = n94Var.h;
                    if (accessibilityManager.isEnabled() && accessibilityManager.isTouchExplorationEnabled() && (i4 = n94Var.k) != i) {
                        if (i4 != Integer.MIN_VALUE) {
                            n94Var.k = Integer.MIN_VALUE;
                            view.invalidate();
                            n94Var.m(i4, 65536);
                        }
                        n94Var.k = i;
                        view.invalidate();
                        n94Var.m(i, 32768);
                        return true;
                    }
                } else if (n94Var.l != i) {
                    return false;
                } else {
                    n94Var.l = Integer.MIN_VALUE;
                    n94Var.m(i, 8);
                    return true;
                }
            } else if ((view.isFocused() || view.requestFocus()) && (i3 = n94Var.l) != i) {
                if (i3 != Integer.MIN_VALUE) {
                    n94Var.l = Integer.MIN_VALUE;
                    n94Var.m(i3, 8);
                }
                n94Var.l = i;
                n94Var.m(i, 8);
                return true;
            }
            return false;
        }
        WeakHashMap weakHashMap = zoc.a;
        return view.performAccessibilityAction(i2, bundle);
    }

    @Override
    public final v4 x0(int i) {
        return new v4(AccessibilityNodeInfo.obtain(this.f.j(i).a));
    }
}
