package defpackage;

import android.view.View;
import org.telegram.ui.LanguageSelectActivity;
public final class j16 extends hd3 {
    public final LanguageSelectActivity F;

    public j16(LanguageSelectActivity languageSelectActivity) {
        this.F = languageSelectActivity;
    }

    @Override
    public final void P(xa9 xa9Var) {
        View view;
        LanguageSelectActivity languageSelectActivity = this.F;
        languageSelectActivity.b.invalidate();
        u99 u99Var = languageSelectActivity.b;
        int i = u99Var.D1;
        if (i != -1 && (view = u99Var.E1) != null) {
            u99Var.n1(i, view);
            u99Var.invalidate();
        }
    }
}
