package defpackage;

import android.text.TextUtils;
import android.util.LongSparseArray;
import android.view.View;
import j$.util.Objects;
import java.util.HashMap;
import org.telegram.tgnet.TLObject;
public final class acc extends ka {
    public static int K = 10000;
    public static LongSparseArray L;
    public static HashMap M;
    public int A;
    public float B;
    public long C;
    public ngc D;
    public View.OnClickListener E;
    public View.OnClickListener F;
    public ngc G;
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
    public jn2 l;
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

    public acc(int i) {
        super(i, false);
        this.g = true;
        this.v = -1;
        this.J = true;
    }

    public static acc A(String str, CharSequence charSequence, int i) {
        acc accVar = new acc(41);
        accVar.d = i;
        accVar.m = charSequence;
        accVar.p = str;
        return accVar;
    }

    public static acc B(int i, CharSequence charSequence) {
        acc accVar = new acc(7);
        accVar.d = i;
        accVar.m = charSequence;
        return accVar;
    }

    public static acc C(CharSequence charSequence) {
        acc accVar = new acc(7);
        accVar.m = charSequence;
        return accVar;
    }

    public static acc D(int i) {
        acc accVar = new acc(28);
        accVar.A = i;
        return accVar;
    }

    public static acc E(int i, int i2) {
        acc accVar = new acc(28);
        accVar.d = i;
        accVar.A = i2;
        return accVar;
    }

    public static acc F(int i, String str) {
        acc accVar = new acc(39);
        accVar.d = i;
        accVar.m = str;
        accVar.A = 1;
        return accVar;
    }

    public static zbc G(int i) {
        LongSparseArray longSparseArray = L;
        if (longSparseArray == null) {
            return null;
        }
        return (zbc) longSparseArray.get(i);
    }

    public static acc K(Class cls) {
        if (M == null) {
            M = new HashMap();
        }
        if (L == null) {
            L = new LongSparseArray();
        }
        zbc zbcVar = (zbc) M.get(cls);
        if (zbcVar != null) {
            return new acc(zbcVar.a);
        }
        llb.f(cls, "UItemFactory was not setuped: ");
        return null;
    }

    public static acc b(String str) {
        acc accVar = new acc(1);
        accVar.m = str;
        return accVar;
    }

    public static acc c(int i, int i2, String str) {
        acc accVar = new acc(3);
        accVar.d = i;
        accVar.k = i2;
        accVar.m = str;
        return accVar;
    }

    public static acc d(int i, int i2, String str, String str2) {
        acc accVar = new acc(3);
        accVar.d = i;
        accVar.k = i2;
        accVar.m = str;
        accVar.o = str2;
        return accVar;
    }

    public static acc e(int i, String str) {
        acc accVar = new acc(3);
        accVar.d = i;
        accVar.m = str;
        return accVar;
    }

    public static acc f(String str, CharSequence charSequence, int i) {
        acc accVar = new acc(3);
        accVar.d = i;
        accVar.m = str;
        accVar.o = charSequence;
        return accVar;
    }

    public static acc g(CharSequence charSequence) {
        acc accVar = new acc(7);
        accVar.m = charSequence;
        accVar.r = true;
        return accVar;
    }

    public static acc h(int i, int i2, c5b c5bVar) {
        acc accVar = new acc(i + 18);
        accVar.A = i2;
        accVar.H = c5bVar;
        return accVar;
    }

    public static acc i(int i, CharSequence charSequence) {
        acc accVar = new acc(4);
        accVar.d = i;
        accVar.m = charSequence;
        return accVar;
    }

    public static acc j(int i, View view) {
        acc accVar = new acc(-1);
        accVar.d = i;
        accVar.c = view;
        accVar.A = -1;
        return accVar;
    }

    public static acc k(View view) {
        acc accVar = new acc(-1);
        accVar.c = view;
        accVar.A = -1;
        return accVar;
    }

    public static acc l(int i, View view) {
        acc accVar = new acc(-4);
        accVar.d = i;
        accVar.c = view;
        accVar.A = -1;
        return accVar;
    }

    public static acc m(View view) {
        acc accVar = new acc(-4);
        accVar.c = view;
        accVar.A = -1;
        return accVar;
    }

    public static acc n(View view, int i) {
        acc accVar = new acc(-4);
        accVar.c = view;
        accVar.A = i;
        return accVar;
    }

    public static acc o(int i, String str, String str2) {
        acc accVar = new acc(40);
        accVar.d = i;
        accVar.m = str;
        accVar.p = str2;
        return accVar;
    }

