package defpackage;

import android.text.TextUtils;
import android.util.LongSparseArray;
import android.view.View;
import j$.util.Objects;
import java.util.HashMap;
import org.telegram.tgnet.TLObject;
public final class ggc extends ma {
    public static int K = 10000;
    public static LongSparseArray L;
    public static HashMap M;
    public int A;
    public float B;
    public long C;
    public xkc D;
    public View.OnClickListener E;
    public View.OnClickListener F;
    public xkc G;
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
    public zo2 l;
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

    public ggc(int i) {
        super(i, false);
        this.g = true;
        this.v = -1;
        this.J = true;
    }

    public static ggc A(int i, CharSequence charSequence) {
        ggc ggcVar = new ggc(35);
        ggcVar.d = i;
        ggcVar.m = charSequence;
        return ggcVar;
    }

    public static ggc B(String str, CharSequence charSequence, int i) {
        ggc ggcVar = new ggc(41);
        ggcVar.d = i;
        ggcVar.m = charSequence;
        ggcVar.p = str;
        return ggcVar;
    }

    public static ggc C(int i, CharSequence charSequence) {
        ggc ggcVar = new ggc(7);
        ggcVar.d = i;
        ggcVar.m = charSequence;
        return ggcVar;
    }

    public static ggc D(CharSequence charSequence) {
        ggc ggcVar = new ggc(7);
        ggcVar.m = charSequence;
        return ggcVar;
    }

    public static ggc E(int i) {
        ggc ggcVar = new ggc(28);
        ggcVar.A = i;
        return ggcVar;
    }

    public static ggc F(int i, int i2) {
        ggc ggcVar = new ggc(28);
        ggcVar.d = i;
        ggcVar.A = i2;
        return ggcVar;
    }

    public static ggc G(int i, String str) {
        ggc ggcVar = new ggc(39);
        ggcVar.d = i;
        ggcVar.m = str;
        ggcVar.A = 1;
        return ggcVar;
    }

    public static fgc H(int i) {
        LongSparseArray longSparseArray = L;
        if (longSparseArray == null) {
            return null;
        }
        return (fgc) longSparseArray.get(i);
    }

    public static ggc L(Class cls) {
        if (M == null) {
            M = new HashMap();
        }
        if (L == null) {
            L = new LongSparseArray();
        }
        fgc fgcVar = (fgc) M.get(cls);
        if (fgcVar != null) {
            return new ggc(fgcVar.a);
        }
        odc.e(cls, "UItemFactory was not setuped: ");
        return null;
    }

    public static ggc b(String str) {
        ggc ggcVar = new ggc(1);
        ggcVar.m = str;
        return ggcVar;
    }

    public static ggc c(int i, int i2, String str) {
        ggc ggcVar = new ggc(3);
        ggcVar.d = i;
        ggcVar.k = i2;
        ggcVar.m = str;
        return ggcVar;
    }

    public static ggc d(int i, int i2, String str, String str2) {
        ggc ggcVar = new ggc(3);
        ggcVar.d = i;
        ggcVar.k = i2;
        ggcVar.m = str;
        ggcVar.o = str2;
        return ggcVar;
    }

    public static ggc e(int i, String str) {
        ggc ggcVar = new ggc(3);
        ggcVar.d = i;
        ggcVar.m = str;
        return ggcVar;
    }

    public static ggc f(String str, CharSequence charSequence, int i) {
        ggc ggcVar = new ggc(3);
        ggcVar.d = i;
        ggcVar.m = str;
        ggcVar.o = charSequence;
        return ggcVar;
    }

    public static ggc g(CharSequence charSequence) {
        ggc ggcVar = new ggc(7);
        ggcVar.m = charSequence;
        ggcVar.r = true;
        return ggcVar;
    }

    public static ggc h(int i, int i2, o9b o9bVar) {
        ggc ggcVar = new ggc(i + 18);
        ggcVar.A = i2;
        ggcVar.H = o9bVar;
        return ggcVar;
    }

    public static ggc i(int i, CharSequence charSequence) {
        ggc ggcVar = new ggc(4);
        ggcVar.d = i;
        ggcVar.m = charSequence;
        return ggcVar;
    }

    public static ggc j(int i, View view) {
        ggc ggcVar = new ggc(-1);
        ggcVar.d = i;
        ggcVar.c = view;
        ggcVar.A = -1;
        return ggcVar;
    }

    public static ggc k(View view) {
        ggc ggcVar = new ggc(-1);
        ggcVar.c = view;
        ggcVar.A = -1;
        return ggcVar;
    }

    public static ggc l(int i, View view) {
        ggc ggcVar = new ggc(-4);
        ggcVar.d = i;
        ggcVar.c = view;
        ggcVar.A = -1;
        return ggcVar;
    }

    public static ggc m(View view) {
        ggc ggcVar = new ggc(-4);
        ggcVar.c = view;
        ggcVar.A = -1;
        return ggcVar;
    }

    public static ggc n(View view, int i) {
        ggc ggcVar = new ggc(-4);
        ggcVar.c = view;
        ggcVar.A = i;
        return ggcVar;
    }

