package defpackage;

import android.view.MotionEvent;
import android.view.accessibility.AccessibilityNodeInfo;
import android.widget.Button;
import java.util.ArrayList;
import org.telegram.messenger.voip.VoIPService;
import org.telegram.ui.LaunchActivity;
public final class fd5 extends hb9 {
    public final vf5 r;

    public fd5(vf5 vf5Var, LaunchActivity launchActivity) {
        super(launchActivity);
        this.r = vf5Var;
    }

    @Override
    public final void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        boolean z;
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        accessibilityNodeInfo.setClassName(Button.class.getName());
        vf5 vf5Var = this.r;
        byte b = vf5Var.v3;
        if (b != 0 && b != 1) {
            z = false;
        } else {
            z = true;
        }
        accessibilityNodeInfo.setEnabled(z);
        if (vf5Var.v3 == 1) {
            accessibilityNodeInfo.addAction(new AccessibilityNodeInfo.AccessibilityAction(16, ii6.M0(2131742847, null)));
        }
    }

    @Override
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        vf5 vf5Var = this.r;
        lc5 lc5Var = vf5Var.m4;
        ArrayList arrayList = vf5Var.O3;
        if (motionEvent.getAction() == 0 && vf5Var.v3 == 0 && vf5Var.P2 != null) {
            bm.g3(lc5Var, 300L);
            vf5Var.G3 = true;
        } else if (motionEvent.getAction() == 1 || motionEvent.getAction() == 3) {
            if (vf5Var.G3) {
                bm.r(lc5Var);
                vf5Var.G3 = false;
            } else if (vf5Var.H3) {
                bm.r(vf5Var.l4);
                vf5Var.C1(0, true);
                if (VoIPService.getSharedInstance() != null) {
                    VoIPService.getSharedInstance().setMicMute(true, true, false);
                    try {
                        vf5Var.r1.performHapticFeedback(3, 2);
                    } catch (Exception unused) {
                    }
                }
                arrayList.clear();
                arrayList.addAll(vf5Var.N3);
                for (int i = 0; i < arrayList.size(); i++) {
                    ((wg5) arrayList.get(i)).j(true);
                }
                vf5Var.H3 = false;
                MotionEvent obtain = MotionEvent.obtain(0L, 0L, 3, 0.0f, 0.0f, 0);
                super.onTouchEvent(obtain);
                obtain.recycle();
                return true;
            }
        }
        return super.onTouchEvent(motionEvent);
    }
}
