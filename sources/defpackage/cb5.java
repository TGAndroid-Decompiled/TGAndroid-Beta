package defpackage;

import android.view.MotionEvent;
import android.view.accessibility.AccessibilityNodeInfo;
import android.widget.Button;
import java.util.ArrayList;
import org.telegram.messenger.voip.VoIPService;
import org.telegram.ui.LaunchActivity;
public final class cb5 extends g99 {
    public final td5 r;

    public cb5(td5 td5Var, LaunchActivity launchActivity) {
        super(launchActivity);
        this.r = td5Var;
    }

    @Override
    public final void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        boolean z;
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        accessibilityNodeInfo.setClassName(Button.class.getName());
        td5 td5Var = this.r;
        byte b = td5Var.v3;
        if (b != 0 && b != 1) {
            z = false;
        } else {
            z = true;
        }
        accessibilityNodeInfo.setEnabled(z);
        if (td5Var.v3 == 1) {
            accessibilityNodeInfo.addAction(new AccessibilityNodeInfo.AccessibilityAction(16, fg6.M0(2131742887, null)));
        }
    }

    @Override
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        td5 td5Var = this.r;
        ga5 ga5Var = td5Var.m4;
        ArrayList arrayList = td5Var.O3;
        if (motionEvent.getAction() == 0 && td5Var.v3 == 0 && td5Var.P2 != null) {
            ul.f3(ga5Var, 300L);
            td5Var.G3 = true;
        } else if (motionEvent.getAction() == 1 || motionEvent.getAction() == 3) {
            if (td5Var.G3) {
                ul.r(ga5Var);
                td5Var.G3 = false;
            } else if (td5Var.H3) {
                ul.r(td5Var.l4);
                td5Var.C1(0, true);
                if (VoIPService.getSharedInstance() != null) {
                    VoIPService.getSharedInstance().setMicMute(true, true, false);
                    try {
                        td5Var.r1.performHapticFeedback(3, 2);
                    } catch (Exception unused) {
                    }
                }
                arrayList.clear();
                arrayList.addAll(td5Var.N3);
                for (int i = 0; i < arrayList.size(); i++) {
                    ((te5) arrayList.get(i)).j(true);
                }
                td5Var.H3 = false;
                MotionEvent obtain = MotionEvent.obtain(0L, 0L, 3, 0.0f, 0.0f, 0);
                super.onTouchEvent(obtain);
                obtain.recycle();
                return true;
            }
        }
        return super.onTouchEvent(motionEvent);
    }
}
