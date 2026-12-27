package defpackage;
public final class q71 implements Runnable {
    public final byte a;
    public final s71 b;
    public final r71 c;

    public q71(s71 s71Var, r71 r71Var, byte b) {
        this.a = b;
        this.b = s71Var;
        this.c = r71Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        r71 r71Var = this.c;
        s71 s71Var = this.b;
        switch (b) {
            case 0:
                s71Var.a.post(new q71(s71Var, r71Var, (byte) 1));
                return;
            default:
                s71Var.f0 = false;
                ac2 ac2Var = s71Var.a;
                ac2Var.getMessageObject().N0 = true;
                r71Var.f.clear();
                ac2Var.invalidate();
                return;
        }
    }
}
