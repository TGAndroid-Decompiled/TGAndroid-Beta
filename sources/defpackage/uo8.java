package defpackage;

import android.content.Context;
import android.util.Pair;
import android.util.SparseArray;
import java.util.concurrent.CopyOnWriteArraySet;
public final class uo8 {
    public static final tc q = new tc((byte) 2);
    public final Context a;
    public final so8 b;
    public final SparseArray c;
    public final boolean d;
    public final lg3 e;
    public final crb f;
    public final CopyOnWriteArraySet g;
    public final long h;
    public final ipc i;
    public ir j = new ir();
    public erb k;
    public Pair l;
    public int m;
    public byte n;
    public long o;
    public int p;

    public uo8(pp3 pp3Var) {
        long j;
        this.a = (Context) pp3Var.d;
        so8 so8Var = (so8) pp3Var.f;
        so8Var.getClass();
        this.b = so8Var;
        this.c = new SparseArray();
        zu5 zu5Var = bv5.b;
        li9 li9Var = li9.e;
        this.d = pp3Var.a;
        crb crbVar = (crb) pp3Var.g;
        this.f = crbVar;
        long j2 = pp3Var.c;
        if (j2 != -9223372036854775807L) {
            j = -j2;
        } else {
            j = -9223372036854775807L;
        }
        this.h = j;
        ipc ipcVar = (ipc) pp3Var.h;
        this.i = ipcVar;
        this.e = new lg3((hpc) pp3Var.e, ipcVar, crbVar);
        this.g = new CopyOnWriteArraySet();
        new is4(new hs4());
        this.o = -9223372036854775807L;
        this.p = -1;
        this.n = (byte) 0;
    }
}
