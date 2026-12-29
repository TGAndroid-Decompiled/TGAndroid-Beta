package defpackage;

import android.text.TextUtils;
import android.view.View;
public final class ica extends la {
    public k2d c;
    public g8c d;
    public nbd e;
    public String f;
    public String g;
    public byte h;
    public int i;
    public boolean j;
    public int k;
    public hge l;
    public hge m;
    public iaf n;
    public iaf o;
    public View p;

    public ica(int i, boolean z) {
        super(i, z);
        this.k = -1;
    }

    public static ica b(String str) {
        ica icaVar = new ica(8, false);
        icaVar.f = str;
        return icaVar;
    }

    public static ica c(k2d k2dVar, boolean z) {
        ica icaVar = new ica(3, true);
        icaVar.c = k2dVar;
        icaVar.d = null;
        icaVar.j = z;
        return icaVar;
    }

    @Override
    public final boolean a(la laVar) {
        boolean z;
        boolean z2;
        if (this != laVar) {
            if (ica.class == laVar.getClass()) {
                ica icaVar = (ica) laVar;
                if (this.j == icaVar.j) {
                    if (this.a == 8) {
                        if (TextUtils.equals(this.g, icaVar.g)) {
                            if (this.l == null) {
                                z = true;
                            } else {
                                z = false;
                            }
                            if (icaVar.l == null) {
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
            if (obj != null && ica.class == obj.getClass()) {
                ica icaVar = (ica) obj;
                int i = this.a;
                if (i == icaVar.a) {
                    if (i != -1 || this.k == icaVar.k) {
                        if (i == 3) {
                            k2d k2dVar = this.c;
                            long j2 = 0;
                            if (k2dVar != null) {
                                j = k2dVar.id;
                            } else {
                                g8c g8cVar = this.d;
                                if (g8cVar != null) {
                                    j = gj3.m(g8cVar);
                                } else {
                                    j = 0;
                                }
                            }
                            k2d k2dVar2 = icaVar.c;
                            if (k2dVar2 != null) {
                                j2 = k2dVar2.id;
                            } else {
                                g8c g8cVar2 = icaVar.d;
                                if (g8cVar2 != null) {
                                    j2 = gj3.m(g8cVar2);
                                }
                            }
                            if (j != j2) {
                                return false;
                            }
                        }
                        int i2 = this.a;
                        if (i2 != 6 || this.e == icaVar.e) {
                            if (i2 != 7 || TextUtils.equals(this.f, icaVar.f)) {
                                if (this.a != 8 || TextUtils.equals(this.f, icaVar.f)) {
                                    if (this.a != 9 || (TextUtils.equals(this.f, icaVar.f) && this.h == icaVar.h && this.i == icaVar.i)) {
                                        if (this.a != 10 || this.p == icaVar.p) {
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
