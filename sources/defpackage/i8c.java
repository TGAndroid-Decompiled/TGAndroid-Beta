package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import org.telegram.ui.Components.ThemeEditorView;
import org.telegram.ui.Components.t;
public final class i8c extends AnimatorListenerAdapter {
    public final byte a;
    public final ThemeEditorView b;

    public i8c(ThemeEditorView themeEditorView, byte b) {
        this.a = b;
        this.b = themeEditorView;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        ThemeEditorView themeEditorView = this.b;
        switch (b) {
            case 0:
                t tVar = themeEditorView.c;
                if (tVar != null) {
                    tVar.setBackground(null);
                    themeEditorView.j.removeView(themeEditorView.c);
                    return;
                }
                return;
            default:
                d7c.w1(themeEditorView.o, true, false, false);
                themeEditorView.a();
                return;
        }
    }
}
