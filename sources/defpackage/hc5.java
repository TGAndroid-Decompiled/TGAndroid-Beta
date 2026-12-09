package defpackage;

import android.view.MotionEvent;
import android.view.accessibility.AccessibilityNodeInfo;
import android.widget.Button;
import java.util.ArrayList;
import org.telegram.messenger.voip.VoIPService;
import org.telegram.ui.LaunchActivity;
public final class hc5 extends la9 {
    public final xe5 r;

    public hc5(xe5 xe5Var, LaunchActivity launchActivity) {
        super(launchActivity);
        this.r = xe5Var;
    }

    @Override
    public final void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        boolean z;
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        accessibilityNodeInfo.setClassName(Button.class.getName());
        xe5 xe5Var = this.r;
        byte b = xe5Var.v3;
        if (b != 0 && b != 1) {
            z = false;
        } else {
            z = true;
        }
        accessibilityNodeInfo.setEnabled(z);
        if (xe5Var.v3 == 1) {
            accessibilityNodeInfo.addAction(new AccessibilityNodeInfo.AccessibilityAction(16, kh6.M0(2131742878, null)));
        }
    }

    @Override
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        xe5 xe5Var = this.r;
        lb5 lb5Var = xe5Var.m4;
        ArrayList arrayList = xe5Var.O3;
        if (motionEvent.getAction() == 0 && xe5Var.v3 == 0 && xe5Var.P2 != null) {
            bm.g3(lb5Var, 300L);
            xe5Var.G3 = true;
        } else if (motionEvent.getAction() == 1 || motionEvent.getAction() == 3) {
            if (xe5Var.G3) {
                bm.r(lb5Var);
                xe5Var.G3 = false;
            } else if (xe5Var.H3) {
                bm.r(xe5Var.l4);
                xe5Var.C1(0, true);
                if (VoIPService.getSharedInstance() != null) {
                    VoIPService.getSharedInstance().setMicMute(true, true, false);
                    try {
                        xe5Var.r1.performHapticFeedback(3, 2);
                    } catch (Exception unused) {
                    }
                }
                arrayList.clear();
                arrayList.addAll(xe5Var.N3);
                for (int i = 0; i < arrayList.size(); i++) {
                    ((yf5) arrayList.get(i)).j(true);
                }
                xe5Var.H3 = false;
                MotionEvent obtain = MotionEvent.obtain(0L, 0L, 3, 0.0f, 0.0f, 0);
                super.onTouchEvent(obtain);
                obtain.recycle();
                return true;
            }
        }
        return super.onTouchEvent(motionEvent);
    }
}
