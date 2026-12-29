package defpackage;

import org.telegram.ui.Dictation.DictationAsr;
public final class np3 implements Runnable {
    public final byte a;
    public final cl2 b;

    public np3(cl2 cl2Var, byte b) {
        this.a = b;
        this.b = cl2Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        cl2 cl2Var = this.b;
        switch (b) {
            case 0:
                yp3[] yp3VarArr = DictationAsr.a;
                yp3 yp3Var = (yp3) cl2Var.b;
                if (DictationAsr.o(yp3Var) != 0) {
                    DictationAsr.s0(yp3Var);
                    return;
                }
                return;
            default:
                DictationAsr.O0((yp3) cl2Var.b, false, new Object());
                return;
        }
    }
}
