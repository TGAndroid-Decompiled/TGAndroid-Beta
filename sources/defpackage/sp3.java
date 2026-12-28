package defpackage;

import org.telegram.ui.Dictation.DictationAsr;
public final class sp3 implements Runnable {
    public final byte a;
    public final xp3 b;

    public sp3(xp3 xp3Var, byte b) {
        this.a = b;
        this.b = xp3Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        xp3 xp3Var = this.b;
        switch (b) {
            case 0:
                DictationAsr.e0(xp3Var);
                return;
            default:
                DictationAsr.e0(xp3Var);
                return;
        }
    }
}
