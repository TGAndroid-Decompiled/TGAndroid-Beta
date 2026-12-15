package defpackage;

import android.text.TextUtils;
import android.util.LongSparseArray;
import android.view.View;
import j$.util.Objects;
import java.util.HashMap;
import org.telegram.tgnet.TLObject;
public final class kic extends na {
    public static int K = 10000;
    public static LongSparseArray L;
    public static HashMap M;
    public int A;
    public float B;
    public long C;
    public cnc D;
    public View.OnClickListener E;
    public View.OnClickListener F;
    public cnc G;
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

    public kic(int i) {
        super(i, false);
        this.g = true;
        this.v = -1;
        this.J = true;
    }

    public static kic A(int i, CharSequence charSequence) {
        kic kicVar = new kic(35);
        kicVar.d = i;
        kicVar.m = charSequence;
        return kicVar;
    }

    public static kic B(String str, CharSequence charSequence, int i) {
        kic kicVar = new kic(41);
        kicVar.d = i;
        kicVar.m = charSequence;
        kicVar.p = str;
        return kicVar;
    }

    public static kic C(int i, int i2, String str, String str2) {
        kic kicVar = new kic(43);
        kicVar.d = i;
        kicVar.k = i2;
        kicVar.m = str;
        kicVar.n = str2;
        return kicVar;
    }

    public static kic D(int i, CharSequence charSequence) {
        kic kicVar = new kic(7);
        kicVar.d = i;
        kicVar.m = charSequence;
        return kicVar;
    }

    public static kic E(CharSequence charSequence) {
        kic kicVar = new kic(7);
        kicVar.m = charSequence;
        return kicVar;
    }

    public static kic F(int i) {
        kic kicVar = new kic(28);
        kicVar.A = i;
        return kicVar;
    }

    public static kic G(int i, int i2) {
        kic kicVar = new kic(28);
        kicVar.d = i;
        kicVar.A = i2;
        return kicVar;
    }

    public static kic H(int i, String str) {
        kic kicVar = new kic(39);
        kicVar.d = i;
        kicVar.m = str;
        kicVar.A = 1;
        return kicVar;
    }

    public static jic I(int i) {
        LongSparseArray longSparseArray = L;
        if (longSparseArray == null) {
            return null;
        }
        return (jic) longSparseArray.get(i);
    }

    public static kic M(Class cls) {
        if (M == null) {
            M = new HashMap();
        }
        if (L == null) {
            L = new LongSparseArray();
        }
        jic jicVar = (jic) M.get(cls);
        if (jicVar != null) {
            return new kic(jicVar.a);
        }
        rfc.f(cls, "UItemFactory was not setuped: ");
        return null;
    }

    public static kic b(String str) {
        kic kicVar = new kic(1);
        kicVar.m = str;
        return kicVar;
    }

    public static kic c(int i, int i2, String str) {
        kic kicVar = new kic(3);
        kicVar.d = i;
        kicVar.k = i2;
        kicVar.m = str;
        return kicVar;
    }

    public static kic d(int i, int i2, String str, String str2) {
        kic kicVar = new kic(3);
        kicVar.d = i;
        kicVar.k = i2;
        kicVar.m = str;
        kicVar.o = str2;
        return kicVar;
    }

    public static kic e(int i, String str) {
        kic kicVar = new kic(3);
        kicVar.d = i;
        kicVar.m = str;
        return kicVar;
    }

    public static kic f(String str, CharSequence charSequence, int i) {
        kic kicVar = new kic(3);
        kicVar.d = i;
        kicVar.m = str;
        kicVar.o = charSequence;
        return kicVar;
    }

    public static kic g(CharSequence charSequence) {
        kic kicVar = new kic(7);
        kicVar.m = charSequence;
        kicVar.r = true;
        return kicVar;
    }

    public static kic h(int i, int i2, hbb hbbVar) {
        kic kicVar = new kic(i + 18);
        kicVar.A = i2;
        kicVar.H = hbbVar;
        return kicVar;
    }

    public static kic i(int i, CharSequence charSequence) {
        kic kicVar = new kic(4);
        kicVar.d = i;
        kicVar.m = charSequence;
        return kicVar;
    }

    public static kic j(int i, View view) {
        kic kicVar = new kic(-1);
        kicVar.d = i;
        kicVar.c = view;
        kicVar.A = -1;
        return kicVar;
    }

    public static kic k(View view) {
        kic kicVar = new kic(-1);
        kicVar.c = view;
        kicVar.A = -1;
        return kicVar;
    }

    public static kic l(int i, View view) {
        kic kicVar = new kic(-4);
        kicVar.d = i;
        kicVar.c = view;
        kicVar.A = -1;
        return kicVar;
    }

    public static kic m(View view) {
        kic kicVar = new kic(-4);
        kicVar.c = view;
        kicVar.A = -1;
        return kicVar;
    }

