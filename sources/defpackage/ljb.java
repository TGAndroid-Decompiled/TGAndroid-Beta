package defpackage;

import android.graphics.drawable.BitmapDrawable;
import android.text.TextUtils;
import org.telegram.tgnet.TLRPC;
public final class ljb extends na {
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

    public ljb(int i, boolean z) {
        super(i, z);
        this.p = -1;
    }

    public static ljb b(String str, CharSequence charSequence, int i) {
        ljb ljbVar = new ljb(9, false);
        ljbVar.e = str;
        ljbVar.f = charSequence;
        ljbVar.q = i;
        return ljbVar;
    }

    public static ljb c() {
        return new ljb(0, false);
    }

    public static ljb d() {
        ljb ljbVar = new ljb(-1, false);
        ljbVar.o = -1;
        return ljbVar;
    }

    public static ljb e() {
        return new ljb(1, false);
    }

    public static ljb f() {
        return new ljb(2, false);
    }

    public static ljb g(CharSequence charSequence) {
        ljb ljbVar = new ljb(6, false);
        ljbVar.e = charSequence;
        return ljbVar;
    }

    public static ljb h(int i, int i2, boolean z) {
        ljb ljbVar = new ljb(3, false);
        ljbVar.i = i;
        ljbVar.k = z;
        ljbVar.j = i2;
        return ljbVar;
    }

    public static ljb i(TLRPC.User user, boolean z, boolean z2) {
        ljb ljbVar = new ljb(3, true);
        ljbVar.g = user;
        ljbVar.k = z;
        ljbVar.l = z2;
        return ljbVar;
    }

    public final boolean equals(Object obj) {
        if (this != obj) {
            if (obj != null && ljb.class == obj.getClass()) {
                ljb ljbVar = (ljb) obj;
                int i = this.a;
                if (i == ljbVar.a) {
                    if (i != -1 || (this.o == ljbVar.o && this.p == ljbVar.p)) {
                        if (i != 3 || (this.g == ljbVar.g && this.h == ljbVar.h && this.i == ljbVar.i && this.j == ljbVar.j && this.k == ljbVar.k && this.m == ljbVar.m && this.n == ljbVar.n)) {
                            if (i != 0 || this.c == ljbVar.c) {
                                if (i != 2 || TextUtils.equals(this.e, ljbVar.e)) {
                                    if (this.a != 8 || TextUtils.equals(this.e, ljbVar.e)) {
                                        int i2 = this.a;
                                        if ((i2 != 4 && i2 != 11) || (TextUtils.equals(this.e, ljbVar.e) && TextUtils.equals(this.f, ljbVar.f))) {
                                            if (this.a != 6 || (TextUtils.equals(this.e, ljbVar.e) && this.c == ljbVar.c)) {
                                                if (this.a != 7 || (this.c == ljbVar.c && TextUtils.equals(this.e, ljbVar.e) && this.k == ljbVar.k)) {
                                                    if (this.a != 9 || (this.q == ljbVar.q && this.d == ljbVar.d && TextUtils.equals(this.e, ljbVar.e) && TextUtils.equals(this.f, ljbVar.f))) {
                                                        if (this.a != 10 || this.q == ljbVar.q) {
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
