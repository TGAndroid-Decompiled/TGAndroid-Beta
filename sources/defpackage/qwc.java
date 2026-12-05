package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.view.View;
import android.widget.TextView;
import org.telegram.ui.Components.EditTextBoldCursor;
public final class qwc extends AnimatorListenerAdapter {
    public final byte a;
    public final Object b;

    public qwc(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        int i;
        int i2;
        byte b = this.a;
        int i3 = 0;
        Object obj = this.b;
        switch (b) {
            case 0:
                ((twc) obj).f();
                return;
            case 1:
                pyc pycVar = (pyc) obj;
                if (pycVar.S0 == animator) {
                    pycVar.S0 = null;
                    return;
                }
                return;
            case 2:
                nyc nycVar = (nyc) obj;
                nycVar.n = false;
                nycVar.r = null;
                nycVar.c.setLayerType(0, null);
                return;
            case 3:
                wyc wycVar = (wyc) obj;
                wycVar.O = 0.0f;
                wycVar.P = 0.0f;
                wycVar.c0 = null;
                return;
            case 4:
                vzc vzcVar = (vzc) obj;
                vzcVar.J = null;
                vzcVar.j0 = 1.0f;
                vzcVar.i0 = 0.0f;
                vzcVar.h0 = 0.0f;
                vzcVar.b();
                return;
            case 5:
                h1d h1dVar = (h1d) obj;
                EditTextBoldCursor editTextBoldCursor = h1dVar.b;
                if (h1dVar.s == animator) {
                    h1dVar.s = null;
                    View view = h1dVar.a;
                    if (h1dVar.E) {
                        i = 4;
                    } else {
                        i = 0;
                    }
                    view.setVisibility(i);
                    if (!h1dVar.E) {
                        i3 = 4;
                    }
                    editTextBoldCursor.setVisibility(i3);
                    if (h1dVar.E && !h1dVar.F) {
                        editTextBoldCursor.requestFocus();
                        pl.G3(editTextBoldCursor);
                        return;
                    }
                    return;
                }
                return;
            case 6:
                w1d w1dVar = (w1d) obj;
                w1dVar.n = null;
                vzc vzcVar2 = w1dVar.d;
                if (w1dVar.x) {
                    i2 = 4;
                } else {
                    i2 = 0;
                }
                vzcVar2.setVisibility(i2);
                TextView textView = w1dVar.f;
                if (!w1dVar.y) {
                    i3 = 4;
                }
                textView.setVisibility(i3);
                return;
            case 7:
                ((o6d) obj).f0 = null;
                return;
            case 8:
                ((p7d) ((fv) obj).b).c.setVisibility(4);
                return;
            default:
                ((xbd) obj).L = null;
                return;
        }
    }
}
