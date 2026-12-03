package defpackage;

import android.text.TextUtils;
import android.util.LongSparseArray;
import android.view.View;
import j$.util.Objects;
import java.util.HashMap;
import org.telegram.tgnet.TLObject;
public final class cec extends ka {
    public static int K = 10000;
    public static LongSparseArray L;
    public static HashMap M;
    public int A;
    public float B;
    public long C;
    public qic D;
    public View.OnClickListener E;
    public View.OnClickListener F;
    public qic G;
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
    public qo2 l;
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

    public cec(int i) {
        super(i, false);
        this.g = true;
        this.v = -1;
        this.J = true;
    }

    public static cec A(int i, CharSequence charSequence) {
        cec cecVar = new cec(35);
        cecVar.d = i;
        cecVar.m = charSequence;
        return cecVar;
    }

    public static cec B(String str, CharSequence charSequence, int i) {
        cec cecVar = new cec(41);
        cecVar.d = i;
        cecVar.m = charSequence;
        cecVar.p = str;
        return cecVar;
    }

    public static cec C(int i, CharSequence charSequence) {
        cec cecVar = new cec(7);
        cecVar.d = i;
        cecVar.m = charSequence;
        return cecVar;
    }

    public static cec D(CharSequence charSequence) {
        cec cecVar = new cec(7);
        cecVar.m = charSequence;
        return cecVar;
    }

    public static cec E(int i) {
        cec cecVar = new cec(28);
        cecVar.A = i;
        return cecVar;
    }

    public static cec F(int i, int i2) {
        cec cecVar = new cec(28);
        cecVar.d = i;
        cecVar.A = i2;
        return cecVar;
    }

    public static cec G(int i, String str) {
        cec cecVar = new cec(39);
        cecVar.d = i;
        cecVar.m = str;
        cecVar.A = 1;
        return cecVar;
    }

    public static bec H(int i) {
        LongSparseArray longSparseArray = L;
        if (longSparseArray == null) {
            return null;
        }
        return (bec) longSparseArray.get(i);
    }

    public static cec L(Class cls) {
        if (M == null) {
            M = new HashMap();
        }
        if (L == null) {
            L = new LongSparseArray();
        }
        bec becVar = (bec) M.get(cls);
        if (becVar != null) {
            return new cec(becVar.a);
        }
        knb.f(cls, "UItemFactory was not setuped: ");
        return null;
    }

    public static cec b(String str) {
        cec cecVar = new cec(1);
        cecVar.m = str;
        return cecVar;
    }

    public static cec c(int i, int i2, String str) {
        cec cecVar = new cec(3);
        cecVar.d = i;
        cecVar.k = i2;
        cecVar.m = str;
        return cecVar;
    }

    public static cec d(int i, int i2, String str, String str2) {
        cec cecVar = new cec(3);
        cecVar.d = i;
        cecVar.k = i2;
        cecVar.m = str;
        cecVar.o = str2;
        return cecVar;
    }

    public static cec e(int i, String str) {
        cec cecVar = new cec(3);
        cecVar.d = i;
        cecVar.m = str;
        return cecVar;
    }

    public static cec f(String str, CharSequence charSequence, int i) {
        cec cecVar = new cec(3);
        cecVar.d = i;
        cecVar.m = str;
        cecVar.o = charSequence;
        return cecVar;
    }

    public static cec g(CharSequence charSequence) {
        cec cecVar = new cec(7);
        cecVar.m = charSequence;
        cecVar.r = true;
        return cecVar;
    }

    public static cec h(int i, int i2, b7b b7bVar) {
        cec cecVar = new cec(i + 18);
        cecVar.A = i2;
        cecVar.H = b7bVar;
        return cecVar;
    }

    public static cec i(int i, CharSequence charSequence) {
        cec cecVar = new cec(4);
        cecVar.d = i;
        cecVar.m = charSequence;
        return cecVar;
    }

    public static cec j(int i, View view) {
        cec cecVar = new cec(-1);
        cecVar.d = i;
        cecVar.c = view;
        cecVar.A = -1;
        return cecVar;
    }

    public static cec k(View view) {
        cec cecVar = new cec(-1);
        cecVar.c = view;
        cecVar.A = -1;
        return cecVar;
    }

    public static cec l(int i, View view) {
        cec cecVar = new cec(-4);
        cecVar.d = i;
        cecVar.c = view;
        cecVar.A = -1;
        return cecVar;
    }

    public static cec m(View view) {
        cec cecVar = new cec(-4);
        cecVar.c = view;
        cecVar.A = -1;
        return cecVar;
    }

    public static cec n(View view, int i) {
        cec cecVar = new cec(-4);
        cecVar.c = view;
        cecVar.A = i;
        return cecVar;
    }

