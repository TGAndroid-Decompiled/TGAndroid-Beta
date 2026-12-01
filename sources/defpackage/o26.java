package defpackage;

import android.view.View;
import org.telegram.ui.LanguageSelectActivity;
public final class o26 extends fd3 {
    public final LanguageSelectActivity F;

    public o26(LanguageSelectActivity languageSelectActivity) {
        this.F = languageSelectActivity;
    }

    @Override
    public final void P(vc9 vc9Var) {
        View view;
        LanguageSelectActivity languageSelectActivity = this.F;
        languageSelectActivity.b.invalidate();
        qb9 qb9Var = languageSelectActivity.b;
        int i = qb9Var.D1;
        if (i != -1 && (view = qb9Var.E1) != null) {
            qb9Var.r1(i, view);
            qb9Var.invalidate();
        }
    }
}
