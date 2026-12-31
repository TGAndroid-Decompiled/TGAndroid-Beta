package defpackage;

import android.graphics.Rect;
import android.os.Build;
import android.os.Bundle;
import android.text.StaticLayout;
import android.view.View;
import android.view.ViewParent;
import android.view.accessibility.AccessibilityEvent;
import android.view.accessibility.AccessibilityManager;
import android.view.accessibility.AccessibilityNodeInfo;
import android.view.accessibility.AccessibilityNodeProvider;
import android.widget.Button;
public abstract class o4 extends AccessibilityNodeProvider {
    public final q4 a;
    public final AccessibilityManager d;
    public final Rect c = new Rect();
    public int e = -1;
    public final byte b = 2;

    public o4(q4 q4Var) {
        this.a = q4Var;
        this.d = (AccessibilityManager) q4Var.getContext().getSystemService(AccessibilityManager.class);
    }

    public final void a(int i) {
        View view;
        ViewParent parent;
        if (this.d.isTouchExplorationEnabled() && (parent = (view = this.a).getParent()) != null) {
            AccessibilityEvent obtain = AccessibilityEvent.obtain(32768);
            obtain.setPackageName(view.getContext().getPackageName());
            obtain.setSource(view, i);
            parent.requestSendAccessibilityEvent(view, obtain);
        }
    }

    @Override
    public final AccessibilityNodeInfo createAccessibilityNodeInfo(int i) {
        StaticLayout staticLayout;
        CharSequence text;
        q4 q4Var = this.a;
        if (i == -1) {
            AccessibilityNodeInfo obtain = AccessibilityNodeInfo.obtain(q4Var);
            obtain.setPackageName(q4Var.getContext().getPackageName());
            for (int i2 = 0; i2 < this.b; i2++) {
                obtain.addChild(q4Var, i2);
            }
            return obtain;
        }
        AccessibilityNodeInfo obtain2 = AccessibilityNodeInfo.obtain(q4Var, i);
        obtain2.setPackageName(q4Var.getContext().getPackageName());
        obtain2.addAction(AccessibilityNodeInfo.AccessibilityAction.ACTION_CLICK);
        n4 n4Var = (n4) this;
        q4 q4Var2 = n4Var.g;
        if (i == 0) {
            if (q4Var2.V) {
                StaticLayout staticLayout2 = q4Var2.h;
                if (staticLayout2 != null) {
                    text = staticLayout2.getText();
                }
                text = null;
            } else {
                StaticLayout staticLayout3 = q4Var2.e;
                if (staticLayout3 != null) {
                    text = staticLayout3.getText();
                }
                text = null;
            }
        } else {
            if (i == 1 && (staticLayout = q4Var2.f) != null) {
                text = staticLayout.getText();
            }
            text = null;
        }
        obtain2.setText(text);
        obtain2.setClassName(Button.class.getName());
        if (Build.VERSION.SDK_INT >= 24) {
            obtain2.setImportantForAccessibility(true);
        }
        obtain2.setVisibleToUser(true);
        obtain2.setClickable(true);
        obtain2.setEnabled(true);
        obtain2.setParent(q4Var);
        Rect rect = this.c;
        if (i == 0) {
            rect.set(q4Var2.Q);
        } else if (i == 1) {
            rect.set(q4Var2.R);
        } else {
            rect.setEmpty();
        }
        int[] iArr = n4Var.f;
        q4Var2.getLocationOnScreen(iArr);
        rect.offset(iArr[0], iArr[1]);
        obtain2.setBoundsInScreen(rect);
        return obtain2;
    }

    @Override
    public final boolean performAction(int i, int i2, Bundle bundle) {
        if (i == -1) {
            return this.a.performAccessibilityAction(i2, bundle);
        }
        if (i2 == 64) {
            a(i);
            return false;
        } else if (i2 == 16) {
            p4 p4Var = ((n4) this).g.U;
            if (p4Var != null) {
                if (i == 0) {
                    ((m59) p4Var).q0();
                    return true;
                } else if (i == 1) {
                    ((m59) p4Var).r0();
                }
            }
            return true;
        } else {
            return false;
        }
    }
}
