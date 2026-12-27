package defpackage;

import java.util.Collections;
public final class qk0 implements Runnable {
    public final byte a;
    public final vk0 b;

    public qk0(vk0 vk0Var, byte b) {
        this.a = b;
        this.b = vk0Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        vk0 vk0Var = this.b;
        switch (b) {
            case 0:
                vk0Var.getClass();
                try {
                    vk0Var.o(Collections.singletonList(vk0.k), new rk0(vk0Var, (byte) 0));
                    return;
                } catch (Exception e) {
                    mk4.g(e, true);
                    return;
                }
            default:
                vk0Var.q();
                return;
        }
    }
}
