package defpackage;

import android.graphics.drawable.BitmapDrawable;
import android.text.TextUtils;
import org.telegram.tgnet.TLRPC;
public final class fdb extends ka {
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

    public fdb(int i, boolean z) {
        super(i, z);
        this.p = -1;
    }

    public static fdb b(String str, CharSequence charSequence, int i) {
        fdb fdbVar = new fdb(9, false);
        fdbVar.e = str;
        fdbVar.f = charSequence;
        fdbVar.q = i;
        return fdbVar;
    }

    public static fdb c() {
        return new fdb(0, false);
    }

    public static fdb d() {
        fdb fdbVar = new fdb(-1, false);
        fdbVar.o = -1;
        return fdbVar;
    }

    public static fdb e() {
        return new fdb(1, false);
    }

    public static fdb f() {
        return new fdb(2, false);
    }

    public static fdb g(CharSequence charSequence) {
        fdb fdbVar = new fdb(6, false);
        fdbVar.e = charSequence;
        return fdbVar;
    }

    public static fdb h(int i, int i2, boolean z) {
        fdb fdbVar = new fdb(3, false);
        fdbVar.i = i;
        fdbVar.k = z;
        fdbVar.j = i2;
        return fdbVar;
    }

    public static fdb i(TLRPC.User user, boolean z, boolean z2) {
        fdb fdbVar = new fdb(3, true);
        fdbVar.g = user;
        fdbVar.k = z;
        fdbVar.l = z2;
        return fdbVar;
    }

    public final boolean equals(Object obj) {
        if (this != obj) {
            if (obj != null && fdb.class == obj.getClass()) {
                fdb fdbVar = (fdb) obj;
                int i = this.a;
                if (i == fdbVar.a) {
                    if (i != -1 || (this.o == fdbVar.o && this.p == fdbVar.p)) {
                        if (i != 3 || (this.g == fdbVar.g && this.h == fdbVar.h && this.i == fdbVar.i && this.j == fdbVar.j && this.k == fdbVar.k && this.m == fdbVar.m && this.n == fdbVar.n)) {
                            if (i != 0 || this.c == fdbVar.c) {
                                if (i != 2 || TextUtils.equals(this.e, fdbVar.e)) {
                                    if (this.a != 8 || TextUtils.equals(this.e, fdbVar.e)) {
                                        int i2 = this.a;
                                        if ((i2 != 4 && i2 != 11) || (TextUtils.equals(this.e, fdbVar.e) && TextUtils.equals(this.f, fdbVar.f))) {
                                            if (this.a != 6 || (TextUtils.equals(this.e, fdbVar.e) && this.c == fdbVar.c)) {
                                                if (this.a != 7 || (this.c == fdbVar.c && TextUtils.equals(this.e, fdbVar.e) && this.k == fdbVar.k)) {
                                                    if (this.a != 9 || (this.q == fdbVar.q && this.d == fdbVar.d && TextUtils.equals(this.e, fdbVar.e) && TextUtils.equals(this.f, fdbVar.f))) {
                                                        if (this.a != 10 || this.q == fdbVar.q) {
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
