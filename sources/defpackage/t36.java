package defpackage;

import android.view.View;
import org.telegram.ui.LanguageSelectActivity;
public final class t36 extends yd3 {
    public final LanguageSelectActivity F;

    public t36(LanguageSelectActivity languageSelectActivity) {
        this.F = languageSelectActivity;
    }

    @Override
    public final void P(ue9 ue9Var) {
        View view;
        LanguageSelectActivity languageSelectActivity = this.F;
        languageSelectActivity.b.invalidate();
        td9 td9Var = languageSelectActivity.b;
        int i = td9Var.D1;
        if (i != -1 && (view = td9Var.E1) != null) {
            td9Var.r1(i, view);
            td9Var.invalidate();
        }
    }
}
