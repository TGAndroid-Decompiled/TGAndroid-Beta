package defpackage;

import android.view.MotionEvent;
import android.view.accessibility.AccessibilityNodeInfo;
import android.widget.Button;
import java.util.ArrayList;
import org.telegram.messenger.voip.VoIPService;
import org.telegram.ui.LaunchActivity;
public final class hd5 extends jb9 {
    public final xf5 r;

    public hd5(xf5 xf5Var, LaunchActivity launchActivity) {
        super(launchActivity);
        this.r = xf5Var;
    }

    @Override
    public final void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        boolean z;
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        accessibilityNodeInfo.setClassName(Button.class.getName());
        xf5 xf5Var = this.r;
        byte b = xf5Var.v3;
        if (b != 0 && b != 1) {
            z = false;
        } else {
            z = true;
        }
        accessibilityNodeInfo.setEnabled(z);
        if (xf5Var.v3 == 1) {
            accessibilityNodeInfo.addAction(new AccessibilityNodeInfo.AccessibilityAction(16, ki6.M0(2131742847, null)));
        }
    }

    @Override
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        xf5 xf5Var = this.r;
        nc5 nc5Var = xf5Var.m4;
        ArrayList arrayList = xf5Var.O3;
        if (motionEvent.getAction() == 0 && xf5Var.v3 == 0 && xf5Var.P2 != null) {
            bm.g3(nc5Var, 300L);
            xf5Var.G3 = true;
        } else if (motionEvent.getAction() == 1 || motionEvent.getAction() == 3) {
            if (xf5Var.G3) {
                bm.r(nc5Var);
                xf5Var.G3 = false;
            } else if (xf5Var.H3) {
                bm.r(xf5Var.l4);
                xf5Var.C1(0, true);
                if (VoIPService.getSharedInstance() != null) {
                    VoIPService.getSharedInstance().setMicMute(true, true, false);
                    try {
                        xf5Var.r1.performHapticFeedback(3, 2);
                    } catch (Exception unused) {
                    }
                }
                arrayList.clear();
                arrayList.addAll(xf5Var.N3);
                for (int i = 0; i < arrayList.size(); i++) {
                    ((yg5) arrayList.get(i)).j(true);
                }
                xf5Var.H3 = false;
                MotionEvent obtain = MotionEvent.obtain(0L, 0L, 3, 0.0f, 0.0f, 0);
                super.onTouchEvent(obtain);
                obtain.recycle();
                return true;
            }
        }
        return super.onTouchEvent(motionEvent);
    }
}
