package defpackage;

import android.view.View;
import org.telegram.ui.LanguageSelectActivity;
public final class o66 extends qe3 {
    public final LanguageSelectActivity F;

    public o66(LanguageSelectActivity languageSelectActivity) {
        this.F = languageSelectActivity;
    }

    @Override
    public final void P(cj9 cj9Var) {
        View view;
        LanguageSelectActivity languageSelectActivity = this.F;
        languageSelectActivity.b.invalidate();
        bi9 bi9Var = languageSelectActivity.b;
        int i = bi9Var.D1;
        if (i != -1 && (view = bi9Var.E1) != null) {
            bi9Var.t1(i, view);
            bi9Var.invalidate();
        }
    }
}
