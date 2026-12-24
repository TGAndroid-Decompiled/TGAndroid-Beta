package defpackage;

import android.graphics.drawable.BitmapDrawable;
import android.text.TextUtils;
import org.telegram.tgnet.TLRPC;
public final class htb extends na {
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

    public htb(int i, boolean z) {
        super(i, z);
        this.p = -1;
    }

    public static htb b(String str, CharSequence charSequence, int i) {
        htb htbVar = new htb(9, false);
        htbVar.e = str;
        htbVar.f = charSequence;
        htbVar.q = i;
        return htbVar;
    }

    public static htb c() {
        return new htb(0, false);
    }

    public static htb d() {
        htb htbVar = new htb(-1, false);
        htbVar.o = -1;
        return htbVar;
    }

    public static htb e() {
        return new htb(1, false);
    }

    public static htb f() {
        return new htb(2, false);
    }

    public static htb g(CharSequence charSequence) {
        htb htbVar = new htb(6, false);
        htbVar.e = charSequence;
        return htbVar;
    }

    public static htb h(int i, int i2, boolean z) {
        htb htbVar = new htb(3, false);
        htbVar.i = i;
        htbVar.k = z;
        htbVar.j = i2;
        return htbVar;
    }

    public static htb i(TLRPC.User user, boolean z, boolean z2) {
        htb htbVar = new htb(3, true);
        htbVar.g = user;
        htbVar.k = z;
        htbVar.l = z2;
        return htbVar;
    }

    public final boolean equals(Object obj) {
        if (this != obj) {
            if (obj != null && htb.class == obj.getClass()) {
                htb htbVar = (htb) obj;
                int i = this.a;
                if (i == htbVar.a) {
                    if (i != -1 || (this.o == htbVar.o && this.p == htbVar.p)) {
                        if (i != 3 || (this.g == htbVar.g && this.h == htbVar.h && this.i == htbVar.i && this.j == htbVar.j && this.k == htbVar.k && this.m == htbVar.m && this.n == htbVar.n)) {
                            if (i != 0 || this.c == htbVar.c) {
                                if (i != 2 || TextUtils.equals(this.e, htbVar.e)) {
                                    if (this.a != 8 || TextUtils.equals(this.e, htbVar.e)) {
                                        int i2 = this.a;
                                        if ((i2 != 4 && i2 != 11) || (TextUtils.equals(this.e, htbVar.e) && TextUtils.equals(this.f, htbVar.f))) {
                                            if (this.a != 6 || (TextUtils.equals(this.e, htbVar.e) && this.c == htbVar.c)) {
                                                if (this.a != 7 || (this.c == htbVar.c && TextUtils.equals(this.e, htbVar.e) && this.k == htbVar.k)) {
                                                    if (this.a != 9 || (this.q == htbVar.q && this.d == htbVar.d && TextUtils.equals(this.e, htbVar.e) && TextUtils.equals(this.f, htbVar.f))) {
                                                        if (this.a != 10 || this.q == htbVar.q) {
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
