package defpackage;

import android.content.Context;
import android.view.MotionEvent;
import android.view.accessibility.AccessibilityNodeInfo;
import android.widget.Button;
import java.util.ArrayList;
import org.telegram.messenger.voip.VoIPService;
public final class aj1 extends d79 {
    public final byte r;
    public final Object s;

    public aj1(byte b, Context context, Object obj) {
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
                ((ej1) obj).f.invalidate();
                return;
            case 1:
            case 2:
            default:
                super.invalidate();
                return;
            case 3:
                super.invalidate();
                ((vd5) obj).invalidate();
                return;
            case 4:
                super.invalidate();
                ((qg5) obj).e.invalidate();
                return;
            case 5:
                super.invalidate();
                ((gk6) obj).h.invalidate();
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
                if (((we2) obj).F1) {
                    accessibilityNodeInfo.setText(rf6.M0(2131754746, null));
                    return;
                } else {
                    accessibilityNodeInfo.setText(rf6.M0(2131754745, null));
                    return;
                }
            case 2:
                super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
                accessibilityNodeInfo.setClassName(Button.class.getName());
                rd5 rd5Var = (rd5) obj;
                byte b2 = rd5Var.y3;
                if (b2 != 0 && b2 != 1) {
                    z = false;
                } else {
                    z = true;
                }
                accessibilityNodeInfo.setEnabled(z);
                if (rd5Var.y3 == 1) {
                    accessibilityNodeInfo.addAction(new AccessibilityNodeInfo.AccessibilityAction(16, rf6.M0(2131742701, null)));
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
                rd5 rd5Var = (rd5) this.s;
                ib5 ib5Var = rd5Var.p4;
                ArrayList arrayList = rd5Var.R3;
                if (motionEvent.getAction() == 0 && rd5Var.y3 == 0 && rd5Var.S2 != null) {
                    pm.i3(ib5Var, 300L);
                    rd5Var.J3 = true;
                } else if (motionEvent.getAction() == 1 || motionEvent.getAction() == 3) {
                    if (rd5Var.J3) {
                        pm.r(ib5Var);
                        rd5Var.J3 = false;
                    } else if (rd5Var.K3) {
                        pm.r(rd5Var.o4);
                        rd5Var.D1(0, true);
                        if (VoIPService.getSharedInstance() != null) {
                            VoIPService.getSharedInstance().setMicMute(true, true, false);
                            try {
                                rd5Var.u1.performHapticFeedback(3, 2);
                            } catch (Exception unused) {
                            }
                        }
                        arrayList.clear();
                        arrayList.addAll(rd5Var.Q3);
                        for (int i = 0; i < arrayList.size(); i++) {
                            ((qe5) arrayList.get(i)).j(true);
                        }
                        rd5Var.K3 = false;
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
                ((ej1) obj).f.invalidate();
                return;
            case 4:
                super.invalidate(i, i2, i3, i4);
                ((qg5) obj).e.invalidate();
                return;
            case 5:
                super.invalidate(i, i2, i3, i4);
                ((gk6) obj).h.invalidate();
                return;
            default:
                super.invalidate(i, i2, i3, i4);
                return;
        }
    }
}