    public static acc p(int i) {
        acc accVar = new acc(34);
        accVar.A = i;
        return accVar;
    }

    public static acc q(int i, int i2) {
        acc accVar = new acc(34);
        accVar.d = i;
        accVar.A = i2;
        return accVar;
    }

    public static acc r(String str) {
        acc accVar = new acc(31);
        accVar.m = str;
        return accVar;
    }

    public static acc s(String str, String str2, View.OnClickListener onClickListener) {
        acc accVar = new acc(31);
        accVar.m = str;
        accVar.n = str2;
        accVar.E = onClickListener;
        return accVar;
    }

    public static acc t(int i, String str) {
        acc accVar = new acc(0);
        accVar.d = i;
        accVar.m = str;
        return accVar;
    }

    public static acc u(String str) {
        acc accVar = new acc(0);
        accVar.m = str;
        return accVar;
    }

    public static acc v(hj1 hj1Var) {
        acc accVar = new acc(24);
        accVar.H = hj1Var;
        return accVar;
    }

    public static acc w(TLObject tLObject) {
        acc accVar = new acc(32);
        accVar.H = tLObject;
        return accVar;
    }

    public static acc x(int i, CharSequence charSequence) {
        acc accVar = new acc(10);
        accVar.d = i;
        accVar.m = charSequence;
        return accVar;
    }

    public static acc y(int i, String str, String str2) {
        acc accVar = new acc(44);
        accVar.d = i;
        accVar.m = str;
        accVar.o = str2;
        return accVar;
    }

    public static acc z(int i, CharSequence charSequence) {
        acc accVar = new acc(35);
        accVar.d = i;
        accVar.m = charSequence;
        return accVar;
    }

    public final boolean H(Class cls) {
        HashMap hashMap;
        zbc zbcVar;
        if (this.a >= 10000 && (hashMap = M) != null && (zbcVar = (zbc) hashMap.get(cls)) != null && zbcVar.a == this.a) {
            return true;
        }
        return false;
    }

    public final boolean I(defpackage.acc r4) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.acc.I(acc):boolean");
    }

    public final boolean J(acc accVar) {
        if (this.d == accVar.d && this.i == accVar.i && this.y == accVar.y && this.k == accVar.k && this.j == accVar.j && this.t == accVar.t && this.s == accVar.s && this.u == accVar.u && this.r == accVar.r && this.c == accVar.c && TextUtils.equals(this.m, accVar.m) && TextUtils.equals(this.n, accVar.n) && TextUtils.equals(this.o, accVar.o) && this.c == accVar.c && this.A == accVar.A && Math.abs(this.B - accVar.B) < 0.01f && this.C == accVar.C && this.l == accVar.l && Objects.equals(this.H, accVar.H) && Objects.equals(this.I, accVar.I)) {
            return true;
        }
        return false;
    }

    public final void L(boolean z) {
        this.e = z;
        if (this.a == 11) {
            this.a = 12;
        }
    }

    @Override
    public final boolean a(ka kaVar) {
        zbc G;
        if (this != kaVar) {
            if (acc.class == kaVar.getClass()) {
                acc accVar = (acc) kaVar;
                int i = this.a;
                if (i == accVar.a) {
                    if (i == 31) {
                        if (TextUtils.equals(this.m, accVar.m) && TextUtils.equals(this.n, accVar.n)) {
                            return true;
                        }
                        return false;
                    } else if (i == 28) {
                        if (this.A == accVar.A) {
                            return true;
                        }
                        return false;
                    } else if (i != 35 && i != 37) {
                        if (i >= 10000 && (G = G(i)) != null) {
                            return G.c(this, accVar);
                        }
                        return I(accVar);
                    } else if (this.d == accVar.d && TextUtils.equals(this.m, accVar.m) && this.e == accVar.e) {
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
        zbc G;
        if (this != obj) {
            if (obj != null && acc.class == obj.getClass()) {
                acc accVar = (acc) obj;
                int i = this.a;
                if (i == accVar.a) {
                    if (i != 36 && i != 35) {
                        if (i == 28) {
                            if (this.d == accVar.d) {
                                return true;
                            }
                            return false;
                        } else if (i == 31) {
                            return TextUtils.equals(this.m, accVar.m);
                        } else {
                            if (i >= 10000 && (G = G(i)) != null) {
                                return G.e(this, accVar);
                            }
                            return J(accVar);
                        }
                    } else if (this.d == accVar.d) {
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
