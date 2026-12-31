package defpackage;

import org.telegram.ui.Dictation.DictationAsr;
public final class do3 implements Runnable {
    public final byte a;
    public final io3 b;

    public do3(io3 io3Var, byte b) {
        this.a = b;
        this.b = io3Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        io3 io3Var = this.b;
        switch (b) {
            case 0:
                DictationAsr.e0(io3Var);
                return;
            default:
                DictationAsr.e0(io3Var);
                return;
        }
    }
}
