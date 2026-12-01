package defpackage;

import android.content.Context;
import android.util.Pair;
import android.util.SparseArray;
import java.util.concurrent.CopyOnWriteArraySet;
public final class jk8 {
    public static final hc q = new hc((byte) 2);
    public final Context a;
    public final hk8 b;
    public final SparseArray c;
    public final boolean d;
    public final we3 e;
    public final ulb f;
    public final CopyOnWriteArraySet g;
    public final long h;
    public final wjc i;
    public hq j = new hq();
    public wlb k;
    public Pair l;
    public int m;
    public byte n;
    public long o;
    public int p;

    public jk8(wn3 wn3Var) {
        long j;
        this.a = (Context) wn3Var.d;
        hk8 hk8Var = (hk8) wn3Var.f;
        hk8Var.getClass();
        this.b = hk8Var;
        this.c = new SparseArray();
        mr5 mr5Var = or5.b;
        zd9 zd9Var = zd9.e;
        this.d = wn3Var.a;
        ulb ulbVar = (ulb) wn3Var.g;
        this.f = ulbVar;
        long j2 = wn3Var.c;
        if (j2 != -9223372036854775807L) {
            j = -j2;
        } else {
            j = -9223372036854775807L;
        }
        this.h = j;
        wjc wjcVar = (wjc) wn3Var.h;
        this.i = wjcVar;
        this.e = new we3((vjc) wn3Var.e, wjcVar, ulbVar);
        this.g = new CopyOnWriteArraySet();
        new jq4(new iq4());
        this.o = -9223372036854775807L;
        this.p = -1;
        this.n = (byte) 0;
    }
}
