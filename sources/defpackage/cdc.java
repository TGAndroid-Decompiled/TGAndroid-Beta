package defpackage;

import android.text.TextUtils;
import android.util.LongSparseArray;
import android.view.View;
import j$.util.Objects;
import java.util.HashMap;
import org.telegram.tgnet.TLObject;
public final class cdc extends ja {
    public static int K = 10000;
    public static LongSparseArray L;
    public static HashMap M;
    public int A;
    public float B;
    public long C;
    public phc D;
    public View.OnClickListener E;
    public View.OnClickListener F;
    public phc G;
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
    public co2 l;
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

    public cdc(int i) {
        super(i, false);
        this.g = true;
        this.v = -1;
        this.J = true;
    }

    public static cdc A(String str, CharSequence charSequence, int i) {
        cdc cdcVar = new cdc(41);
        cdcVar.d = i;
        cdcVar.m = charSequence;
        cdcVar.p = str;
        return cdcVar;
    }

    public static cdc B(int i, CharSequence charSequence) {
        cdc cdcVar = new cdc(7);
        cdcVar.d = i;
        cdcVar.m = charSequence;
        return cdcVar;
    }

    public static cdc C(CharSequence charSequence) {
        cdc cdcVar = new cdc(7);
        cdcVar.m = charSequence;
        return cdcVar;
    }

    public static cdc D(int i) {
        cdc cdcVar = new cdc(28);
        cdcVar.A = i;
        return cdcVar;
    }

    public static cdc E(int i, int i2) {
        cdc cdcVar = new cdc(28);
        cdcVar.d = i;
        cdcVar.A = i2;
        return cdcVar;
    }

    public static cdc F(int i, String str) {
        cdc cdcVar = new cdc(39);
        cdcVar.d = i;
        cdcVar.m = str;
        cdcVar.A = 1;
        return cdcVar;
    }

    public static bdc G(int i) {
        LongSparseArray longSparseArray = L;
        if (longSparseArray == null) {
            return null;
        }
        return (bdc) longSparseArray.get(i);
    }

    public static cdc K(Class cls) {
        if (M == null) {
            M = new HashMap();
        }
        if (L == null) {
            L = new LongSparseArray();
        }
        bdc bdcVar = (bdc) M.get(cls);
        if (bdcVar != null) {
            return new cdc(bdcVar.a);
        }
        nmb.f(cls, "UItemFactory was not setuped: ");
        return null;
    }

    public static cdc b(String str) {
        cdc cdcVar = new cdc(1);
        cdcVar.m = str;
        return cdcVar;
    }

    public static cdc c(int i, int i2, String str) {
        cdc cdcVar = new cdc(3);
        cdcVar.d = i;
        cdcVar.k = i2;
        cdcVar.m = str;
        return cdcVar;
    }

    public static cdc d(int i, int i2, String str, String str2) {
        cdc cdcVar = new cdc(3);
        cdcVar.d = i;
        cdcVar.k = i2;
        cdcVar.m = str;
        cdcVar.o = str2;
        return cdcVar;
    }

    public static cdc e(int i, String str) {
        cdc cdcVar = new cdc(3);
        cdcVar.d = i;
        cdcVar.m = str;
        return cdcVar;
    }

    public static cdc f(String str, CharSequence charSequence, int i) {
        cdc cdcVar = new cdc(3);
        cdcVar.d = i;
        cdcVar.m = str;
        cdcVar.o = charSequence;
        return cdcVar;
    }

    public static cdc g(CharSequence charSequence) {
        cdc cdcVar = new cdc(7);
        cdcVar.m = charSequence;
        cdcVar.r = true;
        return cdcVar;
    }

    public static cdc h(int i, int i2, e6b e6bVar) {
        cdc cdcVar = new cdc(i + 18);
        cdcVar.A = i2;
        cdcVar.H = e6bVar;
        return cdcVar;
    }

    public static cdc i(int i, CharSequence charSequence) {
        cdc cdcVar = new cdc(4);
        cdcVar.d = i;
        cdcVar.m = charSequence;
        return cdcVar;
    }

    public static cdc j(int i, View view) {
        cdc cdcVar = new cdc(-1);
        cdcVar.d = i;
        cdcVar.c = view;
        cdcVar.A = -1;
        return cdcVar;
    }

    public static cdc k(View view) {
        cdc cdcVar = new cdc(-1);
        cdcVar.c = view;
        cdcVar.A = -1;
        return cdcVar;
    }

    public static cdc l(int i, View view) {
        cdc cdcVar = new cdc(-4);
        cdcVar.d = i;
        cdcVar.c = view;
        cdcVar.A = -1;
        return cdcVar;
    }

    public static cdc m(View view) {
        cdc cdcVar = new cdc(-4);
        cdcVar.c = view;
        cdcVar.A = -1;
        return cdcVar;
    }

    public static cdc n(View view, int i) {
        cdc cdcVar = new cdc(-4);
        cdcVar.c = view;
        cdcVar.A = i;
        return cdcVar;
    }

