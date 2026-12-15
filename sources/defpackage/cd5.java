package defpackage;

import android.view.MotionEvent;
import android.view.accessibility.AccessibilityNodeInfo;
import android.widget.Button;
import java.util.ArrayList;
import org.telegram.messenger.voip.VoIPService;
import org.telegram.ui.LaunchActivity;
public final class cd5 extends db9 {
    public final sf5 r;

    public cd5(sf5 sf5Var, LaunchActivity launchActivity) {
        super(launchActivity);
        this.r = sf5Var;
    }

    @Override
    public final void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        boolean z;
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        accessibilityNodeInfo.setClassName(Button.class.getName());
        sf5 sf5Var = this.r;
        byte b = sf5Var.v3;
        if (b != 0 && b != 1) {
            z = false;
        } else {
            z = true;
        }
        accessibilityNodeInfo.setEnabled(z);
        if (sf5Var.v3 == 1) {
            accessibilityNodeInfo.addAction(new AccessibilityNodeInfo.AccessibilityAction(16, fi6.M0(2131742847, null)));
        }
    }

    @Override
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        sf5 sf5Var = this.r;
        ic5 ic5Var = sf5Var.m4;
        ArrayList arrayList = sf5Var.O3;
        if (motionEvent.getAction() == 0 && sf5Var.v3 == 0 && sf5Var.P2 != null) {
            bm.g3(ic5Var, 300L);
            sf5Var.G3 = true;
        } else if (motionEvent.getAction() == 1 || motionEvent.getAction() == 3) {
            if (sf5Var.G3) {
                bm.r(ic5Var);
                sf5Var.G3 = false;
            } else if (sf5Var.H3) {
                bm.r(sf5Var.l4);
                sf5Var.C1(0, true);
                if (VoIPService.getSharedInstance() != null) {
                    VoIPService.getSharedInstance().setMicMute(true, true, false);
                    try {
                        sf5Var.r1.performHapticFeedback(3, 2);
                    } catch (Exception unused) {
                    }
                }
                arrayList.clear();
                arrayList.addAll(sf5Var.N3);
                for (int i = 0; i < arrayList.size(); i++) {
                    ((tg5) arrayList.get(i)).j(true);
                }
                sf5Var.H3 = false;
                MotionEvent obtain = MotionEvent.obtain(0L, 0L, 3, 0.0f, 0.0f, 0);
                super.onTouchEvent(obtain);
                obtain.recycle();
                return true;
            }
        }
        return super.onTouchEvent(motionEvent);
    }
}
