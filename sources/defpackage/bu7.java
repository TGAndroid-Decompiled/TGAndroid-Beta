package defpackage;

import android.net.Uri;
import org.telegram.tgnet.TLRPC;
public final class bu7 {
    public final int a;
    public final long b;
    public final boolean c;
    public final String d;
    public final TLRPC.User e;
    public final TLRPC.Chat f;
    public final qs7 g;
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
    public final eu7 r;

    public bu7(eu7 eu7Var, int i, long j, boolean z, String str, TLRPC.User user, TLRPC.Chat chat, qs7 qs7Var, long j2, String str2, long[] jArr, int i2, Uri uri, int i3, boolean z2, boolean z3, boolean z4, int i4) {
        this.r = eu7Var;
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
        this.g = qs7Var;
        this.b = j;
        this.c = z;
    }

    public final void a() {
        qs7 qs7Var = this.g;
        boolean z = d21.a;
        int i = this.a;
        if (z) {
            StringBuilder m = cn9.m(i, "show dialog notification with id ", " ");
            m.append(this.b);
            m.append(" user=");
            m.append(this.e);
            m.append(" chat=");
            m.append(this.f);
            ue4.l(m.toString());
        }
        try {
            eu7.m0.e(null, i, qs7Var.b());
        } catch (SecurityException e) {
            ue4.g(e, true);
            this.r.P(qs7Var, this.b, this.h, this.i, this.j, this.k, this.l, this.m, this.n, this.o, this.p, this.q);
        }
    }
}
