package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.AnimatorSet;
import android.view.View;
import android.view.WindowManager;
import android.widget.TextView;
import org.telegram.messenger.voip.OrientationHelper;
import org.telegram.ui.Components.EditTextBoldCursor;
public final class n7d extends AnimatorListenerAdapter {
    public final byte a;
    public final Object b;

    public n7d(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        int i;
        int i2;
        int i3 = 4;
        switch (this.a) {
            case 0:
                ((o7d) this.b).c.e();
                cm.N3(((o7d) this.b).a);
                if (((o7d) this.b).getParent() != null) {
                    WindowManager windowManager = (WindowManager) ((o7d) this.b).a.getSystemService("window");
                    ((o7d) this.b).setVisibility(8);
                    try {
                        windowManager.removeView((o7d) this.b);
                    } catch (Exception unused) {
                    }
                    OrientationHelper.cameraRotationDisabled = false;
                    return;
                }
                return;
            case 1:
                u7d u7dVar = (u7d) this.b;
                AnimatorSet animatorSet = u7dVar.U;
                u7dVar.N = false;
                u7dVar.a0.e = false;
                if (u7dVar.b0 && animatorSet != null) {
                    animatorSet.cancel();
                    animatorSet.start();
                }
                u7dVar.c();
                return;
            case 2:
                ((c8d) this.b).e.setVisibility(8);
                return;
            case 3:
                ((aad) this.b).o();
                return;
            case 4:
                vbd vbdVar = (vbd) this.b;
                if (vbdVar.V0 == animator) {
                    vbdVar.V0 = null;
                    return;
                }
                return;
            case 5:
                tbd tbdVar = (tbd) this.b;
                tbdVar.n = false;
                tbdVar.r = null;
                tbdVar.c.setLayerType(0, null);
                return;
            case 6:
                bcd bcdVar = (bcd) this.b;
                bcdVar.R = 0.0f;
                bcdVar.S = 0.0f;
                bcdVar.f0 = null;
                return;
            case 7:
                add addVar = (add) this.b;
                addVar.M = null;
                addVar.m0 = 1.0f;
                addVar.l0 = 0.0f;
                addVar.k0 = 0.0f;
                addVar.b();
                return;
            case 8:
                ped pedVar = (ped) this.b;
                EditTextBoldCursor editTextBoldCursor = pedVar.b;
                if (pedVar.s == animator) {
                    pedVar.s = null;
                    View view = pedVar.a;
                    if (pedVar.H) {
                        i = 4;
                    } else {
                        i = 0;
                    }
                    view.setVisibility(i);
                    if (pedVar.H) {
                        i3 = 0;
                    }
                    editTextBoldCursor.setVisibility(i3);
                    if (pedVar.H && !pedVar.I) {
                        editTextBoldCursor.requestFocus();
                        cm.H3(editTextBoldCursor);
                        return;
                    }
                    return;
                }
                return;
            case 9:
                efd efdVar = (efd) this.b;
                efdVar.n = null;
                add addVar2 = efdVar.d;
                if (efdVar.x) {
                    i2 = 4;
                } else {
                    i2 = 0;
                }
                addVar2.setVisibility(i2);
                TextView textView = efdVar.f;
                if (efdVar.y) {
                    i3 = 0;
                }
                textView.setVisibility(i3);
                return;
            case 10:
                ((vjd) this.b).i0 = null;
                return;
            case 11:
                ((wkd) ((rv) this.b).b).c.setVisibility(4);
                return;
            default:
                ((fpd) this.b).O = null;
                return;
        }
    }
}
