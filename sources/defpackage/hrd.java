package defpackage;

import android.util.Log;
public final class hrd implements Runnable {
    public final byte a;
    public final vrd b;

    public hrd(vrd vrdVar, byte b) {
        this.a = b;
        this.b = vrdVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        vrd vrdVar = this.b;
        switch (b) {
            case 0:
                ek6 ek6Var = vrd.i;
                Log.i(ek6Var.a, ek6Var.d("transfer with type = %d has timed out", Integer.valueOf(vrdVar.e)));
                vrdVar.b(101);
                return;
            default:
                sm9 sm9Var = new sm9(vrdVar, (byte) 26);
                bia biaVar = vrdVar.f;
                o5f.h(biaVar);
                biaVar.a(sm9Var);
                return;
        }
    }
}
