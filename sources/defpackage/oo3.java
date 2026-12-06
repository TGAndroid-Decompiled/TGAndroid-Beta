package defpackage;

import org.telegram.ui.Dictation.DictationAsr;
public final class oo3 implements Runnable {
    public final byte a;
    public final so3 b;

    public oo3(so3 so3Var, byte b) {
        this.a = b;
        this.b = so3Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        so3 so3Var = this.b;
        switch (b) {
            case 0:
                DictationAsr.Q(so3Var);
                return;
            default:
                DictationAsr.Q(so3Var);
                return;
        }
    }
}
