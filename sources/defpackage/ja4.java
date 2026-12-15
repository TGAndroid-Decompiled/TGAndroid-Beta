package defpackage;

import android.os.Bundle;
import android.view.View;
import android.view.accessibility.AccessibilityManager;
import android.view.accessibility.AccessibilityNodeInfo;
import java.util.WeakHashMap;
public final class ja4 extends xi9 {
    public final ka4 e;

    public ja4(ka4 ka4Var) {
        super((byte) 3);
        this.e = ka4Var;
    }

    @Override
    public final v4 H(int i) {
        return new v4(AccessibilityNodeInfo.obtain(this.e.j(i).a));
    }

    @Override
    public final v4 N(int i) {
        int i2;
        ka4 ka4Var = this.e;
        if (i == 2) {
            i2 = ka4Var.k;
        } else {
            i2 = ka4Var.l;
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
        ka4 ka4Var = this.e;
        View view = ka4Var.i;
        if (i != -1) {
            if (i2 != 1) {
                if (i2 != 2) {
                    if (i2 != 64) {
                        if (i2 != 128) {
                            return ka4Var.k(i, i2);
                        }
                        if (ka4Var.k != i) {
                            return false;
                        }
                        ka4Var.k = Integer.MIN_VALUE;
                        view.invalidate();
                        ka4Var.m(i, 65536);
                        return true;
                    }
                    AccessibilityManager accessibilityManager = ka4Var.h;
                    if (accessibilityManager.isEnabled() && accessibilityManager.isTouchExplorationEnabled() && (i4 = ka4Var.k) != i) {
                        if (i4 != Integer.MIN_VALUE) {
                            ka4Var.k = Integer.MIN_VALUE;
                            view.invalidate();
                            ka4Var.m(i4, 65536);
                        }
                        ka4Var.k = i;
                        view.invalidate();
                        ka4Var.m(i, 32768);
                        return true;
                    }
                } else if (ka4Var.l != i) {
                    return false;
                } else {
                    ka4Var.l = Integer.MIN_VALUE;
                    ka4Var.m(i, 8);
                    return true;
                }
            } else if ((view.isFocused() || view.requestFocus()) && (i3 = ka4Var.l) != i) {
                if (i3 != Integer.MIN_VALUE) {
                    ka4Var.l = Integer.MIN_VALUE;
                    ka4Var.m(i3, 8);
                }
                ka4Var.l = i;
                ka4Var.m(i, 8);
                return true;
            }
            return false;
        }
        WeakHashMap weakHashMap = rrc.a;
        return view.performAccessibilityAction(i2, bundle);
    }
}
