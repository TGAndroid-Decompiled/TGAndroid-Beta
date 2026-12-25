package defpackage;

import android.view.MotionEvent;
import android.view.accessibility.AccessibilityNodeInfo;
import android.widget.Button;
import java.util.ArrayList;
import org.telegram.messenger.voip.VoIPService;
import org.telegram.ui.LaunchActivity;
public final class dj5 extends yi9 {
    public final ul5 r;

    public dj5(ul5 ul5Var, LaunchActivity launchActivity) {
        super(launchActivity);
        this.r = ul5Var;
    }

    @Override
    public final void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        boolean z;
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        accessibilityNodeInfo.setClassName(Button.class.getName());
        ul5 ul5Var = this.r;
        byte b = ul5Var.y3;
        if (b != 0 && b != 1) {
            z = false;
        } else {
            z = true;
        }
        accessibilityNodeInfo.setEnabled(z);
        if (ul5Var.y3 == 1) {
            accessibilityNodeInfo.addAction(new AccessibilityNodeInfo.AccessibilityAction(16, uo6.M0(2131742738, null)));
        }
    }

    @Override
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        ul5 ul5Var = this.r;
        ji5 ji5Var = ul5Var.p4;
        ArrayList arrayList = ul5Var.R3;
        if (motionEvent.getAction() == 0 && ul5Var.y3 == 0 && ul5Var.S2 != null) {
            cn.h3(ji5Var, 300L);
            ul5Var.J3 = true;
        } else if (motionEvent.getAction() == 1 || motionEvent.getAction() == 3) {
            if (ul5Var.J3) {
                cn.r(ji5Var);
                ul5Var.J3 = false;
            } else if (ul5Var.K3) {
                cn.r(ul5Var.o4);
                ul5Var.D1(0, true);
                if (VoIPService.getSharedInstance() != null) {
                    VoIPService.getSharedInstance().setMicMute(true, true, false);
                    try {
                        ul5Var.u1.performHapticFeedback(3, 2);
                    } catch (Exception unused) {
                    }
                }
                arrayList.clear();
                arrayList.addAll(ul5Var.Q3);
                for (int i = 0; i < arrayList.size(); i++) {
                    ((um5) arrayList.get(i)).j(true);
                }
                ul5Var.K3 = false;
                MotionEvent obtain = MotionEvent.obtain(0L, 0L, 3, 0.0f, 0.0f, 0);
                super.onTouchEvent(obtain);
                obtain.recycle();
                return true;
            }
        }
        return super.onTouchEvent(motionEvent);
    }
}
