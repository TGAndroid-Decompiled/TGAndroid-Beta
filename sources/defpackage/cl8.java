package defpackage;

import android.content.Context;
import android.util.Pair;
import android.util.SparseArray;
import java.util.concurrent.CopyOnWriteArraySet;
public final class cl8 {
    public static final pc q = new pc((byte) 2);
    public final Context a;
    public final al8 b;
    public final SparseArray c;
    public final boolean d;
    public final pf3 e;
    public final qmb f;
    public final CopyOnWriteArraySet g;
    public final long h;
    public final wkc i;
    public uq j = new uq();
    public smb k;
    public Pair l;
    public int m;
    public byte n;
    public long o;
    public int p;

    public cl8(ro3 ro3Var) {
        long j;
        this.a = (Context) ro3Var.d;
        al8 al8Var = (al8) ro3Var.f;
        al8Var.getClass();
        this.b = al8Var;
        this.c = new SparseArray();
        gs5 gs5Var = is5.b;
        se9 se9Var = se9.e;
        this.d = ro3Var.a;
        qmb qmbVar = (qmb) ro3Var.g;
        this.f = qmbVar;
        long j2 = ro3Var.c;
        if (j2 != -9223372036854775807L) {
            j = -j2;
        } else {
            j = -9223372036854775807L;
        }
        this.h = j;
        wkc wkcVar = (wkc) ro3Var.h;
        this.i = wkcVar;
        this.e = new pf3((vkc) ro3Var.e, wkcVar, qmbVar);
        this.g = new CopyOnWriteArraySet();
        new cr4(new br4());
        this.o = -9223372036854775807L;
        this.p = -1;
        this.n = (byte) 0;
    }
}
