package defpackage;

import android.content.Context;
import android.util.Pair;
import android.util.SparseArray;
import java.util.concurrent.CopyOnWriteArraySet;
public final class lk8 {
    public static final hc q = new hc((byte) 2);
    public final Context a;
    public final jk8 b;
    public final SparseArray c;
    public final boolean d;
    public final we3 e;
    public final xlb f;
    public final CopyOnWriteArraySet g;
    public final long h;
    public final zjc i;
    public hq j = new hq();
    public zlb k;
    public Pair l;
    public int m;
    public byte n;
    public long o;
    public int p;

    public lk8(xn3 xn3Var) {
        long j;
        this.a = (Context) xn3Var.d;
        jk8 jk8Var = (jk8) xn3Var.f;
        jk8Var.getClass();
        this.b = jk8Var;
        this.c = new SparseArray();
        nr5 nr5Var = pr5.b;
        ce9 ce9Var = ce9.e;
        this.d = xn3Var.a;
        xlb xlbVar = (xlb) xn3Var.g;
        this.f = xlbVar;
        long j2 = xn3Var.c;
        if (j2 != -9223372036854775807L) {
            j = -j2;
        } else {
            j = -9223372036854775807L;
        }
        this.h = j;
        zjc zjcVar = (zjc) xn3Var.h;
        this.i = zjcVar;
        this.e = new we3((yjc) xn3Var.e, zjcVar, xlbVar);
        this.g = new CopyOnWriteArraySet();
        new kq4(new jq4());
        this.o = -9223372036854775807L;
        this.p = -1;
        this.n = (byte) 0;
    }
}
