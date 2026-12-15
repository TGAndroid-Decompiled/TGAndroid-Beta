package defpackage;

import android.graphics.drawable.BitmapDrawable;
import android.text.TextUtils;
import org.telegram.tgnet.TLRPC;
public final class njb extends na {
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

    public njb(int i, boolean z) {
        super(i, z);
        this.p = -1;
    }

    public static njb b(String str, CharSequence charSequence, int i) {
        njb njbVar = new njb(9, false);
        njbVar.e = str;
        njbVar.f = charSequence;
        njbVar.q = i;
        return njbVar;
    }

    public static njb c() {
        return new njb(0, false);
    }

    public static njb d() {
        njb njbVar = new njb(-1, false);
        njbVar.o = -1;
        return njbVar;
    }

    public static njb e() {
        return new njb(1, false);
    }

    public static njb f() {
        return new njb(2, false);
    }

    public static njb g(CharSequence charSequence) {
        njb njbVar = new njb(6, false);
        njbVar.e = charSequence;
        return njbVar;
    }

    public static njb h(int i, int i2, boolean z) {
        njb njbVar = new njb(3, false);
        njbVar.i = i;
        njbVar.k = z;
        njbVar.j = i2;
        return njbVar;
    }

    public static njb i(TLRPC.User user, boolean z, boolean z2) {
        njb njbVar = new njb(3, true);
        njbVar.g = user;
        njbVar.k = z;
        njbVar.l = z2;
        return njbVar;
    }

    public final boolean equals(Object obj) {
        if (this != obj) {
            if (obj != null && njb.class == obj.getClass()) {
                njb njbVar = (njb) obj;
                int i = this.a;
                if (i == njbVar.a) {
                    if (i != -1 || (this.o == njbVar.o && this.p == njbVar.p)) {
                        if (i != 3 || (this.g == njbVar.g && this.h == njbVar.h && this.i == njbVar.i && this.j == njbVar.j && this.k == njbVar.k && this.m == njbVar.m && this.n == njbVar.n)) {
                            if (i != 0 || this.c == njbVar.c) {
                                if (i != 2 || TextUtils.equals(this.e, njbVar.e)) {
                                    if (this.a != 8 || TextUtils.equals(this.e, njbVar.e)) {
                                        int i2 = this.a;
                                        if ((i2 != 4 && i2 != 11) || (TextUtils.equals(this.e, njbVar.e) && TextUtils.equals(this.f, njbVar.f))) {
                                            if (this.a != 6 || (TextUtils.equals(this.e, njbVar.e) && this.c == njbVar.c)) {
                                                if (this.a != 7 || (this.c == njbVar.c && TextUtils.equals(this.e, njbVar.e) && this.k == njbVar.k)) {
                                                    if (this.a != 9 || (this.q == njbVar.q && this.d == njbVar.d && TextUtils.equals(this.e, njbVar.e) && TextUtils.equals(this.f, njbVar.f))) {
                                                        if (this.a != 10 || this.q == njbVar.q) {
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
