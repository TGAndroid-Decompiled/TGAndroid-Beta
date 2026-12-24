package defpackage;

import android.os.Bundle;
import android.view.View;
import android.view.accessibility.AccessibilityManager;
import android.view.accessibility.AccessibilityNodeInfo;
import java.util.WeakHashMap;
public final class ha4 extends cq6 {
    public final ia4 f;

    public ha4(ia4 ia4Var) {
        super((byte) 2);
        this.f = ia4Var;
    }

    @Override
    public final v4 M(int i) {
        return new v4(AccessibilityNodeInfo.obtain(this.f.j(i).a));
    }

    @Override
    public final v4 O(int i) {
        int i2;
        ia4 ia4Var = this.f;
        if (i == 2) {
            i2 = ia4Var.k;
        } else {
            i2 = ia4Var.l;
        }
        if (i2 == Integer.MIN_VALUE) {
            return null;
        }
        return M(i2);
    }

    @Override
    public final boolean S(int i, int i2, Bundle bundle) {
        int i3;
        int i4;
        ia4 ia4Var = this.f;
        View view = ia4Var.i;
        if (i != -1) {
            if (i2 != 1) {
                if (i2 != 2) {
                    if (i2 != 64) {
                        if (i2 != 128) {
                            return ia4Var.k(i, i2);
                        }
                        if (ia4Var.k != i) {
                            return false;
                        }
                        ia4Var.k = Integer.MIN_VALUE;
                        view.invalidate();
                        ia4Var.m(i, 65536);
                        return true;
                    }
                    AccessibilityManager accessibilityManager = ia4Var.h;
                    if (accessibilityManager.isEnabled() && accessibilityManager.isTouchExplorationEnabled() && (i4 = ia4Var.k) != i) {
                        if (i4 != Integer.MIN_VALUE) {
                            ia4Var.k = Integer.MIN_VALUE;
                            view.invalidate();
                            ia4Var.m(i4, 65536);
                        }
                        ia4Var.k = i;
                        view.invalidate();
                        ia4Var.m(i, 32768);
                        return true;
                    }
                } else if (ia4Var.l != i) {
                    return false;
                } else {
                    ia4Var.l = Integer.MIN_VALUE;
                    ia4Var.m(i, 8);
                    return true;
                }
            } else if ((view.isFocused() || view.requestFocus()) && (i3 = ia4Var.l) != i) {
                if (i3 != Integer.MIN_VALUE) {
                    ia4Var.l = Integer.MIN_VALUE;
                    ia4Var.m(i3, 8);
                }
                ia4Var.l = i;
                ia4Var.m(i, 8);
                return true;
            }
            return false;
        }
        WeakHashMap weakHashMap = cvc.a;
        return view.performAccessibilityAction(i2, bundle);
    }
}
