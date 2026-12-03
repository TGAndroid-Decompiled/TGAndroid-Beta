package defpackage;

import android.text.TextUtils;
import android.util.LongSparseArray;
import android.view.View;
import j$.util.Objects;
import java.util.HashMap;
import org.telegram.tgnet.TLObject;
public final class bec extends ka {
    public static int K = 10000;
    public static LongSparseArray L;
    public static HashMap M;
    public int A;
    public float B;
    public long C;
    public pic D;
    public View.OnClickListener E;
    public View.OnClickListener F;
    public pic G;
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
    public po2 l;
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

    public bec(int i) {
        super(i, false);
        this.g = true;
        this.v = -1;
        this.J = true;
    }

    public static bec A(int i, CharSequence charSequence) {
        bec becVar = new bec(35);
        becVar.d = i;
        becVar.m = charSequence;
        return becVar;
    }

    public static bec B(String str, CharSequence charSequence, int i) {
        bec becVar = new bec(41);
        becVar.d = i;
        becVar.m = charSequence;
        becVar.p = str;
        return becVar;
    }

    public static bec C(int i, CharSequence charSequence) {
        bec becVar = new bec(7);
        becVar.d = i;
        becVar.m = charSequence;
        return becVar;
    }

    public static bec D(CharSequence charSequence) {
        bec becVar = new bec(7);
        becVar.m = charSequence;
        return becVar;
    }

    public static bec E(int i) {
        bec becVar = new bec(28);
        becVar.A = i;
        return becVar;
    }

    public static bec F(int i, int i2) {
        bec becVar = new bec(28);
        becVar.d = i;
        becVar.A = i2;
        return becVar;
    }

    public static bec G(int i, String str) {
        bec becVar = new bec(39);
        becVar.d = i;
        becVar.m = str;
        becVar.A = 1;
        return becVar;
    }

    public static aec H(int i) {
        LongSparseArray longSparseArray = L;
        if (longSparseArray == null) {
            return null;
        }
        return (aec) longSparseArray.get(i);
    }

    public static bec L(Class cls) {
        if (M == null) {
            M = new HashMap();
        }
        if (L == null) {
            L = new LongSparseArray();
        }
        aec aecVar = (aec) M.get(cls);
        if (aecVar != null) {
            return new bec(aecVar.a);
        }
        jnb.f(cls, "UItemFactory was not setuped: ");
        return null;
    }

    public static bec b(String str) {
        bec becVar = new bec(1);
        becVar.m = str;
        return becVar;
    }

    public static bec c(int i, int i2, String str) {
        bec becVar = new bec(3);
        becVar.d = i;
        becVar.k = i2;
        becVar.m = str;
        return becVar;
    }

    public static bec d(int i, int i2, String str, String str2) {
        bec becVar = new bec(3);
        becVar.d = i;
        becVar.k = i2;
        becVar.m = str;
        becVar.o = str2;
        return becVar;
    }

    public static bec e(int i, String str) {
        bec becVar = new bec(3);
        becVar.d = i;
        becVar.m = str;
        return becVar;
    }

    public static bec f(String str, CharSequence charSequence, int i) {
        bec becVar = new bec(3);
        becVar.d = i;
        becVar.m = str;
        becVar.o = charSequence;
        return becVar;
    }

    public static bec g(CharSequence charSequence) {
        bec becVar = new bec(7);
        becVar.m = charSequence;
        becVar.r = true;
        return becVar;
    }

    public static bec h(int i, int i2, a7b a7bVar) {
        bec becVar = new bec(i + 18);
        becVar.A = i2;
        becVar.H = a7bVar;
        return becVar;
    }

    public static bec i(int i, CharSequence charSequence) {
        bec becVar = new bec(4);
        becVar.d = i;
        becVar.m = charSequence;
        return becVar;
    }

    public static bec j(int i, View view) {
        bec becVar = new bec(-1);
        becVar.d = i;
        becVar.c = view;
        becVar.A = -1;
        return becVar;
    }

    public static bec k(View view) {
        bec becVar = new bec(-1);
        becVar.c = view;
        becVar.A = -1;
        return becVar;
    }

    public static bec l(int i, View view) {
        bec becVar = new bec(-4);
        becVar.d = i;
        becVar.c = view;
        becVar.A = -1;
        return becVar;
    }

    public static bec m(View view) {
        bec becVar = new bec(-4);
        becVar.c = view;
        becVar.A = -1;
        return becVar;
    }

    public static bec n(View view, int i) {
        bec becVar = new bec(-4);
        becVar.c = view;
        becVar.A = i;
        return becVar;
    }

