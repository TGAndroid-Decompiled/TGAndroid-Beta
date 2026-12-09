package defpackage;

import android.view.View;
import org.telegram.ui.LanguageSelectActivity;
public final class e56 extends je3 {
    public final LanguageSelectActivity F;

    public e56(LanguageSelectActivity languageSelectActivity) {
        this.F = languageSelectActivity;
    }

    @Override
    public final void P(ig9 ig9Var) {
        View view;
        LanguageSelectActivity languageSelectActivity = this.F;
        languageSelectActivity.b.invalidate();
        hf9 hf9Var = languageSelectActivity.b;
        int i = hf9Var.D1;
        if (i != -1 && (view = hf9Var.E1) != null) {
            hf9Var.s1(i, view);
            hf9Var.invalidate();
        }
    }
}
