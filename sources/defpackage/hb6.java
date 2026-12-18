package defpackage;

import android.view.View;
import org.telegram.ui.LanguageSelectActivity;
public final class hb6 extends pg3 {
    public final LanguageSelectActivity F;

    public hb6(LanguageSelectActivity languageSelectActivity) {
        this.F = languageSelectActivity;
    }

    @Override
    public final void P(co9 co9Var) {
        View view;
        LanguageSelectActivity languageSelectActivity = this.F;
        languageSelectActivity.b.invalidate();
        bn9 bn9Var = languageSelectActivity.b;
        int i = bn9Var.G1;
        if (i != -1 && (view = bn9Var.H1) != null) {
            bn9Var.s1(i, view);
            bn9Var.invalidate();
        }
    }
}