    public static kic n(View view, int i) {
        kic kicVar = new kic(-4);
        kicVar.c = view;
        kicVar.A = i;
        return kicVar;
    }

    public static kic o(int i, String str, String str2) {
        kic kicVar = new kic(40);
        kicVar.d = i;
        kicVar.m = str;
        kicVar.p = str2;
        return kicVar;
    }

    public static kic p(int i) {
        kic kicVar = new kic(34);
        kicVar.A = i;
        return kicVar;
    }

    public static kic q(int i, int i2) {
        kic kicVar = new kic(34);
        kicVar.d = i;
        kicVar.A = i2;
        return kicVar;
    }

    public static kic r(View view, boolean z) {
        kic kicVar = new kic(-3);
        kicVar.c = view;
        kicVar.A = 0;
        kicVar.z = z ? 1 : 0;
        return kicVar;
    }

    public static kic s(String str) {
        kic kicVar = new kic(31);
        kicVar.m = str;
        return kicVar;
    }

    public static kic t(String str, String str2, View.OnClickListener onClickListener) {
        kic kicVar = new kic(31);
        kicVar.m = str;
        kicVar.n = str2;
        kicVar.E = onClickListener;
        return kicVar;
    }

    public static kic u(int i, String str) {
        kic kicVar = new kic(0);
        kicVar.d = i;
        kicVar.m = str;
        return kicVar;
    }

    public static kic v(String str) {
        kic kicVar = new kic(0);
        kicVar.m = str;
        return kicVar;
    }

    public static kic w(sk1 sk1Var) {
        kic kicVar = new kic(24);
        kicVar.H = sk1Var;
        return kicVar;
    }

    public static kic x(TLObject tLObject) {
        kic kicVar = new kic(32);
        kicVar.H = tLObject;
        return kicVar;
    }

    public static kic y(int i, CharSequence charSequence) {
        kic kicVar = new kic(10);
        kicVar.d = i;
        kicVar.m = charSequence;
        return kicVar;
    }

    public static kic z(int i, String str, String str2) {
        kic kicVar = new kic(44);
        kicVar.d = i;
        kicVar.m = str;
        kicVar.o = str2;
        return kicVar;
    }

    public final boolean J(Class cls) {
        HashMap hashMap;
        jic jicVar;
        if (this.a >= 10000 && (hashMap = M) != null && (jicVar = (jic) hashMap.get(cls)) != null && jicVar.a == this.a) {
            return true;
        }
        return false;
    }

    public final boolean K(defpackage.kic r4) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.kic.K(kic):boolean");
    }

    public final boolean L(kic kicVar) {
        if (this.d == kicVar.d && this.i == kicVar.i && this.y == kicVar.y && this.k == kicVar.k && this.j == kicVar.j && this.t == kicVar.t && this.s == kicVar.s && this.u == kicVar.u && this.r == kicVar.r && this.c == kicVar.c && TextUtils.equals(this.m, kicVar.m) && TextUtils.equals(this.n, kicVar.n) && TextUtils.equals(this.o, kicVar.o) && this.c == kicVar.c && this.A == kicVar.A && Math.abs(this.B - kicVar.B) < 0.01f && this.C == kicVar.C && this.l == kicVar.l && Objects.equals(this.H, kicVar.H) && Objects.equals(this.I, kicVar.I)) {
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
        jic I;
        if (this != naVar) {
            if (kic.class == naVar.getClass()) {
                kic kicVar = (kic) naVar;
                int i = this.a;
                if (i == kicVar.a) {
                    if (i == 31) {
                        if (TextUtils.equals(this.m, kicVar.m) && TextUtils.equals(this.n, kicVar.n)) {
                            return true;
                        }
                        return false;
                    } else if (i == 28) {
                        if (this.A == kicVar.A) {
                            return true;
                        }
                        return false;
                    } else if (i != 35 && i != 37) {
                        if (i >= 10000 && (I = I(i)) != null) {
                            return I.c(this, kicVar);
                        }
                        return K(kicVar);
                    } else if (this.d == kicVar.d && TextUtils.equals(this.m, kicVar.m) && this.e == kicVar.e) {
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
        jic I;
        if (this != obj) {
            if (obj != null && kic.class == obj.getClass()) {
                kic kicVar = (kic) obj;
                int i = this.a;
                if (i == kicVar.a) {
                    if (i != 36 && i != 35) {
                        if (i == 28) {
                            if (this.d == kicVar.d) {
                                return true;
                            }
                            return false;
                        } else if (i == 31) {
                            return TextUtils.equals(this.m, kicVar.m);
                        } else {
                            if (i >= 10000 && (I = I(i)) != null) {
                                return I.e(this, kicVar);
                            }
                            return L(kicVar);
                        }
                    } else if (this.d == kicVar.d) {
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
