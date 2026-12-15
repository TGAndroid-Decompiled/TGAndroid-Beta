package defpackage;

import android.os.Bundle;
import android.view.View;
import android.view.accessibility.AccessibilityManager;
import android.view.accessibility.AccessibilityNodeInfo;
import java.util.WeakHashMap;
public final class ka4 extends yi9 {
    public final la4 e;

    public ka4(la4 la4Var) {
        super((byte) 3);
        this.e = la4Var;
    }

    @Override
    public final v4 H(int i) {
        return new v4(AccessibilityNodeInfo.obtain(this.e.j(i).a));
    }

    @Override
    public final v4 N(int i) {
        int i2;
        la4 la4Var = this.e;
        if (i == 2) {
            i2 = la4Var.k;
        } else {
            i2 = la4Var.l;
        }
        if (i2 == Integer.MIN_VALUE) {
            return null;
        }
        return H(i2);
    }

    @Override
    public final boolean Q(int i, int i2, Bundle bundle) {
        int i3;
        int i4;
        la4 la4Var = this.e;
        View view = la4Var.i;
        if (i != -1) {
            if (i2 != 1) {
                if (i2 != 2) {
                    if (i2 != 64) {
                        if (i2 != 128) {
                            return la4Var.k(i, i2);
                        }
                        if (la4Var.k != i) {
                            return false;
                        }
                        la4Var.k = Integer.MIN_VALUE;
                        view.invalidate();
                        la4Var.m(i, 65536);
                        return true;
                    }
                    AccessibilityManager accessibilityManager = la4Var.h;
                    if (accessibilityManager.isEnabled() && accessibilityManager.isTouchExplorationEnabled() && (i4 = la4Var.k) != i) {
                        if (i4 != Integer.MIN_VALUE) {
                            la4Var.k = Integer.MIN_VALUE;
                            view.invalidate();
                            la4Var.m(i4, 65536);
                        }
                        la4Var.k = i;
                        view.invalidate();
                        la4Var.m(i, 32768);
                        return true;
                    }
                } else if (la4Var.l != i) {
                    return false;
                } else {
                    la4Var.l = Integer.MIN_VALUE;
                    la4Var.m(i, 8);
                    return true;
                }
            } else if ((view.isFocused() || view.requestFocus()) && (i3 = la4Var.l) != i) {
                if (i3 != Integer.MIN_VALUE) {
                    la4Var.l = Integer.MIN_VALUE;
                    la4Var.m(i3, 8);
                }
                la4Var.l = i;
                la4Var.m(i, 8);
                return true;
            }
            return false;
        }
        WeakHashMap weakHashMap = trc.a;
        return view.performAccessibilityAction(i2, bundle);
    }
}