    public static ggc o(int i, String str, String str2) {
        ggc ggcVar = new ggc(40);
        ggcVar.d = i;
        ggcVar.m = str;
        ggcVar.p = str2;
        return ggcVar;
    }

    public static ggc p(int i) {
        ggc ggcVar = new ggc(34);
        ggcVar.A = i;
        return ggcVar;
    }

    public static ggc q(int i, int i2) {
        ggc ggcVar = new ggc(34);
        ggcVar.d = i;
        ggcVar.A = i2;
        return ggcVar;
    }

    public static ggc r(View view, boolean z) {
        ggc ggcVar = new ggc(-3);
        ggcVar.c = view;
        ggcVar.A = 0;
        ggcVar.z = z ? 1 : 0;
        return ggcVar;
    }

    public static ggc s(String str) {
        ggc ggcVar = new ggc(31);
        ggcVar.m = str;
        return ggcVar;
    }

    public static ggc t(String str, String str2, View.OnClickListener onClickListener) {
        ggc ggcVar = new ggc(31);
        ggcVar.m = str;
        ggcVar.n = str2;
        ggcVar.E = onClickListener;
        return ggcVar;
    }

    public static ggc u(int i, String str) {
        ggc ggcVar = new ggc(0);
        ggcVar.d = i;
        ggcVar.m = str;
        return ggcVar;
    }

    public static ggc v(String str) {
        ggc ggcVar = new ggc(0);
        ggcVar.m = str;
        return ggcVar;
    }

    public static ggc w(pk1 pk1Var) {
        ggc ggcVar = new ggc(24);
        ggcVar.H = pk1Var;
        return ggcVar;
    }

    public static ggc x(TLObject tLObject) {
        ggc ggcVar = new ggc(32);
        ggcVar.H = tLObject;
        return ggcVar;
    }

    public static ggc y(int i, CharSequence charSequence) {
        ggc ggcVar = new ggc(10);
        ggcVar.d = i;
        ggcVar.m = charSequence;
        return ggcVar;
    }

    public static ggc z(int i, String str, String str2) {
        ggc ggcVar = new ggc(44);
        ggcVar.d = i;
        ggcVar.m = str;
        ggcVar.o = str2;
        return ggcVar;
    }

    public final boolean I(Class cls) {
        HashMap hashMap;
        fgc fgcVar;
        if (this.a >= 10000 && (hashMap = M) != null && (fgcVar = (fgc) hashMap.get(cls)) != null && fgcVar.a == this.a) {
            return true;
        }
        return false;
    }

    public final boolean J(defpackage.ggc r4) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ggc.J(ggc):boolean");
    }

    public final boolean K(ggc ggcVar) {
        if (this.d == ggcVar.d && this.i == ggcVar.i && this.y == ggcVar.y && this.k == ggcVar.k && this.j == ggcVar.j && this.t == ggcVar.t && this.s == ggcVar.s && this.u == ggcVar.u && this.r == ggcVar.r && this.c == ggcVar.c && TextUtils.equals(this.m, ggcVar.m) && TextUtils.equals(this.n, ggcVar.n) && TextUtils.equals(this.o, ggcVar.o) && this.c == ggcVar.c && this.A == ggcVar.A && Math.abs(this.B - ggcVar.B) < 0.01f && this.C == ggcVar.C && this.l == ggcVar.l && Objects.equals(this.H, ggcVar.H) && Objects.equals(this.I, ggcVar.I)) {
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
    public final boolean a(ma maVar) {
        fgc H;
        if (this != maVar) {
            if (ggc.class == maVar.getClass()) {
                ggc ggcVar = (ggc) maVar;
                int i = this.a;
                if (i == ggcVar.a) {
                    if (i == 31) {
                        if (TextUtils.equals(this.m, ggcVar.m) && TextUtils.equals(this.n, ggcVar.n)) {
                            return true;
                        }
                        return false;
                    } else if (i == 28) {
                        if (this.A == ggcVar.A) {
                            return true;
                        }
                        return false;
                    } else if (i != 35 && i != 37) {
                        if (i >= 10000 && (H = H(i)) != null) {
                            return H.c(this, ggcVar);
                        }
                        return J(ggcVar);
                    } else if (this.d == ggcVar.d && TextUtils.equals(this.m, ggcVar.m) && this.e == ggcVar.e) {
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
        fgc H;
        if (this != obj) {
            if (obj != null && ggc.class == obj.getClass()) {
                ggc ggcVar = (ggc) obj;
                int i = this.a;
                if (i == ggcVar.a) {
                    if (i != 36 && i != 35) {
                        if (i == 28) {
                            if (this.d == ggcVar.d) {
                                return true;
                            }
                            return false;
                        } else if (i == 31) {
                            return TextUtils.equals(this.m, ggcVar.m);
                        } else {
                            if (i >= 10000 && (H = H(i)) != null) {
                                return H.e(this, ggcVar);
                            }
                            return K(ggcVar);
                        }
                    } else if (this.d == ggcVar.d) {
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
