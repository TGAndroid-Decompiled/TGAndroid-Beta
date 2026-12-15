package defpackage;

import android.util.Log;
public final class etd implements Runnable {
    public final byte a;
    public final std b;

    public etd(std stdVar, byte b) {
        this.a = b;
        this.b = stdVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        std stdVar = this.b;
        switch (b) {
            case 0:
                cl6 cl6Var = std.i;
                Log.i(cl6Var.a, cl6Var.d("transfer with type = %d has timed out", Integer.valueOf(stdVar.e)));
                stdVar.b(101);
                return;
            default:
                a09 a09Var = new a09(stdVar, (byte) 29);
                hja hjaVar = stdVar.f;
                l7f.h(hjaVar);
                hjaVar.a(a09Var);
                return;
        }
    }
}
