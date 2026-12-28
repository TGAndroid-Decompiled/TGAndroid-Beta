package defpackage;

import android.graphics.drawable.BitmapDrawable;
import android.text.TextUtils;
public final class nhb extends la {
    public byte c;
    public BitmapDrawable d;
    public CharSequence e;
    public CharSequence f;
    public qzc g;
    public tub h;
    public byte i;
    public int j;
    public boolean k;
    public boolean l;
    public boolean m;
    public boolean n;
    public int o;
    public int p;
    public byte q;

    public nhb(int i, boolean z) {
        super(i, z);
        this.p = -1;
    }

    public static nhb b(String str, CharSequence charSequence, int i) {
        nhb nhbVar = new nhb(9, false);
        nhbVar.e = str;
        nhbVar.f = charSequence;
        nhbVar.q = i;
        return nhbVar;
    }

    public static nhb c() {
        return new nhb(0, false);
    }

    public static nhb d() {
        nhb nhbVar = new nhb(-1, false);
        nhbVar.o = -1;
        return nhbVar;
    }

    public static nhb e() {
        return new nhb(1, false);
    }

    public static nhb f() {
        return new nhb(2, false);
    }

    public static nhb g(CharSequence charSequence) {
        nhb nhbVar = new nhb(6, false);
        nhbVar.e = charSequence;
        return nhbVar;
    }

    public static nhb h(int i, int i2, boolean z) {
        nhb nhbVar = new nhb(3, false);
        nhbVar.i = i;
        nhbVar.k = z;
        nhbVar.j = i2;
        return nhbVar;
    }

    public static nhb i(qzc qzcVar, boolean z, boolean z2) {
        nhb nhbVar = new nhb(3, true);
        nhbVar.g = qzcVar;
        nhbVar.k = z;
        nhbVar.l = z2;
        return nhbVar;
    }

    public final boolean equals(Object obj) {
        if (this != obj) {
            if (obj != null && nhb.class == obj.getClass()) {
                nhb nhbVar = (nhb) obj;
                int i = this.a;
                if (i == nhbVar.a) {
                    if (i != -1 || (this.o == nhbVar.o && this.p == nhbVar.p)) {
                        if (i != 3 || (this.g == nhbVar.g && this.h == nhbVar.h && this.i == nhbVar.i && this.j == nhbVar.j && this.k == nhbVar.k && this.m == nhbVar.m && this.n == nhbVar.n)) {
                            if (i != 0 || this.c == nhbVar.c) {
                                if (i != 2 || TextUtils.equals(this.e, nhbVar.e)) {
                                    if (this.a != 8 || TextUtils.equals(this.e, nhbVar.e)) {
                                        int i2 = this.a;
                                        if ((i2 != 4 && i2 != 11) || (TextUtils.equals(this.e, nhbVar.e) && TextUtils.equals(this.f, nhbVar.f))) {
                                            if (this.a != 6 || (TextUtils.equals(this.e, nhbVar.e) && this.c == nhbVar.c)) {
                                                if (this.a != 7 || (this.c == nhbVar.c && TextUtils.equals(this.e, nhbVar.e) && this.k == nhbVar.k)) {
                                                    if (this.a != 9 || (this.q == nhbVar.q && this.d == nhbVar.d && TextUtils.equals(this.e, nhbVar.e) && TextUtils.equals(this.f, nhbVar.f))) {
                                                        if (this.a != 10 || this.q == nhbVar.q) {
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
