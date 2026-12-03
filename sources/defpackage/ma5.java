package defpackage;

import android.view.MotionEvent;
import android.view.accessibility.AccessibilityNodeInfo;
import android.widget.Button;
import java.util.ArrayList;
import org.telegram.messenger.voip.VoIPService;
import org.telegram.ui.LaunchActivity;
public final class ma5 extends n79 {
    public final dd5 r;

    public ma5(dd5 dd5Var, LaunchActivity launchActivity) {
        super(launchActivity);
        this.r = dd5Var;
    }

    @Override
    public final void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        boolean z;
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        accessibilityNodeInfo.setClassName(Button.class.getName());
        dd5 dd5Var = this.r;
        byte b = dd5Var.v3;
        if (b != 0 && b != 1) {
            z = false;
        } else {
            z = true;
        }
        accessibilityNodeInfo.setEnabled(z);
        if (dd5Var.v3 == 1) {
            accessibilityNodeInfo.addAction(new AccessibilityNodeInfo.AccessibilityAction(16, of6.M0(2131742931, null)));
        }
    }

    @Override
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        dd5 dd5Var = this.r;
        q95 q95Var = dd5Var.m4;
        ArrayList arrayList = dd5Var.O3;
        if (motionEvent.getAction() == 0 && dd5Var.v3 == 0 && dd5Var.P2 != null) {
            ol.e3(q95Var, 300L);
            dd5Var.G3 = true;
        } else if (motionEvent.getAction() == 1 || motionEvent.getAction() == 3) {
            if (dd5Var.G3) {
                ol.r(q95Var);
                dd5Var.G3 = false;
            } else if (dd5Var.H3) {
                ol.r(dd5Var.l4);
                dd5Var.C1(0, true);
                if (VoIPService.getSharedInstance() != null) {
                    VoIPService.getSharedInstance().setMicMute(true, true, false);
                    try {
                        dd5Var.r1.performHapticFeedback(3, 2);
                    } catch (Exception unused) {
                    }
                }
                arrayList.clear();
                arrayList.addAll(dd5Var.N3);
                for (int i = 0; i < arrayList.size(); i++) {
                    ((ee5) arrayList.get(i)).j(true);
                }
                dd5Var.H3 = false;
                MotionEvent obtain = MotionEvent.obtain(0L, 0L, 3, 0.0f, 0.0f, 0);
                super.onTouchEvent(obtain);
                obtain.recycle();
                return true;
            }
        }
        return super.onTouchEvent(motionEvent);
    }
}
