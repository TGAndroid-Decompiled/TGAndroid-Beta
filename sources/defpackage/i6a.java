package defpackage;

import android.text.TextUtils;
import android.view.View;
public final class i6a extends na {
    public s8d c;
    public h4c d;
    public qjd e;
    public String f;
    public String g;
    public byte h;
    public int i;
    public boolean j;
    public int k;
    public kpe l;
    public kpe m;
    public lif n;
    public lif o;
    public View p;

    public i6a(int i, boolean z) {
        super(i, z);
        this.k = -1;
    }

    public static i6a b(String str) {
        i6a i6aVar = new i6a(8, false);
        i6aVar.f = str;
        return i6aVar;
    }

    public static i6a c(s8d s8dVar, boolean z) {
        i6a i6aVar = new i6a(3, true);
        i6aVar.c = s8dVar;
        i6aVar.d = null;
        i6aVar.j = z;
        return i6aVar;
    }

    @Override
    public final boolean a(na naVar) {
        boolean z;
        boolean z2;
        if (this != naVar) {
            if (i6a.class == naVar.getClass()) {
                i6a i6aVar = (i6a) naVar;
                if (this.j == i6aVar.j) {
                    if (this.a == 8) {
                        if (TextUtils.equals(this.g, i6aVar.g)) {
                            if (this.l == null) {
                                z = true;
                            } else {
                                z = false;
                            }
                            if (i6aVar.l == null) {
                                z2 = true;
                            } else {
                                z2 = false;
                            }
                            if (z != z2) {
                            }
                        }
                    }
                }
            }
            return false;
        }
        return true;
    }

    public final boolean equals(Object obj) {
        long j;
        if (this != obj) {
            if (obj != null && i6a.class == obj.getClass()) {
                i6a i6aVar = (i6a) obj;
                int i = this.a;
                if (i == i6aVar.a) {
                    if (i != -1 || this.k == i6aVar.k) {
                        if (i == 3) {
                            s8d s8dVar = this.c;
                            long j2 = 0;
                            if (s8dVar != null) {
                                j = s8dVar.id;
                            } else {
                                h4c h4cVar = this.d;
                                if (h4cVar != null) {
                                    j = nth.m(h4cVar);
                                } else {
                                    j = 0;
                                }
                            }
                            s8d s8dVar2 = i6aVar.c;
                            if (s8dVar2 != null) {
                                j2 = s8dVar2.id;
                            } else {
                                h4c h4cVar2 = i6aVar.d;
                                if (h4cVar2 != null) {
                                    j2 = nth.m(h4cVar2);
                                }
                            }
                            if (j != j2) {
                                return false;
                            }
                        }
                        int i2 = this.a;
                        if (i2 != 6 || this.e == i6aVar.e) {
                            if (i2 != 7 || TextUtils.equals(this.f, i6aVar.f)) {
                                if (this.a != 8 || TextUtils.equals(this.f, i6aVar.f)) {
                                    if (this.a != 9 || (TextUtils.equals(this.f, i6aVar.f) && this.h == i6aVar.h && this.i == i6aVar.i)) {
                                        if (this.a != 10 || this.p == i6aVar.p) {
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
                        return false;
                    }
                    return false;
                }
                return false;
            }
            return false;
        }
        return true;
    }
}
