package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.view.View;
import android.widget.TextView;
import org.telegram.ui.Components.EditTextBoldCursor;
public final class ivc extends AnimatorListenerAdapter {
    public final byte a;
    public final Object b;

    public ivc(Object obj, byte b) {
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
                ((nvc) obj).e.setVisibility(8);
                return;
            case 1:
                ((kxc) obj).f();
                return;
            case 2:
                hzc hzcVar = (hzc) obj;
                if (hzcVar.S0 == animator) {
                    hzcVar.S0 = null;
                    return;
                }
                return;
            case 3:
                fzc fzcVar = (fzc) obj;
                fzcVar.n = false;
                fzcVar.r = null;
                fzcVar.c.setLayerType(0, null);
                return;
            case 4:
                nzc nzcVar = (nzc) obj;
                nzcVar.O = 0.0f;
                nzcVar.P = 0.0f;
                nzcVar.c0 = null;
                return;
            case 5:
                m0d m0dVar = (m0d) obj;
                m0dVar.J = null;
                m0dVar.j0 = 1.0f;
                m0dVar.i0 = 0.0f;
                m0dVar.h0 = 0.0f;
                m0dVar.b();
                return;
            case 6:
                y1d y1dVar = (y1d) obj;
                EditTextBoldCursor editTextBoldCursor = y1dVar.b;
                if (y1dVar.s == animator) {
                    y1dVar.s = null;
                    View view = y1dVar.a;
                    if (y1dVar.E) {
                        i = 4;
                    } else {
                        i = 0;
                    }
                    view.setVisibility(i);
                    if (!y1dVar.E) {
                        i3 = 4;
                    }
                    editTextBoldCursor.setVisibility(i3);
                    if (y1dVar.E && !y1dVar.F) {
                        editTextBoldCursor.requestFocus();
                        am.H3(editTextBoldCursor);
                        return;
                    }
                    return;
                }
                return;
            case 7:
                o2d o2dVar = (o2d) obj;
                o2dVar.n = null;
                m0d m0dVar2 = o2dVar.d;
                if (o2dVar.x) {
                    i2 = 4;
                } else {
                    i2 = 0;
                }
                m0dVar2.setVisibility(i2);
                TextView textView = o2dVar.f;
                if (!o2dVar.y) {
                    i3 = 4;
                }
                textView.setVisibility(i3);
                return;
            case 8:
                ((g7d) obj).f0 = null;
                return;
            case 9:
                ((h8d) ((ov) obj).b).c.setVisibility(4);
                return;
            default:
                ((ocd) obj).L = null;
                return;
        }
    }
}
