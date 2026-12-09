package defpackage;

import org.telegram.ui.Dictation.DictationAsr;
public final class ro3 implements Runnable {
    public final byte a;
    public final vo3 b;

    public ro3(vo3 vo3Var, byte b) {
        this.a = b;
        this.b = vo3Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        vo3 vo3Var = this.b;
        switch (b) {
            case 0:
                DictationAsr.Q(vo3Var);
                return;
            default:
                DictationAsr.Q(vo3Var);
                return;
        }
    }
}
