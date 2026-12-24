package defpackage;

import android.view.View;
import org.telegram.ui.LanguageSelectActivity;
public final class qc6 extends th3 {
    public final LanguageSelectActivity F;

    public qc6(LanguageSelectActivity languageSelectActivity) {
        this.F = languageSelectActivity;
    }

    @Override
    public final void P(vp9 vp9Var) {
        View view;
        LanguageSelectActivity languageSelectActivity = this.F;
        languageSelectActivity.b.invalidate();
        uo9 uo9Var = languageSelectActivity.b;
        int i = uo9Var.G1;
        if (i != -1 && (view = uo9Var.H1) != null) {
            uo9Var.t1(i, view);
            uo9Var.invalidate();
        }
    }
}
