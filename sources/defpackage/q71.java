package defpackage;

import org.telegram.messenger.Utilities;
public final class q71 implements Runnable {
    public final byte a;
    public final i81 b;
    public final p c;
    public final y71 d;

    public q71(i81 i81Var, p pVar, y71 y71Var, byte b) {
        this.a = b;
        this.b = i81Var;
        this.c = pVar;
        this.d = y71Var;
    }

    @Override
    public final void run() {
        switch (this.a) {
            case 0:
                Utilities.e.b(new q71(this.b, this.c, this.d, (byte) 1));
                return;
            default:
                this.b.h0(this.c, this.d);
                return;
        }
    }
}
