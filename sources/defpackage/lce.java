package defpackage;

import android.text.TextUtils;
import android.util.LongSparseArray;
import android.view.View;
import j$.util.Objects;
import java.util.HashMap;
import org.telegram.tgnet.TLObject;
public final class lce extends na {
    public static int K = 10000;
    public static LongSparseArray L;
    public static HashMap M;
    public int A;
    public float B;
    public long C;
    public qhe D;
    public View.OnClickListener E;
    public View.OnClickListener F;
    public qhe G;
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
    public kr2 l;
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

    public lce(int i) {
        super(i, false);
        this.g = true;
        this.v = -1;
        this.J = true;
    }

    public static lce A(int i, CharSequence charSequence) {
        lce lceVar = new lce(35);
        lceVar.d = i;
        lceVar.m = charSequence;
        return lceVar;
    }

    public static lce B(String str, CharSequence charSequence, int i) {
        lce lceVar = new lce(41);
        lceVar.d = i;
        lceVar.m = charSequence;
        lceVar.p = str;
        return lceVar;
    }

    public static lce C(int i, int i2, String str, String str2) {
        lce lceVar = new lce(43);
        lceVar.d = i;
        lceVar.k = i2;
        lceVar.m = str;
        lceVar.n = str2;
        return lceVar;
    }

    public static lce D(int i, CharSequence charSequence) {
        lce lceVar = new lce(7);
        lceVar.d = i;
        lceVar.m = charSequence;
        return lceVar;
    }

    public static lce E(CharSequence charSequence) {
        lce lceVar = new lce(7);
        lceVar.m = charSequence;
        return lceVar;
    }

    public static lce F(int i) {
        lce lceVar = new lce(28);
        lceVar.A = i;
        return lceVar;
    }

    public static lce G(int i, int i2) {
        lce lceVar = new lce(28);
        lceVar.d = i;
        lceVar.A = i2;
        return lceVar;
    }

    public static lce H(int i, String str) {
        lce lceVar = new lce(39);
        lceVar.d = i;
        lceVar.m = str;
        lceVar.A = 1;
        return lceVar;
    }

    public static kce I(int i) {
        LongSparseArray longSparseArray = L;
        if (longSparseArray == null) {
            return null;
        }
        return (kce) longSparseArray.get(i);
    }

    public static lce M(Class cls) {
        if (M == null) {
            M = new HashMap();
        }
        if (L == null) {
            L = new LongSparseArray();
        }
        kce kceVar = (kce) M.get(cls);
        if (kceVar != null) {
            return new lce(kceVar.a);
        }
        zwd.g(cls, "UItemFactory was not setuped: ");
        return null;
    }

    public static lce b(String str) {
        lce lceVar = new lce(1);
        lceVar.m = str;
        return lceVar;
    }

    public static lce c(int i, int i2, String str) {
        lce lceVar = new lce(3);
        lceVar.d = i;
        lceVar.k = i2;
        lceVar.m = str;
        return lceVar;
    }

    public static lce d(int i, int i2, String str, String str2) {
        lce lceVar = new lce(3);
        lceVar.d = i;
        lceVar.k = i2;
        lceVar.m = str;
        lceVar.o = str2;
        return lceVar;
    }

    public static lce e(int i, String str) {
        lce lceVar = new lce(3);
        lceVar.d = i;
        lceVar.m = str;
        return lceVar;
    }

    public static lce f(String str, CharSequence charSequence, int i) {
        lce lceVar = new lce(3);
        lceVar.d = i;
        lceVar.m = str;
        lceVar.o = charSequence;
        return lceVar;
    }

    public static lce g(CharSequence charSequence) {
        lce lceVar = new lce(7);
        lceVar.m = charSequence;
        lceVar.r = true;
        return lceVar;
    }

    public static lce h(int i, int i2, rkb rkbVar) {
        lce lceVar = new lce(i + 18);
        lceVar.A = i2;
        lceVar.H = rkbVar;
        return lceVar;
    }

    public static lce i(int i, CharSequence charSequence) {
        lce lceVar = new lce(4);
        lceVar.d = i;
        lceVar.m = charSequence;
        return lceVar;
    }

    public static lce j(int i, View view) {
        lce lceVar = new lce(-1);
        lceVar.d = i;
        lceVar.c = view;
        lceVar.A = -1;
        return lceVar;
    }

    public static lce k(View view) {
        lce lceVar = new lce(-1);
        lceVar.c = view;
        lceVar.A = -1;
        return lceVar;
    }

    public static lce l(int i, View view) {
        lce lceVar = new lce(-4);
        lceVar.d = i;
        lceVar.c = view;
        lceVar.A = -1;
        return lceVar;
    }

    public static lce m(View view) {
        lce lceVar = new lce(-4);
        lceVar.c = view;
        lceVar.A = -1;
        return lceVar;
    }

