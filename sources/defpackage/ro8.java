package defpackage;

import android.content.Context;
import android.util.Pair;
import android.util.SparseArray;
import java.util.concurrent.CopyOnWriteArraySet;
public final class ro8 {
    public static final tc q = new tc((byte) 2);
    public final Context a;
    public final po8 b;
    public final SparseArray c;
    public final boolean d;
    public final lg3 e;
    public final wqb f;
    public final CopyOnWriteArraySet g;
    public final long h;
    public final epc i;
    public ir j = new ir();
    public yqb k;
    public Pair l;
    public int m;
    public byte n;
    public long o;
    public int p;

    public ro8(pp3 pp3Var) {
        long j;
        this.a = (Context) pp3Var.d;
        po8 po8Var = (po8) pp3Var.f;
        po8Var.getClass();
        this.b = po8Var;
        this.c = new SparseArray();
        wu5 wu5Var = yu5.b;
        ii9 ii9Var = ii9.e;
        this.d = pp3Var.a;
        wqb wqbVar = (wqb) pp3Var.g;
        this.f = wqbVar;
        long j2 = pp3Var.c;
        if (j2 != -9223372036854775807L) {
            j = -j2;
        } else {
            j = -9223372036854775807L;
        }
        this.h = j;
        epc epcVar = (epc) pp3Var.h;
        this.i = epcVar;
        this.e = new lg3((dpc) pp3Var.e, epcVar, wqbVar);
        this.g = new CopyOnWriteArraySet();
        new hs4(new gs4());
        this.o = -9223372036854775807L;
        this.p = -1;
        this.n = (byte) 0;
    }
}
