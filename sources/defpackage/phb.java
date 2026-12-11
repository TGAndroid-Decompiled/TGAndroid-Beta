package defpackage;

import android.graphics.drawable.BitmapDrawable;
import android.text.TextUtils;
import org.telegram.tgnet.TLRPC;
public final class phb extends ma {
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

    public phb(int i, boolean z) {
        super(i, z);
        this.p = -1;
    }

    public static phb b(String str, CharSequence charSequence, int i) {
        phb phbVar = new phb(9, false);
        phbVar.e = str;
        phbVar.f = charSequence;
        phbVar.q = i;
        return phbVar;
    }

    public static phb c() {
        return new phb(0, false);
    }

    public static phb d() {
        phb phbVar = new phb(-1, false);
        phbVar.o = -1;
        return phbVar;
    }

    public static phb e() {
        return new phb(1, false);
    }

    public static phb f() {
        return new phb(2, false);
    }

    public static phb g(CharSequence charSequence) {
        phb phbVar = new phb(6, false);
        phbVar.e = charSequence;
        return phbVar;
    }

    public static phb h(int i, int i2, boolean z) {
        phb phbVar = new phb(3, false);
        phbVar.i = i;
        phbVar.k = z;
        phbVar.j = i2;
        return phbVar;
    }

    public static phb i(TLRPC.User user, boolean z, boolean z2) {
        phb phbVar = new phb(3, true);
        phbVar.g = user;
        phbVar.k = z;
        phbVar.l = z2;
        return phbVar;
    }

    public final boolean equals(Object obj) {
        if (this != obj) {
            if (obj != null && phb.class == obj.getClass()) {
                phb phbVar = (phb) obj;
                int i = this.a;
                if (i == phbVar.a) {
                    if (i != -1 || (this.o == phbVar.o && this.p == phbVar.p)) {
                        if (i != 3 || (this.g == phbVar.g && this.h == phbVar.h && this.i == phbVar.i && this.j == phbVar.j && this.k == phbVar.k && this.m == phbVar.m && this.n == phbVar.n)) {
                            if (i != 0 || this.c == phbVar.c) {
                                if (i != 2 || TextUtils.equals(this.e, phbVar.e)) {
                                    if (this.a != 8 || TextUtils.equals(this.e, phbVar.e)) {
                                        int i2 = this.a;
                                        if ((i2 != 4 && i2 != 11) || (TextUtils.equals(this.e, phbVar.e) && TextUtils.equals(this.f, phbVar.f))) {
                                            if (this.a != 6 || (TextUtils.equals(this.e, phbVar.e) && this.c == phbVar.c)) {
                                                if (this.a != 7 || (this.c == phbVar.c && TextUtils.equals(this.e, phbVar.e) && this.k == phbVar.k)) {
                                                    if (this.a != 9 || (this.q == phbVar.q && this.d == phbVar.d && TextUtils.equals(this.e, phbVar.e) && TextUtils.equals(this.f, phbVar.f))) {
                                                        if (this.a != 10 || this.q == phbVar.q) {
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
