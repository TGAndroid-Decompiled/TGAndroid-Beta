package defpackage;

import android.text.TextUtils;
import android.util.LongSparseArray;
import android.view.View;
import j$.util.Objects;
import java.util.HashMap;
import org.telegram.tgnet.TLObject;
public final class htc extends na {
    public static int K = 10000;
    public static LongSparseArray L;
    public static HashMap M;
    public int A;
    public float B;
    public long C;
    public kyc D;
    public View.OnClickListener E;
    public View.OnClickListener F;
    public kyc G;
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
    public sr2 l;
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

    public htc(int i) {
        super(i, false);
        this.g = true;
        this.v = -1;
        this.J = true;
    }

    public static htc A(int i, CharSequence charSequence) {
        htc htcVar = new htc(35);
        htcVar.d = i;
        htcVar.m = charSequence;
        return htcVar;
    }

    public static htc B(String str, CharSequence charSequence, int i) {
        htc htcVar = new htc(41);
        htcVar.d = i;
        htcVar.m = charSequence;
        htcVar.p = str;
        return htcVar;
    }

    public static htc C(int i, int i2, String str, String str2) {
        htc htcVar = new htc(43);
        htcVar.d = i;
        htcVar.k = i2;
        htcVar.m = str;
        htcVar.n = str2;
        return htcVar;
    }

    public static htc D(int i, CharSequence charSequence) {
        htc htcVar = new htc(7);
        htcVar.d = i;
        htcVar.m = charSequence;
        return htcVar;
    }

    public static htc E(CharSequence charSequence) {
        htc htcVar = new htc(7);
        htcVar.m = charSequence;
        return htcVar;
    }

    public static htc F(int i) {
        htc htcVar = new htc(28);
        htcVar.A = i;
        return htcVar;
    }

    public static htc G(int i, int i2) {
        htc htcVar = new htc(28);
        htcVar.d = i;
        htcVar.A = i2;
        return htcVar;
    }

    public static htc H(int i, String str) {
        htc htcVar = new htc(39);
        htcVar.d = i;
        htcVar.m = str;
        htcVar.A = 1;
        return htcVar;
    }

    public static gtc I(int i) {
        LongSparseArray longSparseArray = L;
        if (longSparseArray == null) {
            return null;
        }
        return (gtc) longSparseArray.get(i);
    }

    public static htc M(Class cls) {
        if (M == null) {
            M = new HashMap();
        }
        if (L == null) {
            L = new LongSparseArray();
        }
        gtc gtcVar = (gtc) M.get(cls);
        if (gtcVar != null) {
            return new htc(gtcVar.a);
        }
        w5c.g(cls, "UItemFactory was not setuped: ");
        return null;
    }

    public static htc b(String str) {
        htc htcVar = new htc(1);
        htcVar.m = str;
        return htcVar;
    }

    public static htc c(int i, int i2, String str) {
        htc htcVar = new htc(3);
        htcVar.d = i;
        htcVar.k = i2;
        htcVar.m = str;
        return htcVar;
    }

    public static htc d(int i, int i2, String str, String str2) {
        htc htcVar = new htc(3);
        htcVar.d = i;
        htcVar.k = i2;
        htcVar.m = str;
        htcVar.o = str2;
        return htcVar;
    }

    public static htc e(int i, String str) {
        htc htcVar = new htc(3);
        htcVar.d = i;
        htcVar.m = str;
        return htcVar;
    }

    public static htc f(String str, CharSequence charSequence, int i) {
        htc htcVar = new htc(3);
        htcVar.d = i;
        htcVar.m = str;
        htcVar.o = charSequence;
        return htcVar;
    }

    public static htc g(CharSequence charSequence) {
        htc htcVar = new htc(7);
        htcVar.m = charSequence;
        htcVar.r = true;
        return htcVar;
    }

    public static htc h(int i, int i2, ykb ykbVar) {
        htc htcVar = new htc(i + 18);
        htcVar.A = i2;
        htcVar.H = ykbVar;
        return htcVar;
    }

    public static htc i(int i, CharSequence charSequence) {
        htc htcVar = new htc(4);
        htcVar.d = i;
        htcVar.m = charSequence;
        return htcVar;
    }

    public static htc j(int i, View view) {
        htc htcVar = new htc(-1);
        htcVar.d = i;
        htcVar.c = view;
        htcVar.A = -1;
        return htcVar;
    }

    public static htc k(View view) {
        htc htcVar = new htc(-1);
        htcVar.c = view;
        htcVar.A = -1;
        return htcVar;
    }

    public static htc l(int i, View view) {
        htc htcVar = new htc(-4);
        htcVar.d = i;
        htcVar.c = view;
        htcVar.A = -1;
        return htcVar;
    }

    public static htc m(View view) {
        htc htcVar = new htc(-4);
        htcVar.c = view;
        htcVar.A = -1;
        return htcVar;
    }

