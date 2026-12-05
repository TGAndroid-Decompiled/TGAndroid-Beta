package defpackage;

import org.telegram.ui.Dictation.DictationAsr;
public final class io3 implements Runnable {
    public final byte a;
    public final mo3 b;

    public io3(mo3 mo3Var, byte b) {
        this.a = b;
        this.b = mo3Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        mo3 mo3Var = this.b;
        switch (b) {
            case 0:
                DictationAsr.Q(mo3Var);
                return;
            default:
                DictationAsr.Q(mo3Var);
                return;
        }
    }
}
