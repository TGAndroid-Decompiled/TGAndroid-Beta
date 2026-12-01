package defpackage;

import org.telegram.ui.Dictation.DictationAsr;
public final class qn3 implements Runnable {
    public final byte a;
    public final tn3 b;

    public qn3(tn3 tn3Var, byte b) {
        this.a = b;
        this.b = tn3Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        tn3 tn3Var = this.b;
        switch (b) {
            case 0:
                DictationAsr.J(tn3Var);
                return;
            default:
                DictationAsr.J(tn3Var);
                return;
        }
    }
}