    public static lce n(View view, int i) {
        lce lceVar = new lce(-4);
        lceVar.c = view;
        lceVar.A = i;
        return lceVar;
    }

    public static lce o(int i, String str, String str2) {
        lce lceVar = new lce(40);
        lceVar.d = i;
        lceVar.m = str;
        lceVar.p = str2;
        return lceVar;
    }

    public static lce p(int i) {
        lce lceVar = new lce(34);
        lceVar.A = i;
        return lceVar;
    }

    public static lce q(int i, int i2) {
        lce lceVar = new lce(34);
        lceVar.d = i;
        lceVar.A = i2;
        return lceVar;
    }

    public static lce r(View view, boolean z) {
        lce lceVar = new lce(-3);
        lceVar.c = view;
        lceVar.A = 0;
        lceVar.z = z ? 1 : 0;
        return lceVar;
    }

    public static lce s(String str) {
        lce lceVar = new lce(31);
        lceVar.m = str;
        return lceVar;
    }

    public static lce t(String str, String str2, View.OnClickListener onClickListener) {
        lce lceVar = new lce(31);
        lceVar.m = str;
        lceVar.n = str2;
        lceVar.E = onClickListener;
        return lceVar;
    }

    public static lce u(int i, String str) {
        lce lceVar = new lce(0);
        lceVar.d = i;
        lceVar.m = str;
        return lceVar;
    }

    public static lce v(String str) {
        lce lceVar = new lce(0);
        lceVar.m = str;
        return lceVar;
    }

    public static lce w(gm1 gm1Var) {
        lce lceVar = new lce(24);
        lceVar.H = gm1Var;
        return lceVar;
    }

    public static lce x(TLObject tLObject) {
        lce lceVar = new lce(32);
        lceVar.H = tLObject;
        return lceVar;
    }

    public static lce y(int i, CharSequence charSequence) {
        lce lceVar = new lce(10);
        lceVar.d = i;
        lceVar.m = charSequence;
        return lceVar;
    }

    public static lce z(int i, String str, String str2) {
        lce lceVar = new lce(44);
        lceVar.d = i;
        lceVar.m = str;
        lceVar.o = str2;
        return lceVar;
    }

    public final boolean J(Class cls) {
        HashMap hashMap;
        kce kceVar;
        if (this.a >= 10000 && (hashMap = M) != null && (kceVar = (kce) hashMap.get(cls)) != null && kceVar.a == this.a) {
            return true;
        }
        return false;
    }

    public final boolean K(defpackage.lce r4) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.lce.K(lce):boolean");
    }

    public final boolean L(lce lceVar) {
        if (this.d == lceVar.d && this.i == lceVar.i && this.y == lceVar.y && this.k == lceVar.k && this.j == lceVar.j && this.t == lceVar.t && this.s == lceVar.s && this.u == lceVar.u && this.r == lceVar.r && this.c == lceVar.c && TextUtils.equals(this.m, lceVar.m) && TextUtils.equals(this.n, lceVar.n) && TextUtils.equals(this.o, lceVar.o) && this.c == lceVar.c && this.A == lceVar.A && Math.abs(this.B - lceVar.B) < 0.01f && this.C == lceVar.C && this.l == lceVar.l && Objects.equals(this.H, lceVar.H) && Objects.equals(this.I, lceVar.I)) {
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
        kce I;
        if (this != naVar) {
            if (lce.class == naVar.getClass()) {
                lce lceVar = (lce) naVar;
                int i = this.a;
                if (i == lceVar.a) {
                    if (i == 31) {
                        if (TextUtils.equals(this.m, lceVar.m) && TextUtils.equals(this.n, lceVar.n)) {
                            return true;
                        }
                        return false;
                    } else if (i == 28) {
                        if (this.A == lceVar.A) {
                            return true;
                        }
                        return false;
                    } else if (i != 35 && i != 37) {
                        if (i >= 10000 && (I = I(i)) != null) {
                            return I.c(this, lceVar);
                        }
                        return K(lceVar);
                    } else if (this.d == lceVar.d && TextUtils.equals(this.m, lceVar.m) && this.e == lceVar.e) {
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
        kce I;
        if (this != obj) {
            if (obj != null && lce.class == obj.getClass()) {
                lce lceVar = (lce) obj;
                int i = this.a;
                if (i == lceVar.a) {
                    if (i != 36 && i != 35) {
                        if (i == 28) {
                            if (this.d == lceVar.d) {
                                return true;
                            }
                            return false;
                        } else if (i == 31) {
                            return TextUtils.equals(this.m, lceVar.m);
                        } else {
                            if (i >= 10000 && (I = I(i)) != null) {
                                return I.e(this, lceVar);
                            }
                            return L(lceVar);
                        }
                    } else if (this.d == lceVar.d) {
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
