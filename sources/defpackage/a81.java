package defpackage;

import org.telegram.messenger.Utilities;
public final class a81 implements Runnable {
    public final byte a;
    public final t81 b;
    public final p c;
    public final i81 d;

    public a81(t81 t81Var, p pVar, i81 i81Var, byte b) {
        this.a = b;
        this.b = t81Var;
        this.c = pVar;
        this.d = i81Var;
    }

    @Override
    public final void run() {
        switch (this.a) {
            case 0:
                Utilities.e.b(new a81(this.b, this.c, this.d, (byte) 1));
                return;
            default:
                this.b.o0(this.c, this.d);
                return;
        }
    }
}
