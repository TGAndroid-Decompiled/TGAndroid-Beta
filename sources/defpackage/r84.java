package defpackage;

import android.os.Bundle;
import android.view.View;
import android.view.accessibility.AccessibilityManager;
import android.view.accessibility.AccessibilityNodeInfo;
import java.util.WeakHashMap;
public final class r84 extends xl6 {
    public final s84 f;

    public r84(s84 s84Var) {
        super((byte) 2);
        this.f = s84Var;
    }

    @Override
    public final v4 F0(int i) {
        return new v4(AccessibilityNodeInfo.obtain(this.f.j(i).a));
    }

    @Override
    public final v4 H0(int i) {
        int i2;
        s84 s84Var = this.f;
        if (i == 2) {
            i2 = s84Var.k;
        } else {
            i2 = s84Var.l;
        }
        if (i2 == Integer.MIN_VALUE) {
            return null;
        }
        return F0(i2);
    }

    @Override
    public final boolean M0(int i, int i2, Bundle bundle) {
        int i3;
        int i4;
        s84 s84Var = this.f;
        View view = s84Var.i;
        if (i != -1) {
            if (i2 != 1) {
                if (i2 != 2) {
                    if (i2 != 64) {
                        if (i2 != 128) {
                            return s84Var.k(i, i2);
                        }
                        if (s84Var.k != i) {
                            return false;
                        }
                        s84Var.k = Integer.MIN_VALUE;
                        view.invalidate();
                        s84Var.m(i, 65536);
                        return true;
                    }
                    AccessibilityManager accessibilityManager = s84Var.h;
                    if (accessibilityManager.isEnabled() && accessibilityManager.isTouchExplorationEnabled() && (i4 = s84Var.k) != i) {
                        if (i4 != Integer.MIN_VALUE) {
                            s84Var.k = Integer.MIN_VALUE;
                            view.invalidate();
                            s84Var.m(i4, 65536);
                        }
                        s84Var.k = i;
                        view.invalidate();
                        s84Var.m(i, 32768);
                        return true;
                    }
                } else if (s84Var.l != i) {
                    return false;
                } else {
                    s84Var.l = Integer.MIN_VALUE;
                    s84Var.m(i, 8);
                    return true;
                }
            } else if ((view.isFocused() || view.requestFocus()) && (i3 = s84Var.l) != i) {
                if (i3 != Integer.MIN_VALUE) {
                    s84Var.l = Integer.MIN_VALUE;
                    s84Var.m(i3, 8);
                }
                s84Var.l = i;
                s84Var.m(i, 8);
                return true;
            }
            return false;
        }
        WeakHashMap weakHashMap = pmc.a;
        return view.performAccessibilityAction(i2, bundle);
    }
}
