package defpackage;
public final class tk7 implements Runnable {
    public final byte a;
    public final vk7 b;

    public tk7(vk7 vk7Var, byte b) {
        this.a = b;
        this.b = vk7Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        vk7 vk7Var = this.b;
        switch (b) {
            case 0:
                vk7Var.A();
                return;
            case 1:
                vk7Var.a();
                return;
            default:
                vk7Var.p(true);
                return;
        }
    }
}
