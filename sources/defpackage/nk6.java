package defpackage;
public final class nk6 implements Runnable {
    public final byte a;
    public final vk6 b;
    public final int c;

    public nk6(vk6 vk6Var, int i, byte b) {
        this.a = b;
        this.b = vk6Var;
        this.c = i;
    }

    @Override
    public final void run() {
        byte b = this.a;
        int i = this.c;
        vk6 vk6Var = this.b;
        switch (b) {
            case 0:
                ol.d3(new nk6(vk6Var, i, (byte) 1));
                return;
            case 1:
                vk6Var.z(i);
                return;
            default:
                vk6Var.f.f[i].E(1.0f);
                return;
        }
    }
}
