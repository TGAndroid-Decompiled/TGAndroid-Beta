package defpackage;

import android.content.Context;
import android.util.Pair;
import android.util.SparseArray;
import java.util.concurrent.CopyOnWriteArraySet;
public final class oo8 {
    public static final tc q = new tc((byte) 2);
    public final Context a;
    public final mo8 b;
    public final SparseArray c;
    public final boolean d;
    public final lg3 e;
    public final pqb f;
    public final CopyOnWriteArraySet g;
    public final long h;
    public final xoc i;
    public ir j = new ir();
    public rqb k;
    public Pair l;
    public int m;
    public byte n;
    public long o;
    public int p;

    public oo8(np3 np3Var) {
        long j;
        this.a = (Context) np3Var.d;
        mo8 mo8Var = (mo8) np3Var.f;
        mo8Var.getClass();
        this.b = mo8Var;
        this.c = new SparseArray();
        uu5 uu5Var = wu5.b;
        fi9 fi9Var = fi9.e;
        this.d = np3Var.a;
        pqb pqbVar = (pqb) np3Var.g;
        this.f = pqbVar;
        long j2 = np3Var.c;
        if (j2 != -9223372036854775807L) {
            j = -j2;
        } else {
            j = -9223372036854775807L;
        }
        this.h = j;
        xoc xocVar = (xoc) np3Var.h;
        this.i = xocVar;
        this.e = new lg3((woc) np3Var.e, xocVar, pqbVar);
        this.g = new CopyOnWriteArraySet();
        new fs4(new es4());
        this.o = -9223372036854775807L;
        this.p = -1;
        this.n = (byte) 0;
    }
}
