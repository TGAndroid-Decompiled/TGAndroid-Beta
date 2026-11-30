package defpackage;

import android.view.MotionEvent;
import android.view.accessibility.AccessibilityNodeInfo;
import android.widget.Button;
import java.util.ArrayList;
import org.telegram.messenger.voip.VoIPService;
import org.telegram.ui.LaunchActivity;
public final class r75 extends m49 {
    public final ha5 r;

    public r75(ha5 ha5Var, LaunchActivity launchActivity) {
        super(launchActivity);
        this.r = ha5Var;
    }

    @Override
    public final void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        boolean z;
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        accessibilityNodeInfo.setClassName(Button.class.getName());
        ha5 ha5Var = this.r;
        byte b = ha5Var.z3;
        if (b != 0 && b != 1) {
            z = false;
        } else {
            z = true;
        }
        accessibilityNodeInfo.setEnabled(z);
        if (ha5Var.z3 == 1) {
            accessibilityNodeInfo.addAction(new AccessibilityNodeInfo.AccessibilityAction(16, sc6.M0(2131742937, null)));
        }
    }

    @Override
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        ha5 ha5Var = this.r;
        w65 w65Var = ha5Var.q4;
        ArrayList arrayList = ha5Var.S3;
        if (motionEvent.getAction() == 0 && ha5Var.z3 == 0 && ha5Var.T2 != null) {
            gl.e3(w65Var, 300L);
            ha5Var.K3 = true;
        } else if (motionEvent.getAction() == 1 || motionEvent.getAction() == 3) {
            if (ha5Var.K3) {
                gl.r(w65Var);
                ha5Var.K3 = false;
            } else if (ha5Var.L3) {
                gl.r(ha5Var.p4);
                ha5Var.I1(0, true);
                if (VoIPService.getSharedInstance() != null) {
                    VoIPService.getSharedInstance().setMicMute(true, true, false);
                    try {
                        ha5Var.v1.performHapticFeedback(3, 2);
                    } catch (Exception unused) {
                    }
                }
                arrayList.clear();
                arrayList.addAll(ha5Var.R3);
                for (int i = 0; i < arrayList.size(); i++) {
                    ((hb5) arrayList.get(i)).j(true);
                }
                ha5Var.L3 = false;
                MotionEvent obtain = MotionEvent.obtain(0L, 0L, 3, 0.0f, 0.0f, 0);
                super.onTouchEvent(obtain);
                obtain.recycle();
                return true;
            }
        }
        return super.onTouchEvent(motionEvent);
    }
}
