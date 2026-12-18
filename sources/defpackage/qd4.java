package defpackage;

import android.os.Bundle;
import android.view.View;
import android.view.accessibility.AccessibilityManager;
import android.view.accessibility.AccessibilityNodeInfo;
import java.util.WeakHashMap;
public final class qd4 extends uu6 {
    public final rd4 e;

    public qd4(rd4 rd4Var) {
        super((byte) 2);
        this.e = rd4Var;
    }

    @Override
    public final v4 Y(int i) {
        return new v4(AccessibilityNodeInfo.obtain(this.e.j(i).a));
    }

    @Override
    public final v4 Z(int i) {
        int i2;
        rd4 rd4Var = this.e;
        if (i == 2) {
            i2 = rd4Var.k;
        } else {
            i2 = rd4Var.l;
        }
        if (i2 == Integer.MIN_VALUE) {
            return null;
        }
        return Y(i2);
    }

    @Override
    public final boolean e0(int i, int i2, Bundle bundle) {
        int i3;
        int i4;
        rd4 rd4Var = this.e;
        View view = rd4Var.i;
        if (i != -1) {
            if (i2 != 1) {
                if (i2 != 2) {
                    if (i2 != 64) {
                        if (i2 != 128) {
                            return rd4Var.k(i, i2);
                        }
                        if (rd4Var.k != i) {
                            return false;
                        }
                        rd4Var.k = Integer.MIN_VALUE;
                        view.invalidate();
                        rd4Var.m(i, 65536);
                        return true;
                    }
                    AccessibilityManager accessibilityManager = rd4Var.h;
                    if (accessibilityManager.isEnabled() && accessibilityManager.isTouchExplorationEnabled() && (i4 = rd4Var.k) != i) {
                        if (i4 != Integer.MIN_VALUE) {
                            rd4Var.k = Integer.MIN_VALUE;
                            view.invalidate();
                            rd4Var.m(i4, 65536);
                        }
                        rd4Var.k = i;
                        view.invalidate();
                        rd4Var.m(i, 32768);
                        return true;
                    }
                } else if (rd4Var.l != i) {
                    return false;
                } else {
                    rd4Var.l = Integer.MIN_VALUE;
                    rd4Var.m(i, 8);
                    return true;
                }
            } else if ((view.isFocused() || view.requestFocus()) && (i3 = rd4Var.l) != i) {
                if (i3 != Integer.MIN_VALUE) {
                    rd4Var.l = Integer.MIN_VALUE;
                    rd4Var.m(i3, 8);
                }
                rd4Var.l = i;
                rd4Var.m(i, 8);
                return true;
            }
            return false;
        }
        WeakHashMap weakHashMap = c2d.a;
        return view.performAccessibilityAction(i2, bundle);
    }
}
