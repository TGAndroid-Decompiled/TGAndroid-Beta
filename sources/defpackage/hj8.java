package defpackage;

import android.content.Context;
import android.util.Pair;
import android.util.SparseArray;
import java.util.concurrent.CopyOnWriteArraySet;
public final class hj8 {
    public static final ic q = new ic((byte) 2);
    public final Context a;
    public final fj8 b;
    public final SparseArray c;
    public final boolean d;
    public final be3 e;
    public final skb f;
    public final CopyOnWriteArraySet g;
    public final long h;
    public final uic i;
    public iq j = new iq();
    public ukb k;
    public Pair l;
    public int m;
    public byte n;
    public long o;
    public int p;

    public hj8(en3 en3Var) {
        long j;
        this.a = (Context) en3Var.d;
        fj8 fj8Var = (fj8) en3Var.f;
        fj8Var.getClass();
        this.b = fj8Var;
        this.c = new SparseArray();
        qq5 qq5Var = sq5.b;
        yc9 yc9Var = yc9.e;
        this.d = en3Var.a;
        skb skbVar = (skb) en3Var.g;
        this.f = skbVar;
        long j2 = en3Var.c;
        if (j2 != -9223372036854775807L) {
            j = -j2;
        } else {
            j = -9223372036854775807L;
        }
        this.h = j;
        uic uicVar = (uic) en3Var.h;
        this.i = uicVar;
        this.e = new be3((tic) en3Var.e, uicVar, skbVar);
        this.g = new CopyOnWriteArraySet();
        new np4(new mp4());
        this.o = -9223372036854775807L;
        this.p = -1;
        this.n = (byte) 0;
    }
}
