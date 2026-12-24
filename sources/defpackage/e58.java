package defpackage;

import android.net.Uri;
import org.telegram.tgnet.TLRPC;
public final class e58 {
    public final int a;
    public final long b;
    public final boolean c;
    public final String d;
    public final TLRPC.User e;
    public final TLRPC.Chat f;
    public final w38 g;
    public final long h;
    public final String i;
    public final long[] j;
    public final int k;
    public final Uri l;
    public final byte m;
    public final boolean n;
    public final boolean o;
    public final boolean p;
    public final byte q;
    public final h58 r;

    public e58(h58 h58Var, int i, long j, boolean z, String str, TLRPC.User user, TLRPC.Chat chat, w38 w38Var, long j2, String str2, long[] jArr, int i2, Uri uri, int i3, boolean z2, boolean z3, boolean z4, int i4) {
        this.r = h58Var;
        this.h = j2;
        this.i = str2;
        this.j = jArr;
        this.k = i2;
        this.l = uri;
        this.m = i3;
        this.n = z2;
        this.o = z3;
        this.p = z4;
        this.q = i4;
        this.a = i;
        this.d = str;
        this.e = user;
        this.f = chat;
        this.g = w38Var;
        this.b = j;
        this.c = z;
    }

    public final void a() {
        w38 w38Var = this.g;
        boolean z = g41.a;
        int i = this.a;
        if (z) {
            StringBuilder k = xyb.k(i, "show dialog notification with id ", " ");
            k.append(this.b);
            k.append(" user=");
            k.append(this.e);
            k.append(" chat=");
            k.append(this.f);
            tk4.l(k.toString());
        }
        try {
            h58.p0.e(null, i, w38Var.b());
        } catch (SecurityException e) {
            tk4.g(e, true);
            this.r.P(w38Var, this.b, this.h, this.i, this.j, this.k, this.l, this.m, this.n, this.o, this.p, this.q);
        }
    }
}
