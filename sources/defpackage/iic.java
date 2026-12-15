package defpackage;

import android.text.TextUtils;
import android.util.LongSparseArray;
import android.view.View;
import j$.util.Objects;
import java.util.HashMap;
import org.telegram.tgnet.TLObject;
public final class iic extends na {
    public static int K = 10000;
    public static LongSparseArray L;
    public static HashMap M;
    public int A;
    public float B;
    public long C;
    public zmc D;
    public View.OnClickListener E;
    public View.OnClickListener F;
    public zmc G;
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
    public lp2 l;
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

    public iic(int i) {
        super(i, false);
        this.g = true;
        this.v = -1;
        this.J = true;
    }

    public static iic A(int i, CharSequence charSequence) {
        iic iicVar = new iic(35);
        iicVar.d = i;
        iicVar.m = charSequence;
        return iicVar;
    }

    public static iic B(String str, CharSequence charSequence, int i) {
        iic iicVar = new iic(41);
        iicVar.d = i;
        iicVar.m = charSequence;
        iicVar.p = str;
        return iicVar;
    }

    public static iic C(int i, int i2, String str, String str2) {
        iic iicVar = new iic(43);
        iicVar.d = i;
        iicVar.k = i2;
        iicVar.m = str;
        iicVar.n = str2;
        return iicVar;
    }

    public static iic D(int i, CharSequence charSequence) {
        iic iicVar = new iic(7);
        iicVar.d = i;
        iicVar.m = charSequence;
        return iicVar;
    }

    public static iic E(CharSequence charSequence) {
        iic iicVar = new iic(7);
        iicVar.m = charSequence;
        return iicVar;
    }

    public static iic F(int i) {
        iic iicVar = new iic(28);
        iicVar.A = i;
        return iicVar;
    }

    public static iic G(int i, int i2) {
        iic iicVar = new iic(28);
        iicVar.d = i;
        iicVar.A = i2;
        return iicVar;
    }

    public static iic H(int i, String str) {
        iic iicVar = new iic(39);
        iicVar.d = i;
        iicVar.m = str;
        iicVar.A = 1;
        return iicVar;
    }

    public static hic I(int i) {
        LongSparseArray longSparseArray = L;
        if (longSparseArray == null) {
            return null;
        }
        return (hic) longSparseArray.get(i);
    }

    public static iic M(Class cls) {
        if (M == null) {
            M = new HashMap();
        }
        if (L == null) {
            L = new LongSparseArray();
        }
        hic hicVar = (hic) M.get(cls);
        if (hicVar != null) {
            return new iic(hicVar.a);
        }
        pfc.f(cls, "UItemFactory was not setuped: ");
        return null;
    }

    public static iic b(String str) {
        iic iicVar = new iic(1);
        iicVar.m = str;
        return iicVar;
    }

    public static iic c(int i, int i2, String str) {
        iic iicVar = new iic(3);
        iicVar.d = i;
        iicVar.k = i2;
        iicVar.m = str;
        return iicVar;
    }

    public static iic d(int i, int i2, String str, String str2) {
        iic iicVar = new iic(3);
        iicVar.d = i;
        iicVar.k = i2;
        iicVar.m = str;
        iicVar.o = str2;
        return iicVar;
    }

    public static iic e(int i, String str) {
        iic iicVar = new iic(3);
        iicVar.d = i;
        iicVar.m = str;
        return iicVar;
    }

    public static iic f(String str, CharSequence charSequence, int i) {
        iic iicVar = new iic(3);
        iicVar.d = i;
        iicVar.m = str;
        iicVar.o = charSequence;
        return iicVar;
    }

    public static iic g(CharSequence charSequence) {
        iic iicVar = new iic(7);
        iicVar.m = charSequence;
        iicVar.r = true;
        return iicVar;
    }

    public static iic h(int i, int i2, fbb fbbVar) {
        iic iicVar = new iic(i + 18);
        iicVar.A = i2;
        iicVar.H = fbbVar;
        return iicVar;
    }

    public static iic i(int i, CharSequence charSequence) {
        iic iicVar = new iic(4);
        iicVar.d = i;
        iicVar.m = charSequence;
        return iicVar;
    }

    public static iic j(int i, View view) {
        iic iicVar = new iic(-1);
        iicVar.d = i;
        iicVar.c = view;
        iicVar.A = -1;
        return iicVar;
    }

    public static iic k(View view) {
        iic iicVar = new iic(-1);
        iicVar.c = view;
        iicVar.A = -1;
        return iicVar;
    }

    public static iic l(int i, View view) {
        iic iicVar = new iic(-4);
        iicVar.d = i;
        iicVar.c = view;
        iicVar.A = -1;
        return iicVar;
    }

    public static iic m(View view) {
        iic iicVar = new iic(-4);
        iicVar.c = view;
        iicVar.A = -1;
        return iicVar;
    }

