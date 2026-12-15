package defpackage;

import android.view.View;
import org.telegram.ui.LanguageSelectActivity;
public final class c66 extends ve3 {
    public final LanguageSelectActivity F;

    public c66(LanguageSelectActivity languageSelectActivity) {
        this.F = languageSelectActivity;
    }

    @Override
    public final void P(hh9 hh9Var) {
        View view;
        LanguageSelectActivity languageSelectActivity = this.F;
        languageSelectActivity.b.invalidate();
        gg9 gg9Var = languageSelectActivity.b;
        int i = gg9Var.D1;
        if (i != -1 && (view = gg9Var.E1) != null) {
            gg9Var.s1(i, view);
            gg9Var.invalidate();
        }
    }
}
