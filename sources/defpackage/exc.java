package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.AnimatorSet;
import android.view.View;
import android.view.WindowManager;
import android.widget.TextView;
import org.telegram.messenger.voip.OrientationHelper;
import org.telegram.ui.Components.EditTextBoldCursor;
public final class exc extends AnimatorListenerAdapter {
    public final byte a;
    public final Object b;

    public exc(Object obj, byte b) {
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
                ((fxc) this.b).c.e();
                bm.N3(((fxc) this.b).a);
                if (((fxc) this.b).getParent() != null) {
                    WindowManager windowManager = (WindowManager) ((fxc) this.b).a.getSystemService("window");
                    ((fxc) this.b).setVisibility(8);
                    try {
                        windowManager.removeView((fxc) this.b);
                    } catch (Exception unused) {
                    }
                    OrientationHelper.cameraRotationDisabled = false;
                    return;
                }
                return;
            case 1:
                lxc lxcVar = (lxc) this.b;
                AnimatorSet animatorSet = lxcVar.R;
                lxcVar.K = false;
                lxcVar.U.e = false;
                if (lxcVar.V && animatorSet != null) {
                    animatorSet.cancel();
                    animatorSet.start();
                }
                lxcVar.c();
                return;
            case 2:
                ((txc) this.b).e.setVisibility(8);
                return;
            case 3:
                ((qzc) this.b).o();
                return;
            case 4:
                m1d m1dVar = (m1d) this.b;
                if (m1dVar.S0 == animator) {
                    m1dVar.S0 = null;
                    return;
                }
                return;
            case 5:
                k1d k1dVar = (k1d) this.b;
                k1dVar.n = false;
                k1dVar.r = null;
                k1dVar.c.setLayerType(0, null);
                return;
            case 6:
                s1d s1dVar = (s1d) this.b;
                s1dVar.O = 0.0f;
                s1dVar.P = 0.0f;
                s1dVar.c0 = null;
                return;
            case 7:
                t2d t2dVar = (t2d) this.b;
                t2dVar.J = null;
                t2dVar.j0 = 1.0f;
                t2dVar.i0 = 0.0f;
                t2dVar.h0 = 0.0f;
                t2dVar.b();
                return;
            case 8:
                g4d g4dVar = (g4d) this.b;
                EditTextBoldCursor editTextBoldCursor = g4dVar.b;
                if (g4dVar.s == animator) {
                    g4dVar.s = null;
                    View view = g4dVar.a;
                    if (g4dVar.E) {
                        i = 4;
                    } else {
                        i = 0;
                    }
                    view.setVisibility(i);
                    if (g4dVar.E) {
                        i3 = 0;
                    }
                    editTextBoldCursor.setVisibility(i3);
                    if (g4dVar.E && !g4dVar.F) {
                        editTextBoldCursor.requestFocus();
                        bm.H3(editTextBoldCursor);
                        return;
                    }
                    return;
                }
                return;
            case 9:
                w4d w4dVar = (w4d) this.b;
                w4dVar.n = null;
                t2d t2dVar2 = w4dVar.d;
                if (w4dVar.x) {
                    i2 = 4;
                } else {
                    i2 = 0;
                }
                t2dVar2.setVisibility(i2);
                TextView textView = w4dVar.f;
                if (w4dVar.y) {
                    i3 = 0;
                }
                textView.setVisibility(i3);
                return;
            case 10:
                ((o9d) this.b).f0 = null;
                return;
            case 11:
                ((pad) ((pv) this.b).b).c.setVisibility(4);
                return;
            default:
                ((ued) this.b).L = null;
                return;
        }
    }
}
