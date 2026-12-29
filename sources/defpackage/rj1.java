package defpackage;

import android.content.Context;
import android.view.MotionEvent;
import android.view.accessibility.AccessibilityNodeInfo;
import android.widget.Button;
import java.util.ArrayList;
import org.telegram.messenger.voip.VoIPService;
public final class rj1 extends lc9 {
    public final byte r;
    public final Object s;

    public rj1(byte b, Context context, Object obj) {
        super(context);
        this.r = b;
        this.s = obj;
    }

    @Override
    public final void invalidate() {
        byte b = this.r;
        Object obj = this.s;
        switch (b) {
            case 0:
                super.invalidate();
                ((vj1) obj).f.invalidate();
                return;
            case 1:
            case 2:
            default:
                super.invalidate();
                return;
            case 3:
                super.invalidate();
                ((sg5) obj).invalidate();
                return;
            case 4:
                super.invalidate();
                ((pj5) obj).e.invalidate();
                return;
            case 5:
                super.invalidate();
                ((xn6) obj).h.invalidate();
                return;
        }
    }

    @Override
    public final void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        boolean z;
        byte b = this.r;
        Object obj = this.s;
        switch (b) {
            case 1:
                super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
                if (((ig2) obj).F1) {
                    accessibilityNodeInfo.setText(fj6.M0(2131754746, null));
                    return;
                } else {
                    accessibilityNodeInfo.setText(fj6.M0(2131754745, null));
                    return;
                }
            case 2:
                super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
                accessibilityNodeInfo.setClassName(Button.class.getName());
                og5 og5Var = (og5) obj;
                byte b2 = og5Var.y3;
                if (b2 != 0 && b2 != 1) {
                    z = false;
                } else {
                    z = true;
                }
                accessibilityNodeInfo.setEnabled(z);
                if (og5Var.y3 == 1) {
                    accessibilityNodeInfo.addAction(new AccessibilityNodeInfo.AccessibilityAction(16, fj6.M0(2131742703, null)));
                    return;
                }
                return;
            default:
                super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
                return;
        }
    }

    @Override
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        switch (this.r) {
            case 2:
                og5 og5Var = (og5) this.s;
                ce5 ce5Var = og5Var.p4;
                ArrayList arrayList = og5Var.R3;
                if (motionEvent.getAction() == 0 && og5Var.y3 == 0 && og5Var.S2 != null) {
                    nm.i3(ce5Var, 300L);
                    og5Var.J3 = true;
                } else if (motionEvent.getAction() == 1 || motionEvent.getAction() == 3) {
                    if (og5Var.J3) {
                        nm.r(ce5Var);
                        og5Var.J3 = false;
                    } else if (og5Var.K3) {
                        nm.r(og5Var.o4);
                        og5Var.D1(0, true);
                        if (VoIPService.getSharedInstance() != null) {
                            VoIPService.getSharedInstance().setMicMute(true, true, false);
                            try {
                                og5Var.u1.performHapticFeedback(3, 2);
                            } catch (Exception unused) {
                            }
                        }
                        arrayList.clear();
                        arrayList.addAll(og5Var.Q3);
                        for (int i = 0; i < arrayList.size(); i++) {
                            ((nh5) arrayList.get(i)).j(true);
                        }
                        og5Var.K3 = false;
                        MotionEvent obtain = MotionEvent.obtain(0L, 0L, 3, 0.0f, 0.0f, 0);
                        super.onTouchEvent(obtain);
                        obtain.recycle();
                        return true;
                    }
                }
                return super.onTouchEvent(motionEvent);
            default:
                return super.onTouchEvent(motionEvent);
        }
    }

    @Override
    public final void invalidate(int i, int i2, int i3, int i4) {
        byte b = this.r;
        Object obj = this.s;
        switch (b) {
            case 0:
                super.invalidate(i, i2, i3, i4);
                ((vj1) obj).f.invalidate();
                return;
            case 4:
                super.invalidate(i, i2, i3, i4);
                ((pj5) obj).e.invalidate();
                return;
            case 5:
                super.invalidate(i, i2, i3, i4);
                ((xn6) obj).h.invalidate();
                return;
            default:
                super.invalidate(i, i2, i3, i4);
                return;
        }
    }
}
