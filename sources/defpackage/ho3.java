package defpackage;

import org.telegram.ui.Dictation.DictationAsr;
public final class ho3 implements Runnable {
    public final byte a;
    public final lo3 b;

    public ho3(lo3 lo3Var, byte b) {
        this.a = b;
        this.b = lo3Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        lo3 lo3Var = this.b;
        switch (b) {
            case 0:
                DictationAsr.M(lo3Var);
                return;
            default:
                DictationAsr.M(lo3Var);
                return;
        }
    }
}
