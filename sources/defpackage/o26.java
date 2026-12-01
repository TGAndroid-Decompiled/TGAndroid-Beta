package defpackage;

import android.view.View;
import org.telegram.ui.LanguageSelectActivity;
public final class o26 extends fd3 {
    public final LanguageSelectActivity F;

    public o26(LanguageSelectActivity languageSelectActivity) {
        this.F = languageSelectActivity;
    }

    @Override
    public final void P(zc9 zc9Var) {
        View view;
        LanguageSelectActivity languageSelectActivity = this.F;
        languageSelectActivity.b.invalidate();
        ub9 ub9Var = languageSelectActivity.b;
        int i = ub9Var.D1;
        if (i != -1 && (view = ub9Var.E1) != null) {
            ub9Var.r1(i, view);
            ub9Var.invalidate();
        }
    }
}
