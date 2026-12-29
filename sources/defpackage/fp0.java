package defpackage;

import java.util.ArrayList;
public final class fp0 implements Runnable {
    public final byte a;
    public final bxb b;
    public final int c;
    public final ArrayList d;
    public final ubf e;

    public fp0(bxb bxbVar, int i, ArrayList arrayList, ubf ubfVar, byte b) {
        this.a = b;
        this.b = bxbVar;
        this.c = i;
        this.d = arrayList;
        this.e = ubfVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        ubf ubfVar = this.e;
        ArrayList arrayList = this.d;
        int i = this.c;
        bxb bxbVar = this.b;
        switch (b) {
            case 0:
                if (bxbVar == null) {
                    mp0.o(i, arrayList);
                }
                ubfVar.a(arrayList);
                return;
            default:
                if (bxbVar == null) {
                    mp0.o(i, arrayList);
                }
                ubfVar.a(arrayList);
                return;
        }
    }
}