    public static bec o(int i, String str, String str2) {
        bec becVar = new bec(40);
        becVar.d = i;
        becVar.m = str;
        becVar.p = str2;
        return becVar;
    }

    public static bec p(int i) {
        bec becVar = new bec(34);
        becVar.A = i;
        return becVar;
    }

    public static bec q(int i, int i2) {
        bec becVar = new bec(34);
        becVar.d = i;
        becVar.A = i2;
        return becVar;
    }

    public static bec r(View view, boolean z) {
        bec becVar = new bec(-3);
        becVar.c = view;
        becVar.A = 0;
        becVar.z = z ? 1 : 0;
        return becVar;
    }

    public static bec s(String str) {
        bec becVar = new bec(31);
        becVar.m = str;
        return becVar;
    }

    public static bec t(String str, String str2, View.OnClickListener onClickListener) {
        bec becVar = new bec(31);
        becVar.m = str;
        becVar.n = str2;
        becVar.E = onClickListener;
        return becVar;
    }

    public static bec u(int i, String str) {
        bec becVar = new bec(0);
        becVar.d = i;
        becVar.m = str;
        return becVar;
    }

    public static bec v(String str) {
        bec becVar = new bec(0);
        becVar.m = str;
        return becVar;
    }

    public static bec w(gk1 gk1Var) {
        bec becVar = new bec(24);
        becVar.H = gk1Var;
        return becVar;
    }

    public static bec x(TLObject tLObject) {
        bec becVar = new bec(32);
        becVar.H = tLObject;
        return becVar;
    }

    public static bec y(int i, CharSequence charSequence) {
        bec becVar = new bec(10);
        becVar.d = i;
        becVar.m = charSequence;
        return becVar;
    }

    public static bec z(int i, String str, String str2) {
        bec becVar = new bec(44);
        becVar.d = i;
        becVar.m = str;
        becVar.o = str2;
        return becVar;
    }

    public final boolean I(Class cls) {
        HashMap hashMap;
        aec aecVar;
        if (this.a >= 10000 && (hashMap = M) != null && (aecVar = (aec) hashMap.get(cls)) != null && aecVar.a == this.a) {
            return true;
        }
        return false;
    }

    public final boolean J(defpackage.bec r4) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.bec.J(bec):boolean");
    }

    public final boolean K(bec becVar) {
        if (this.d == becVar.d && this.i == becVar.i && this.y == becVar.y && this.k == becVar.k && this.j == becVar.j && this.t == becVar.t && this.s == becVar.s && this.u == becVar.u && this.r == becVar.r && this.c == becVar.c && TextUtils.equals(this.m, becVar.m) && TextUtils.equals(this.n, becVar.n) && TextUtils.equals(this.o, becVar.o) && this.c == becVar.c && this.A == becVar.A && Math.abs(this.B - becVar.B) < 0.01f && this.C == becVar.C && this.l == becVar.l && Objects.equals(this.H, becVar.H) && Objects.equals(this.I, becVar.I)) {
            return true;
        }
        return false;
    }

    public final void M(boolean z) {
        this.e = z;
        if (this.a == 11) {
            this.a = 12;
        }
    }

    @Override
    public final boolean a(ka kaVar) {
        aec H;
        if (this != kaVar) {
            if (bec.class == kaVar.getClass()) {
                bec becVar = (bec) kaVar;
                int i = this.a;
                if (i == becVar.a) {
                    if (i == 31) {
                        if (TextUtils.equals(this.m, becVar.m) && TextUtils.equals(this.n, becVar.n)) {
                            return true;
                        }
                        return false;
                    } else if (i == 28) {
                        if (this.A == becVar.A) {
                            return true;
                        }
                        return false;
                    } else if (i != 35 && i != 37) {
                        if (i >= 10000 && (H = H(i)) != null) {
                            return H.c(this, becVar);
                        }
                        return J(becVar);
                    } else if (this.d == becVar.d && TextUtils.equals(this.m, becVar.m) && this.e == becVar.e) {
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
        aec H;
        if (this != obj) {
            if (obj != null && bec.class == obj.getClass()) {
                bec becVar = (bec) obj;
                int i = this.a;
                if (i == becVar.a) {
                    if (i != 36 && i != 35) {
                        if (i == 28) {
                            if (this.d == becVar.d) {
                                return true;
                            }
                            return false;
                        } else if (i == 31) {
                            return TextUtils.equals(this.m, becVar.m);
                        } else {
                            if (i >= 10000 && (H = H(i)) != null) {
                                return H.e(this, becVar);
                            }
                            return K(becVar);
                        }
                    } else if (this.d == becVar.d) {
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
