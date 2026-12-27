package defpackage;
public final class hi4 implements Runnable {
    public final byte a;
    public final String b;
    public final qi4 c;

    public hi4(String str, qi4 qi4Var, byte b) {
        this.a = b;
        this.b = str;
        this.c = qi4Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        qi4 qi4Var = this.c;
        String str = this.b;
        switch (b) {
            case 0:
                ni4.h(str).b(qi4Var);
                return;
            default:
                si4 h = ni4.h(str);
                h.c();
                h.l = qi4Var;
                h.d();
                return;
        }
    }
}
