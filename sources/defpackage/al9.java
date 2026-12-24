package defpackage;

import org.telegram.tgnet.TLObject;
public final class al9 implements Runnable {
    public final byte a;
    public final jl9 b;
    public final TLObject c;

    public al9(jl9 jl9Var, TLObject tLObject, byte b) {
        this.a = b;
        this.b = jl9Var;
        this.c = tLObject;
    }

    @Override
    public final void run() {
        byte b = this.a;
        TLObject tLObject = this.c;
        jl9 jl9Var = this.b;
        switch (b) {
            case 0:
                j38.f(jl9Var.b).d(new al9(jl9Var, tLObject, (byte) 1));
                return;
            default:
                jl9Var.b(tLObject);
                return;
        }
    }
}
