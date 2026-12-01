package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.view.View;
import android.widget.TextView;
import org.telegram.ui.Components.EditTextBoldCursor;
public final class hxc extends AnimatorListenerAdapter {
    public final byte a;
    public final Object b;

    public hxc(Object obj, byte b) {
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
                ixc ixcVar = (ixc) obj;
                ixcVar.J = null;
                ixcVar.j0 = 1.0f;
                ixcVar.i0 = 0.0f;
                ixcVar.h0 = 0.0f;
                ixcVar.b();
                return;
            case 1:
                wyc wycVar = (wyc) obj;
                EditTextBoldCursor editTextBoldCursor = wycVar.b;
                if (wycVar.s == animator) {
                    wycVar.s = null;
                    View view = wycVar.a;
                    if (wycVar.E) {
                        i = 4;
                    } else {
                        i = 0;
                    }
                    view.setVisibility(i);
                    if (!wycVar.E) {
                        i3 = 4;
                    }
                    editTextBoldCursor.setVisibility(i3);
                    if (wycVar.E && !wycVar.F) {
                        editTextBoldCursor.requestFocus();
                        gl.F3(editTextBoldCursor);
                        return;
                    }
                    return;
                }
                return;
            case 2:
                mzc mzcVar = (mzc) obj;
                mzcVar.n = null;
                ixc ixcVar2 = mzcVar.d;
                if (mzcVar.x) {
                    i2 = 4;
                } else {
                    i2 = 0;
                }
                ixcVar2.setVisibility(i2);
                TextView textView = mzcVar.f;
                if (!mzcVar.y) {
                    i3 = 4;
                }
                textView.setVisibility(i3);
                return;
            case 3:
                ((z3d) obj).f0 = null;
                return;
            case 4:
                ((a5d) ((ru) obj).b).c.setVisibility(4);
                return;
            default:
                ((j9d) obj).L = null;
                return;
        }
    }
}
