package defpackage;

import android.text.TextUtils;
import android.util.LongSparseArray;
import android.view.View;
import j$.util.Objects;
import java.util.HashMap;
import org.telegram.tgnet.TLObject;
public final class gic extends na {
    public static int K = 10000;
    public static LongSparseArray L;
    public static HashMap M;
    public int A;
    public float B;
    public long C;
    public xmc D;
    public View.OnClickListener E;
    public View.OnClickListener F;
    public xmc G;
    public Object H;
    public Object I;
    public boolean J;
    public View c;
    public int d;
    public boolean e;
    public boolean f;
    public boolean g;
    public boolean h;
    public int i;
    public boolean j;
    public int k;
    public lp2 l;
    public CharSequence m;
    public CharSequence n;
    public CharSequence o;
    public CharSequence p;
    public String[] q;
    public boolean r;
    public boolean s;
    public boolean t;
    public boolean u;
    public int v;
    public int w;
    public boolean x;
    public long y;
    public int z;

    public gic(int i) {
        super(i, false);
        this.g = true;
        this.v = -1;
        this.J = true;
    }

    public static gic A(int i, CharSequence charSequence) {
        gic gicVar = new gic(35);
        gicVar.d = i;
        gicVar.m = charSequence;
        return gicVar;
    }

    public static gic B(String str, CharSequence charSequence, int i) {
        gic gicVar = new gic(41);
        gicVar.d = i;
        gicVar.m = charSequence;
        gicVar.p = str;
        return gicVar;
    }

    public static gic C(int i, int i2, String str, String str2) {
        gic gicVar = new gic(43);
        gicVar.d = i;
        gicVar.k = i2;
        gicVar.m = str;
        gicVar.n = str2;
        return gicVar;
    }

    public static gic D(int i, CharSequence charSequence) {
        gic gicVar = new gic(7);
        gicVar.d = i;
        gicVar.m = charSequence;
        return gicVar;
    }

    public static gic E(CharSequence charSequence) {
        gic gicVar = new gic(7);
        gicVar.m = charSequence;
        return gicVar;
    }

    public static gic F(int i) {
        gic gicVar = new gic(28);
        gicVar.A = i;
        return gicVar;
    }

    public static gic G(int i, int i2) {
        gic gicVar = new gic(28);
        gicVar.d = i;
        gicVar.A = i2;
        return gicVar;
    }

    public static gic H(int i, String str) {
        gic gicVar = new gic(39);
        gicVar.d = i;
        gicVar.m = str;
        gicVar.A = 1;
        return gicVar;
    }

    public static fic I(int i) {
        LongSparseArray longSparseArray = L;
        if (longSparseArray == null) {
            return null;
        }
        return (fic) longSparseArray.get(i);
    }

    public static gic M(Class cls) {
        if (M == null) {
            M = new HashMap();
        }
        if (L == null) {
            L = new LongSparseArray();
        }
        fic ficVar = (fic) M.get(cls);
        if (ficVar != null) {
            return new gic(ficVar.a);
        }
        nfc.f(cls, "UItemFactory was not setuped: ");
        return null;
    }

    public static gic b(String str) {
        gic gicVar = new gic(1);
        gicVar.m = str;
        return gicVar;
    }

    public static gic c(int i, int i2, String str) {
        gic gicVar = new gic(3);
        gicVar.d = i;
        gicVar.k = i2;
        gicVar.m = str;
        return gicVar;
    }

    public static gic d(int i, int i2, String str, String str2) {
        gic gicVar = new gic(3);
        gicVar.d = i;
        gicVar.k = i2;
        gicVar.m = str;
        gicVar.o = str2;
        return gicVar;
    }

    public static gic e(int i, String str) {
        gic gicVar = new gic(3);
        gicVar.d = i;
        gicVar.m = str;
        return gicVar;
    }

    public static gic f(String str, CharSequence charSequence, int i) {
        gic gicVar = new gic(3);
        gicVar.d = i;
        gicVar.m = str;
        gicVar.o = charSequence;
        return gicVar;
    }

    public static gic g(CharSequence charSequence) {
        gic gicVar = new gic(7);
        gicVar.m = charSequence;
        gicVar.r = true;
        return gicVar;
    }

    public static gic h(int i, int i2, ebb ebbVar) {
        gic gicVar = new gic(i + 18);
        gicVar.A = i2;
        gicVar.H = ebbVar;
        return gicVar;
    }

    public static gic i(int i, CharSequence charSequence) {
        gic gicVar = new gic(4);
        gicVar.d = i;
        gicVar.m = charSequence;
        return gicVar;
    }

    public static gic j(int i, View view) {
        gic gicVar = new gic(-1);
        gicVar.d = i;
        gicVar.c = view;
        gicVar.A = -1;
        return gicVar;
    }

    public static gic k(View view) {
        gic gicVar = new gic(-1);
        gicVar.c = view;
        gicVar.A = -1;
        return gicVar;
    }

    public static gic l(int i, View view) {
        gic gicVar = new gic(-4);
        gicVar.d = i;
        gicVar.c = view;
        gicVar.A = -1;
        return gicVar;
    }

    public static gic m(View view) {
        gic gicVar = new gic(-4);
        gicVar.c = view;
        gicVar.A = -1;
        return gicVar;
    }

