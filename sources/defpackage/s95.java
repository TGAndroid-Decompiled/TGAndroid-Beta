package defpackage;

import android.view.MotionEvent;
import android.view.accessibility.AccessibilityNodeInfo;
import android.widget.Button;
import java.util.ArrayList;
import org.telegram.messenger.voip.VoIPService;
import org.telegram.ui.LaunchActivity;
public final class s95 extends r69 {
    public final jc5 r;

    public s95(jc5 jc5Var, LaunchActivity launchActivity) {
        super(launchActivity);
        this.r = jc5Var;
    }

    @Override
    public final void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        boolean z;
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        accessibilityNodeInfo.setClassName(Button.class.getName());
        jc5 jc5Var = this.r;
        byte b = jc5Var.v3;
        if (b != 0 && b != 1) {
            z = false;
        } else {
            z = true;
        }
        accessibilityNodeInfo.setEnabled(z);
        if (jc5Var.v3 == 1) {
            accessibilityNodeInfo.addAction(new AccessibilityNodeInfo.AccessibilityAction(16, ue6.M0(2131742937, null)));
        }
    }

    @Override
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        jc5 jc5Var = this.r;
        w85 w85Var = jc5Var.m4;
        ArrayList arrayList = jc5Var.O3;
        if (motionEvent.getAction() == 0 && jc5Var.v3 == 0 && jc5Var.P2 != null) {
            gl.e3(w85Var, 300L);
            jc5Var.G3 = true;
        } else if (motionEvent.getAction() == 1 || motionEvent.getAction() == 3) {
            if (jc5Var.G3) {
                gl.r(w85Var);
                jc5Var.G3 = false;
            } else if (jc5Var.H3) {
                gl.r(jc5Var.l4);
                jc5Var.C1(0, true);
                if (VoIPService.getSharedInstance() != null) {
                    VoIPService.getSharedInstance().setMicMute(true, true, false);
                    try {
                        jc5Var.r1.performHapticFeedback(3, 2);
                    } catch (Exception unused) {
                    }
                }
                arrayList.clear();
                arrayList.addAll(jc5Var.N3);
                for (int i = 0; i < arrayList.size(); i++) {
                    ((kd5) arrayList.get(i)).j(true);
                }
                jc5Var.H3 = false;
                MotionEvent obtain = MotionEvent.obtain(0L, 0L, 3, 0.0f, 0.0f, 0);
                super.onTouchEvent(obtain);
                obtain.recycle();
                return true;
            }
        }
        return super.onTouchEvent(motionEvent);
    }
}
