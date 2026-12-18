package defpackage;

import org.telegram.ui.Dictation.DictationAsr;
public final class or3 implements Runnable {
    public final byte a;
    public final re3 b;

    public or3(re3 re3Var, byte b) {
        this.a = b;
        this.b = re3Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        re3 re3Var = this.b;
        switch (b) {
            case 0:
                yr3[] yr3VarArr = DictationAsr.a;
                yr3 yr3Var = (yr3) re3Var.b;
                if (DictationAsr.i(yr3Var) != 0) {
                    DictationAsr.h0(yr3Var);
                    return;
                }
                return;
            default:
                DictationAsr.C0((yr3) re3Var.b, false, new Object());
                return;
        }
    }
}
