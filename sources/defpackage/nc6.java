package defpackage;

import org.telegram.ui.LanguageSelectActivity;
public final class nc6 extends rh3 {
    public final LanguageSelectActivity F;

    public nc6(LanguageSelectActivity languageSelectActivity) {
        this.F = languageSelectActivity;
    }

    @Override
    public final void P(vo9 vo9Var) {
        LanguageSelectActivity languageSelectActivity = this.F;
        languageSelectActivity.b.invalidate();
        languageSelectActivity.b.G1();
    }
}
