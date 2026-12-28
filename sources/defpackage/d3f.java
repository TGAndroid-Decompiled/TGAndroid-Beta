package defpackage;

import android.text.TextUtils;
import android.util.LongSparseArray;
import android.view.View;
import j$.util.Objects;
import java.util.HashMap;
import org.telegram.tgnet.TLObject;
public final class d3f extends la {
    public static int K = 10000;
    public static LongSparseArray L;
    public static HashMap M;
    public int A;
    public float B;
    public long C;
    public d8f D;
    public View.OnClickListener E;
    public View.OnClickListener F;
    public d8f G;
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
    public vo2 l;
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

    public d3f(int i) {
        super(i, false);
        this.g = true;
        this.v = -1;
        this.J = true;
    }

    public static d3f A(int i, CharSequence charSequence) {
        d3f d3fVar = new d3f(35);
        d3fVar.d = i;
        d3fVar.m = charSequence;
        return d3fVar;
    }

    public static d3f B(String str, CharSequence charSequence, int i) {
        d3f d3fVar = new d3f(41);
        d3fVar.d = i;
        d3fVar.m = charSequence;
        d3fVar.p = str;
        return d3fVar;
    }

    public static d3f C(int i, int i2, String str, String str2) {
        d3f d3fVar = new d3f(43);
        d3fVar.d = i;
        d3fVar.k = i2;
        d3fVar.m = str;
        d3fVar.n = str2;
        return d3fVar;
    }

    public static d3f D(int i, CharSequence charSequence) {
        d3f d3fVar = new d3f(7);
        d3fVar.d = i;
        d3fVar.m = charSequence;
        return d3fVar;
    }

    public static d3f E(CharSequence charSequence) {
        d3f d3fVar = new d3f(7);
        d3fVar.m = charSequence;
        return d3fVar;
    }

    public static d3f F(int i) {
        d3f d3fVar = new d3f(28);
        d3fVar.A = i;
        return d3fVar;
    }

    public static d3f G(int i, int i2) {
        d3f d3fVar = new d3f(28);
        d3fVar.d = i;
        d3fVar.A = i2;
        return d3fVar;
    }

    public static d3f H(int i, String str) {
        d3f d3fVar = new d3f(39);
        d3fVar.d = i;
        d3fVar.m = str;
        d3fVar.A = 1;
        return d3fVar;
    }

    public static c3f I(int i) {
        LongSparseArray longSparseArray = L;
        if (longSparseArray == null) {
            return null;
        }
        return (c3f) longSparseArray.get(i);
    }

    public static d3f M(Class cls) {
        if (M == null) {
            M = new HashMap();
        }
        if (L == null) {
            L = new LongSparseArray();
        }
        c3f c3fVar = (c3f) M.get(cls);
        if (c3fVar != null) {
            return new d3f(c3fVar.a);
        }
        wte.h(cls, "UItemFactory was not setuped: ");
        return null;
    }

    public static d3f b(String str) {
        d3f d3fVar = new d3f(1);
        d3fVar.m = str;
        return d3fVar;
    }

    public static d3f c(int i, int i2, String str) {
        d3f d3fVar = new d3f(3);
        d3fVar.d = i;
        d3fVar.k = i2;
        d3fVar.m = str;
        return d3fVar;
    }

    public static d3f d(int i, int i2, String str, String str2) {
        d3f d3fVar = new d3f(3);
        d3fVar.d = i;
        d3fVar.k = i2;
        d3fVar.m = str;
        d3fVar.o = str2;
        return d3fVar;
    }

    public static d3f e(int i, String str) {
        d3f d3fVar = new d3f(3);
        d3fVar.d = i;
        d3fVar.m = str;
        return d3fVar;
    }

    public static d3f f(String str, CharSequence charSequence, int i) {
        d3f d3fVar = new d3f(3);
        d3fVar.d = i;
        d3fVar.m = str;
        d3fVar.o = charSequence;
        return d3fVar;
    }

    public static d3f g(CharSequence charSequence) {
        d3f d3fVar = new d3f(7);
        d3fVar.m = charSequence;
        d3fVar.r = true;
        return d3fVar;
    }

    public static d3f h(int i, int i2, m9b m9bVar) {
        d3f d3fVar = new d3f(i + 18);
        d3fVar.A = i2;
        d3fVar.H = m9bVar;
        return d3fVar;
    }

    public static d3f i(int i, CharSequence charSequence) {
        d3f d3fVar = new d3f(4);
        d3fVar.d = i;
        d3fVar.m = charSequence;
        return d3fVar;
    }

    public static d3f j(int i, View view) {
        d3f d3fVar = new d3f(-1);
        d3fVar.d = i;
        d3fVar.c = view;
        d3fVar.A = -1;
        return d3fVar;
    }

    public static d3f k(View view) {
        d3f d3fVar = new d3f(-1);
        d3fVar.c = view;
        d3fVar.A = -1;
        return d3fVar;
    }

    public static d3f l(int i, View view) {
        d3f d3fVar = new d3f(-4);
        d3fVar.d = i;
        d3fVar.c = view;
        d3fVar.A = -1;
        return d3fVar;
    }

