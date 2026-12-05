package defpackage;

import android.util.Log;
public final class kqd implements Runnable {
    public final byte a;
    public final yqd b;

    public kqd(yqd yqdVar, byte b) {
        this.a = b;
        this.b = yqdVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        yqd yqdVar = this.b;
        switch (b) {
            case 0:
                ui6 ui6Var = yqd.i;
                Log.i(ui6Var.a, ui6Var.d("transfer with type = %d has timed out", Integer.valueOf(yqdVar.e)));
                yqdVar.b(101);
                return;
            default:
                egd egdVar = new egd(yqdVar, (byte) 4);
                vga vgaVar = yqdVar.f;
                n4f.h(vgaVar);
                vgaVar.a(egdVar);
                return;
        }
    }
}
