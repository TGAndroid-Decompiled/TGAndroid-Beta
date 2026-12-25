package defpackage;

import org.telegram.ui.Dictation.DictationAsr;
public final class rs3 implements Runnable {
    public final byte a;
    public final z63 b;

    public rs3(z63 z63Var, byte b) {
        this.a = b;
        this.b = z63Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        z63 z63Var = this.b;
        switch (b) {
            case 0:
                dt3[] dt3VarArr = DictationAsr.a;
                dt3 dt3Var = (dt3) z63Var.b;
                if (DictationAsr.o(dt3Var) != 0) {
                    DictationAsr.s0(dt3Var);
                    return;
                }
                return;
            default:
                DictationAsr.O0((dt3) z63Var.b, false, new Object());
                return;
        }
    }
}
