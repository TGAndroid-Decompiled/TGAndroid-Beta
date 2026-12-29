package defpackage;

import android.util.Log;
public final class ijg implements Runnable {
    public final byte a;
    public final xjg b;

    public ijg(xjg xjgVar, byte b) {
        this.a = b;
        this.b = xjgVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        xjg xjgVar = this.b;
        switch (b) {
            case 0:
                zl6 zl6Var = xjg.i;
                Log.i(zl6Var.a, zl6Var.d("transfer with type = %d has timed out", Integer.valueOf(xjgVar.e)));
                xjgVar.b(101);
                return;
            default:
                tjg tjgVar = new tjg(xjgVar);
                bka bkaVar = xjgVar.f;
                ryh.h(bkaVar);
                bkaVar.a(tjgVar);
                return;
        }
    }
}
