package defpackage;
public final class nk8 implements Runnable {
    public final byte a;
    public final vk8 b;

    public nk8(vk8 vk8Var, boolean z) {
        this.a = (byte) 0;
        this.b = vk8Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        vk8 vk8Var = this.b;
        switch (b) {
            case 0:
                hm.c3(new nk8(vk8Var, (byte) 3));
                bd2 bd2Var = vk8Var.M;
                if (bd2Var != null) {
                    bd2Var.setVisibility(0);
                    bd2 bd2Var2 = vk8Var.M;
                    bd2Var2.d6 = null;
                    bd2Var2.invalidate();
                }
                su1 su1Var = vk8Var.f0;
                if (su1Var != null) {
                    hm.c3(su1Var);
                    vk8Var.f0 = null;
                    return;
                }
                return;
            case 1:
                vk8Var.b(false);
                return;
            case 2:
                vk8Var.b(false);
                return;
            default:
                vk8Var.c();
                return;
        }
    }

    public nk8(vk8 vk8Var, byte b) {
        this.a = b;
        this.b = vk8Var;
    }
}
