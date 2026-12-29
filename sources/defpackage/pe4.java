package defpackage;
public final class pe4 implements Runnable {
    public final byte a;
    public final String b;
    public final ye4 c;

    public pe4(String str, ye4 ye4Var, byte b) {
        this.a = b;
        this.b = str;
        this.c = ye4Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        ye4 ye4Var = this.c;
        String str = this.b;
        switch (b) {
            case 0:
                ve4.h(str).b(ye4Var);
                return;
            default:
                bf4 h = ve4.h(str);
                h.c();
                h.l = ye4Var;
                h.d();
                return;
        }
    }
}
