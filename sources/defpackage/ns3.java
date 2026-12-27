package defpackage;

import org.telegram.ui.Dictation.DictationAsr;
public final class ns3 implements Runnable {
    public final byte a;
    public final t63 b;

    public ns3(t63 t63Var, byte b) {
        this.a = b;
        this.b = t63Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        t63 t63Var = this.b;
        switch (b) {
            case 0:
                ys3[] ys3VarArr = DictationAsr.a;
                ys3 ys3Var = (ys3) t63Var.b;
                if (DictationAsr.o(ys3Var) != 0) {
                    DictationAsr.s0(ys3Var);
                    return;
                }
                return;
            default:
                DictationAsr.O0((ys3) t63Var.b, false, new Object());
                return;
        }
    }
}
