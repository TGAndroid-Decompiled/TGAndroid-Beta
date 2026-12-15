package defpackage;

import android.view.MotionEvent;
import android.view.accessibility.AccessibilityNodeInfo;
import android.widget.Button;
import java.util.ArrayList;
import org.telegram.messenger.voip.VoIPService;
import org.telegram.ui.LaunchActivity;
public final class ed5 extends gb9 {
    public final uf5 r;

    public ed5(uf5 uf5Var, LaunchActivity launchActivity) {
        super(launchActivity);
        this.r = uf5Var;
    }

    @Override
    public final void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        boolean z;
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        accessibilityNodeInfo.setClassName(Button.class.getName());
        uf5 uf5Var = this.r;
        byte b = uf5Var.v3;
        if (b != 0 && b != 1) {
            z = false;
        } else {
            z = true;
        }
        accessibilityNodeInfo.setEnabled(z);
        if (uf5Var.v3 == 1) {
            accessibilityNodeInfo.addAction(new AccessibilityNodeInfo.AccessibilityAction(16, hi6.M0(2131742847, null)));
        }
    }

    @Override
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        uf5 uf5Var = this.r;
        kc5 kc5Var = uf5Var.m4;
        ArrayList arrayList = uf5Var.O3;
        if (motionEvent.getAction() == 0 && uf5Var.v3 == 0 && uf5Var.P2 != null) {
            bm.g3(kc5Var, 300L);
            uf5Var.G3 = true;
        } else if (motionEvent.getAction() == 1 || motionEvent.getAction() == 3) {
            if (uf5Var.G3) {
                bm.r(kc5Var);
                uf5Var.G3 = false;
            } else if (uf5Var.H3) {
                bm.r(uf5Var.l4);
                uf5Var.C1(0, true);
                if (VoIPService.getSharedInstance() != null) {
                    VoIPService.getSharedInstance().setMicMute(true, true, false);
                    try {
                        uf5Var.r1.performHapticFeedback(3, 2);
                    } catch (Exception unused) {
                    }
                }
                arrayList.clear();
                arrayList.addAll(uf5Var.N3);
                for (int i = 0; i < arrayList.size(); i++) {
                    ((vg5) arrayList.get(i)).j(true);
                }
                uf5Var.H3 = false;
                MotionEvent obtain = MotionEvent.obtain(0L, 0L, 3, 0.0f, 0.0f, 0);
                super.onTouchEvent(obtain);
                obtain.recycle();
                return true;
            }
        }
        return super.onTouchEvent(motionEvent);
    }
}
