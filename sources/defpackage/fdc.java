package defpackage;

import android.text.TextUtils;
import android.util.LongSparseArray;
import android.view.View;
import j$.util.Objects;
import java.util.HashMap;
import org.telegram.tgnet.TLObject;
public final class fdc extends ja {
    public static int K = 10000;
    public static LongSparseArray L;
    public static HashMap M;
    public int A;
    public float B;
    public long C;
    public shc D;
    public View.OnClickListener E;
    public View.OnClickListener F;
    public shc G;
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

    public fdc(int i) {
        super(i, false);
        this.g = true;
        this.v = -1;
        this.J = true;
    }

    public static fdc A(int i, CharSequence charSequence) {
        fdc fdcVar = new fdc(35);
        fdcVar.d = i;
        fdcVar.m = charSequence;
        return fdcVar;
    }

    public static fdc B(String str, CharSequence charSequence, int i) {
        fdc fdcVar = new fdc(41);
        fdcVar.d = i;
        fdcVar.m = charSequence;
        fdcVar.p = str;
        return fdcVar;
    }

    public static fdc C(int i, CharSequence charSequence) {
        fdc fdcVar = new fdc(7);
        fdcVar.d = i;
        fdcVar.m = charSequence;
        return fdcVar;
    }

    public static fdc D(CharSequence charSequence) {
        fdc fdcVar = new fdc(7);
        fdcVar.m = charSequence;
        return fdcVar;
    }

    public static fdc E(int i) {
        fdc fdcVar = new fdc(28);
        fdcVar.A = i;
        return fdcVar;
    }

    public static fdc F(int i, int i2) {
        fdc fdcVar = new fdc(28);
        fdcVar.d = i;
        fdcVar.A = i2;
        return fdcVar;
    }

    public static fdc G(int i, String str) {
        fdc fdcVar = new fdc(39);
        fdcVar.d = i;
        fdcVar.m = str;
        fdcVar.A = 1;
        return fdcVar;
    }

    public static edc H(int i) {
        LongSparseArray longSparseArray = L;
        if (longSparseArray == null) {
            return null;
        }
        return (edc) longSparseArray.get(i);
    }

    public static fdc L(Class cls) {
        if (M == null) {
            M = new HashMap();
        }
        if (L == null) {
            L = new LongSparseArray();
        }
        edc edcVar = (edc) M.get(cls);
        if (edcVar != null) {
            return new fdc(edcVar.a);
        }
        qmb.f(cls, "UItemFactory was not setuped: ");
        return null;
    }

    public static fdc b(String str) {
        fdc fdcVar = new fdc(1);
        fdcVar.m = str;
        return fdcVar;
    }

    public static fdc c(int i, int i2, String str) {
        fdc fdcVar = new fdc(3);
        fdcVar.d = i;
        fdcVar.k = i2;
        fdcVar.m = str;
        return fdcVar;
    }

    public static fdc d(int i, int i2, String str, String str2) {
        fdc fdcVar = new fdc(3);
        fdcVar.d = i;
        fdcVar.k = i2;
        fdcVar.m = str;
        fdcVar.o = str2;
        return fdcVar;
    }

    public static fdc e(int i, String str) {
        fdc fdcVar = new fdc(3);
        fdcVar.d = i;
        fdcVar.m = str;
        return fdcVar;
    }

    public static fdc f(String str, CharSequence charSequence, int i) {
        fdc fdcVar = new fdc(3);
        fdcVar.d = i;
        fdcVar.m = str;
        fdcVar.o = charSequence;
        return fdcVar;
    }

    public static fdc g(CharSequence charSequence) {
        fdc fdcVar = new fdc(7);
        fdcVar.m = charSequence;
        fdcVar.r = true;
        return fdcVar;
    }

    public static fdc h(int i, int i2, h6b h6bVar) {
        fdc fdcVar = new fdc(i + 18);
        fdcVar.A = i2;
        fdcVar.H = h6bVar;
        return fdcVar;
    }

    public static fdc i(int i, CharSequence charSequence) {
        fdc fdcVar = new fdc(4);
        fdcVar.d = i;
        fdcVar.m = charSequence;
        return fdcVar;
    }

    public static fdc j(int i, View view) {
        fdc fdcVar = new fdc(-1);
        fdcVar.d = i;
        fdcVar.c = view;
        fdcVar.A = -1;
        return fdcVar;
    }

    public static fdc k(View view) {
        fdc fdcVar = new fdc(-1);
        fdcVar.c = view;
        fdcVar.A = -1;
        return fdcVar;
    }

    public static fdc l(int i, View view) {
        fdc fdcVar = new fdc(-4);
        fdcVar.d = i;
        fdcVar.c = view;
        fdcVar.A = -1;
        return fdcVar;
    }

    public static fdc m(View view) {
        fdc fdcVar = new fdc(-4);
        fdcVar.c = view;
        fdcVar.A = -1;
        return fdcVar;
    }

    public static fdc n(View view, int i) {
        fdc fdcVar = new fdc(-4);
        fdcVar.c = view;
        fdcVar.A = i;
        return fdcVar;
    }

