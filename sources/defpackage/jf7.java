package defpackage;

import android.util.SparseArray;
import java.util.ArrayList;
import org.telegram.messenger.Utilities;
public final class jf7 implements Runnable {
    public final byte a = 1;
    public final mk7 b;
    public final long c;
    public final int d;
    public final long e;
    public final Object f;
    public final Object h;
    public final Object n;
    public final Object r;

    public jf7(mk7 mk7Var, ArrayList arrayList, long j, vkd vkdVar, bxb bxbVar, sp6 sp6Var, int i, long j2) {
        this.b = mk7Var;
        this.f = arrayList;
        this.c = j;
        this.h = vkdVar;
        this.n = bxbVar;
        this.r = sp6Var;
        this.d = i;
        this.e = j2;
    }

    @Override
    public final void run() {
        int i = 0;
        switch (this.a) {
            case 0:
                mk7 mk7Var = this.b;
                boolean[] zArr = (boolean[]) this.f;
                cn7 cn7Var = (cn7) this.h;
                long j = this.c;
                ?? r8 = (Runnable[]) this.n;
                long j2 = this.e;
                int i2 = this.d;
                bk7 bk7Var = (bk7) this.r;
                if (!zArr[0]) {
                    nm.h3(new ig(mk7Var, zArr, cn7Var.R(j), r8, j2, i2, bk7Var, (byte) 3));
                    return;
                }
                return;
            default:
                mk7 mk7Var2 = this.b;
                ArrayList arrayList = (ArrayList) this.f;
                long j3 = this.c;
                vkd vkdVar = (vkd) this.h;
                bxb bxbVar = (bxb) this.n;
                sp6 sp6Var = (sp6) this.r;
                int i3 = this.d;
                long j4 = this.e;
                if (!arrayList.isEmpty()) {
                    SparseArray sparseArray = new SparseArray();
                    int size = arrayList.size();
                    while (i < size) {
                        Object obj = arrayList.get(i);
                        int i4 = i + 1;
                        nyc nycVar = (nyc) obj;
                        ArrayList arrayList2 = arrayList;
                        long[] h2 = mk7Var2.getMessagesStorage().h2(nycVar.random_id, -j3, null, nycVar.id, 0, -1, 0);
                        if (h2 != null) {
                            sparseArray.put(nycVar.id, h2);
                        }
                        i = i4;
                        arrayList = arrayList2;
                    }
                    if (sparseArray.size() != 0) {
                        nm.h3(new ig7(mk7Var2, sparseArray, (byte) 1));
                    }
                }
                Utilities.d.b(new uh7(mk7Var2, vkdVar, j3, bxbVar, sp6Var, i3, j4));
                return;
        }
    }

    public jf7(mk7 mk7Var, boolean[] zArr, cn7 cn7Var, long j, Runnable[] runnableArr, long j2, int i, bk7 bk7Var) {
        this.b = mk7Var;
        this.f = zArr;
        this.h = cn7Var;
        this.c = j;
        this.n = runnableArr;
        this.e = j2;
        this.d = i;
        this.r = bk7Var;
    }
}
