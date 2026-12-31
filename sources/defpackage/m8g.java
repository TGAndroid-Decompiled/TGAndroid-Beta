package defpackage;

import android.net.Uri;
import android.text.TextUtils;
import org.telegram.tgnet.TLObject;
public final class m8g {
    public int a;
    public long b;
    public long c;
    public long d;
    public String e;
    public String f;
    public int g;
    public int h;
    public long i;
    public jlb j;
    public boolean k;
    public String l;
    public s8d m;
    public byte n;
    public boolean o;
    public boolean p;
    public TLObject q;
    public long r;

    public static m8g b(int i, long j, long j2, String str, String str2, int i2, int i3, long j3, jlb jlbVar, boolean z, String str3, s8d s8dVar, int i4, boolean z2, boolean z3) {
        ?? obj = new Object();
        obj.a = i;
        obj.b = j;
        obj.c = j2;
        obj.e = str;
        obj.f = str2;
        obj.g = i2;
        obj.h = i3;
        obj.i = j3;
        obj.j = jlbVar;
        obj.k = z;
        obj.l = str3;
        obj.m = s8dVar;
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
                qe4.g(e, true);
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
        if (obj instanceof m8g) {
            m8g m8gVar = (m8g) obj;
            if (this.a == m8gVar.a && this.b == m8gVar.b && this.c == m8gVar.c && TextUtils.equals(this.f, m8gVar.f) && this.g == m8gVar.g && this.h == m8gVar.h) {
                jlb jlbVar = this.j;
                long j4 = 0;
                if (jlbVar == null) {
                    j = 0;
                } else {
                    j = jlbVar.id;
                }
                jlb jlbVar2 = m8gVar.j;
                if (jlbVar2 == null) {
                    j2 = 0;
                } else {
                    j2 = jlbVar2.id;
                }
                if (j == j2 && this.k == m8gVar.k && TextUtils.equals(this.l, m8gVar.l)) {
                    s8d s8dVar = this.m;
                    if (s8dVar == null) {
                        j3 = 0;
                    } else {
                        j3 = s8dVar.id;
                    }
                    s8d s8dVar2 = m8gVar.m;
                    if (s8dVar2 != null) {
                        j4 = s8dVar2.id;
                    }
                    if (j3 == j4 && this.n == m8gVar.n) {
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
