package defpackage;

import android.text.TextUtils;
import android.util.LongSparseArray;
import android.view.View;
import j$.util.Objects;
import java.util.HashMap;
import org.telegram.tgnet.TLObject;
public final class ebc extends ka {
    public static int K = 10000;
    public static LongSparseArray L;
    public static HashMap M;
    public int A;
    public float B;
    public long C;
    public rfc D;
    public View.OnClickListener E;
    public View.OnClickListener F;
    public rfc G;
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
    public go2 l;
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

    public ebc(int i) {
        super(i, false);
        this.g = true;
        this.v = -1;
        this.J = true;
    }

    public static ebc A(String str, CharSequence charSequence, int i) {
        ebc ebcVar = new ebc(41);
        ebcVar.d = i;
        ebcVar.m = charSequence;
        ebcVar.p = str;
        return ebcVar;
    }

    public static ebc B(int i, CharSequence charSequence) {
        ebc ebcVar = new ebc(7);
        ebcVar.d = i;
        ebcVar.m = charSequence;
        return ebcVar;
    }

    public static ebc C(CharSequence charSequence) {
        ebc ebcVar = new ebc(7);
        ebcVar.m = charSequence;
        return ebcVar;
    }

    public static ebc D(int i) {
        ebc ebcVar = new ebc(28);
        ebcVar.A = i;
        return ebcVar;
    }

    public static ebc E(int i, int i2) {
        ebc ebcVar = new ebc(28);
        ebcVar.d = i;
        ebcVar.A = i2;
        return ebcVar;
    }

    public static ebc F(int i, String str) {
        ebc ebcVar = new ebc(39);
        ebcVar.d = i;
        ebcVar.m = str;
        ebcVar.A = 1;
        return ebcVar;
    }

    public static dbc G(int i) {
        LongSparseArray longSparseArray = L;
        if (longSparseArray == null) {
            return null;
        }
        return (dbc) longSparseArray.get(i);
    }

    public static ebc K(Class cls) {
        if (M == null) {
            M = new HashMap();
        }
        if (L == null) {
            L = new LongSparseArray();
        }
        dbc dbcVar = (dbc) M.get(cls);
        if (dbcVar != null) {
            return new ebc(dbcVar.a);
        }
        okb.e(cls, "UItemFactory was not setuped: ");
        return null;
    }

    public static ebc b(String str) {
        ebc ebcVar = new ebc(1);
        ebcVar.m = str;
        return ebcVar;
    }

    public static ebc c(int i, int i2, String str) {
        ebc ebcVar = new ebc(3);
        ebcVar.d = i;
        ebcVar.k = i2;
        ebcVar.m = str;
        return ebcVar;
    }

    public static ebc d(int i, int i2, String str, String str2) {
        ebc ebcVar = new ebc(3);
        ebcVar.d = i;
        ebcVar.k = i2;
        ebcVar.m = str;
        ebcVar.o = str2;
        return ebcVar;
    }

    public static ebc e(int i, String str) {
        ebc ebcVar = new ebc(3);
        ebcVar.d = i;
        ebcVar.m = str;
        return ebcVar;
    }

    public static ebc f(String str, CharSequence charSequence, int i) {
        ebc ebcVar = new ebc(3);
        ebcVar.d = i;
        ebcVar.m = str;
        ebcVar.o = charSequence;
        return ebcVar;
    }

    public static ebc g(CharSequence charSequence) {
        ebc ebcVar = new ebc(7);
        ebcVar.m = charSequence;
        ebcVar.r = true;
        return ebcVar;
    }

    public static ebc h(int i, int i2, c4b c4bVar) {
        ebc ebcVar = new ebc(i + 18);
        ebcVar.A = i2;
        ebcVar.H = c4bVar;
        return ebcVar;
    }

    public static ebc i(int i, CharSequence charSequence) {
        ebc ebcVar = new ebc(4);
        ebcVar.d = i;
        ebcVar.m = charSequence;
        return ebcVar;
    }

    public static ebc j(int i, View view) {
        ebc ebcVar = new ebc(-1);
        ebcVar.d = i;
        ebcVar.c = view;
        ebcVar.A = -1;
        return ebcVar;
    }

    public static ebc k(View view) {
        ebc ebcVar = new ebc(-1);
        ebcVar.c = view;
        ebcVar.A = -1;
        return ebcVar;
    }

    public static ebc l(int i, View view) {
        ebc ebcVar = new ebc(-4);
        ebcVar.d = i;
        ebcVar.c = view;
        ebcVar.A = -1;
        return ebcVar;
    }

    public static ebc m(View view) {
        ebc ebcVar = new ebc(-4);
        ebcVar.c = view;
        ebcVar.A = -1;
        return ebcVar;
    }

    public static ebc n(View view, int i) {
        ebc ebcVar = new ebc(-4);
        ebcVar.c = view;
        ebcVar.A = i;
        return ebcVar;
    }