    public static cdc o(int i, String str, String str2) {
        cdc cdcVar = new cdc(40);
        cdcVar.d = i;
        cdcVar.m = str;
        cdcVar.p = str2;
        return cdcVar;
    }

    public static cdc p(int i) {
        cdc cdcVar = new cdc(34);
        cdcVar.A = i;
        return cdcVar;
    }

    public static cdc q(int i, int i2) {
        cdc cdcVar = new cdc(34);
        cdcVar.d = i;
        cdcVar.A = i2;
        return cdcVar;
    }

    public static cdc r(String str) {
        cdc cdcVar = new cdc(31);
        cdcVar.m = str;
        return cdcVar;
    }

    public static cdc s(String str, String str2, View.OnClickListener onClickListener) {
        cdc cdcVar = new cdc(31);
        cdcVar.m = str;
        cdcVar.n = str2;
        cdcVar.E = onClickListener;
        return cdcVar;
    }

    public static cdc t(int i, String str) {
        cdc cdcVar = new cdc(0);
        cdcVar.d = i;
        cdcVar.m = str;
        return cdcVar;
    }

    public static cdc u(String str) {
        cdc cdcVar = new cdc(0);
        cdcVar.m = str;
        return cdcVar;
    }

    public static cdc v(tj1 tj1Var) {
        cdc cdcVar = new cdc(24);
        cdcVar.H = tj1Var;
        return cdcVar;
    }

    public static cdc w(TLObject tLObject) {
        cdc cdcVar = new cdc(32);
        cdcVar.H = tLObject;
        return cdcVar;
    }

    public static cdc x(int i, CharSequence charSequence) {
        cdc cdcVar = new cdc(10);
        cdcVar.d = i;
        cdcVar.m = charSequence;
        return cdcVar;
    }

    public static cdc y(int i, String str, String str2) {
        cdc cdcVar = new cdc(44);
        cdcVar.d = i;
        cdcVar.m = str;
        cdcVar.o = str2;
        return cdcVar;
    }

    public static cdc z(int i, CharSequence charSequence) {
        cdc cdcVar = new cdc(35);
        cdcVar.d = i;
        cdcVar.m = charSequence;
        return cdcVar;
    }

    public final boolean H(Class cls) {
        HashMap hashMap;
        bdc bdcVar;
        if (this.a >= 10000 && (hashMap = M) != null && (bdcVar = (bdc) hashMap.get(cls)) != null && bdcVar.a == this.a) {
            return true;
        }
        return false;
    }

    public final boolean I(defpackage.cdc r4) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.cdc.I(cdc):boolean");
    }

    public final boolean J(cdc cdcVar) {
        if (this.d == cdcVar.d && this.i == cdcVar.i && this.y == cdcVar.y && this.k == cdcVar.k && this.j == cdcVar.j && this.t == cdcVar.t && this.s == cdcVar.s && this.u == cdcVar.u && this.r == cdcVar.r && this.c == cdcVar.c && TextUtils.equals(this.m, cdcVar.m) && TextUtils.equals(this.n, cdcVar.n) && TextUtils.equals(this.o, cdcVar.o) && this.c == cdcVar.c && this.A == cdcVar.A && Math.abs(this.B - cdcVar.B) < 0.01f && this.C == cdcVar.C && this.l == cdcVar.l && Objects.equals(this.H, cdcVar.H) && Objects.equals(this.I, cdcVar.I)) {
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
    public final boolean a(ja jaVar) {
        bdc G;
        if (this != jaVar) {
            if (cdc.class == jaVar.getClass()) {
                cdc cdcVar = (cdc) jaVar;
                int i = this.a;
                if (i == cdcVar.a) {
                    if (i == 31) {
                        if (TextUtils.equals(this.m, cdcVar.m) && TextUtils.equals(this.n, cdcVar.n)) {
                            return true;
                        }
                        return false;
                    } else if (i == 28) {
                        if (this.A == cdcVar.A) {
                            return true;
                        }
                        return false;
                    } else if (i != 35 && i != 37) {
                        if (i >= 10000 && (G = G(i)) != null) {
                            return G.c(this, cdcVar);
                        }
                        return I(cdcVar);
                    } else if (this.d == cdcVar.d && TextUtils.equals(this.m, cdcVar.m) && this.e == cdcVar.e) {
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
        bdc G;
        if (this != obj) {
            if (obj != null && cdc.class == obj.getClass()) {
                cdc cdcVar = (cdc) obj;
                int i = this.a;
                if (i == cdcVar.a) {
                    if (i != 36 && i != 35) {
                        if (i == 28) {
                            if (this.d == cdcVar.d) {
                                return true;
                            }
                            return false;
                        } else if (i == 31) {
                            return TextUtils.equals(this.m, cdcVar.m);
                        } else {
                            if (i >= 10000 && (G = G(i)) != null) {
                                return G.e(this, cdcVar);
                            }
                            return J(cdcVar);
                        }
                    } else if (this.d == cdcVar.d) {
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
