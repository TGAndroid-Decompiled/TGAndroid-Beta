package defpackage;
public final class ud4 implements Runnable {
    public final byte a;
    public final String b;
    public final ee4 c;

    public ud4(String str, ee4 ee4Var, byte b) {
        this.a = b;
        this.b = str;
        this.c = ee4Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        ee4 ee4Var = this.c;
        String str = this.b;
        switch (b) {
            case 0:
                be4.h(str).b(ee4Var);
                return;
            default:
                ge4 h = be4.h(str);
                h.c();
                h.l = ee4Var;
                h.d();
                return;
        }
    }
}
