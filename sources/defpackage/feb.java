package defpackage;

import android.graphics.drawable.BitmapDrawable;
import android.text.TextUtils;
import org.telegram.tgnet.TLRPC;
public final class feb extends ja {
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

    public feb(int i, boolean z) {
        super(i, z);
        this.p = -1;
    }

    public static feb b(String str, CharSequence charSequence, int i) {
        feb febVar = new feb(9, false);
        febVar.e = str;
        febVar.f = charSequence;
        febVar.q = i;
        return febVar;
    }

    public static feb c() {
        return new feb(0, false);
    }

    public static feb d() {
        feb febVar = new feb(-1, false);
        febVar.o = -1;
        return febVar;
    }

    public static feb e() {
        return new feb(1, false);
    }

    public static feb f() {
        return new feb(2, false);
    }

    public static feb g(CharSequence charSequence) {
        feb febVar = new feb(6, false);
        febVar.e = charSequence;
        return febVar;
    }

    public static feb h(int i, int i2, boolean z) {
        feb febVar = new feb(3, false);
        febVar.i = i;
        febVar.k = z;
        febVar.j = i2;
        return febVar;
    }

    public static feb i(TLRPC.User user, boolean z, boolean z2) {
        feb febVar = new feb(3, true);
        febVar.g = user;
        febVar.k = z;
        febVar.l = z2;
        return febVar;
    }

    public final boolean equals(Object obj) {
        if (this != obj) {
            if (obj != null && feb.class == obj.getClass()) {
                feb febVar = (feb) obj;
                int i = this.a;
                if (i == febVar.a) {
                    if (i != -1 || (this.o == febVar.o && this.p == febVar.p)) {
                        if (i != 3 || (this.g == febVar.g && this.h == febVar.h && this.i == febVar.i && this.j == febVar.j && this.k == febVar.k && this.m == febVar.m && this.n == febVar.n)) {
                            if (i != 0 || this.c == febVar.c) {
                                if (i != 2 || TextUtils.equals(this.e, febVar.e)) {
                                    if (this.a != 8 || TextUtils.equals(this.e, febVar.e)) {
                                        int i2 = this.a;
                                        if ((i2 != 4 && i2 != 11) || (TextUtils.equals(this.e, febVar.e) && TextUtils.equals(this.f, febVar.f))) {
                                            if (this.a != 6 || (TextUtils.equals(this.e, febVar.e) && this.c == febVar.c)) {
                                                if (this.a != 7 || (this.c == febVar.c && TextUtils.equals(this.e, febVar.e) && this.k == febVar.k)) {
                                                    if (this.a != 9 || (this.q == febVar.q && this.d == febVar.d && TextUtils.equals(this.e, febVar.e) && TextUtils.equals(this.f, febVar.f))) {
                                                        if (this.a != 10 || this.q == febVar.q) {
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