    public static iic n(View view, int i) {
        iic iicVar = new iic(-4);
        iicVar.c = view;
        iicVar.A = i;
        return iicVar;
    }

    public static iic o(int i, String str, String str2) {
        iic iicVar = new iic(40);
        iicVar.d = i;
        iicVar.m = str;
        iicVar.p = str2;
        return iicVar;
    }

    public static iic p(int i) {
        iic iicVar = new iic(34);
        iicVar.A = i;
        return iicVar;
    }

    public static iic q(int i, int i2) {
        iic iicVar = new iic(34);
        iicVar.d = i;
        iicVar.A = i2;
        return iicVar;
    }

    public static iic r(View view, boolean z) {
        iic iicVar = new iic(-3);
        iicVar.c = view;
        iicVar.A = 0;
        iicVar.z = z ? 1 : 0;
        return iicVar;
    }

    public static iic s(String str) {
        iic iicVar = new iic(31);
        iicVar.m = str;
        return iicVar;
    }

    public static iic t(String str, String str2, View.OnClickListener onClickListener) {
        iic iicVar = new iic(31);
        iicVar.m = str;
        iicVar.n = str2;
        iicVar.E = onClickListener;
        return iicVar;
    }

    public static iic u(int i, String str) {
        iic iicVar = new iic(0);
        iicVar.d = i;
        iicVar.m = str;
        return iicVar;
    }

    public static iic v(String str) {
        iic iicVar = new iic(0);
        iicVar.m = str;
        return iicVar;
    }

    public static iic w(sk1 sk1Var) {
        iic iicVar = new iic(24);
        iicVar.H = sk1Var;
        return iicVar;
    }

    public static iic x(TLObject tLObject) {
        iic iicVar = new iic(32);
        iicVar.H = tLObject;
        return iicVar;
    }

    public static iic y(int i, CharSequence charSequence) {
        iic iicVar = new iic(10);
        iicVar.d = i;
        iicVar.m = charSequence;
        return iicVar;
    }

    public static iic z(int i, String str, String str2) {
        iic iicVar = new iic(44);
        iicVar.d = i;
        iicVar.m = str;
        iicVar.o = str2;
        return iicVar;
    }

    public final boolean J(Class cls) {
        HashMap hashMap;
        hic hicVar;
        if (this.a >= 10000 && (hashMap = M) != null && (hicVar = (hic) hashMap.get(cls)) != null && hicVar.a == this.a) {
            return true;
        }
        return false;
    }

    public final boolean K(defpackage.iic r4) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.iic.K(iic):boolean");
    }

    public final boolean L(iic iicVar) {
        if (this.d == iicVar.d && this.i == iicVar.i && this.y == iicVar.y && this.k == iicVar.k && this.j == iicVar.j && this.t == iicVar.t && this.s == iicVar.s && this.u == iicVar.u && this.r == iicVar.r && this.c == iicVar.c && TextUtils.equals(this.m, iicVar.m) && TextUtils.equals(this.n, iicVar.n) && TextUtils.equals(this.o, iicVar.o) && this.c == iicVar.c && this.A == iicVar.A && Math.abs(this.B - iicVar.B) < 0.01f && this.C == iicVar.C && this.l == iicVar.l && Objects.equals(this.H, iicVar.H) && Objects.equals(this.I, iicVar.I)) {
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
    public final boolean a(na naVar) {
        hic I;
        if (this != naVar) {
            if (iic.class == naVar.getClass()) {
                iic iicVar = (iic) naVar;
                int i = this.a;
                if (i == iicVar.a) {
                    if (i == 31) {
                        if (TextUtils.equals(this.m, iicVar.m) && TextUtils.equals(this.n, iicVar.n)) {
                            return true;
                        }
                        return false;
                    } else if (i == 28) {
                        if (this.A == iicVar.A) {
                            return true;
                        }
                        return false;
                    } else if (i != 35 && i != 37) {
                        if (i >= 10000 && (I = I(i)) != null) {
                            return I.c(this, iicVar);
                        }
                        return K(iicVar);
                    } else if (this.d == iicVar.d && TextUtils.equals(this.m, iicVar.m) && this.e == iicVar.e) {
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
        hic I;
        if (this != obj) {
            if (obj != null && iic.class == obj.getClass()) {
                iic iicVar = (iic) obj;
                int i = this.a;
                if (i == iicVar.a) {
                    if (i != 36 && i != 35) {
                        if (i == 28) {
                            if (this.d == iicVar.d) {
                                return true;
                            }
                            return false;
                        } else if (i == 31) {
                            return TextUtils.equals(this.m, iicVar.m);
                        } else {
                            if (i >= 10000 && (I = I(i)) != null) {
                                return I.e(this, iicVar);
                            }
                            return L(iicVar);
                        }
                    } else if (this.d == iicVar.d) {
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
