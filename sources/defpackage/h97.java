package defpackage;

import java.util.ArrayList;
public final class h97 implements Runnable {
    public final byte a;
    public final ei3 b;
    public final o87 c;
    public final ArrayList d;
    public final j97 e;

    public h97(j97 j97Var, ei3 ei3Var, o87 o87Var, ArrayList arrayList, byte b) {
        this.a = b;
        this.e = j97Var;
        this.b = ei3Var;
        this.c = o87Var;
        this.d = arrayList;
    }

    @Override
    public final void run() {
        byte b = this.a;
        ArrayList arrayList = this.d;
        o87 o87Var = this.c;
        j97 j97Var = this.e;
        ei3 ei3Var = this.b;
        switch (b) {
            case 0:
                ei3Var.N0(j97Var, o87Var, arrayList);
                return;
            default:
                ei3Var.N0(j97Var, o87Var, arrayList);
                return;
        }
    }
}
