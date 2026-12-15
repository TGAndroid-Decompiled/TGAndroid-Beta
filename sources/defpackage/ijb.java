package defpackage;

import android.graphics.drawable.BitmapDrawable;
import android.text.TextUtils;
import org.telegram.tgnet.TLRPC;
public final class ijb extends na {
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

    public ijb(int i, boolean z) {
        super(i, z);
        this.p = -1;
    }

    public static ijb b(String str, CharSequence charSequence, int i) {
        ijb ijbVar = new ijb(9, false);
        ijbVar.e = str;
        ijbVar.f = charSequence;
        ijbVar.q = i;
        return ijbVar;
    }

    public static ijb c() {
        return new ijb(0, false);
    }

    public static ijb d() {
        ijb ijbVar = new ijb(-1, false);
        ijbVar.o = -1;
        return ijbVar;
    }

    public static ijb e() {
        return new ijb(1, false);
    }

    public static ijb f() {
        return new ijb(2, false);
    }

    public static ijb g(CharSequence charSequence) {
        ijb ijbVar = new ijb(6, false);
        ijbVar.e = charSequence;
        return ijbVar;
    }

    public static ijb h(int i, int i2, boolean z) {
        ijb ijbVar = new ijb(3, false);
        ijbVar.i = i;
        ijbVar.k = z;
        ijbVar.j = i2;
        return ijbVar;
    }

    public static ijb i(TLRPC.User user, boolean z, boolean z2) {
        ijb ijbVar = new ijb(3, true);
        ijbVar.g = user;
        ijbVar.k = z;
        ijbVar.l = z2;
        return ijbVar;
    }

    public final boolean equals(Object obj) {
        if (this != obj) {
            if (obj != null && ijb.class == obj.getClass()) {
                ijb ijbVar = (ijb) obj;
                int i = this.a;
                if (i == ijbVar.a) {
                    if (i != -1 || (this.o == ijbVar.o && this.p == ijbVar.p)) {
                        if (i != 3 || (this.g == ijbVar.g && this.h == ijbVar.h && this.i == ijbVar.i && this.j == ijbVar.j && this.k == ijbVar.k && this.m == ijbVar.m && this.n == ijbVar.n)) {
                            if (i != 0 || this.c == ijbVar.c) {
                                if (i != 2 || TextUtils.equals(this.e, ijbVar.e)) {
                                    if (this.a != 8 || TextUtils.equals(this.e, ijbVar.e)) {
                                        int i2 = this.a;
                                        if ((i2 != 4 && i2 != 11) || (TextUtils.equals(this.e, ijbVar.e) && TextUtils.equals(this.f, ijbVar.f))) {
                                            if (this.a != 6 || (TextUtils.equals(this.e, ijbVar.e) && this.c == ijbVar.c)) {
                                                if (this.a != 7 || (this.c == ijbVar.c && TextUtils.equals(this.e, ijbVar.e) && this.k == ijbVar.k)) {
                                                    if (this.a != 9 || (this.q == ijbVar.q && this.d == ijbVar.d && TextUtils.equals(this.e, ijbVar.e) && TextUtils.equals(this.f, ijbVar.f))) {
                                                        if (this.a != 10 || this.q == ijbVar.q) {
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
