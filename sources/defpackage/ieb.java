package defpackage;

import android.graphics.drawable.BitmapDrawable;
import android.text.TextUtils;
import org.telegram.tgnet.TLRPC;
public final class ieb extends ja {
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

    public ieb(int i, boolean z) {
        super(i, z);
        this.p = -1;
    }

    public static ieb b(String str, CharSequence charSequence, int i) {
        ieb iebVar = new ieb(9, false);
        iebVar.e = str;
        iebVar.f = charSequence;
        iebVar.q = i;
        return iebVar;
    }

    public static ieb c() {
        return new ieb(0, false);
    }

    public static ieb d() {
        ieb iebVar = new ieb(-1, false);
        iebVar.o = -1;
        return iebVar;
    }

    public static ieb e() {
        return new ieb(1, false);
    }

    public static ieb f() {
        return new ieb(2, false);
    }

    public static ieb g(CharSequence charSequence) {
        ieb iebVar = new ieb(6, false);
        iebVar.e = charSequence;
        return iebVar;
    }

    public static ieb h(int i, int i2, boolean z) {
        ieb iebVar = new ieb(3, false);
        iebVar.i = i;
        iebVar.k = z;
        iebVar.j = i2;
        return iebVar;
    }

    public static ieb i(TLRPC.User user, boolean z, boolean z2) {
        ieb iebVar = new ieb(3, true);
        iebVar.g = user;
        iebVar.k = z;
        iebVar.l = z2;
        return iebVar;
    }

    public final boolean equals(Object obj) {
        if (this != obj) {
            if (obj != null && ieb.class == obj.getClass()) {
                ieb iebVar = (ieb) obj;
                int i = this.a;
                if (i == iebVar.a) {
                    if (i != -1 || (this.o == iebVar.o && this.p == iebVar.p)) {
                        if (i != 3 || (this.g == iebVar.g && this.h == iebVar.h && this.i == iebVar.i && this.j == iebVar.j && this.k == iebVar.k && this.m == iebVar.m && this.n == iebVar.n)) {
                            if (i != 0 || this.c == iebVar.c) {
                                if (i != 2 || TextUtils.equals(this.e, iebVar.e)) {
                                    if (this.a != 8 || TextUtils.equals(this.e, iebVar.e)) {
                                        int i2 = this.a;
                                        if ((i2 != 4 && i2 != 11) || (TextUtils.equals(this.e, iebVar.e) && TextUtils.equals(this.f, iebVar.f))) {
                                            if (this.a != 6 || (TextUtils.equals(this.e, iebVar.e) && this.c == iebVar.c)) {
                                                if (this.a != 7 || (this.c == iebVar.c && TextUtils.equals(this.e, iebVar.e) && this.k == iebVar.k)) {
                                                    if (this.a != 9 || (this.q == iebVar.q && this.d == iebVar.d && TextUtils.equals(this.e, iebVar.e) && TextUtils.equals(this.f, iebVar.f))) {
                                                        if (this.a != 10 || this.q == iebVar.q) {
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