    public static cec o(int i, String str, String str2) {
        cec cecVar = new cec(40);
        cecVar.d = i;
        cecVar.m = str;
        cecVar.p = str2;
        return cecVar;
    }

    public static cec p(int i) {
        cec cecVar = new cec(34);
        cecVar.A = i;
        return cecVar;
    }

    public static cec q(int i, int i2) {
        cec cecVar = new cec(34);
        cecVar.d = i;
        cecVar.A = i2;
        return cecVar;
    }

    public static cec r(View view, boolean z) {
        cec cecVar = new cec(-3);
        cecVar.c = view;
        cecVar.A = 0;
        cecVar.z = z ? 1 : 0;
        return cecVar;
    }

    public static cec s(String str) {
        cec cecVar = new cec(31);
        cecVar.m = str;
        return cecVar;
    }

    public static cec t(String str, String str2, View.OnClickListener onClickListener) {
        cec cecVar = new cec(31);
        cecVar.m = str;
        cecVar.n = str2;
        cecVar.E = onClickListener;
        return cecVar;
    }

    public static cec u(int i, String str) {
        cec cecVar = new cec(0);
        cecVar.d = i;
        cecVar.m = str;
        return cecVar;
    }

    public static cec v(String str) {
        cec cecVar = new cec(0);
        cecVar.m = str;
        return cecVar;
    }

    public static cec w(hk1 hk1Var) {
        cec cecVar = new cec(24);
        cecVar.H = hk1Var;
        return cecVar;
    }

    public static cec x(TLObject tLObject) {
        cec cecVar = new cec(32);
        cecVar.H = tLObject;
        return cecVar;
    }

    public static cec y(int i, CharSequence charSequence) {
        cec cecVar = new cec(10);
        cecVar.d = i;
        cecVar.m = charSequence;
        return cecVar;
    }

    public static cec z(int i, String str, String str2) {
        cec cecVar = new cec(44);
        cecVar.d = i;
        cecVar.m = str;
        cecVar.o = str2;
        return cecVar;
    }

    public final boolean I(Class cls) {
        HashMap hashMap;
        bec becVar;
        if (this.a >= 10000 && (hashMap = M) != null && (becVar = (bec) hashMap.get(cls)) != null && becVar.a == this.a) {
            return true;
        }
        return false;
    }

    public final boolean J(defpackage.cec r4) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.cec.J(cec):boolean");
    }

    public final boolean K(cec cecVar) {
        if (this.d == cecVar.d && this.i == cecVar.i && this.y == cecVar.y && this.k == cecVar.k && this.j == cecVar.j && this.t == cecVar.t && this.s == cecVar.s && this.u == cecVar.u && this.r == cecVar.r && this.c == cecVar.c && TextUtils.equals(this.m, cecVar.m) && TextUtils.equals(this.n, cecVar.n) && TextUtils.equals(this.o, cecVar.o) && this.c == cecVar.c && this.A == cecVar.A && Math.abs(this.B - cecVar.B) < 0.01f && this.C == cecVar.C && this.l == cecVar.l && Objects.equals(this.H, cecVar.H) && Objects.equals(this.I, cecVar.I)) {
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
        bec H;
        if (this != kaVar) {
            if (cec.class == kaVar.getClass()) {
                cec cecVar = (cec) kaVar;
                int i = this.a;
                if (i == cecVar.a) {
                    if (i == 31) {
                        if (TextUtils.equals(this.m, cecVar.m) && TextUtils.equals(this.n, cecVar.n)) {
                            return true;
                        }
                        return false;
                    } else if (i == 28) {
                        if (this.A == cecVar.A) {
                            return true;
                        }
                        return false;
                    } else if (i != 35 && i != 37) {
                        if (i >= 10000 && (H = H(i)) != null) {
                            return H.c(this, cecVar);
                        }
                        return J(cecVar);
                    } else if (this.d == cecVar.d && TextUtils.equals(this.m, cecVar.m) && this.e == cecVar.e) {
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
        bec H;
        if (this != obj) {
            if (obj != null && cec.class == obj.getClass()) {
                cec cecVar = (cec) obj;
                int i = this.a;
                if (i == cecVar.a) {
                    if (i != 36 && i != 35) {
                        if (i == 28) {
                            if (this.d == cecVar.d) {
                                return true;
                            }
                            return false;
                        } else if (i == 31) {
                            return TextUtils.equals(this.m, cecVar.m);
                        } else {
                            if (i >= 10000 && (H = H(i)) != null) {
                                return H.e(this, cecVar);
                            }
                            return K(cecVar);
                        }
                    } else if (this.d == cecVar.d) {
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
