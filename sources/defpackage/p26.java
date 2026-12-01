package defpackage;

import android.view.View;
import org.telegram.ui.LanguageSelectActivity;
public final class p26 extends fd3 {
    public final LanguageSelectActivity F;

    public p26(LanguageSelectActivity languageSelectActivity) {
        this.F = languageSelectActivity;
    }

    @Override
    public final void P(yc9 yc9Var) {
        View view;
        LanguageSelectActivity languageSelectActivity = this.F;
        languageSelectActivity.b.invalidate();
        tb9 tb9Var = languageSelectActivity.b;
        int i = tb9Var.D1;
        if (i != -1 && (view = tb9Var.E1) != null) {
            tb9Var.r1(i, view);
            tb9Var.invalidate();
        }
    }
}
