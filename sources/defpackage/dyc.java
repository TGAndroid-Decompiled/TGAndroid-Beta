package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.view.View;
import android.widget.TextView;
import org.telegram.ui.Components.EditTextBoldCursor;
public final class dyc extends AnimatorListenerAdapter {
    public final byte a;
    public final Object b;

    public dyc(Object obj, byte b) {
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
                eyc eycVar = (eyc) obj;
                eycVar.J = null;
                eycVar.j0 = 1.0f;
                eycVar.i0 = 0.0f;
                eycVar.h0 = 0.0f;
                eycVar.b();
                return;
            case 1:
                szc szcVar = (szc) obj;
                EditTextBoldCursor editTextBoldCursor = szcVar.b;
                if (szcVar.s == animator) {
                    szcVar.s = null;
                    View view = szcVar.a;
                    if (szcVar.E) {
                        i = 4;
                    } else {
                        i = 0;
                    }
                    view.setVisibility(i);
                    if (!szcVar.E) {
                        i3 = 4;
                    }
                    editTextBoldCursor.setVisibility(i3);
                    if (szcVar.E && !szcVar.F) {
                        editTextBoldCursor.requestFocus();
                        ol.F3(editTextBoldCursor);
                        return;
                    }
                    return;
                }
                return;
            case 2:
                i0d i0dVar = (i0d) obj;
                i0dVar.n = null;
                eyc eycVar2 = i0dVar.d;
                if (i0dVar.x) {
                    i2 = 4;
                } else {
                    i2 = 0;
                }
                eycVar2.setVisibility(i2);
                TextView textView = i0dVar.f;
                if (!i0dVar.y) {
                    i3 = 4;
                }
                textView.setVisibility(i3);
                return;
            case 3:
                ((y4d) obj).f0 = null;
                return;
            case 4:
                ((z5d) ((ev) obj).b).c.setVisibility(4);
                return;
            default:
                ((iad) obj).L = null;
                return;
        }
    }
}
