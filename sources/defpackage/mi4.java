package defpackage;
public final class mi4 implements Runnable {
    public final byte a;
    public final String b;
    public final vi4 c;

    public mi4(String str, vi4 vi4Var, byte b) {
        this.a = b;
        this.b = str;
        this.c = vi4Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        vi4 vi4Var = this.c;
        String str = this.b;
        switch (b) {
            case 0:
                si4.h(str).b(vi4Var);
                return;
            default:
                xi4 h = si4.h(str);
                h.c();
                h.l = vi4Var;
                h.d();
                return;
        }
    }
}
