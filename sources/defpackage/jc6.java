package defpackage;

import org.telegram.ui.LanguageSelectActivity;
public final class jc6 implements Runnable {
    public final byte a;
    public final LanguageSelectActivity b;

    public jc6(LanguageSelectActivity languageSelectActivity, byte b) {
        this.a = b;
        this.b = languageSelectActivity;
    }

    @Override
    public final void run() {
        byte b = this.a;
        LanguageSelectActivity languageSelectActivity = this.b;
        switch (b) {
            case 0:
                languageSelectActivity.s0();
                return;
            case 1:
                languageSelectActivity.a.f();
                return;
            default:
                languageSelectActivity.o0();
                return;
        }
    }
}
