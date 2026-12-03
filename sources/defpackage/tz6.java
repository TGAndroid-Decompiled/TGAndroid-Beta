package defpackage;

import java.util.ArrayList;
public final class tz6 implements Runnable {
    public final byte a;
    public final zo3 b;
    public final az6 c;
    public final ArrayList d;
    public final vz6 e;

    public tz6(vz6 vz6Var, zo3 zo3Var, az6 az6Var, ArrayList arrayList, byte b) {
        this.a = b;
        this.e = vz6Var;
        this.b = zo3Var;
        this.c = az6Var;
        this.d = arrayList;
    }

    @Override
    public final void run() {
        byte b = this.a;
        ArrayList arrayList = this.d;
        az6 az6Var = this.c;
        vz6 vz6Var = this.e;
        zo3 zo3Var = this.b;
        switch (b) {
            case 0:
                zo3Var.V(vz6Var, az6Var, arrayList);
                return;
            default:
                zo3Var.V(vz6Var, az6Var, arrayList);
                return;
        }
    }
}
