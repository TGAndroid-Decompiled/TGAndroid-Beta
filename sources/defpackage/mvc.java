package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.AnimatorSet;
import android.view.View;
import android.widget.TextView;
import org.telegram.ui.Components.EditTextBoldCursor;
public final class mvc extends AnimatorListenerAdapter {
    public final byte a;
    public final Object b;

    public mvc(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        int i;
        int i2;
        byte b = this.a;
        int i3 = 4;
        Object obj = this.b;
        switch (b) {
            case 0:
                ovc ovcVar = (ovc) obj;
                AnimatorSet animatorSet = ovcVar.R;
                ovcVar.K = false;
                ovcVar.U.e = false;
                if (ovcVar.V && animatorSet != null) {
                    animatorSet.cancel();
                    animatorSet.start();
                }
                ovcVar.c();
                return;
            case 1:
                ((wvc) obj).e.setVisibility(8);
                return;
            case 2:
                ((txc) obj).f();
                return;
            case 3:
                ozc ozcVar = (ozc) obj;
                if (ozcVar.S0 == animator) {
                    ozcVar.S0 = null;
                    return;
                }
                return;
            case 4:
                mzc mzcVar = (mzc) obj;
                mzcVar.n = false;
                mzcVar.r = null;
                mzcVar.c.setLayerType(0, null);
                return;
            case 5:
                vzc vzcVar = (vzc) obj;
                vzcVar.O = 0.0f;
                vzcVar.P = 0.0f;
                vzcVar.c0 = null;
                return;
            case 6:
                v0d v0dVar = (v0d) obj;
                v0dVar.J = null;
                v0dVar.j0 = 1.0f;
                v0dVar.i0 = 0.0f;
                v0dVar.h0 = 0.0f;
                v0dVar.b();
                return;
            case 7:
                i2d i2dVar = (i2d) obj;
                EditTextBoldCursor editTextBoldCursor = i2dVar.b;
                if (i2dVar.s == animator) {
                    i2dVar.s = null;
                    View view = i2dVar.a;
                    if (i2dVar.E) {
                        i = 4;
                    } else {
                        i = 0;
                    }
                    view.setVisibility(i);
                    if (i2dVar.E) {
                        i3 = 0;
                    }
                    editTextBoldCursor.setVisibility(i3);
                    if (i2dVar.E && !i2dVar.F) {
                        editTextBoldCursor.requestFocus();
                        bm.H3(editTextBoldCursor);
                        return;
                    }
                    return;
                }
                return;
            case 8:
                z2d z2dVar = (z2d) obj;
                z2dVar.n = null;
                v0d v0dVar2 = z2dVar.d;
                if (z2dVar.x) {
                    i2 = 4;
                } else {
                    i2 = 0;
                }
                v0dVar2.setVisibility(i2);
                TextView textView = z2dVar.f;
                if (z2dVar.y) {
                    i3 = 0;
                }
                textView.setVisibility(i3);
                return;
            case 9:
                ((p7d) obj).f0 = null;
                return;
            case 10:
                ((q8d) ((pv) obj).b).c.setVisibility(4);
                return;
            default:
                ((wcd) obj).L = null;
                return;
        }
    }
}
