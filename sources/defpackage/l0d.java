package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.AnimatorSet;
import android.view.View;
import android.view.WindowManager;
import android.widget.TextView;
import org.telegram.messenger.voip.OrientationHelper;
import org.telegram.ui.Components.EditTextBoldCursor;
public final class l0d extends AnimatorListenerAdapter {
    public final byte a;
    public final Object b;

    public l0d(Object obj, byte b) {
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
                ((m0d) this.b).c.e();
                bm.O3(((m0d) this.b).a);
                if (((m0d) this.b).getParent() != null) {
                    WindowManager windowManager = (WindowManager) ((m0d) this.b).a.getSystemService("window");
                    ((m0d) this.b).setVisibility(8);
                    try {
                        windowManager.removeView((m0d) this.b);
                    } catch (Exception unused) {
                    }
                    OrientationHelper.cameraRotationDisabled = false;
                    return;
                }
                return;
            case 1:
                s0d s0dVar = (s0d) this.b;
                AnimatorSet animatorSet = s0dVar.R;
                s0dVar.K = false;
                s0dVar.U.e = false;
                if (s0dVar.V && animatorSet != null) {
                    animatorSet.cancel();
                    animatorSet.start();
                }
                s0dVar.c();
                return;
            case 2:
                ((a1d) this.b).e.setVisibility(8);
                return;
            case 3:
                ((x2d) this.b).o();
                return;
            case 4:
                s4d s4dVar = (s4d) this.b;
                if (s4dVar.S0 == animator) {
                    s4dVar.S0 = null;
                    return;
                }
                return;
            case 5:
                q4d q4dVar = (q4d) this.b;
                q4dVar.n = false;
                q4dVar.r = null;
                q4dVar.c.setLayerType(0, null);
                return;
            case 6:
                y4d y4dVar = (y4d) this.b;
                y4dVar.O = 0.0f;
                y4dVar.P = 0.0f;
                y4dVar.c0 = null;
                return;
            case 7:
                y5d y5dVar = (y5d) this.b;
                y5dVar.J = null;
                y5dVar.j0 = 1.0f;
                y5dVar.i0 = 0.0f;
                y5dVar.h0 = 0.0f;
                y5dVar.b();
                return;
            case 8:
                m7d m7dVar = (m7d) this.b;
                EditTextBoldCursor editTextBoldCursor = m7dVar.b;
                if (m7dVar.s == animator) {
                    m7dVar.s = null;
                    View view = m7dVar.a;
                    if (m7dVar.E) {
                        i = 4;
                    } else {
                        i = 0;
                    }
                    view.setVisibility(i);
                    if (m7dVar.E) {
                        i3 = 0;
                    }
                    editTextBoldCursor.setVisibility(i3);
                    if (m7dVar.E && !m7dVar.F) {
                        editTextBoldCursor.requestFocus();
                        bm.I3(editTextBoldCursor);
                        return;
                    }
                    return;
                }
                return;
            case 9:
                d8d d8dVar = (d8d) this.b;
                d8dVar.n = null;
                y5d y5dVar2 = d8dVar.d;
                if (d8dVar.x) {
                    i2 = 4;
                } else {
                    i2 = 0;
                }
                y5dVar2.setVisibility(i2);
                TextView textView = d8dVar.f;
                if (d8dVar.y) {
                    i3 = 0;
                }
                textView.setVisibility(i3);
                return;
            case 10:
                ((tcd) this.b).f0 = null;
                return;
            case 11:
                ((vdd) ((pv) this.b).b).c.setVisibility(4);
                return;
            default:
                ((eid) this.b).L = null;
                return;
        }
    }
}
