package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.view.View;
import android.widget.TextView;
import org.telegram.ui.Components.EditTextBoldCursor;
public final class ixc extends AnimatorListenerAdapter {
    public final byte a;
    public final Object b;

    public ixc(Object obj, byte b) {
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
                jxc jxcVar = (jxc) obj;
                jxcVar.J = null;
                jxcVar.j0 = 1.0f;
                jxcVar.i0 = 0.0f;
                jxcVar.h0 = 0.0f;
                jxcVar.b();
                return;
            case 1:
                yyc yycVar = (yyc) obj;
                EditTextBoldCursor editTextBoldCursor = yycVar.b;
                if (yycVar.s == animator) {
                    yycVar.s = null;
                    View view = yycVar.a;
                    if (yycVar.E) {
                        i = 4;
                    } else {
                        i = 0;
                    }
                    view.setVisibility(i);
                    if (!yycVar.E) {
                        i3 = 4;
                    }
                    editTextBoldCursor.setVisibility(i3);
                    if (yycVar.E && !yycVar.F) {
                        editTextBoldCursor.requestFocus();
                        gl.F3(editTextBoldCursor);
                        return;
                    }
                    return;
                }
                return;
            case 2:
                ozc ozcVar = (ozc) obj;
                ozcVar.n = null;
                jxc jxcVar2 = ozcVar.d;
                if (ozcVar.x) {
                    i2 = 4;
                } else {
                    i2 = 0;
                }
                jxcVar2.setVisibility(i2);
                TextView textView = ozcVar.f;
                if (!ozcVar.y) {
                    i3 = 4;
                }
                textView.setVisibility(i3);
                return;
            case 3:
                ((a4d) obj).f0 = null;
                return;
            case 4:
                ((c5d) ((ru) obj).b).c.setVisibility(4);
                return;
            default:
                ((k9d) obj).L = null;
                return;
        }
    }
}
