package defpackage;

import org.telegram.ui.Dictation.DictationAsr;
public final class ts3 implements Runnable {
    public final byte a;
    public final b73 b;

    public ts3(b73 b73Var, byte b) {
        this.a = b;
        this.b = b73Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        b73 b73Var = this.b;
        switch (b) {
            case 0:
                ft3[] ft3VarArr = DictationAsr.a;
                ft3 ft3Var = (ft3) b73Var.b;
                if (DictationAsr.o(ft3Var) != 0) {
                    DictationAsr.s0(ft3Var);
                    return;
                }
                return;
            default:
                DictationAsr.O0((ft3) b73Var.b, false, new Object());
                return;
        }
    }
}
