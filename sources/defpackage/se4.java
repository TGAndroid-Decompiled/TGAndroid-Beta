package defpackage;

import android.os.Bundle;
import android.view.View;
import android.view.accessibility.AccessibilityManager;
import android.view.accessibility.AccessibilityNodeInfo;
import java.util.WeakHashMap;
public final class se4 extends bw6 {
    public final te4 e;

    public se4(te4 te4Var) {
        super((byte) 2);
        this.e = te4Var;
    }

    @Override
    public final v4 Y(int i) {
        return new v4(AccessibilityNodeInfo.obtain(this.e.j(i).a));
    }

    @Override
    public final v4 Z(int i) {
        int i2;
        te4 te4Var = this.e;
        if (i == 2) {
            i2 = te4Var.k;
        } else {
            i2 = te4Var.l;
        }
        if (i2 == Integer.MIN_VALUE) {
            return null;
        }
        return Y(i2);
    }

    @Override
    public final boolean c0(int i, int i2, Bundle bundle) {
        int i3;
        int i4;
        te4 te4Var = this.e;
        View view = te4Var.i;
        if (i != -1) {
            if (i2 != 1) {
                if (i2 != 2) {
                    if (i2 != 64) {
                        if (i2 != 128) {
                            return te4Var.k(i, i2);
                        }
                        if (te4Var.k != i) {
                            return false;
                        }
                        te4Var.k = Integer.MIN_VALUE;
                        view.invalidate();
                        te4Var.m(i, 65536);
                        return true;
                    }
                    AccessibilityManager accessibilityManager = te4Var.h;
                    if (accessibilityManager.isEnabled() && accessibilityManager.isTouchExplorationEnabled() && (i4 = te4Var.k) != i) {
                        if (i4 != Integer.MIN_VALUE) {
                            te4Var.k = Integer.MIN_VALUE;
                            view.invalidate();
                            te4Var.m(i4, 65536);
                        }
                        te4Var.k = i;
                        view.invalidate();
                        te4Var.m(i, 32768);
                        return true;
                    }
                } else if (te4Var.l != i) {
                    return false;
                } else {
                    te4Var.l = Integer.MIN_VALUE;
                    te4Var.m(i, 8);
                    return true;
                }
            } else if ((view.isFocused() || view.requestFocus()) && (i3 = te4Var.l) != i) {
                if (i3 != Integer.MIN_VALUE) {
                    te4Var.l = Integer.MIN_VALUE;
                    te4Var.m(i3, 8);
                }
                te4Var.l = i;
                te4Var.m(i, 8);
                return true;
            }
            return false;
        }
        WeakHashMap weakHashMap = b3d.a;
        return view.performAccessibilityAction(i2, bundle);
    }
}
