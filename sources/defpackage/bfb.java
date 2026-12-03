package defpackage;

import android.graphics.drawable.BitmapDrawable;
import android.text.TextUtils;
import org.telegram.tgnet.TLRPC;
public final class bfb extends ka {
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

    public bfb(int i, boolean z) {
        super(i, z);
        this.p = -1;
    }

    public static bfb b(String str, CharSequence charSequence, int i) {
        bfb bfbVar = new bfb(9, false);
        bfbVar.e = str;
        bfbVar.f = charSequence;
        bfbVar.q = i;
        return bfbVar;
    }

    public static bfb c() {
        return new bfb(0, false);
    }

    public static bfb d() {
        bfb bfbVar = new bfb(-1, false);
        bfbVar.o = -1;
        return bfbVar;
    }

    public static bfb e() {
        return new bfb(1, false);
    }

    public static bfb f() {
        return new bfb(2, false);
    }

    public static bfb g(CharSequence charSequence) {
        bfb bfbVar = new bfb(6, false);
        bfbVar.e = charSequence;
        return bfbVar;
    }

    public static bfb h(int i, int i2, boolean z) {
        bfb bfbVar = new bfb(3, false);
        bfbVar.i = i;
        bfbVar.k = z;
        bfbVar.j = i2;
        return bfbVar;
    }

    public static bfb i(TLRPC.User user, boolean z, boolean z2) {
        bfb bfbVar = new bfb(3, true);
        bfbVar.g = user;
        bfbVar.k = z;
        bfbVar.l = z2;
        return bfbVar;
    }

    public final boolean equals(Object obj) {
        if (this != obj) {
            if (obj != null && bfb.class == obj.getClass()) {
                bfb bfbVar = (bfb) obj;
                int i = this.a;
                if (i == bfbVar.a) {
                    if (i != -1 || (this.o == bfbVar.o && this.p == bfbVar.p)) {
                        if (i != 3 || (this.g == bfbVar.g && this.h == bfbVar.h && this.i == bfbVar.i && this.j == bfbVar.j && this.k == bfbVar.k && this.m == bfbVar.m && this.n == bfbVar.n)) {
                            if (i != 0 || this.c == bfbVar.c) {
                                if (i != 2 || TextUtils.equals(this.e, bfbVar.e)) {
                                    if (this.a != 8 || TextUtils.equals(this.e, bfbVar.e)) {
                                        int i2 = this.a;
                                        if ((i2 != 4 && i2 != 11) || (TextUtils.equals(this.e, bfbVar.e) && TextUtils.equals(this.f, bfbVar.f))) {
                                            if (this.a != 6 || (TextUtils.equals(this.e, bfbVar.e) && this.c == bfbVar.c)) {
                                                if (this.a != 7 || (this.c == bfbVar.c && TextUtils.equals(this.e, bfbVar.e) && this.k == bfbVar.k)) {
                                                    if (this.a != 9 || (this.q == bfbVar.q && this.d == bfbVar.d && TextUtils.equals(this.e, bfbVar.e) && TextUtils.equals(this.f, bfbVar.f))) {
                                                        if (this.a != 10 || this.q == bfbVar.q) {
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
