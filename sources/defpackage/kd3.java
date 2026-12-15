package defpackage;

import j$.util.Objects;
import java.util.ArrayList;
import java.util.List;
public final class kd3 {
    public final kh6 a;
    public final aia b;
    public final int[] c;
    public final int d;
    public final ca3 e;
    public final long f;
    public final ap8 g;
    public final id3[] h;
    public da4 i;
    public u83 j;
    public int k;
    public ti0 l;
    public boolean m;

    public kd3(w41 w41Var, kh6 kh6Var, u83 u83Var, aia aiaVar, int i, int[] iArr, da4 da4Var, int i2, ca3 ca3Var, long j, boolean z, ji9 ji9Var, ap8 ap8Var) {
        int i3;
        wk9 wk9Var;
        id3[] id3VarArr;
        cb4 gv4Var;
        is4 is4Var;
        int i4;
        x41 x41Var;
        this.a = kh6Var;
        this.j = u83Var;
        this.b = aiaVar;
        this.c = iArr;
        this.i = da4Var;
        this.d = i2;
        this.e = ca3Var;
        this.k = i;
        this.f = j;
        ap8 ap8Var2 = ap8Var;
        this.g = ap8Var2;
        long d = u83Var.d(i);
        ArrayList a = a();
        this.h = new id3[da4Var.length()];
        int i5 = 0;
        int i6 = 0;
        while (i6 < this.h.length) {
            wk9 wk9Var2 = (wk9) a.get(da4Var.j(i6));
            gi0 b0 = aiaVar.b0(wk9Var2.b);
            id3[] id3VarArr2 = this.h;
            gi0 gi0Var = b0 == null ? (gi0) wk9Var2.b.get(i5) : b0;
            is4 is4Var2 = wk9Var2.a;
            String str = is4Var2.s;
            if (um7.l(str)) {
                if (!w41Var.b) {
                    x41Var = null;
                    wk9Var = wk9Var2;
                    id3VarArr = id3VarArr2;
                    x41 x41Var2 = x41Var;
                    long j2 = d;
                    int i7 = i6;
                    id3VarArr[i7] = new id3(j2, wk9Var, gi0Var, x41Var2, 0L, wk9Var.b());
                    i6 = i7 + 1;
                    ap8Var2 = ap8Var;
                    d = j2;
                    i5 = 0;
                } else {
                    gv4Var = new rob(((wtf) w41Var.c).p(is4Var2), is4Var2);
                }
            } else {
                if (str == null || (!str.startsWith("video/webm") && !str.startsWith("audio/webm") && !str.startsWith("application/webm") && !str.startsWith("video/x-matroska") && !str.startsWith("audio/x-matroska") && !str.startsWith("application/x-matroska"))) {
                    if (Objects.equals(str, "image/jpeg")) {
                        gv4Var = new hm5(1, (byte) 1);
                    } else if (Objects.equals(str, "image/png")) {
                        gv4Var = new in0((byte) 1);
                    } else {
                        if (z) {
                            i3 = 4;
                        } else {
                            i3 = 0;
                        }
                        wk9Var = wk9Var2;
                        id3VarArr = id3VarArr2;
                        gv4Var = new gv4((wtf) w41Var.c, (w41Var.b ? i3 : i3 | 32) | gv4.g(3), null, ji9Var, ap8Var2);
                        is4Var = is4Var2;
                    }
                } else {
                    wk9Var = wk9Var2;
                    is4Var = is4Var2;
                    id3VarArr = id3VarArr2;
                    if (!w41Var.b) {
                        i4 = 3;
                    } else {
                        i4 = 1;
                    }
                    gv4Var = new os6((wtf) w41Var.c, i4);
                }
                x41Var = new x41(gv4Var, i2, is4Var);
                x41 x41Var22 = x41Var;
                long j22 = d;
                int i72 = i6;
                id3VarArr[i72] = new id3(j22, wk9Var, gi0Var, x41Var22, 0L, wk9Var.b());
                i6 = i72 + 1;
                ap8Var2 = ap8Var;
                d = j22;
                i5 = 0;
            }
            wk9Var = wk9Var2;
            is4Var = is4Var2;
            id3VarArr = id3VarArr2;
            x41Var = new x41(gv4Var, i2, is4Var);
            x41 x41Var222 = x41Var;
            long j222 = d;
            int i722 = i6;
            id3VarArr[i722] = new id3(j222, wk9Var, gi0Var, x41Var222, 0L, wk9Var.b());
            i6 = i722 + 1;
            ap8Var2 = ap8Var;
            d = j222;
            i5 = 0;
        }
    }

    public final ArrayList a() {
        List list = this.j.b(this.k).c;
        ArrayList arrayList = new ArrayList();
        for (int i : this.c) {
            arrayList.addAll(((ia) list.get(i)).c);
        }
        return arrayList;
    }

    public final id3 b(int i) {
        id3[] id3VarArr = this.h;
        id3 id3Var = id3VarArr[i];
        gi0 b0 = this.b.b0(id3Var.b.b);
        if (b0 != null && !b0.equals(id3Var.c)) {
            id3 id3Var2 = new id3(id3Var.e, id3Var.b, b0, id3Var.a, id3Var.f, id3Var.d);
            id3VarArr[i] = id3Var2;
            return id3Var2;
        }
        return id3Var;
    }
}
