package defpackage;

import android.view.MotionEvent;
import android.view.accessibility.AccessibilityNodeInfo;
import android.widget.Button;
import java.util.ArrayList;
import org.telegram.messenger.voip.VoIPService;
import org.telegram.ui.LaunchActivity;
public final class ai5 extends ei9 {
    public final rk5 r;

    public ai5(rk5 rk5Var, LaunchActivity launchActivity) {
        super(launchActivity);
        this.r = rk5Var;
    }

    @Override
    public final void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        boolean z;
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        accessibilityNodeInfo.setClassName(Button.class.getName());
        rk5 rk5Var = this.r;
        byte b = rk5Var.y3;
        if (b != 0 && b != 1) {
            z = false;
        } else {
            z = true;
        }
        accessibilityNodeInfo.setEnabled(z);
        if (rk5Var.y3 == 1) {
            accessibilityNodeInfo.addAction(new AccessibilityNodeInfo.AccessibilityAction(16, on6.M0(2131742811, null)));
        }
    }

    @Override
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        rk5 rk5Var = this.r;
        gh5 gh5Var = rk5Var.p4;
        ArrayList arrayList = rk5Var.R3;
        if (motionEvent.getAction() == 0 && rk5Var.y3 == 0 && rk5Var.S2 != null) {
            cm.g3(gh5Var, 300L);
            rk5Var.J3 = true;
        } else if (motionEvent.getAction() == 1 || motionEvent.getAction() == 3) {
            if (rk5Var.J3) {
                cm.r(gh5Var);
                rk5Var.J3 = false;
            } else if (rk5Var.K3) {
                cm.r(rk5Var.o4);
                rk5Var.C1(0, true);
                if (VoIPService.getSharedInstance() != null) {
                    VoIPService.getSharedInstance().setMicMute(true, true, false);
                    try {
                        rk5Var.u1.performHapticFeedback(3, 2);
                    } catch (Exception unused) {
                    }
                }
                arrayList.clear();
                arrayList.addAll(rk5Var.Q3);
                for (int i = 0; i < arrayList.size(); i++) {
                    ((rl5) arrayList.get(i)).j(true);
                }
                rk5Var.K3 = false;
                MotionEvent obtain = MotionEvent.obtain(0L, 0L, 3, 0.0f, 0.0f, 0);
                super.onTouchEvent(obtain);
                obtain.recycle();
                return true;
            }
        }
        return super.onTouchEvent(motionEvent);
    }
}
