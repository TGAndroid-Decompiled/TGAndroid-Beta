package defpackage;

import android.text.TextUtils;
import android.util.LongSparseArray;
import android.view.View;
import j$.util.Objects;
import java.util.HashMap;
import org.telegram.tgnet.TLObject;
public final class v6f extends la {
    public static int K = 10000;
    public static LongSparseArray L;
    public static HashMap M;
    public int A;
    public float B;
    public long C;
    public ubf D;
    public View.OnClickListener E;
    public View.OnClickListener F;
    public ubf G;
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
    public wo2 l;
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

    public v6f(int i) {
        super(i, false);
        this.g = true;
        this.v = -1;
        this.J = true;
    }

    public static v6f A(int i, CharSequence charSequence) {
        v6f v6fVar = new v6f(35);
        v6fVar.d = i;
        v6fVar.m = charSequence;
        return v6fVar;
    }

    public static v6f B(String str, CharSequence charSequence, int i) {
        v6f v6fVar = new v6f(41);
        v6fVar.d = i;
        v6fVar.m = charSequence;
        v6fVar.p = str;
        return v6fVar;
    }

    public static v6f C(int i, int i2, String str, String str2) {
        v6f v6fVar = new v6f(43);
        v6fVar.d = i;
        v6fVar.k = i2;
        v6fVar.m = str;
        v6fVar.n = str2;
        return v6fVar;
    }

    public static v6f D(int i, CharSequence charSequence) {
        v6f v6fVar = new v6f(7);
        v6fVar.d = i;
        v6fVar.m = charSequence;
        return v6fVar;
    }

    public static v6f E(CharSequence charSequence) {
        v6f v6fVar = new v6f(7);
        v6fVar.m = charSequence;
        return v6fVar;
    }

    public static v6f F(int i) {
        v6f v6fVar = new v6f(28);
        v6fVar.A = i;
        return v6fVar;
    }

    public static v6f G(int i, int i2) {
        v6f v6fVar = new v6f(28);
        v6fVar.d = i;
        v6fVar.A = i2;
        return v6fVar;
    }

    public static v6f H(int i, String str) {
        v6f v6fVar = new v6f(39);
        v6fVar.d = i;
        v6fVar.m = str;
        v6fVar.A = 1;
        return v6fVar;
    }

    public static u6f I(int i) {
        LongSparseArray longSparseArray = L;
        if (longSparseArray == null) {
            return null;
        }
        return (u6f) longSparseArray.get(i);
    }

    public static v6f M(Class cls) {
        if (M == null) {
            M = new HashMap();
        }
        if (L == null) {
            L = new LongSparseArray();
        }
        u6f u6fVar = (u6f) M.get(cls);
        if (u6fVar != null) {
            return new v6f(u6fVar.a);
        }
        cze.f(cls, "UItemFactory was not setuped: ");
        return null;
    }

    public static v6f b(String str) {
        v6f v6fVar = new v6f(1);
        v6fVar.m = str;
        return v6fVar;
    }

    public static v6f c(int i, int i2, String str) {
        v6f v6fVar = new v6f(3);
        v6fVar.d = i;
        v6fVar.k = i2;
        v6fVar.m = str;
        return v6fVar;
    }

    public static v6f d(int i, int i2, String str, String str2) {
        v6f v6fVar = new v6f(3);
        v6fVar.d = i;
        v6fVar.k = i2;
        v6fVar.m = str;
        v6fVar.o = str2;
        return v6fVar;
    }

    public static v6f e(int i, String str) {
        v6f v6fVar = new v6f(3);
        v6fVar.d = i;
        v6fVar.m = str;
        return v6fVar;
    }

    public static v6f f(String str, CharSequence charSequence, int i) {
        v6f v6fVar = new v6f(3);
        v6fVar.d = i;
        v6fVar.m = str;
        v6fVar.o = charSequence;
        return v6fVar;
    }

    public static v6f g(CharSequence charSequence) {
        v6f v6fVar = new v6f(7);
        v6fVar.m = charSequence;
        v6fVar.r = true;
        return v6fVar;
    }

    public static v6f h(int i, int i2, fbb fbbVar) {
        v6f v6fVar = new v6f(i + 18);
        v6fVar.A = i2;
        v6fVar.H = fbbVar;
        return v6fVar;
    }

    public static v6f i(int i, CharSequence charSequence) {
        v6f v6fVar = new v6f(4);
        v6fVar.d = i;
        v6fVar.m = charSequence;
        return v6fVar;
    }

    public static v6f j(int i, View view) {
        v6f v6fVar = new v6f(-1);
        v6fVar.d = i;
        v6fVar.c = view;
        v6fVar.A = -1;
        return v6fVar;
    }

    public static v6f k(View view) {
        v6f v6fVar = new v6f(-1);
        v6fVar.c = view;
        v6fVar.A = -1;
        return v6fVar;
    }

    public static v6f l(int i, View view) {
        v6f v6fVar = new v6f(-4);
        v6fVar.d = i;
        v6fVar.c = view;
        v6fVar.A = -1;
        return v6fVar;
    }

    public static v6f m(View view) {
        v6f v6fVar = new v6f(-4);
        v6fVar.c = view;
        v6fVar.A = -1;
        return v6fVar;
    }

