package defpackage;

import android.view.MotionEvent;
import android.view.accessibility.AccessibilityNodeInfo;
import android.widget.Button;
import java.util.ArrayList;
import org.telegram.messenger.voip.VoIPService;
import org.telegram.ui.LaunchActivity;
public final class oa5 extends o79 {
    public final fd5 r;

    public oa5(fd5 fd5Var, LaunchActivity launchActivity) {
        super(launchActivity);
        this.r = fd5Var;
    }

    @Override
    public final void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        boolean z;
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        accessibilityNodeInfo.setClassName(Button.class.getName());
        fd5 fd5Var = this.r;
        byte b = fd5Var.v3;
        if (b != 0 && b != 1) {
            z = false;
        } else {
            z = true;
        }
        accessibilityNodeInfo.setEnabled(z);
        if (fd5Var.v3 == 1) {
            accessibilityNodeInfo.addAction(new AccessibilityNodeInfo.AccessibilityAction(16, qf6.M0(2131742928, null)));
        }
    }

    @Override
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        fd5 fd5Var = this.r;
        s95 s95Var = fd5Var.m4;
        ArrayList arrayList = fd5Var.O3;
        if (motionEvent.getAction() == 0 && fd5Var.v3 == 0 && fd5Var.P2 != null) {
            pl.f3(s95Var, 300L);
            fd5Var.G3 = true;
        } else if (motionEvent.getAction() == 1 || motionEvent.getAction() == 3) {
            if (fd5Var.G3) {
                pl.r(s95Var);
                fd5Var.G3 = false;
            } else if (fd5Var.H3) {
                pl.r(fd5Var.l4);
                fd5Var.C1(0, true);
                if (VoIPService.getSharedInstance() != null) {
                    VoIPService.getSharedInstance().setMicMute(true, true, false);
                    try {
                        fd5Var.r1.performHapticFeedback(3, 2);
                    } catch (Exception unused) {
                    }
                }
                arrayList.clear();
                arrayList.addAll(fd5Var.N3);
                for (int i = 0; i < arrayList.size(); i++) {
                    ((ge5) arrayList.get(i)).j(true);
                }
                fd5Var.H3 = false;
                MotionEvent obtain = MotionEvent.obtain(0L, 0L, 3, 0.0f, 0.0f, 0);
                super.onTouchEvent(obtain);
                obtain.recycle();
                return true;
            }
        }
        return super.onTouchEvent(motionEvent);
    }
}
