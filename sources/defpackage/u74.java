package defpackage;

import android.os.Bundle;
import android.view.View;
import android.view.accessibility.AccessibilityManager;
import android.view.accessibility.AccessibilityNodeInfo;
import java.util.WeakHashMap;
public final class u74 extends wj6 {
    public final v74 f;

    public u74(v74 v74Var) {
        super((byte) 2);
        this.f = v74Var;
    }

    @Override
    public final boolean E(int i, int i2, Bundle bundle) {
        int i3;
        int i4;
        v74 v74Var = this.f;
        View view = v74Var.i;
        if (i != -1) {
            if (i2 != 1) {
                if (i2 != 2) {
                    if (i2 != 64) {
                        if (i2 != 128) {
                            return v74Var.k(i, i2);
                        }
                        if (v74Var.k != i) {
                            return false;
                        }
                        v74Var.k = Integer.MIN_VALUE;
                        view.invalidate();
                        v74Var.m(i, 65536);
                        return true;
                    }
                    AccessibilityManager accessibilityManager = v74Var.h;
                    if (accessibilityManager.isEnabled() && accessibilityManager.isTouchExplorationEnabled() && (i4 = v74Var.k) != i) {
                        if (i4 != Integer.MIN_VALUE) {
                            v74Var.k = Integer.MIN_VALUE;
                            view.invalidate();
                            v74Var.m(i4, 65536);
                        }
                        v74Var.k = i;
                        view.invalidate();
                        v74Var.m(i, 32768);
                        return true;
                    }
                } else if (v74Var.l != i) {
                    return false;
                } else {
                    v74Var.l = Integer.MIN_VALUE;
                    v74Var.m(i, 8);
                    return true;
                }
            } else if ((view.isFocused() || view.requestFocus()) && (i3 = v74Var.l) != i) {
                if (i3 != Integer.MIN_VALUE) {
                    v74Var.l = Integer.MIN_VALUE;
                    v74Var.m(i3, 8);
                }
                v74Var.l = i;
                v74Var.m(i, 8);
                return true;
            }
            return false;
        }
        WeakHashMap weakHashMap = zjc.a;
        return view.performAccessibilityAction(i2, bundle);
    }

    @Override
    public final v4 m(int i) {
        return new v4(AccessibilityNodeInfo.obtain(this.f.j(i).a));
    }

    @Override
    public final v4 p(int i) {
        int i2;
        v74 v74Var = this.f;
        if (i == 2) {
            i2 = v74Var.k;
        } else {
            i2 = v74Var.l;
        }
        if (i2 == Integer.MIN_VALUE) {
            return null;
        }
        return m(i2);
    }
}
