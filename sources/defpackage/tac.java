package defpackage;

import android.text.TextUtils;
import android.util.LongSparseArray;
import android.view.View;
import j$.util.Objects;
import java.util.HashMap;
import org.telegram.tgnet.TLObject;
public final class tac extends ja {
    public static int K = 10000;
    public static LongSparseArray L;
    public static HashMap M;
    public int A;
    public float B;
    public long C;
    public gfc D;
    public View.OnClickListener E;
    public View.OnClickListener F;
    public gfc G;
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
    public in2 l;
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

    public tac(int i) {
        super(i, false);
        this.g = true;
        this.v = -1;
        this.J = true;
    }

    public static tac A(String str, CharSequence charSequence, int i) {
        tac tacVar = new tac(41);
        tacVar.d = i;
        tacVar.m = charSequence;
        tacVar.p = str;
        return tacVar;
    }

    public static tac B(int i, CharSequence charSequence) {
        tac tacVar = new tac(7);
        tacVar.d = i;
        tacVar.m = charSequence;
        return tacVar;
    }

    public static tac C(CharSequence charSequence) {
        tac tacVar = new tac(7);
        tacVar.m = charSequence;
        return tacVar;
    }

    public static tac D(int i) {
        tac tacVar = new tac(28);
        tacVar.A = i;
        return tacVar;
    }

    public static tac E(int i, int i2) {
        tac tacVar = new tac(28);
        tacVar.d = i;
        tacVar.A = i2;
        return tacVar;
    }

    public static tac F(int i, String str) {
        tac tacVar = new tac(39);
        tacVar.d = i;
        tacVar.m = str;
        tacVar.A = 1;
        return tacVar;
    }

    public static sac G(int i) {
        LongSparseArray longSparseArray = L;
        if (longSparseArray == null) {
            return null;
        }
        return (sac) longSparseArray.get(i);
    }

    public static tac K(Class cls) {
        if (M == null) {
            M = new HashMap();
        }
        if (L == null) {
            L = new LongSparseArray();
        }
        sac sacVar = (sac) M.get(cls);
        if (sacVar != null) {
            return new tac(sacVar.a);
        }
        wtb.h(cls, "UItemFactory was not setuped: ");
        return null;
    }

    public static tac b(String str) {
        tac tacVar = new tac(1);
        tacVar.m = str;
        return tacVar;
    }

    public static tac c(int i, int i2, String str) {
        tac tacVar = new tac(3);
        tacVar.d = i;
        tacVar.k = i2;
        tacVar.m = str;
        return tacVar;
    }

    public static tac d(int i, int i2, String str, String str2) {
        tac tacVar = new tac(3);
        tacVar.d = i;
        tacVar.k = i2;
        tacVar.m = str;
        tacVar.o = str2;
        return tacVar;
    }

    public static tac e(int i, String str) {
        tac tacVar = new tac(3);
        tacVar.d = i;
        tacVar.m = str;
        return tacVar;
    }

    public static tac f(String str, CharSequence charSequence, int i) {
        tac tacVar = new tac(3);
        tacVar.d = i;
        tacVar.m = str;
        tacVar.o = charSequence;
        return tacVar;
    }

    public static tac g(CharSequence charSequence) {
        tac tacVar = new tac(7);
        tacVar.m = charSequence;
        tacVar.r = true;
        return tacVar;
    }

    public static tac h(int i, int i2, w3b w3bVar) {
        tac tacVar = new tac(i + 18);
        tacVar.A = i2;
        tacVar.H = w3bVar;
        return tacVar;
    }

    public static tac i(int i, CharSequence charSequence) {
        tac tacVar = new tac(4);
        tacVar.d = i;
        tacVar.m = charSequence;
        return tacVar;
    }

    public static tac j(int i, View view) {
        tac tacVar = new tac(-1);
        tacVar.d = i;
        tacVar.c = view;
        tacVar.A = -1;
        return tacVar;
    }

    public static tac k(View view) {
        tac tacVar = new tac(-1);
        tacVar.c = view;
        tacVar.A = -1;
        return tacVar;
    }

    public static tac l(int i, View view) {
        tac tacVar = new tac(-4);
        tacVar.d = i;
        tacVar.c = view;
        tacVar.A = -1;
        return tacVar;
    }

    public static tac m(View view) {
        tac tacVar = new tac(-4);
        tacVar.c = view;
        tacVar.A = -1;
        return tacVar;
    }

    public static tac n(View view, int i) {
        tac tacVar = new tac(-4);
        tacVar.c = view;
        tacVar.A = i;
        return tacVar;
    }

