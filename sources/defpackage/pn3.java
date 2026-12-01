package defpackage;

import org.telegram.ui.Dictation.DictationAsr;
public final class pn3 implements Runnable {
    public final byte a;
    public final sn3 b;

    public pn3(sn3 sn3Var, byte b) {
        this.a = b;
        this.b = sn3Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        sn3 sn3Var = this.b;
        switch (b) {
            case 0:
                DictationAsr.J(sn3Var);
                return;
            default:
                DictationAsr.J(sn3Var);
                return;
        }
    }
}
