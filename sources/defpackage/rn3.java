package defpackage;

import org.telegram.ui.Dictation.DictationAsr;
public final class rn3 implements Runnable {
    public final byte a;
    public final un3 b;

    public rn3(un3 un3Var, byte b) {
        this.a = b;
        this.b = un3Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        un3 un3Var = this.b;
        switch (b) {
            case 0:
                DictationAsr.J(un3Var);
                return;
            default:
                DictationAsr.J(un3Var);
                return;
        }
    }
}
