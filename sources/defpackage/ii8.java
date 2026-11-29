package defpackage;

import android.content.Context;
import android.util.Pair;
import android.util.SparseArray;
import java.util.concurrent.CopyOnWriteArraySet;
public final class ii8 {
    public static final lc q = new lc((byte) 2);
    public final Context a;
    public final gi8 b;
    public final SparseArray c;
    public final boolean d;
    public final ze3 e;
    public final vjb f;
    public final CopyOnWriteArraySet g;
    public final long h;
    public final xhc i;
    public ir j = new ir();
    public xjb k;
    public Pair l;
    public int m;
    public byte n;
    public long o;
    public int p;

    public ii8(yn3 yn3Var) {
        long j;
        this.a = (Context) yn3Var.d;
        gi8 gi8Var = (gi8) yn3Var.f;
        gi8Var.getClass();
        this.b = gi8Var;
        this.c = new SparseArray();
        iq5 iq5Var = kq5.b;
        bc9 bc9Var = bc9.e;
        this.d = yn3Var.a;
        vjb vjbVar = (vjb) yn3Var.g;
        this.f = vjbVar;
        long j2 = yn3Var.c;
        if (j2 != -9223372036854775807L) {
            j = -j2;
        } else {
            j = -9223372036854775807L;
        }
        this.h = j;
        xhc xhcVar = (xhc) yn3Var.h;
        this.i = xhcVar;
        this.e = new ze3((whc) yn3Var.e, xhcVar, vjbVar);
        this.g = new CopyOnWriteArraySet();
        new np4(new mp4());
        this.o = -9223372036854775807L;
        this.p = -1;
        this.n = (byte) 0;
    }
}
