package defpackage;

import android.view.View;
import org.telegram.ui.LanguageSelectActivity;
public final class i36 extends yd3 {
    public final LanguageSelectActivity F;

    public i36(LanguageSelectActivity languageSelectActivity) {
        this.F = languageSelectActivity;
    }

    @Override
    public final void P(od9 od9Var) {
        View view;
        LanguageSelectActivity languageSelectActivity = this.F;
        languageSelectActivity.b.invalidate();
        lc9 lc9Var = languageSelectActivity.b;
        int i = lc9Var.D1;
        if (i != -1 && (view = lc9Var.E1) != null) {
            lc9Var.s1(i, view);
            lc9Var.invalidate();
        }
    }
}
