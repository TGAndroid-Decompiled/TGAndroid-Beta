package defpackage;
public final class g16 implements Runnable {
    public final byte a;
    public final i16 b;
    public final tg8 c;

    public g16(i16 i16Var, tg8 tg8Var, byte b) {
        this.a = b;
        this.b = i16Var;
        this.c = tg8Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        tg8 tg8Var = this.c;
        i16 i16Var = this.b;
        switch (b) {
            case 0:
                cm.f3(new g16(i16Var, tg8Var, (byte) 1));
                return;
            default:
                i16Var.i = tg8Var.a;
                return;
        }
    }
}
