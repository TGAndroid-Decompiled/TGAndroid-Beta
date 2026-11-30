package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import org.telegram.ui.Components.ThemeEditorView;
import org.telegram.ui.Components.s;
public final class qrb extends AnimatorListenerAdapter {
    public final byte a;
    public final ThemeEditorView b;

    public qrb(ThemeEditorView themeEditorView, byte b) {
        this.a = b;
        this.b = themeEditorView;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        ThemeEditorView themeEditorView = this.b;
        switch (b) {
            case 0:
                s sVar = themeEditorView.c;
                if (sVar != null) {
                    sVar.setBackground(null);
                    themeEditorView.j.removeView(themeEditorView.c);
                    return;
                }
                return;
            default:
                pqb.v1(themeEditorView.o, true, false, false);
                themeEditorView.a();
                return;
        }
    }
}
