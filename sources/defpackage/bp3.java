package defpackage;

import org.telegram.ui.Dictation.DictationAsr;
public final class bp3 implements Runnable {
    public final byte a;
    public final ue3 b;

    public bp3(ue3 ue3Var, byte b) {
        this.a = b;
        this.b = ue3Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        ue3 ue3Var = this.b;
        switch (b) {
            case 0:
                np3[] np3VarArr = DictationAsr.a;
                np3 np3Var = (np3) ue3Var.b;
                if (DictationAsr.o(np3Var) != 0) {
                    DictationAsr.s0(np3Var);
                    return;
                }
                return;
            default:
                DictationAsr.O0((np3) ue3Var.b, false, new Object());
                return;
        }
    }
}
