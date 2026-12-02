package defpackage;

import android.view.View;
import org.telegram.ui.LanguageSelectActivity;
public final class j36 extends yd3 {
    public final LanguageSelectActivity F;

    public j36(LanguageSelectActivity languageSelectActivity) {
        this.F = languageSelectActivity;
    }

    @Override
    public final void P(pd9 pd9Var) {
        View view;
        LanguageSelectActivity languageSelectActivity = this.F;
        languageSelectActivity.b.invalidate();
        mc9 mc9Var = languageSelectActivity.b;
        int i = mc9Var.D1;
        if (i != -1 && (view = mc9Var.E1) != null) {
            mc9Var.s1(i, view);
            mc9Var.invalidate();
        }
    }
}
