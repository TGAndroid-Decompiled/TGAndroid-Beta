package defpackage;

import android.view.View;
import org.telegram.ui.LanguageSelectActivity;
public final class a66 extends ve3 {
    public final LanguageSelectActivity F;

    public a66(LanguageSelectActivity languageSelectActivity) {
        this.F = languageSelectActivity;
    }

    @Override
    public final void P(fh9 fh9Var) {
        View view;
        LanguageSelectActivity languageSelectActivity = this.F;
        languageSelectActivity.b.invalidate();
        eg9 eg9Var = languageSelectActivity.b;
        int i = eg9Var.D1;
        if (i != -1 && (view = eg9Var.E1) != null) {
            eg9Var.s1(i, view);
            eg9Var.invalidate();
        }
    }
}
