package defpackage;

import android.content.Context;
import android.util.Pair;
import android.util.SparseArray;
import java.util.concurrent.CopyOnWriteArraySet;
public final class nk8 {
    public static final hc q = new hc((byte) 2);
    public final Context a;
    public final lk8 b;
    public final SparseArray c;
    public final boolean d;
    public final we3 e;
    public final ylb f;
    public final CopyOnWriteArraySet g;
    public final long h;
    public final ckc i;
    public hq j = new hq();
    public amb k;
    public Pair l;
    public int m;
    public byte n;
    public long o;
    public int p;

    public nk8(wn3 wn3Var) {
        long j;
        this.a = (Context) wn3Var.d;
        lk8 lk8Var = (lk8) wn3Var.f;
        lk8Var.getClass();
        this.b = lk8Var;
        this.c = new SparseArray();
        mr5 mr5Var = or5.b;
        de9 de9Var = de9.e;
        this.d = wn3Var.a;
        ylb ylbVar = (ylb) wn3Var.g;
        this.f = ylbVar;
        long j2 = wn3Var.c;
        if (j2 != -9223372036854775807L) {
            j = -j2;
        } else {
            j = -9223372036854775807L;
        }
        this.h = j;
        ckc ckcVar = (ckc) wn3Var.h;
        this.i = ckcVar;
        this.e = new we3((bkc) wn3Var.e, ckcVar, ylbVar);
        this.g = new CopyOnWriteArraySet();
        new jq4(new iq4());
        this.o = -9223372036854775807L;
        this.p = -1;
        this.n = (byte) 0;
    }
}
