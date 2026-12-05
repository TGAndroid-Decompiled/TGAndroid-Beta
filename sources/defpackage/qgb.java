package defpackage;

import android.graphics.drawable.BitmapDrawable;
import android.text.TextUtils;
import org.telegram.tgnet.TLRPC;
public final class qgb extends ka {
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

    public qgb(int i, boolean z) {
        super(i, z);
        this.p = -1;
    }

    public static qgb b(String str, CharSequence charSequence, int i) {
        qgb qgbVar = new qgb(9, false);
        qgbVar.e = str;
        qgbVar.f = charSequence;
        qgbVar.q = i;
        return qgbVar;
    }

    public static qgb c() {
        return new qgb(0, false);
    }

    public static qgb d() {
        qgb qgbVar = new qgb(-1, false);
        qgbVar.o = -1;
        return qgbVar;
    }

    public static qgb e() {
        return new qgb(1, false);
    }

    public static qgb f() {
        return new qgb(2, false);
    }

    public static qgb g(CharSequence charSequence) {
        qgb qgbVar = new qgb(6, false);
        qgbVar.e = charSequence;
        return qgbVar;
    }

    public static qgb h(int i, int i2, boolean z) {
        qgb qgbVar = new qgb(3, false);
        qgbVar.i = i;
        qgbVar.k = z;
        qgbVar.j = i2;
        return qgbVar;
    }

    public static qgb i(TLRPC.User user, boolean z, boolean z2) {
        qgb qgbVar = new qgb(3, true);
        qgbVar.g = user;
        qgbVar.k = z;
        qgbVar.l = z2;
        return qgbVar;
    }

    public final boolean equals(Object obj) {
        if (this != obj) {
            if (obj != null && qgb.class == obj.getClass()) {
                qgb qgbVar = (qgb) obj;
                int i = this.a;
                if (i == qgbVar.a) {
                    if (i != -1 || (this.o == qgbVar.o && this.p == qgbVar.p)) {
                        if (i != 3 || (this.g == qgbVar.g && this.h == qgbVar.h && this.i == qgbVar.i && this.j == qgbVar.j && this.k == qgbVar.k && this.m == qgbVar.m && this.n == qgbVar.n)) {
                            if (i != 0 || this.c == qgbVar.c) {
                                if (i != 2 || TextUtils.equals(this.e, qgbVar.e)) {
                                    if (this.a != 8 || TextUtils.equals(this.e, qgbVar.e)) {
                                        int i2 = this.a;
                                        if ((i2 != 4 && i2 != 11) || (TextUtils.equals(this.e, qgbVar.e) && TextUtils.equals(this.f, qgbVar.f))) {
                                            if (this.a != 6 || (TextUtils.equals(this.e, qgbVar.e) && this.c == qgbVar.c)) {
                                                if (this.a != 7 || (this.c == qgbVar.c && TextUtils.equals(this.e, qgbVar.e) && this.k == qgbVar.k)) {
                                                    if (this.a != 9 || (this.q == qgbVar.q && this.d == qgbVar.d && TextUtils.equals(this.e, qgbVar.e) && TextUtils.equals(this.f, qgbVar.f))) {
                                                        if (this.a != 10 || this.q == qgbVar.q) {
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
