package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.AnimatorSet;
import android.view.View;
import android.view.WindowManager;
import android.widget.TextView;
import org.telegram.messenger.voip.OrientationHelper;
import org.telegram.ui.Components.EditTextBoldCursor;
public final class cxc extends AnimatorListenerAdapter {
    public final byte a;
    public final Object b;

    public cxc(Object obj, byte b) {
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
                ((dxc) this.b).c.e();
                bm.N3(((dxc) this.b).a);
                if (((dxc) this.b).getParent() != null) {
                    WindowManager windowManager = (WindowManager) ((dxc) this.b).a.getSystemService("window");
                    ((dxc) this.b).setVisibility(8);
                    try {
                        windowManager.removeView((dxc) this.b);
                    } catch (Exception unused) {
                    }
                    OrientationHelper.cameraRotationDisabled = false;
                    return;
                }
                return;
            case 1:
                jxc jxcVar = (jxc) this.b;
                AnimatorSet animatorSet = jxcVar.R;
                jxcVar.K = false;
                jxcVar.U.e = false;
                if (jxcVar.V && animatorSet != null) {
                    animatorSet.cancel();
                    animatorSet.start();
                }
                jxcVar.c();
                return;
            case 2:
                ((rxc) this.b).e.setVisibility(8);
                return;
            case 3:
                ((ozc) this.b).o();
                return;
            case 4:
                k1d k1dVar = (k1d) this.b;
                if (k1dVar.S0 == animator) {
                    k1dVar.S0 = null;
                    return;
                }
                return;
            case 5:
                i1d i1dVar = (i1d) this.b;
                i1dVar.n = false;
                i1dVar.r = null;
                i1dVar.c.setLayerType(0, null);
                return;
            case 6:
                q1d q1dVar = (q1d) this.b;
                q1dVar.O = 0.0f;
                q1dVar.P = 0.0f;
                q1dVar.c0 = null;
                return;
            case 7:
                q2d q2dVar = (q2d) this.b;
                q2dVar.J = null;
                q2dVar.j0 = 1.0f;
                q2dVar.i0 = 0.0f;
                q2dVar.h0 = 0.0f;
                q2dVar.b();
                return;
            case 8:
                e4d e4dVar = (e4d) this.b;
                EditTextBoldCursor editTextBoldCursor = e4dVar.b;
                if (e4dVar.s == animator) {
                    e4dVar.s = null;
                    View view = e4dVar.a;
                    if (e4dVar.E) {
                        i = 4;
                    } else {
                        i = 0;
                    }
                    view.setVisibility(i);
                    if (e4dVar.E) {
                        i3 = 0;
                    }
                    editTextBoldCursor.setVisibility(i3);
                    if (e4dVar.E && !e4dVar.F) {
                        editTextBoldCursor.requestFocus();
                        bm.H3(editTextBoldCursor);
                        return;
                    }
                    return;
                }
                return;
            case 9:
                u4d u4dVar = (u4d) this.b;
                u4dVar.n = null;
                q2d q2dVar2 = u4dVar.d;
                if (u4dVar.x) {
                    i2 = 4;
                } else {
                    i2 = 0;
                }
                q2dVar2.setVisibility(i2);
                TextView textView = u4dVar.f;
                if (u4dVar.y) {
                    i3 = 0;
                }
                textView.setVisibility(i3);
                return;
            case 10:
                ((m9d) this.b).f0 = null;
                return;
            case 11:
                ((nad) ((pv) this.b).b).c.setVisibility(4);
                return;
            default:
                ((sed) this.b).L = null;
                return;
        }
    }
}
