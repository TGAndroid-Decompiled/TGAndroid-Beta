package defpackage;

import android.os.Bundle;
import android.view.View;
import android.view.accessibility.AccessibilityManager;
import android.view.accessibility.AccessibilityNodeInfo;
import java.util.WeakHashMap;
public final class ue4 extends ew6 {
    public final ve4 e;

    public ue4(ve4 ve4Var) {
        super((byte) 2);
        this.e = ve4Var;
    }

    @Override
    public final v4 Y(int i) {
        return new v4(AccessibilityNodeInfo.obtain(this.e.j(i).a));
    }

    @Override
    public final v4 Z(int i) {
        int i2;
        ve4 ve4Var = this.e;
        if (i == 2) {
            i2 = ve4Var.k;
        } else {
            i2 = ve4Var.l;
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
        ve4 ve4Var = this.e;
        View view = ve4Var.i;
        if (i != -1) {
            if (i2 != 1) {
                if (i2 != 2) {
                    if (i2 != 64) {
                        if (i2 != 128) {
                            return ve4Var.k(i, i2);
                        }
                        if (ve4Var.k != i) {
                            return false;
                        }
                        ve4Var.k = Integer.MIN_VALUE;
                        view.invalidate();
                        ve4Var.m(i, 65536);
                        return true;
                    }
                    AccessibilityManager accessibilityManager = ve4Var.h;
                    if (accessibilityManager.isEnabled() && accessibilityManager.isTouchExplorationEnabled() && (i4 = ve4Var.k) != i) {
                        if (i4 != Integer.MIN_VALUE) {
                            ve4Var.k = Integer.MIN_VALUE;
                            view.invalidate();
                            ve4Var.m(i4, 65536);
                        }
                        ve4Var.k = i;
                        view.invalidate();
                        ve4Var.m(i, 32768);
                        return true;
                    }
                } else if (ve4Var.l != i) {
                    return false;
                } else {
                    ve4Var.l = Integer.MIN_VALUE;
                    ve4Var.m(i, 8);
                    return true;
                }
            } else if ((view.isFocused() || view.requestFocus()) && (i3 = ve4Var.l) != i) {
                if (i3 != Integer.MIN_VALUE) {
                    ve4Var.l = Integer.MIN_VALUE;
                    ve4Var.m(i3, 8);
                }
                ve4Var.l = i;
                ve4Var.m(i, 8);
                return true;
            }
            return false;
        }
        WeakHashMap weakHashMap = m4d.a;
        return view.performAccessibilityAction(i2, bundle);
    }
}
