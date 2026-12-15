package defpackage;
public final class tb9 implements Runnable {
    public final byte a;
    public final sp0 b;
    public final jb9 c;

    public tb9(sp0 sp0Var, jb9 jb9Var, byte b) {
        this.a = b;
        this.b = sp0Var;
        this.c = jb9Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        jb9 jb9Var = this.c;
        sp0 sp0Var = this.b;
        switch (b) {
            case 0:
                bm.f3(new tb9(sp0Var, jb9Var, (byte) 1));
                return;
            default:
                sp0Var.removeView(jb9Var);
                return;
        }
    }
}
