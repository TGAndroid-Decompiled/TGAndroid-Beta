package defpackage;
public final class mi6 implements Runnable {
    public final byte a;
    public final vi6 b;
    public final int c;

    public mi6(vi6 vi6Var, int i, byte b) {
        this.a = b;
        this.b = vi6Var;
        this.c = i;
    }

    @Override
    public final void run() {
        byte b = this.a;
        int i = this.c;
        vi6 vi6Var = this.b;
        switch (b) {
            case 0:
                hm.c3(new mi6(vi6Var, i, (byte) 1));
                return;
            case 1:
                vi6Var.z(i);
                return;
            default:
                vi6Var.f.f[i].D(1.0f);
                return;
        }
    }
}