    public static fdc o(int i, String str, String str2) {
        fdc fdcVar = new fdc(40);
        fdcVar.d = i;
        fdcVar.m = str;
        fdcVar.p = str2;
        return fdcVar;
    }

    public static fdc p(int i) {
        fdc fdcVar = new fdc(34);
        fdcVar.A = i;
        return fdcVar;
    }

    public static fdc q(int i, int i2) {
        fdc fdcVar = new fdc(34);
        fdcVar.d = i;
        fdcVar.A = i2;
        return fdcVar;
    }

    public static fdc r(View view, boolean z) {
        fdc fdcVar = new fdc(-3);
        fdcVar.c = view;
        fdcVar.A = 0;
        fdcVar.z = z ? 1 : 0;
        return fdcVar;
    }

    public static fdc s(String str) {
        fdc fdcVar = new fdc(31);
        fdcVar.m = str;
        return fdcVar;
    }

    public static fdc t(String str, String str2, View.OnClickListener onClickListener) {
        fdc fdcVar = new fdc(31);
        fdcVar.m = str;
        fdcVar.n = str2;
        fdcVar.E = onClickListener;
        return fdcVar;
    }

    public static fdc u(int i, String str) {
        fdc fdcVar = new fdc(0);
        fdcVar.d = i;
        fdcVar.m = str;
        return fdcVar;
    }

    public static fdc v(String str) {
        fdc fdcVar = new fdc(0);
        fdcVar.m = str;
        return fdcVar;
    }

    public static fdc w(tj1 tj1Var) {
        fdc fdcVar = new fdc(24);
        fdcVar.H = tj1Var;
        return fdcVar;
    }

    public static fdc x(TLObject tLObject) {
        fdc fdcVar = new fdc(32);
        fdcVar.H = tLObject;
        return fdcVar;
    }

    public static fdc y(int i, CharSequence charSequence) {
        fdc fdcVar = new fdc(10);
        fdcVar.d = i;
        fdcVar.m = charSequence;
        return fdcVar;
    }

    public static fdc z(int i, String str, String str2) {
        fdc fdcVar = new fdc(44);
        fdcVar.d = i;
        fdcVar.m = str;
        fdcVar.o = str2;
        return fdcVar;
    }

    public final boolean I(Class cls) {
        HashMap hashMap;
        edc edcVar;
        if (this.a >= 10000 && (hashMap = M) != null && (edcVar = (edc) hashMap.get(cls)) != null && edcVar.a == this.a) {
            return true;
        }
        return false;
    }

    public final boolean J(defpackage.fdc r4) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.fdc.J(fdc):boolean");
    }

    public final boolean K(fdc fdcVar) {
        if (this.d == fdcVar.d && this.i == fdcVar.i && this.y == fdcVar.y && this.k == fdcVar.k && this.j == fdcVar.j && this.t == fdcVar.t && this.s == fdcVar.s && this.u == fdcVar.u && this.r == fdcVar.r && this.c == fdcVar.c && TextUtils.equals(this.m, fdcVar.m) && TextUtils.equals(this.n, fdcVar.n) && TextUtils.equals(this.o, fdcVar.o) && this.c == fdcVar.c && this.A == fdcVar.A && Math.abs(this.B - fdcVar.B) < 0.01f && this.C == fdcVar.C && this.l == fdcVar.l && Objects.equals(this.H, fdcVar.H) && Objects.equals(this.I, fdcVar.I)) {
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
    public final boolean a(ja jaVar) {
        edc H;
        if (this != jaVar) {
            if (fdc.class == jaVar.getClass()) {
                fdc fdcVar = (fdc) jaVar;
                int i = this.a;
                if (i == fdcVar.a) {
                    if (i == 31) {
                        if (TextUtils.equals(this.m, fdcVar.m) && TextUtils.equals(this.n, fdcVar.n)) {
                            return true;
                        }
                        return false;
                    } else if (i == 28) {
                        if (this.A == fdcVar.A) {
                            return true;
                        }
                        return false;
                    } else if (i != 35 && i != 37) {
                        if (i >= 10000 && (H = H(i)) != null) {
                            return H.c(this, fdcVar);
                        }
                        return J(fdcVar);
                    } else if (this.d == fdcVar.d && TextUtils.equals(this.m, fdcVar.m) && this.e == fdcVar.e) {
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
        edc H;
        if (this != obj) {
            if (obj != null && fdc.class == obj.getClass()) {
                fdc fdcVar = (fdc) obj;
                int i = this.a;
                if (i == fdcVar.a) {
                    if (i != 36 && i != 35) {
                        if (i == 28) {
                            if (this.d == fdcVar.d) {
                                return true;
                            }
                            return false;
                        } else if (i == 31) {
                            return TextUtils.equals(this.m, fdcVar.m);
                        } else {
                            if (i >= 10000 && (H = H(i)) != null) {
                                return H.e(this, fdcVar);
                            }
                            return K(fdcVar);
                        }
                    } else if (this.d == fdcVar.d) {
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
