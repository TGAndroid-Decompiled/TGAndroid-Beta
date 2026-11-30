package defpackage;

import java.util.ArrayList;
public final class uv9 implements Runnable {
    public final byte a;
    public final wv9 b;

    public uv9(wv9 wv9Var, byte b) {
        this.a = b;
        this.b = wv9Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        wv9 wv9Var = this.b;
        switch (b) {
            case 0:
                wv9Var.o = false;
                wv9Var.l = false;
                return;
            case 1:
                wv9Var.o = false;
                return;
            case 2:
                wv9Var.k();
                return;
            case 3:
                wv9Var.g(false);
                return;
            default:
                if (!wv9Var.o) {
                    wv9Var.o = true;
                    ArrayList arrayList = new ArrayList(wv9Var.j);
                    rg7 a0 = rg7.a0(wv9Var.a);
                    a0.a.c(new hp9(wv9Var, a0, arrayList, (byte) 7));
                    return;
                }
                return;
        }
    }
}
