package defpackage;

import org.telegram.ui.LanguageSelectActivity;
public final class k66 extends qe3 {
    public final LanguageSelectActivity F;

    public k66(LanguageSelectActivity languageSelectActivity) {
        this.F = languageSelectActivity;
    }

    @Override
    public final void P(kg9 kg9Var) {
        LanguageSelectActivity languageSelectActivity = this.F;
        languageSelectActivity.b.invalidate();
        languageSelectActivity.b.G1();
    }
}