    public static htc n(View view, int i) {
        htc htcVar = new htc(-4);
        htcVar.c = view;
        htcVar.A = i;
        return htcVar;
    }

    public static htc o(int i, String str, String str2) {
        htc htcVar = new htc(40);
        htcVar.d = i;
        htcVar.m = str;
        htcVar.p = str2;
        return htcVar;
    }

    public static htc p(int i) {
        htc htcVar = new htc(34);
        htcVar.A = i;
        return htcVar;
    }

    public static htc q(int i, int i2) {
        htc htcVar = new htc(34);
        htcVar.d = i;
        htcVar.A = i2;
        return htcVar;
    }

    public static htc r(View view, boolean z) {
        htc htcVar = new htc(-3);
        htcVar.c = view;
        htcVar.A = 0;
        htcVar.z = z ? 1 : 0;
        return htcVar;
    }

    public static htc s(String str) {
        htc htcVar = new htc(31);
        htcVar.m = str;
        return htcVar;
    }

    public static htc t(String str, String str2, View.OnClickListener onClickListener) {
        htc htcVar = new htc(31);
        htcVar.m = str;
        htcVar.n = str2;
        htcVar.E = onClickListener;
        return htcVar;
    }

    public static htc u(int i, String str) {
        htc htcVar = new htc(0);
        htcVar.d = i;
        htcVar.m = str;
        return htcVar;
    }

    public static htc v(String str) {
        htc htcVar = new htc(0);
        htcVar.m = str;
        return htcVar;
    }

    public static htc w(mm1 mm1Var) {
        htc htcVar = new htc(24);
        htcVar.H = mm1Var;
        return htcVar;
    }

    public static htc x(TLObject tLObject) {
        htc htcVar = new htc(32);
        htcVar.H = tLObject;
        return htcVar;
    }

    public static htc y(int i, CharSequence charSequence) {
        htc htcVar = new htc(10);
        htcVar.d = i;
        htcVar.m = charSequence;
        return htcVar;
    }

    public static htc z(int i, String str, String str2) {
        htc htcVar = new htc(44);
        htcVar.d = i;
        htcVar.m = str;
        htcVar.o = str2;
        return htcVar;
    }

    public final boolean J(Class cls) {
        HashMap hashMap;
        gtc gtcVar;
        if (this.a >= 10000 && (hashMap = M) != null && (gtcVar = (gtc) hashMap.get(cls)) != null && gtcVar.a == this.a) {
            return true;
        }
        return false;
    }

    public final boolean K(defpackage.htc r4) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.htc.K(htc):boolean");
    }

    public final boolean L(htc htcVar) {
        if (this.d == htcVar.d && this.i == htcVar.i && this.y == htcVar.y && this.k == htcVar.k && this.j == htcVar.j && this.t == htcVar.t && this.s == htcVar.s && this.u == htcVar.u && this.r == htcVar.r && this.c == htcVar.c && TextUtils.equals(this.m, htcVar.m) && TextUtils.equals(this.n, htcVar.n) && TextUtils.equals(this.o, htcVar.o) && this.c == htcVar.c && this.A == htcVar.A && Math.abs(this.B - htcVar.B) < 0.01f && this.C == htcVar.C && this.l == htcVar.l && Objects.equals(this.H, htcVar.H) && Objects.equals(this.I, htcVar.I)) {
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
        gtc I;
        if (this != naVar) {
            if (htc.class == naVar.getClass()) {
                htc htcVar = (htc) naVar;
                int i = this.a;
                if (i == htcVar.a) {
                    if (i == 31) {
                        if (TextUtils.equals(this.m, htcVar.m) && TextUtils.equals(this.n, htcVar.n)) {
                            return true;
                        }
                        return false;
                    } else if (i == 28) {
                        if (this.A == htcVar.A) {
                            return true;
                        }
                        return false;
                    } else if (i != 35 && i != 37) {
                        if (i >= 10000 && (I = I(i)) != null) {
                            return I.c(this, htcVar);
                        }
                        return K(htcVar);
                    } else if (this.d == htcVar.d && TextUtils.equals(this.m, htcVar.m) && this.e == htcVar.e) {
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
        gtc I;
        if (this != obj) {
            if (obj != null && htc.class == obj.getClass()) {
                htc htcVar = (htc) obj;
                int i = this.a;
                if (i == htcVar.a) {
                    if (i != 36 && i != 35) {
                        if (i == 28) {
                            if (this.d == htcVar.d) {
                                return true;
                            }
                            return false;
                        } else if (i == 31) {
                            return TextUtils.equals(this.m, htcVar.m);
                        } else {
                            if (i >= 10000 && (I = I(i)) != null) {
                                return I.e(this, htcVar);
                            }
                            return L(htcVar);
                        }
                    } else if (this.d == htcVar.d) {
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
