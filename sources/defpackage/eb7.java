package defpackage;

import android.util.SparseArray;
import java.util.ArrayList;
import org.telegram.messenger.Utilities;
public final class eb7 implements Runnable {
    public final byte a = 1;
    public final gg7 b;
    public final long c;
    public final int d;
    public final long e;
    public final Object f;
    public final Object h;
    public final Object n;
    public final Object r;

    public eb7(gg7 gg7Var, ArrayList arrayList, long j, qtd qtdVar, iqb iqbVar, bm6 bm6Var, int i, long j2) {
        this.b = gg7Var;
        this.f = arrayList;
        this.c = j;
        this.h = qtdVar;
        this.n = iqbVar;
        this.r = bm6Var;
        this.d = i;
        this.e = j2;
    }

    @Override
    public final void run() {
        int i = 0;
        switch (this.a) {
            case 0:
                gg7 gg7Var = this.b;
                boolean[] zArr = (boolean[]) this.f;
                wi7 wi7Var = (wi7) this.h;
                long j = this.c;
                ?? r8 = (Runnable[]) this.n;
                long j2 = this.e;
                int i2 = this.d;
                vf7 vf7Var = (vf7) this.r;
                if (!zArr[0]) {
                    pm.h3(new jg(gg7Var, zArr, wi7Var.R(j), r8, j2, i2, vf7Var, (byte) 3));
                    return;
                }
                return;
            default:
                gg7 gg7Var2 = this.b;
                ArrayList arrayList = (ArrayList) this.f;
                long j3 = this.c;
                qtd qtdVar = (qtd) this.h;
                iqb iqbVar = (iqb) this.n;
                bm6 bm6Var = (bm6) this.r;
                int i3 = this.d;
                long j4 = this.e;
                if (!arrayList.isEmpty()) {
                    SparseArray sparseArray = new SparseArray();
                    int size = arrayList.size();
                    while (i < size) {
                        Object obj = arrayList.get(i);
                        int i4 = i + 1;
                        v4d v4dVar = (v4d) obj;
                        ArrayList arrayList2 = arrayList;
                        long[] h2 = gg7Var2.getMessagesStorage().h2(v4dVar.random_id, -j3, null, v4dVar.id, 0, -1, 0);
                        if (h2 != null) {
                            sparseArray.put(v4dVar.id, h2);
                        }
                        i = i4;
                        arrayList = arrayList2;
                    }
                    if (sparseArray.size() != 0) {
                        pm.h3(new hc7(gg7Var2, sparseArray, (byte) 1));
                    }
                }
                Utilities.d.b(new pd7(gg7Var2, qtdVar, j3, iqbVar, bm6Var, i3, j4));
                return;
        }
    }

    public eb7(gg7 gg7Var, boolean[] zArr, wi7 wi7Var, long j, Runnable[] runnableArr, long j2, int i, vf7 vf7Var) {
        this.b = gg7Var;
        this.f = zArr;
        this.h = wi7Var;
        this.c = j;
        this.n = runnableArr;
        this.e = j2;
        this.d = i;
        this.r = vf7Var;
    }
}
