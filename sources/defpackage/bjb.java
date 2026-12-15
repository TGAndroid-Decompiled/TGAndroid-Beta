package defpackage;

import android.graphics.drawable.BitmapDrawable;
import android.text.TextUtils;
import org.telegram.tgnet.TLRPC;
public final class bjb extends na {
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

    public bjb(int i, boolean z) {
        super(i, z);
        this.p = -1;
    }

    public static bjb b(String str, CharSequence charSequence, int i) {
        bjb bjbVar = new bjb(9, false);
        bjbVar.e = str;
        bjbVar.f = charSequence;
        bjbVar.q = i;
        return bjbVar;
    }

    public static bjb c() {
        return new bjb(0, false);
    }

    public static bjb d() {
        bjb bjbVar = new bjb(-1, false);
        bjbVar.o = -1;
        return bjbVar;
    }

    public static bjb e() {
        return new bjb(1, false);
    }

    public static bjb f() {
        return new bjb(2, false);
    }

    public static bjb g(CharSequence charSequence) {
        bjb bjbVar = new bjb(6, false);
        bjbVar.e = charSequence;
        return bjbVar;
    }

    public static bjb h(int i, int i2, boolean z) {
        bjb bjbVar = new bjb(3, false);
        bjbVar.i = i;
        bjbVar.k = z;
        bjbVar.j = i2;
        return bjbVar;
    }

    public static bjb i(TLRPC.User user, boolean z, boolean z2) {
        bjb bjbVar = new bjb(3, true);
        bjbVar.g = user;
        bjbVar.k = z;
        bjbVar.l = z2;
        return bjbVar;
    }

    public final boolean equals(Object obj) {
        if (this != obj) {
            if (obj != null && bjb.class == obj.getClass()) {
                bjb bjbVar = (bjb) obj;
                int i = this.a;
                if (i == bjbVar.a) {
                    if (i != -1 || (this.o == bjbVar.o && this.p == bjbVar.p)) {
                        if (i != 3 || (this.g == bjbVar.g && this.h == bjbVar.h && this.i == bjbVar.i && this.j == bjbVar.j && this.k == bjbVar.k && this.m == bjbVar.m && this.n == bjbVar.n)) {
                            if (i != 0 || this.c == bjbVar.c) {
                                if (i != 2 || TextUtils.equals(this.e, bjbVar.e)) {
                                    if (this.a != 8 || TextUtils.equals(this.e, bjbVar.e)) {
                                        int i2 = this.a;
                                        if ((i2 != 4 && i2 != 11) || (TextUtils.equals(this.e, bjbVar.e) && TextUtils.equals(this.f, bjbVar.f))) {
                                            if (this.a != 6 || (TextUtils.equals(this.e, bjbVar.e) && this.c == bjbVar.c)) {
                                                if (this.a != 7 || (this.c == bjbVar.c && TextUtils.equals(this.e, bjbVar.e) && this.k == bjbVar.k)) {
                                                    if (this.a != 9 || (this.q == bjbVar.q && this.d == bjbVar.d && TextUtils.equals(this.e, bjbVar.e) && TextUtils.equals(this.f, bjbVar.f))) {
                                                        if (this.a != 10 || this.q == bjbVar.q) {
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
