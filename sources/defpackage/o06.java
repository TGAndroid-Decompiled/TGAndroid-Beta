package defpackage;

import android.view.View;
import org.telegram.ui.LanguageSelectActivity;
public final class o06 extends ic3 {
    public final LanguageSelectActivity F;

    public o06(LanguageSelectActivity languageSelectActivity) {
        this.F = languageSelectActivity;
    }

    @Override
    public final void P(na9 na9Var) {
        View view;
        LanguageSelectActivity languageSelectActivity = this.F;
        languageSelectActivity.b.invalidate();
        l99 l99Var = languageSelectActivity.b;
        int i = l99Var.D1;
        if (i != -1 && (view = l99Var.E1) != null) {
            l99Var.o1(i, view);
            l99Var.invalidate();
        }
    }
}
