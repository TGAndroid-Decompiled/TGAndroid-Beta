package defpackage;

import android.os.Bundle;
import android.view.View;
import android.view.accessibility.AccessibilityManager;
import android.view.accessibility.AccessibilityNodeInfo;
import java.util.WeakHashMap;
public final class o84 extends rk6 {
    public final p84 f;

    public o84(p84 p84Var) {
        super((byte) 2);
        this.f = p84Var;
    }

    @Override
    public final boolean D(int i, int i2, Bundle bundle) {
        int i3;
        int i4;
        p84 p84Var = this.f;
        View view = p84Var.i;
        if (i != -1) {
            if (i2 != 1) {
                if (i2 != 2) {
                    if (i2 != 64) {
                        if (i2 != 128) {
                            return p84Var.k(i, i2);
                        }
                        if (p84Var.k != i) {
                            return false;
                        }
                        p84Var.k = Integer.MIN_VALUE;
                        view.invalidate();
                        p84Var.m(i, 65536);
                        return true;
                    }
                    AccessibilityManager accessibilityManager = p84Var.h;
                    if (accessibilityManager.isEnabled() && accessibilityManager.isTouchExplorationEnabled() && (i4 = p84Var.k) != i) {
                        if (i4 != Integer.MIN_VALUE) {
                            p84Var.k = Integer.MIN_VALUE;
                            view.invalidate();
                            p84Var.m(i4, 65536);
                        }
                        p84Var.k = i;
                        view.invalidate();
                        p84Var.m(i, 32768);
                        return true;
                    }
                } else if (p84Var.l != i) {
                    return false;
                } else {
                    p84Var.l = Integer.MIN_VALUE;
                    p84Var.m(i, 8);
                    return true;
                }
            } else if ((view.isFocused() || view.requestFocus()) && (i3 = p84Var.l) != i) {
                if (i3 != Integer.MIN_VALUE) {
                    p84Var.l = Integer.MIN_VALUE;
                    p84Var.m(i3, 8);
                }
                p84Var.l = i;
                p84Var.m(i, 8);
                return true;
            }
            return false;
        }
        WeakHashMap weakHashMap = lkc.a;
        return view.performAccessibilityAction(i2, bundle);
    }

    @Override
    public final v4 k(int i) {
        return new v4(AccessibilityNodeInfo.obtain(this.f.j(i).a));
    }

    @Override
    public final v4 l(int i) {
        int i2;
        p84 p84Var = this.f;
        if (i == 2) {
            i2 = p84Var.k;
        } else {
            i2 = p84Var.l;
        }
        if (i2 == Integer.MIN_VALUE) {
            return null;
        }
        return k(i2);
    }
}
