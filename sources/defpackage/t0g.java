package defpackage;

import android.net.Uri;
import android.text.TextUtils;
import org.telegram.tgnet.TLObject;
public final class t0g {
    public int a;
    public long b;
    public long c;
    public long d;
    public String e;
    public String f;
    public int g;
    public int h;
    public long i;
    public qsb j;
    public boolean k;
    public String l;
    public k2d m;
    public byte n;
    public boolean o;
    public boolean p;
    public TLObject q;
    public long r;

    public static t0g b(int i, long j, long j2, String str, String str2, int i2, int i3, long j3, qsb qsbVar, boolean z, String str3, k2d k2dVar, int i4, boolean z2, boolean z3) {
        ?? obj = new Object();
        obj.a = i;
        obj.b = j;
        obj.c = j2;
        obj.e = str;
        obj.f = str2;
        obj.g = i2;
        obj.h = i3;
        obj.i = j3;
        obj.j = qsbVar;
        obj.k = z;
        obj.l = str3;
        obj.m = k2dVar;
        obj.n = i4;
        obj.o = z2;
        obj.p = z3;
        if (!z2 && !z3 && !TextUtils.isEmpty(str2)) {
            try {
                Uri parse = Uri.parse(str2);
                obj.o = TextUtils.equals(parse.getQueryParameter("mode"), "compact");
                obj.p = TextUtils.equals(parse.getQueryParameter("mode"), "fullscreen");
                return obj;
            } catch (Exception e) {
                ug4.g(e, true);
            }
        }
        return obj;
    }

    public final void a(TLObject tLObject) {
        this.q = tLObject;
        this.r = System.currentTimeMillis();
    }

    public final boolean equals(Object obj) {
        long j;
        long j2;
        long j3;
        if (obj instanceof t0g) {
            t0g t0gVar = (t0g) obj;
            if (this.a == t0gVar.a && this.b == t0gVar.b && this.c == t0gVar.c && TextUtils.equals(this.f, t0gVar.f) && this.g == t0gVar.g && this.h == t0gVar.h) {
                qsb qsbVar = this.j;
                long j4 = 0;
                if (qsbVar == null) {
                    j = 0;
                } else {
                    j = qsbVar.id;
                }
                qsb qsbVar2 = t0gVar.j;
                if (qsbVar2 == null) {
                    j2 = 0;
                } else {
                    j2 = qsbVar2.id;
                }
                if (j == j2 && this.k == t0gVar.k && TextUtils.equals(this.l, t0gVar.l)) {
                    k2d k2dVar = this.m;
                    if (k2dVar == null) {
                        j3 = 0;
                    } else {
                        j3 = k2dVar.id;
                    }
                    k2d k2dVar2 = t0gVar.m;
                    if (k2dVar2 != null) {
                        j4 = k2dVar2.id;
                    }
                    if (j3 == j4 && this.n == t0gVar.n) {
                        return true;
                    }
                    return false;
                }
                return false;
            }
            return false;
        }
        return false;
    }
}
