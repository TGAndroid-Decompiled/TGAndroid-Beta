package defpackage;

import android.view.View;
import org.telegram.ui.LanguageSelectActivity;
public final class r16 extends lc3 {
    public final LanguageSelectActivity F;

    public r16(LanguageSelectActivity languageSelectActivity) {
        this.F = languageSelectActivity;
    }

    @Override
    public final void P(ub9 ub9Var) {
        View view;
        LanguageSelectActivity languageSelectActivity = this.F;
        languageSelectActivity.b.invalidate();
        ra9 ra9Var = languageSelectActivity.b;
        int i = ra9Var.D1;
        if (i != -1 && (view = ra9Var.E1) != null) {
            ra9Var.o1(i, view);
            ra9Var.invalidate();
        }
    }
}