    public static tac o(int i, String str, String str2) {
        tac tacVar = new tac(40);
        tacVar.d = i;
        tacVar.m = str;
        tacVar.p = str2;
        return tacVar;
    }

    public static tac p(int i) {
        tac tacVar = new tac(34);
        tacVar.A = i;
        return tacVar;
    }

    public static tac q(int i, int i2) {
        tac tacVar = new tac(34);
        tacVar.d = i;
        tacVar.A = i2;
        return tacVar;
    }

    public static tac r(String str) {
        tac tacVar = new tac(31);
        tacVar.m = str;
        return tacVar;
    }

    public static tac s(String str, String str2, View.OnClickListener onClickListener) {
        tac tacVar = new tac(31);
        tacVar.m = str;
        tacVar.n = str2;
        tacVar.E = onClickListener;
        return tacVar;
    }

    public static tac t(int i, String str) {
        tac tacVar = new tac(0);
        tacVar.d = i;
        tacVar.m = str;
        return tacVar;
    }

    public static tac u(String str) {
        tac tacVar = new tac(0);
        tacVar.m = str;
        return tacVar;
    }

    public static tac v(hj1 hj1Var) {
        tac tacVar = new tac(24);
        tacVar.H = hj1Var;
        return tacVar;
    }

    public static tac w(TLObject tLObject) {
        tac tacVar = new tac(32);
        tacVar.H = tLObject;
        return tacVar;
    }

    public static tac x(int i, CharSequence charSequence) {
        tac tacVar = new tac(10);
        tacVar.d = i;
        tacVar.m = charSequence;
        return tacVar;
    }

    public static tac y(int i, String str, String str2) {
        tac tacVar = new tac(44);
        tacVar.d = i;
        tacVar.m = str;
        tacVar.o = str2;
        return tacVar;
    }

    public static tac z(int i, CharSequence charSequence) {
        tac tacVar = new tac(35);
        tacVar.d = i;
        tacVar.m = charSequence;
        return tacVar;
    }

    public final boolean H(Class cls) {
        HashMap hashMap;
        sac sacVar;
        if (this.a >= 10000 && (hashMap = M) != null && (sacVar = (sac) hashMap.get(cls)) != null && sacVar.a == this.a) {
            return true;
        }
        return false;
    }

    public final boolean I(defpackage.tac r4) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.tac.I(tac):boolean");
    }

    public final boolean J(tac tacVar) {
        if (this.d == tacVar.d && this.i == tacVar.i && this.y == tacVar.y && this.k == tacVar.k && this.j == tacVar.j && this.t == tacVar.t && this.s == tacVar.s && this.u == tacVar.u && this.r == tacVar.r && this.c == tacVar.c && TextUtils.equals(this.m, tacVar.m) && TextUtils.equals(this.n, tacVar.n) && TextUtils.equals(this.o, tacVar.o) && this.c == tacVar.c && this.A == tacVar.A && Math.abs(this.B - tacVar.B) < 0.01f && this.C == tacVar.C && this.l == tacVar.l && Objects.equals(this.H, tacVar.H) && Objects.equals(this.I, tacVar.I)) {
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
        sac G;
        if (this != jaVar) {
            if (tac.class == jaVar.getClass()) {
                tac tacVar = (tac) jaVar;
                int i = this.a;
                if (i == tacVar.a) {
                    if (i == 31) {
                        if (TextUtils.equals(this.m, tacVar.m) && TextUtils.equals(this.n, tacVar.n)) {
                            return true;
                        }
                        return false;
                    } else if (i == 28) {
                        if (this.A == tacVar.A) {
                            return true;
                        }
                        return false;
                    } else if (i != 35 && i != 37) {
                        if (i >= 10000 && (G = G(i)) != null) {
                            return G.c(this, tacVar);
                        }
                        return I(tacVar);
                    } else if (this.d == tacVar.d && TextUtils.equals(this.m, tacVar.m) && this.e == tacVar.e) {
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
        sac G;
        if (this != obj) {
            if (obj != null && tac.class == obj.getClass()) {
                tac tacVar = (tac) obj;
                int i = this.a;
                if (i == tacVar.a) {
                    if (i != 36 && i != 35) {
                        if (i == 28) {
                            if (this.d == tacVar.d) {
                                return true;
                            }
                            return false;
                        } else if (i == 31) {
                            return TextUtils.equals(this.m, tacVar.m);
                        } else {
                            if (i >= 10000 && (G = G(i)) != null) {
                                return G.e(this, tacVar);
                            }
                            return J(tacVar);
                        }
                    } else if (this.d == tacVar.d) {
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