    public static v6f n(View view, int i) {
        v6f v6fVar = new v6f(-4);
        v6fVar.c = view;
        v6fVar.A = i;
        return v6fVar;
    }

    public static v6f o(int i, String str, String str2) {
        v6f v6fVar = new v6f(40);
        v6fVar.d = i;
        v6fVar.m = str;
        v6fVar.p = str2;
        return v6fVar;
    }

    public static v6f p(int i) {
        v6f v6fVar = new v6f(34);
        v6fVar.A = i;
        return v6fVar;
    }

    public static v6f q(int i, int i2) {
        v6f v6fVar = new v6f(34);
        v6fVar.d = i;
        v6fVar.A = i2;
        return v6fVar;
    }

    public static v6f r(View view, boolean z) {
        v6f v6fVar = new v6f(-3);
        v6fVar.c = view;
        v6fVar.A = 0;
        v6fVar.z = z ? 1 : 0;
        return v6fVar;
    }

    public static v6f s(String str) {
        v6f v6fVar = new v6f(31);
        v6fVar.m = str;
        return v6fVar;
    }

    public static v6f t(String str, String str2, View.OnClickListener onClickListener) {
        v6f v6fVar = new v6f(31);
        v6fVar.m = str;
        v6fVar.n = str2;
        v6fVar.E = onClickListener;
        return v6fVar;
    }

    public static v6f u(int i, String str) {
        v6f v6fVar = new v6f(0);
        v6fVar.d = i;
        v6fVar.m = str;
        return v6fVar;
    }

    public static v6f v(String str) {
        v6f v6fVar = new v6f(0);
        v6fVar.m = str;
        return v6fVar;
    }

    public static v6f w(wk1 wk1Var) {
        v6f v6fVar = new v6f(24);
        v6fVar.H = wk1Var;
        return v6fVar;
    }

    public static v6f x(TLObject tLObject) {
        v6f v6fVar = new v6f(32);
        v6fVar.H = tLObject;
        return v6fVar;
    }

    public static v6f y(int i, CharSequence charSequence) {
        v6f v6fVar = new v6f(10);
        v6fVar.d = i;
        v6fVar.m = charSequence;
        return v6fVar;
    }

    public static v6f z(int i, String str, String str2) {
        v6f v6fVar = new v6f(44);
        v6fVar.d = i;
        v6fVar.m = str;
        v6fVar.o = str2;
        return v6fVar;
    }

    public final boolean J(Class cls) {
        HashMap hashMap;
        u6f u6fVar;
        if (this.a >= 10000 && (hashMap = M) != null && (u6fVar = (u6f) hashMap.get(cls)) != null && u6fVar.a == this.a) {
            return true;
        }
        return false;
    }

    public final boolean K(defpackage.v6f r4) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.v6f.K(v6f):boolean");
    }

    public final boolean L(v6f v6fVar) {
        if (this.d == v6fVar.d && this.i == v6fVar.i && this.y == v6fVar.y && this.k == v6fVar.k && this.j == v6fVar.j && this.t == v6fVar.t && this.s == v6fVar.s && this.u == v6fVar.u && this.r == v6fVar.r && this.c == v6fVar.c && TextUtils.equals(this.m, v6fVar.m) && TextUtils.equals(this.n, v6fVar.n) && TextUtils.equals(this.o, v6fVar.o) && this.c == v6fVar.c && this.A == v6fVar.A && Math.abs(this.B - v6fVar.B) < 0.01f && this.C == v6fVar.C && this.l == v6fVar.l && Objects.equals(this.H, v6fVar.H) && Objects.equals(this.I, v6fVar.I)) {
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
    public final boolean a(la laVar) {
        u6f I;
        if (this != laVar) {
            if (v6f.class == laVar.getClass()) {
                v6f v6fVar = (v6f) laVar;
                int i = this.a;
                if (i == v6fVar.a) {
                    if (i == 31) {
                        if (TextUtils.equals(this.m, v6fVar.m) && TextUtils.equals(this.n, v6fVar.n)) {
                            return true;
                        }
                        return false;
                    } else if (i == 28) {
                        if (this.A == v6fVar.A) {
                            return true;
                        }
                        return false;
                    } else if (i != 35 && i != 37) {
                        if (i >= 10000 && (I = I(i)) != null) {
                            return I.c(this, v6fVar);
                        }
                        return K(v6fVar);
                    } else if (this.d == v6fVar.d && TextUtils.equals(this.m, v6fVar.m) && this.e == v6fVar.e) {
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
        u6f I;
        if (this != obj) {
            if (obj != null && v6f.class == obj.getClass()) {
                v6f v6fVar = (v6f) obj;
                int i = this.a;
                if (i == v6fVar.a) {
                    if (i != 36 && i != 35) {
                        if (i == 28) {
                            if (this.d == v6fVar.d) {
                                return true;
                            }
                            return false;
                        } else if (i == 31) {
                            return TextUtils.equals(this.m, v6fVar.m);
                        } else {
                            if (i >= 10000 && (I = I(i)) != null) {
                                return I.e(this, v6fVar);
                            }
                            return L(v6fVar);
                        }
                    } else if (this.d == v6fVar.d) {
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
