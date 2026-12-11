package defpackage;

import android.view.View;
import org.telegram.ui.LanguageSelectActivity;
public final class b56 extends he3 {
    public final LanguageSelectActivity F;

    public b56(LanguageSelectActivity languageSelectActivity) {
        this.F = languageSelectActivity;
    }

    @Override
    public final void P(zf9 zf9Var) {
        View view;
        LanguageSelectActivity languageSelectActivity = this.F;
        languageSelectActivity.b.invalidate();
        ye9 ye9Var = languageSelectActivity.b;
        int i = ye9Var.D1;
        if (i != -1 && (view = ye9Var.E1) != null) {
            ye9Var.s1(i, view);
            ye9Var.invalidate();
        }
    }
}
