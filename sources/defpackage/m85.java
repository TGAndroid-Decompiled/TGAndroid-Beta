package defpackage;

import android.view.MotionEvent;
import android.view.accessibility.AccessibilityNodeInfo;
import android.widget.Button;
import java.util.ArrayList;
import org.telegram.messenger.voip.VoIPService;
import org.telegram.ui.LaunchActivity;
public final class m85 extends t49 {
    public final db5 r;

    public m85(db5 db5Var, LaunchActivity launchActivity) {
        super(launchActivity);
        this.r = db5Var;
    }

    @Override
    public final void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        boolean z;
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        accessibilityNodeInfo.setClassName(Button.class.getName());
        db5 db5Var = this.r;
        byte b = db5Var.z3;
        if (b != 0 && b != 1) {
            z = false;
        } else {
            z = true;
        }
        accessibilityNodeInfo.setEnabled(z);
        if (db5Var.z3 == 1) {
            accessibilityNodeInfo.addAction(new AccessibilityNodeInfo.AccessibilityAction(16, nd6.M0(2131742913, null)));
        }
    }

    @Override
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        db5 db5Var = this.r;
        r75 r75Var = db5Var.q4;
        ArrayList arrayList = db5Var.S3;
        if (motionEvent.getAction() == 0 && db5Var.z3 == 0 && db5Var.T2 != null) {
            hm.d3(r75Var, 300L);
            db5Var.K3 = true;
        } else if (motionEvent.getAction() == 1 || motionEvent.getAction() == 3) {
            if (db5Var.K3) {
                hm.r(r75Var);
                db5Var.K3 = false;
            } else if (db5Var.L3) {
                hm.r(db5Var.p4);
                db5Var.I1(0, true);
                if (VoIPService.getSharedInstance() != null) {
                    VoIPService.getSharedInstance().setMicMute(true, true, false);
                    try {
                        db5Var.v1.performHapticFeedback(3, 2);
                    } catch (Exception unused) {
                    }
                }
                arrayList.clear();
                arrayList.addAll(db5Var.R3);
                for (int i = 0; i < arrayList.size(); i++) {
                    ((ec5) arrayList.get(i)).j(true);
                }
                db5Var.L3 = false;
                MotionEvent obtain = MotionEvent.obtain(0L, 0L, 3, 0.0f, 0.0f, 0);
                super.onTouchEvent(obtain);
                obtain.recycle();
                return true;
            }
        }
        return super.onTouchEvent(motionEvent);
    }
}
