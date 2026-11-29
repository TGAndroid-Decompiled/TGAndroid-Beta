package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.view.View;
import android.widget.TextView;
import org.telegram.ui.Components.EditTextBoldCursor;
public final class dvc extends AnimatorListenerAdapter {
    public final byte a;
    public final Object b;

    public dvc(Object obj, byte b) {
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
                evc evcVar = (evc) obj;
                evcVar.J = null;
                evcVar.j0 = 1.0f;
                evcVar.i0 = 0.0f;
                evcVar.h0 = 0.0f;
                evcVar.b();
                return;
            case 1:
                twc twcVar = (twc) obj;
                EditTextBoldCursor editTextBoldCursor = twcVar.b;
                if (twcVar.s == animator) {
                    twcVar.s = null;
                    View view = twcVar.a;
                    if (twcVar.E) {
                        i = 4;
                    } else {
                        i = 0;
                    }
                    view.setVisibility(i);
                    if (!twcVar.E) {
                        i3 = 4;
                    }
                    editTextBoldCursor.setVisibility(i3);
                    if (twcVar.E && !twcVar.F) {
                        editTextBoldCursor.requestFocus();
                        hm.E3(editTextBoldCursor);
                        return;
                    }
                    return;
                }
                return;
            case 2:
                ixc ixcVar = (ixc) obj;
                ixcVar.n = null;
                evc evcVar2 = ixcVar.d;
                if (ixcVar.x) {
                    i2 = 4;
                } else {
                    i2 = 0;
                }
                evcVar2.setVisibility(i2);
                TextView textView = ixcVar.f;
                if (!ixcVar.y) {
                    i3 = 4;
                }
                textView.setVisibility(i3);
                return;
            case 3:
                ((p1d) obj).f0 = null;
                return;
            case 4:
                ((q2d) ((sv) obj).b).c.setVisibility(4);
                return;
            default:
                ((a7d) obj).L = null;
                return;
        }
    }
}
