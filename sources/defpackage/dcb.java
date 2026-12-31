package defpackage;

import android.graphics.drawable.BitmapDrawable;
import android.text.TextUtils;
public final class dcb extends na {
    public byte c;
    public BitmapDrawable d;
    public CharSequence e;
    public CharSequence f;
    public s8d g;
    public iqb h;
    public byte i;
    public int j;
    public boolean k;
    public boolean l;
    public boolean m;
    public boolean n;
    public int o;
    public int p;
    public byte q;

    public dcb(int i, boolean z) {
        super(i, z);
        this.p = -1;
    }

    public static dcb b(String str, CharSequence charSequence, int i) {
        dcb dcbVar = new dcb(9, false);
        dcbVar.e = str;
        dcbVar.f = charSequence;
        dcbVar.q = i;
        return dcbVar;
    }

    public static dcb c() {
        return new dcb(0, false);
    }

    public static dcb d() {
        dcb dcbVar = new dcb(-1, false);
        dcbVar.o = -1;
        return dcbVar;
    }

    public static dcb e() {
        return new dcb(1, false);
    }

    public static dcb f() {
        return new dcb(2, false);
    }

    public static dcb g(CharSequence charSequence) {
        dcb dcbVar = new dcb(6, false);
        dcbVar.e = charSequence;
        return dcbVar;
    }

    public static dcb h(int i, int i2, boolean z) {
        dcb dcbVar = new dcb(3, false);
        dcbVar.i = i;
        dcbVar.k = z;
        dcbVar.j = i2;
        return dcbVar;
    }

    public static dcb i(s8d s8dVar, boolean z, boolean z2) {
        dcb dcbVar = new dcb(3, true);
        dcbVar.g = s8dVar;
        dcbVar.k = z;
        dcbVar.l = z2;
        return dcbVar;
    }

    public final boolean equals(Object obj) {
        if (this != obj) {
            if (obj != null && dcb.class == obj.getClass()) {
                dcb dcbVar = (dcb) obj;
                int i = this.a;
                if (i == dcbVar.a) {
                    if (i != -1 || (this.o == dcbVar.o && this.p == dcbVar.p)) {
                        if (i != 3 || (this.g == dcbVar.g && this.h == dcbVar.h && this.i == dcbVar.i && this.j == dcbVar.j && this.k == dcbVar.k && this.m == dcbVar.m && this.n == dcbVar.n)) {
                            if (i != 0 || this.c == dcbVar.c) {
                                if (i != 2 || TextUtils.equals(this.e, dcbVar.e)) {
                                    if (this.a != 8 || TextUtils.equals(this.e, dcbVar.e)) {
                                        int i2 = this.a;
                                        if ((i2 != 4 && i2 != 11) || (TextUtils.equals(this.e, dcbVar.e) && TextUtils.equals(this.f, dcbVar.f))) {
                                            if (this.a != 6 || (TextUtils.equals(this.e, dcbVar.e) && this.c == dcbVar.c)) {
                                                if (this.a != 7 || (this.c == dcbVar.c && TextUtils.equals(this.e, dcbVar.e) && this.k == dcbVar.k)) {
                                                    if (this.a != 9 || (this.q == dcbVar.q && this.d == dcbVar.d && TextUtils.equals(this.e, dcbVar.e) && TextUtils.equals(this.f, dcbVar.f))) {
                                                        if (this.a != 10 || this.q == dcbVar.q) {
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
