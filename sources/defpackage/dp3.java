package defpackage;

import org.telegram.ui.Dictation.DictationAsr;
public final class dp3 implements Runnable {
    public final byte a;
    public final hp3 b;

    public dp3(hp3 hp3Var, byte b) {
        this.a = b;
        this.b = hp3Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        hp3 hp3Var = this.b;
        switch (b) {
            case 0:
                DictationAsr.R(hp3Var);
                return;
            default:
                DictationAsr.R(hp3Var);
                return;
        }
    }
}
