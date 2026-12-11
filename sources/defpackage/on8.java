package defpackage;

import android.content.Context;
import android.util.Pair;
import android.util.SparseArray;
import java.util.concurrent.CopyOnWriteArraySet;
public final class on8 {
    public static final sc q = new sc((byte) 2);
    public final Context a;
    public final mn8 b;
    public final SparseArray c;
    public final boolean d;
    public final yf3 e;
    public final epb f;
    public final CopyOnWriteArraySet g;
    public final long h;
    public final dnc i;
    public hr j = new hr();
    public gpb k;
    public Pair l;
    public int m;
    public byte n;
    public long o;
    public int p;

    public on8(ap3 ap3Var) {
        long j;
        this.a = (Context) ap3Var.d;
        mn8 mn8Var = (mn8) ap3Var.f;
        mn8Var.getClass();
        this.b = mn8Var;
        this.c = new SparseArray();
        zt5 zt5Var = bu5.b;
        dh9 dh9Var = dh9.e;
        this.d = ap3Var.a;
        epb epbVar = (epb) ap3Var.g;
        this.f = epbVar;
        long j2 = ap3Var.c;
        if (j2 != -9223372036854775807L) {
            j = -j2;
        } else {
            j = -9223372036854775807L;
        }
        this.h = j;
        dnc dncVar = (dnc) ap3Var.h;
        this.i = dncVar;
        this.e = new yf3((cnc) ap3Var.e, dncVar, epbVar);
        this.g = new CopyOnWriteArraySet();
        new sr4(new rr4());
        this.o = -9223372036854775807L;
        this.p = -1;
        this.n = (byte) 0;
    }
}
