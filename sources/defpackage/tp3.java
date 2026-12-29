package defpackage;

import org.telegram.ui.Dictation.DictationAsr;
public final class tp3 implements Runnable {
    public final byte a;
    public final yp3 b;

    public tp3(yp3 yp3Var, byte b) {
        this.a = b;
        this.b = yp3Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        yp3 yp3Var = this.b;
        switch (b) {
            case 0:
                DictationAsr.e0(yp3Var);
                return;
            default:
                DictationAsr.e0(yp3Var);
                return;
        }
    }
}