    public static ebc o(int i, String str, String str2) {
        ebc ebcVar = new ebc(40);
        ebcVar.d = i;
        ebcVar.m = str;
        ebcVar.p = str2;
        return ebcVar;
    }

    public static ebc p(int i) {
        ebc ebcVar = new ebc(34);
        ebcVar.A = i;
        return ebcVar;
    }

    public static ebc q(int i, int i2) {
        ebc ebcVar = new ebc(34);
        ebcVar.d = i;
        ebcVar.A = i2;
        return ebcVar;
    }

    public static ebc r(String str) {
        ebc ebcVar = new ebc(31);
        ebcVar.m = str;
        return ebcVar;
    }

    public static ebc s(String str, String str2, View.OnClickListener onClickListener) {
        ebc ebcVar = new ebc(31);
        ebcVar.m = str;
        ebcVar.n = str2;
        ebcVar.E = onClickListener;
        return ebcVar;
    }

    public static ebc t(int i, String str) {
        ebc ebcVar = new ebc(0);
        ebcVar.d = i;
        ebcVar.m = str;
        return ebcVar;
    }

    public static ebc u(String str) {
        ebc ebcVar = new ebc(0);
        ebcVar.m = str;
        return ebcVar;
    }

    public static ebc v(gk1 gk1Var) {
        ebc ebcVar = new ebc(24);
        ebcVar.H = gk1Var;
        return ebcVar;
    }

    public static ebc w(TLObject tLObject) {
        ebc ebcVar = new ebc(32);
        ebcVar.H = tLObject;
        return ebcVar;
    }

    public static ebc x(int i, CharSequence charSequence) {
        ebc ebcVar = new ebc(10);
        ebcVar.d = i;
        ebcVar.m = charSequence;
        return ebcVar;
    }

    public static ebc y(int i, String str, String str2) {
        ebc ebcVar = new ebc(44);
        ebcVar.d = i;
        ebcVar.m = str;
        ebcVar.o = str2;
        return ebcVar;
    }

    public static ebc z(int i, CharSequence charSequence) {
        ebc ebcVar = new ebc(35);
        ebcVar.d = i;
        ebcVar.m = charSequence;
        return ebcVar;
    }

    public final boolean H(Class cls) {
        HashMap hashMap;
        dbc dbcVar;
        if (this.a >= 10000 && (hashMap = M) != null && (dbcVar = (dbc) hashMap.get(cls)) != null && dbcVar.a == this.a) {
            return true;
        }
        return false;
    }

    public final boolean I(defpackage.ebc r4) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ebc.I(ebc):boolean");
    }

    public final boolean J(ebc ebcVar) {
        if (this.d == ebcVar.d && this.i == ebcVar.i && this.y == ebcVar.y && this.k == ebcVar.k && this.j == ebcVar.j && this.t == ebcVar.t && this.s == ebcVar.s && this.u == ebcVar.u && this.r == ebcVar.r && this.c == ebcVar.c && TextUtils.equals(this.m, ebcVar.m) && TextUtils.equals(this.n, ebcVar.n) && TextUtils.equals(this.o, ebcVar.o) && this.c == ebcVar.c && this.A == ebcVar.A && Math.abs(this.B - ebcVar.B) < 0.01f && this.C == ebcVar.C && this.l == ebcVar.l && Objects.equals(this.H, ebcVar.H) && Objects.equals(this.I, ebcVar.I)) {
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
        dbc G;
        if (this != kaVar) {
            if (ebc.class == kaVar.getClass()) {
                ebc ebcVar = (ebc) kaVar;
                int i = this.a;
                if (i == ebcVar.a) {
                    if (i == 31) {
                        if (TextUtils.equals(this.m, ebcVar.m) && TextUtils.equals(this.n, ebcVar.n)) {
                            return true;
                        }
                        return false;
                    } else if (i == 28) {
                        if (this.A == ebcVar.A) {
                            return true;
                        }
                        return false;
                    } else if (i != 35 && i != 37) {
                        if (i >= 10000 && (G = G(i)) != null) {
                            return G.c(this, ebcVar);
                        }
                        return I(ebcVar);
                    } else if (this.d == ebcVar.d && TextUtils.equals(this.m, ebcVar.m) && this.e == ebcVar.e) {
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
        dbc G;
        if (this != obj) {
            if (obj != null && ebc.class == obj.getClass()) {
                ebc ebcVar = (ebc) obj;
                int i = this.a;
                if (i == ebcVar.a) {
                    if (i != 36 && i != 35) {
                        if (i == 28) {
                            if (this.d == ebcVar.d) {
                                return true;
                            }
                            return false;
                        } else if (i == 31) {
                            return TextUtils.equals(this.m, ebcVar.m);
                        } else {
                            if (i >= 10000 && (G = G(i)) != null) {
                                return G.e(this, ebcVar);
                            }
                            return J(ebcVar);
                        }
                    } else if (this.d == ebcVar.d) {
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
