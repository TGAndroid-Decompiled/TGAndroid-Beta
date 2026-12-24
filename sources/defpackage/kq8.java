package defpackage;

import android.content.Context;
import android.util.Pair;
import android.util.SparseArray;
import java.util.concurrent.CopyOnWriteArraySet;
public final class kq8 {
    public static final tc q = new tc((byte) 2);
    public final Context a;
    public final iq8 b;
    public final SparseArray c;
    public final boolean d;
    public final ig3 e;
    public final itb f;
    public final CopyOnWriteArraySet g;
    public final long h;
    public final nsc i;
    public ir j = new ir();
    public ktb k;
    public Pair l;
    public int m;
    public byte n;
    public long o;
    public int p;

    public kq8(sp3 sp3Var) {
        long j;
        this.a = (Context) sp3Var.d;
        iq8 iq8Var = (iq8) sp3Var.f;
        iq8Var.getClass();
        this.b = iq8Var;
        this.c = new SparseArray();
        jv5 jv5Var = lv5.b;
        gk9 gk9Var = gk9.e;
        this.d = sp3Var.a;
        itb itbVar = (itb) sp3Var.g;
        this.f = itbVar;
        long j2 = sp3Var.c;
        if (j2 != -9223372036854775807L) {
            j = -j2;
        } else {
            j = -9223372036854775807L;
        }
        this.h = j;
        nsc nscVar = (nsc) sp3Var.h;
        this.i = nscVar;
        this.e = new ig3((msc) sp3Var.e, nscVar, itbVar);
        this.g = new CopyOnWriteArraySet();
        new is4(new hs4());
        this.o = -9223372036854775807L;
        this.p = -1;
        this.n = (byte) 0;
    }
}
