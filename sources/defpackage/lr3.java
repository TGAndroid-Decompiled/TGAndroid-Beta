package defpackage;

import org.telegram.ui.Dictation.DictationAsr;
public final class lr3 implements Runnable {
    public final byte a;
    public final yr3 b;

    public lr3(yr3 yr3Var, byte b) {
        this.a = b;
        this.b = yr3Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        yr3 yr3Var = this.b;
        switch (b) {
            case 0:
                DictationAsr.U(yr3Var);
                return;
            default:
                DictationAsr.U(yr3Var);
                return;
        }
    }
}
