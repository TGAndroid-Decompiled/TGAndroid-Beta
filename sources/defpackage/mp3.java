package defpackage;

import org.telegram.ui.Dictation.DictationAsr;
public final class mp3 implements Runnable {
    public final byte a;
    public final bl2 b;

    public mp3(bl2 bl2Var, byte b) {
        this.a = b;
        this.b = bl2Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        bl2 bl2Var = this.b;
        switch (b) {
            case 0:
                xp3[] xp3VarArr = DictationAsr.a;
                xp3 xp3Var = (xp3) bl2Var.b;
                if (DictationAsr.o(xp3Var) != 0) {
                    DictationAsr.s0(xp3Var);
                    return;
                }
                return;
            default:
                DictationAsr.O0((xp3) bl2Var.b, false, new Object());
                return;
        }
    }
}
