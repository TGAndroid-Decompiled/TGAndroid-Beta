package defpackage;

import android.graphics.drawable.BitmapDrawable;
import android.text.TextUtils;
import org.telegram.tgnet.TLRPC;
public final class erb extends na {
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

    public erb(int i, boolean z) {
        super(i, z);
        this.p = -1;
    }

    public static erb b(String str, CharSequence charSequence, int i) {
        erb erbVar = new erb(9, false);
        erbVar.e = str;
        erbVar.f = charSequence;
        erbVar.q = i;
        return erbVar;
    }

    public static erb c() {
        return new erb(0, false);
    }

    public static erb d() {
        erb erbVar = new erb(-1, false);
        erbVar.o = -1;
        return erbVar;
    }

    public static erb e() {
        return new erb(1, false);
    }

    public static erb f() {
        return new erb(2, false);
    }

    public static erb g(CharSequence charSequence) {
        erb erbVar = new erb(6, false);
        erbVar.e = charSequence;
        return erbVar;
    }

    public static erb h(int i, int i2, boolean z) {
        erb erbVar = new erb(3, false);
        erbVar.i = i;
        erbVar.k = z;
        erbVar.j = i2;
        return erbVar;
    }

    public static erb i(TLRPC.User user, boolean z, boolean z2) {
        erb erbVar = new erb(3, true);
        erbVar.g = user;
        erbVar.k = z;
        erbVar.l = z2;
        return erbVar;
    }

    public final boolean equals(Object obj) {
        if (this != obj) {
            if (obj != null && erb.class == obj.getClass()) {
                erb erbVar = (erb) obj;
                int i = this.a;
                if (i == erbVar.a) {
                    if (i != -1 || (this.o == erbVar.o && this.p == erbVar.p)) {
                        if (i != 3 || (this.g == erbVar.g && this.h == erbVar.h && this.i == erbVar.i && this.j == erbVar.j && this.k == erbVar.k && this.m == erbVar.m && this.n == erbVar.n)) {
                            if (i != 0 || this.c == erbVar.c) {
                                if (i != 2 || TextUtils.equals(this.e, erbVar.e)) {
                                    if (this.a != 8 || TextUtils.equals(this.e, erbVar.e)) {
                                        int i2 = this.a;
                                        if ((i2 != 4 && i2 != 11) || (TextUtils.equals(this.e, erbVar.e) && TextUtils.equals(this.f, erbVar.f))) {
                                            if (this.a != 6 || (TextUtils.equals(this.e, erbVar.e) && this.c == erbVar.c)) {
                                                if (this.a != 7 || (this.c == erbVar.c && TextUtils.equals(this.e, erbVar.e) && this.k == erbVar.k)) {
                                                    if (this.a != 9 || (this.q == erbVar.q && this.d == erbVar.d && TextUtils.equals(this.e, erbVar.e) && TextUtils.equals(this.f, erbVar.f))) {
                                                        if (this.a != 10 || this.q == erbVar.q) {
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