    public static d3f m(View view) {
        d3f d3fVar = new d3f(-4);
        d3fVar.c = view;
        d3fVar.A = -1;
        return d3fVar;
    }

    public static d3f n(View view, int i) {
        d3f d3fVar = new d3f(-4);
        d3fVar.c = view;
        d3fVar.A = i;
        return d3fVar;
    }

    public static d3f o(int i, String str, String str2) {
        d3f d3fVar = new d3f(40);
        d3fVar.d = i;
        d3fVar.m = str;
        d3fVar.p = str2;
        return d3fVar;
    }

    public static d3f p(int i) {
        d3f d3fVar = new d3f(34);
        d3fVar.A = i;
        return d3fVar;
    }

    public static d3f q(int i, int i2) {
        d3f d3fVar = new d3f(34);
        d3fVar.d = i;
        d3fVar.A = i2;
        return d3fVar;
    }

    public static d3f r(View view, boolean z) {
        d3f d3fVar = new d3f(-3);
        d3fVar.c = view;
        d3fVar.A = 0;
        d3fVar.z = z ? 1 : 0;
        return d3fVar;
    }

    public static d3f s(String str) {
        d3f d3fVar = new d3f(31);
        d3fVar.m = str;
        return d3fVar;
    }

    public static d3f t(String str, String str2, View.OnClickListener onClickListener) {
        d3f d3fVar = new d3f(31);
        d3fVar.m = str;
        d3fVar.n = str2;
        d3fVar.E = onClickListener;
        return d3fVar;
    }

    public static d3f u(int i, String str) {
        d3f d3fVar = new d3f(0);
        d3fVar.d = i;
        d3fVar.m = str;
        return d3fVar;
    }

    public static d3f v(String str) {
        d3f d3fVar = new d3f(0);
        d3fVar.m = str;
        return d3fVar;
    }

    public static d3f w(vk1 vk1Var) {
        d3f d3fVar = new d3f(24);
        d3fVar.H = vk1Var;
        return d3fVar;
    }

    public static d3f x(TLObject tLObject) {
        d3f d3fVar = new d3f(32);
        d3fVar.H = tLObject;
        return d3fVar;
    }

    public static d3f y(int i, CharSequence charSequence) {
        d3f d3fVar = new d3f(10);
        d3fVar.d = i;
        d3fVar.m = charSequence;
        return d3fVar;
    }

    public static d3f z(int i, String str, String str2) {
        d3f d3fVar = new d3f(44);
        d3fVar.d = i;
        d3fVar.m = str;
        d3fVar.o = str2;
        return d3fVar;
    }

    public final boolean J(Class cls) {
        HashMap hashMap;
        c3f c3fVar;
        if (this.a >= 10000 && (hashMap = M) != null && (c3fVar = (c3f) hashMap.get(cls)) != null && c3fVar.a == this.a) {
            return true;
        }
        return false;
    }

    public final boolean K(defpackage.d3f r4) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.d3f.K(d3f):boolean");
    }

    public final boolean L(d3f d3fVar) {
        if (this.d == d3fVar.d && this.i == d3fVar.i && this.y == d3fVar.y && this.k == d3fVar.k && this.j == d3fVar.j && this.t == d3fVar.t && this.s == d3fVar.s && this.u == d3fVar.u && this.r == d3fVar.r && this.c == d3fVar.c && TextUtils.equals(this.m, d3fVar.m) && TextUtils.equals(this.n, d3fVar.n) && TextUtils.equals(this.o, d3fVar.o) && this.c == d3fVar.c && this.A == d3fVar.A && Math.abs(this.B - d3fVar.B) < 0.01f && this.C == d3fVar.C && this.l == d3fVar.l && Objects.equals(this.H, d3fVar.H) && Objects.equals(this.I, d3fVar.I)) {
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
        c3f I;
        if (this != laVar) {
            if (d3f.class == laVar.getClass()) {
                d3f d3fVar = (d3f) laVar;
                int i = this.a;
                if (i == d3fVar.a) {
                    if (i == 31) {
                        if (TextUtils.equals(this.m, d3fVar.m) && TextUtils.equals(this.n, d3fVar.n)) {
                            return true;
                        }
                        return false;
                    } else if (i == 28) {
                        if (this.A == d3fVar.A) {
                            return true;
                        }
                        return false;
                    } else if (i != 35 && i != 37) {
                        if (i >= 10000 && (I = I(i)) != null) {
                            return I.c(this, d3fVar);
                        }
                        return K(d3fVar);
                    } else if (this.d == d3fVar.d && TextUtils.equals(this.m, d3fVar.m) && this.e == d3fVar.e) {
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
        c3f I;
        if (this != obj) {
            if (obj != null && d3f.class == obj.getClass()) {
                d3f d3fVar = (d3f) obj;
                int i = this.a;
                if (i == d3fVar.a) {
                    if (i != 36 && i != 35) {
                        if (i == 28) {
                            if (this.d == d3fVar.d) {
                                return true;
                            }
                            return false;
                        } else if (i == 31) {
                            return TextUtils.equals(this.m, d3fVar.m);
                        } else {
                            if (i >= 10000 && (I = I(i)) != null) {
                                return I.e(this, d3fVar);
                            }
                            return L(d3fVar);
                        }
                    } else if (this.d == d3fVar.d) {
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
