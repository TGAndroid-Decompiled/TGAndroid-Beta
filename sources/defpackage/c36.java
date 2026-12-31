package defpackage;

import org.telegram.ui.LanguageSelectActivity;
public final class c36 extends ad3 {
    public final LanguageSelectActivity F;

    public c36(LanguageSelectActivity languageSelectActivity) {
        this.F = languageSelectActivity;
    }

    @Override
    public final void P(rc9 rc9Var) {
        LanguageSelectActivity languageSelectActivity = this.F;
        languageSelectActivity.b.invalidate();
        languageSelectActivity.b.G1();
    }
}
