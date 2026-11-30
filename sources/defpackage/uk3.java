package defpackage;

import java.util.ArrayList;
public final class uk3 implements Runnable {
    public final byte a;
    public final vk3 b;

    public uk3(vk3 vk3Var, byte b) {
        this.a = b;
        this.b = vk3Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        vk3 vk3Var = this.b;
        switch (b) {
            case 0:
                vk3Var.c = false;
                vk3Var.b.run();
                ArrayList arrayList = vk3Var.h;
                if (arrayList.isEmpty() || System.currentTimeMillis() - vk3Var.f > 3600000) {
                    arrayList.clear();
                    vk3Var.e = false;
                    vk3Var.g = null;
                    vk3Var.a();
                    return;
                }
                return;
            default:
                vk3Var.i = false;
                return;
        }
    }
}
