package defpackage;

import android.text.TextUtils;
import android.view.View;
public final class naa extends la {
    public qzc c;
    public p5c d;
    public t8d e;
    public String f;
    public String g;
    public byte h;
    public int i;
    public boolean j;
    public int k;
    public lde l;
    public lde m;
    public q6f n;
    public q6f o;
    public View p;

    public naa(int i, boolean z) {
        super(i, z);
        this.k = -1;
    }

    public static naa b(String str) {
        naa naaVar = new naa(8, false);
        naaVar.f = str;
        return naaVar;
    }

    public static naa c(qzc qzcVar, boolean z) {
        naa naaVar = new naa(3, true);
        naaVar.c = qzcVar;
        naaVar.d = null;
        naaVar.j = z;
        return naaVar;
    }

    @Override
    public final boolean a(la laVar) {
        boolean z;
        boolean z2;
        if (this != laVar) {
            if (naa.class == laVar.getClass()) {
                naa naaVar = (naa) laVar;
                if (this.j == naaVar.j) {
                    if (this.a == 8) {
                        if (TextUtils.equals(this.g, naaVar.g)) {
                            if (this.l == null) {
                                z = true;
                            } else {
                                z = false;
                            }
                            if (naaVar.l == null) {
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
            if (obj != null && naa.class == obj.getClass()) {
                naa naaVar = (naa) obj;
                int i = this.a;
                if (i == naaVar.a) {
                    if (i != -1 || this.k == naaVar.k) {
                        if (i == 3) {
                            qzc qzcVar = this.c;
                            long j2 = 0;
                            if (qzcVar != null) {
                                j = qzcVar.id;
                            } else {
                                p5c p5cVar = this.d;
                                if (p5cVar != null) {
                                    j = fj3.m(p5cVar);
                                } else {
                                    j = 0;
                                }
                            }
                            qzc qzcVar2 = naaVar.c;
                            if (qzcVar2 != null) {
                                j2 = qzcVar2.id;
                            } else {
                                p5c p5cVar2 = naaVar.d;
                                if (p5cVar2 != null) {
                                    j2 = fj3.m(p5cVar2);
                                }
                            }
                            if (j != j2) {
                                return false;
                            }
                        }
                        int i2 = this.a;
                        if (i2 != 6 || this.e == naaVar.e) {
                            if (i2 != 7 || TextUtils.equals(this.f, naaVar.f)) {
                                if (this.a != 8 || TextUtils.equals(this.f, naaVar.f)) {
                                    if (this.a != 9 || (TextUtils.equals(this.f, naaVar.f) && this.h == naaVar.h && this.i == naaVar.i)) {
                                        if (this.a != 10 || this.p == naaVar.p) {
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
