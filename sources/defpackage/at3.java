package defpackage;

import org.telegram.ui.Dictation.DictationAsr;
public final class at3 implements Runnable {
    public final byte a;
    public final ft3 b;

    public at3(ft3 ft3Var, byte b) {
        this.a = b;
        this.b = ft3Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        ft3 ft3Var = this.b;
        switch (b) {
            case 0:
                DictationAsr.e0(ft3Var);
                return;
            default:
                DictationAsr.e0(ft3Var);
                return;
        }
    }
}
