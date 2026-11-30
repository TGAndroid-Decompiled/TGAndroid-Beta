package defpackage;

import org.telegram.ui.Dictation.DictationAsr;
public final class um3 implements Runnable {
    public final byte a;
    public final xm3 b;

    public um3(xm3 xm3Var, byte b) {
        this.a = b;
        this.b = xm3Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        xm3 xm3Var = this.b;
        switch (b) {
            case 0:
                DictationAsr.J(xm3Var);
                return;
            default:
                DictationAsr.J(xm3Var);
                return;
        }
    }
}
