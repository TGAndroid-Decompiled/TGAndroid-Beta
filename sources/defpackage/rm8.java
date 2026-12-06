package defpackage;

import android.content.Context;
import android.util.Pair;
import android.util.SparseArray;
import java.util.concurrent.CopyOnWriteArraySet;
public final class rm8 {
    public static final sc q = new sc((byte) 2);
    public final Context a;
    public final pm8 b;
    public final SparseArray c;
    public final boolean d;
    public final vf3 e;
    public final mob f;
    public final CopyOnWriteArraySet g;
    public final long h;
    public final smc i;
    public ar j = new ar();
    public oob k;
    public Pair l;
    public int m;
    public byte n;
    public long o;
    public int p;

    public rm8(yo3 yo3Var) {
        long j;
        this.a = (Context) yo3Var.d;
        pm8 pm8Var = (pm8) yo3Var.f;
        pm8Var.getClass();
        this.b = pm8Var;
        this.c = new SparseArray();
        ws5 ws5Var = ys5.b;
        ig9 ig9Var = ig9.e;
        this.d = yo3Var.a;
        mob mobVar = (mob) yo3Var.g;
        this.f = mobVar;
        long j2 = yo3Var.c;
        if (j2 != -9223372036854775807L) {
            j = -j2;
        } else {
            j = -9223372036854775807L;
        }
        this.h = j;
        smc smcVar = (smc) yo3Var.h;
        this.i = smcVar;
        this.e = new vf3((rmc) yo3Var.e, smcVar, mobVar);
        this.g = new CopyOnWriteArraySet();
        new or4(new nr4());
        this.o = -9223372036854775807L;
        this.p = -1;
        this.n = (byte) 0;
    }
}
