package defpackage;

import android.graphics.drawable.BitmapDrawable;
import android.text.TextUtils;
import org.telegram.tgnet.TLRPC;
public final class gcb extends ka {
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

    public gcb(int i, boolean z) {
        super(i, z);
        this.p = -1;
    }

    public static gcb b(String str, CharSequence charSequence, int i) {
        gcb gcbVar = new gcb(9, false);
        gcbVar.e = str;
        gcbVar.f = charSequence;
        gcbVar.q = i;
        return gcbVar;
    }

    public static gcb c() {
        return new gcb(0, false);
    }

    public static gcb d() {
        gcb gcbVar = new gcb(-1, false);
        gcbVar.o = -1;
        return gcbVar;
    }

    public static gcb e() {
        return new gcb(1, false);
    }

    public static gcb f() {
        return new gcb(2, false);
    }

    public static gcb g(CharSequence charSequence) {
        gcb gcbVar = new gcb(6, false);
        gcbVar.e = charSequence;
        return gcbVar;
    }

    public static gcb h(int i, int i2, boolean z) {
        gcb gcbVar = new gcb(3, false);
        gcbVar.i = i;
        gcbVar.k = z;
        gcbVar.j = i2;
        return gcbVar;
    }

    public static gcb i(TLRPC.User user, boolean z, boolean z2) {
        gcb gcbVar = new gcb(3, true);
        gcbVar.g = user;
        gcbVar.k = z;
        gcbVar.l = z2;
        return gcbVar;
    }

    public final boolean equals(Object obj) {
        if (this != obj) {
            if (obj != null && gcb.class == obj.getClass()) {
                gcb gcbVar = (gcb) obj;
                int i = this.a;
                if (i == gcbVar.a) {
                    if (i != -1 || (this.o == gcbVar.o && this.p == gcbVar.p)) {
                        if (i != 3 || (this.g == gcbVar.g && this.h == gcbVar.h && this.i == gcbVar.i && this.j == gcbVar.j && this.k == gcbVar.k && this.m == gcbVar.m && this.n == gcbVar.n)) {
                            if (i != 0 || this.c == gcbVar.c) {
                                if (i != 2 || TextUtils.equals(this.e, gcbVar.e)) {
                                    if (this.a != 8 || TextUtils.equals(this.e, gcbVar.e)) {
                                        int i2 = this.a;
                                        if ((i2 != 4 && i2 != 11) || (TextUtils.equals(this.e, gcbVar.e) && TextUtils.equals(this.f, gcbVar.f))) {
                                            if (this.a != 6 || (TextUtils.equals(this.e, gcbVar.e) && this.c == gcbVar.c)) {
                                                if (this.a != 7 || (this.c == gcbVar.c && TextUtils.equals(this.e, gcbVar.e) && this.k == gcbVar.k)) {
                                                    if (this.a != 9 || (this.q == gcbVar.q && this.d == gcbVar.d && TextUtils.equals(this.e, gcbVar.e) && TextUtils.equals(this.f, gcbVar.f))) {
                                                        if (this.a != 10 || this.q == gcbVar.q) {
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
