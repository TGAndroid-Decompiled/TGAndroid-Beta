package defpackage;

import org.telegram.ui.Dictation.DictationAsr;
public final class qo3 implements Runnable {
    public final byte a;
    public final uo3 b;

    public qo3(uo3 uo3Var, byte b) {
        this.a = b;
        this.b = uo3Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        uo3 uo3Var = this.b;
        switch (b) {
            case 0:
                DictationAsr.Q(uo3Var);
                return;
            default:
                DictationAsr.Q(uo3Var);
                return;
        }
    }
}
