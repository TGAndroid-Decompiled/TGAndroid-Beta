package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.view.View;
import android.widget.TextView;
import org.telegram.ui.Components.EditTextBoldCursor;
public final class eyc extends AnimatorListenerAdapter {
    public final byte a;
    public final Object b;

    public eyc(Object obj, byte b) {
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
                fyc fycVar = (fyc) obj;
                fycVar.J = null;
                fycVar.j0 = 1.0f;
                fycVar.i0 = 0.0f;
                fycVar.h0 = 0.0f;
                fycVar.b();
                return;
            case 1:
                tzc tzcVar = (tzc) obj;
                EditTextBoldCursor editTextBoldCursor = tzcVar.b;
                if (tzcVar.s == animator) {
                    tzcVar.s = null;
                    View view = tzcVar.a;
                    if (tzcVar.E) {
                        i = 4;
                    } else {
                        i = 0;
                    }
                    view.setVisibility(i);
                    if (!tzcVar.E) {
                        i3 = 4;
                    }
                    editTextBoldCursor.setVisibility(i3);
                    if (tzcVar.E && !tzcVar.F) {
                        editTextBoldCursor.requestFocus();
                        ol.F3(editTextBoldCursor);
                        return;
                    }
                    return;
                }
                return;
            case 2:
                j0d j0dVar = (j0d) obj;
                j0dVar.n = null;
                fyc fycVar2 = j0dVar.d;
                if (j0dVar.x) {
                    i2 = 4;
                } else {
                    i2 = 0;
                }
                fycVar2.setVisibility(i2);
                TextView textView = j0dVar.f;
                if (!j0dVar.y) {
                    i3 = 4;
                }
                textView.setVisibility(i3);
                return;
            case 3:
                ((z4d) obj).f0 = null;
                return;
            case 4:
                ((a6d) ((ev) obj).b).c.setVisibility(4);
                return;
            default:
                ((jad) obj).L = null;
                return;
        }
    }
}
