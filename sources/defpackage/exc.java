package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.view.View;
import android.widget.TextView;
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
        byte b = this.a;
        int i3 = 0;
        Object obj = this.b;
        switch (b) {
            case 0:
                fxc fxcVar = (fxc) obj;
                fxcVar.J = null;
                fxcVar.j0 = 1.0f;
                fxcVar.i0 = 0.0f;
                fxcVar.h0 = 0.0f;
                fxcVar.b();
                return;
            case 1:
                tyc tycVar = (tyc) obj;
                EditTextBoldCursor editTextBoldCursor = tycVar.b;
                if (tycVar.s == animator) {
                    tycVar.s = null;
                    View view = tycVar.a;
                    if (tycVar.E) {
                        i = 4;
                    } else {
                        i = 0;
                    }
                    view.setVisibility(i);
                    if (!tycVar.E) {
                        i3 = 4;
                    }
                    editTextBoldCursor.setVisibility(i3);
                    if (tycVar.E && !tycVar.F) {
                        editTextBoldCursor.requestFocus();
                        gl.F3(editTextBoldCursor);
                        return;
                    }
                    return;
                }
                return;
            case 2:
                jzc jzcVar = (jzc) obj;
                jzcVar.n = null;
                fxc fxcVar2 = jzcVar.d;
                if (jzcVar.x) {
                    i2 = 4;
                } else {
                    i2 = 0;
                }
                fxcVar2.setVisibility(i2);
                TextView textView = jzcVar.f;
                if (!jzcVar.y) {
                    i3 = 4;
                }
                textView.setVisibility(i3);
                return;
            case 3:
                ((w3d) obj).f0 = null;
                return;
            case 4:
                ((x4d) ((ru) obj).b).c.setVisibility(4);
                return;
            default:
                ((g9d) obj).L = null;
                return;
        }
    }
}
