package defpackage;

import org.telegram.ui.LanguageSelectActivity;
public final class f36 implements Runnable {
    public final byte a;
    public final LanguageSelectActivity b;

    public f36(LanguageSelectActivity languageSelectActivity, byte b) {
        this.a = b;
        this.b = languageSelectActivity;
    }

    @Override
    public final void run() {
        byte b = this.a;
        LanguageSelectActivity languageSelectActivity = this.b;
        switch (b) {
            case 0:
                languageSelectActivity.l0();
                return;
            case 1:
                languageSelectActivity.a.f();
                return;
            default:
                languageSelectActivity.h0();
                return;
        }
    }
}