    public static gic n(View view, int i) {
        gic gicVar = new gic(-4);
        gicVar.c = view;
        gicVar.A = i;
        return gicVar;
    }

    public static gic o(int i, String str, String str2) {
        gic gicVar = new gic(40);
        gicVar.d = i;
        gicVar.m = str;
        gicVar.p = str2;
        return gicVar;
    }

    public static gic p(int i) {
        gic gicVar = new gic(34);
        gicVar.A = i;
        return gicVar;
    }

    public static gic q(int i, int i2) {
        gic gicVar = new gic(34);
        gicVar.d = i;
        gicVar.A = i2;
        return gicVar;
    }

    public static gic r(View view, boolean z) {
        gic gicVar = new gic(-3);
        gicVar.c = view;
        gicVar.A = 0;
        gicVar.z = z ? 1 : 0;
        return gicVar;
    }

    public static gic s(String str) {
        gic gicVar = new gic(31);
        gicVar.m = str;
        return gicVar;
    }

    public static gic t(String str, String str2, View.OnClickListener onClickListener) {
        gic gicVar = new gic(31);
        gicVar.m = str;
        gicVar.n = str2;
        gicVar.E = onClickListener;
        return gicVar;
    }

    public static gic u(int i, String str) {
        gic gicVar = new gic(0);
        gicVar.d = i;
        gicVar.m = str;
        return gicVar;
    }

    public static gic v(String str) {
        gic gicVar = new gic(0);
        gicVar.m = str;
        return gicVar;
    }

    public static gic w(sk1 sk1Var) {
        gic gicVar = new gic(24);
        gicVar.H = sk1Var;
        return gicVar;
    }

    public static gic x(TLObject tLObject) {
        gic gicVar = new gic(32);
        gicVar.H = tLObject;
        return gicVar;
    }

    public static gic y(int i, CharSequence charSequence) {
        gic gicVar = new gic(10);
        gicVar.d = i;
        gicVar.m = charSequence;
        return gicVar;
    }

    public static gic z(int i, String str, String str2) {
        gic gicVar = new gic(44);
        gicVar.d = i;
        gicVar.m = str;
        gicVar.o = str2;
        return gicVar;
    }

    public final boolean J(Class cls) {
        HashMap hashMap;
        fic ficVar;
        if (this.a >= 10000 && (hashMap = M) != null && (ficVar = (fic) hashMap.get(cls)) != null && ficVar.a == this.a) {
            return true;
        }
        return false;
    }

    public final boolean K(defpackage.gic r4) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.gic.K(gic):boolean");
    }

    public final boolean L(gic gicVar) {
        if (this.d == gicVar.d && this.i == gicVar.i && this.y == gicVar.y && this.k == gicVar.k && this.j == gicVar.j && this.t == gicVar.t && this.s == gicVar.s && this.u == gicVar.u && this.r == gicVar.r && this.c == gicVar.c && TextUtils.equals(this.m, gicVar.m) && TextUtils.equals(this.n, gicVar.n) && TextUtils.equals(this.o, gicVar.o) && this.c == gicVar.c && this.A == gicVar.A && Math.abs(this.B - gicVar.B) < 0.01f && this.C == gicVar.C && this.l == gicVar.l && Objects.equals(this.H, gicVar.H) && Objects.equals(this.I, gicVar.I)) {
            return true;
        }
        return false;
    }

    public final void N(boolean z) {
        this.e = z;
        if (this.a == 11) {
            this.a = 12;
        }
    }

    @Override
    public final boolean a(na naVar) {
        fic I;
        if (this != naVar) {
            if (gic.class == naVar.getClass()) {
                gic gicVar = (gic) naVar;
                int i = this.a;
                if (i == gicVar.a) {
                    if (i == 31) {
                        if (TextUtils.equals(this.m, gicVar.m) && TextUtils.equals(this.n, gicVar.n)) {
                            return true;
                        }
                        return false;
                    } else if (i == 28) {
                        if (this.A == gicVar.A) {
                            return true;
                        }
                        return false;
                    } else if (i != 35 && i != 37) {
                        if (i >= 10000 && (I = I(i)) != null) {
                            return I.c(this, gicVar);
                        }
                        return K(gicVar);
                    } else if (this.d == gicVar.d && TextUtils.equals(this.m, gicVar.m) && this.e == gicVar.e) {
                        return true;
                    } else {
                        return false;
                    }
                }
                return false;
            }
            return false;
        }
        return true;
    }

    public final boolean equals(Object obj) {
        fic I;
        if (this != obj) {
            if (obj != null && gic.class == obj.getClass()) {
                gic gicVar = (gic) obj;
                int i = this.a;
                if (i == gicVar.a) {
                    if (i != 36 && i != 35) {
                        if (i == 28) {
                            if (this.d == gicVar.d) {
                                return true;
                            }
                            return false;
                        } else if (i == 31) {
                            return TextUtils.equals(this.m, gicVar.m);
                        } else {
                            if (i >= 10000 && (I = I(i)) != null) {
                                return I.e(this, gicVar);
                            }
                            return L(gicVar);
                        }
                    } else if (this.d == gicVar.d) {
                        return true;
                    } else {
                        return false;
                    }
                }
                return false;
            }
            return false;
        }
        return true;
    }
}
