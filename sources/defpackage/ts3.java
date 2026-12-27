package defpackage;

import org.telegram.ui.Dictation.DictationAsr;
public final class ts3 implements Runnable {
    public final byte a;
    public final ys3 b;

    public ts3(ys3 ys3Var, byte b) {
        this.a = b;
        this.b = ys3Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        ys3 ys3Var = this.b;
        switch (b) {
            case 0:
                DictationAsr.e0(ys3Var);
                return;
            default:
                DictationAsr.e0(ys3Var);
                return;
        }
    }
}
