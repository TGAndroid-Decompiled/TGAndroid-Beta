package defpackage;

import android.content.Context;
import android.util.Pair;
import android.util.SparseArray;
import java.util.concurrent.CopyOnWriteArraySet;
public final class km8 {
    public static final qc q = new qc((byte) 2);
    public final Context a;
    public final im8 b;
    public final SparseArray c;
    public final boolean d;
    public final pf3 e;
    public final eob f;
    public final CopyOnWriteArraySet g;
    public final long h;
    public final lmc i;
    public vq j = new vq();
    public gob k;
    public Pair l;
    public int m;
    public byte n;
    public long o;
    public int p;

    public km8(so3 so3Var) {
        long j;
        this.a = (Context) so3Var.d;
        im8 im8Var = (im8) so3Var.f;
        im8Var.getClass();
        this.b = im8Var;
        this.c = new SparseArray();
        ps5 ps5Var = rs5.b;
        yf9 yf9Var = yf9.e;
        this.d = so3Var.a;
        eob eobVar = (eob) so3Var.g;
        this.f = eobVar;
        long j2 = so3Var.c;
        if (j2 != -9223372036854775807L) {
            j = -j2;
        } else {
            j = -9223372036854775807L;
        }
        this.h = j;
        lmc lmcVar = (lmc) so3Var.h;
        this.i = lmcVar;
        this.e = new pf3((kmc) so3Var.e, lmcVar, eobVar);
        this.g = new CopyOnWriteArraySet();
        new mr4(new lr4());
        this.o = -9223372036854775807L;
        this.p = -1;
        this.n = (byte) 0;
    }
}
