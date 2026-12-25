package defpackage;

import android.graphics.drawable.BitmapDrawable;
import android.text.TextUtils;
import org.telegram.tgnet.TLRPC;
public final class isb extends na {
    public byte c;
    public BitmapDrawable d;
    public CharSequence e;
    public CharSequence f;
    public TLRPC.User g;
    public TLRPC.Chat h;
    public byte i;
    public int j;
    public boolean k;
    public boolean l;
    public boolean m;
    public boolean n;
    public int o;
    public int p;
    public byte q;

    public isb(int i, boolean z) {
        super(i, z);
        this.p = -1;
    }

    public static isb b(String str, CharSequence charSequence, int i) {
        isb isbVar = new isb(9, false);
        isbVar.e = str;
        isbVar.f = charSequence;
        isbVar.q = i;
        return isbVar;
    }

    public static isb c() {
        return new isb(0, false);
    }

    public static isb d() {
        isb isbVar = new isb(-1, false);
        isbVar.o = -1;
        return isbVar;
    }

    public static isb e() {
        return new isb(1, false);
    }

    public static isb f() {
        return new isb(2, false);
    }

    public static isb g(CharSequence charSequence) {
        isb isbVar = new isb(6, false);
        isbVar.e = charSequence;
        return isbVar;
    }

    public static isb h(int i, int i2, boolean z) {
        isb isbVar = new isb(3, false);
        isbVar.i = i;
        isbVar.k = z;
        isbVar.j = i2;
        return isbVar;
    }

    public static isb i(TLRPC.User user, boolean z, boolean z2) {
        isb isbVar = new isb(3, true);
        isbVar.g = user;
        isbVar.k = z;
        isbVar.l = z2;
        return isbVar;
    }

    public final boolean equals(Object obj) {
        if (this != obj) {
            if (obj != null && isb.class == obj.getClass()) {
                isb isbVar = (isb) obj;
                int i = this.a;
                if (i == isbVar.a) {
                    if (i != -1 || (this.o == isbVar.o && this.p == isbVar.p)) {
                        if (i != 3 || (this.g == isbVar.g && this.h == isbVar.h && this.i == isbVar.i && this.j == isbVar.j && this.k == isbVar.k && this.m == isbVar.m && this.n == isbVar.n)) {
                            if (i != 0 || this.c == isbVar.c) {
                                if (i != 2 || TextUtils.equals(this.e, isbVar.e)) {
                                    if (this.a != 8 || TextUtils.equals(this.e, isbVar.e)) {
                                        int i2 = this.a;
                                        if ((i2 != 4 && i2 != 11) || (TextUtils.equals(this.e, isbVar.e) && TextUtils.equals(this.f, isbVar.f))) {
                                            if (this.a != 6 || (TextUtils.equals(this.e, isbVar.e) && this.c == isbVar.c)) {
                                                if (this.a != 7 || (this.c == isbVar.c && TextUtils.equals(this.e, isbVar.e) && this.k == isbVar.k)) {
                                                    if (this.a != 9 || (this.q == isbVar.q && this.d == isbVar.d && TextUtils.equals(this.e, isbVar.e) && TextUtils.equals(this.f, isbVar.f))) {
                                                        if (this.a != 10 || this.q == isbVar.q) {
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
