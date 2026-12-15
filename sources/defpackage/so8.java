package defpackage;

import android.content.Context;
import android.util.Pair;
import android.util.SparseArray;
import java.util.concurrent.CopyOnWriteArraySet;
public final class so8 {
    public static final tc q = new tc((byte) 2);
    public final Context a;
    public final qo8 b;
    public final SparseArray c;
    public final boolean d;
    public final lg3 e;
    public final arb f;
    public final CopyOnWriteArraySet g;
    public final long h;
    public final gpc i;
    public ir j = new ir();
    public crb k;
    public Pair l;
    public int m;
    public byte n;
    public long o;
    public int p;

    public so8(pp3 pp3Var) {
        long j;
        this.a = (Context) pp3Var.d;
        qo8 qo8Var = (qo8) pp3Var.f;
        qo8Var.getClass();
        this.b = qo8Var;
        this.c = new SparseArray();
        xu5 xu5Var = zu5.b;
        ji9 ji9Var = ji9.e;
        this.d = pp3Var.a;
        arb arbVar = (arb) pp3Var.g;
        this.f = arbVar;
        long j2 = pp3Var.c;
        if (j2 != -9223372036854775807L) {
            j = -j2;
        } else {
            j = -9223372036854775807L;
        }
        this.h = j;
        gpc gpcVar = (gpc) pp3Var.h;
        this.i = gpcVar;
        this.e = new lg3((fpc) pp3Var.e, gpcVar, arbVar);
        this.g = new CopyOnWriteArraySet();
        new is4(new hs4());
        this.o = -9223372036854775807L;
        this.p = -1;
        this.n = (byte) 0;
    }
}
