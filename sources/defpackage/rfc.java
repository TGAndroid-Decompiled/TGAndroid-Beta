package defpackage;

import android.text.TextUtils;
import android.util.LongSparseArray;
import android.view.View;
import j$.util.Objects;
import java.util.HashMap;
import org.telegram.tgnet.TLObject;
public final class rfc extends ka {
    public static int K = 10000;
    public static LongSparseArray L;
    public static HashMap M;
    public int A;
    public float B;
    public long C;
    public fkc D;
    public View.OnClickListener E;
    public View.OnClickListener F;
    public fkc G;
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

    public rfc(int i) {
        super(i, false);
        this.g = true;
        this.v = -1;
        this.J = true;
    }

    public static rfc A(int i, CharSequence charSequence) {
        rfc rfcVar = new rfc(35);
        rfcVar.d = i;
        rfcVar.m = charSequence;
        return rfcVar;
    }

    public static rfc B(String str, CharSequence charSequence, int i) {
        rfc rfcVar = new rfc(41);
        rfcVar.d = i;
        rfcVar.m = charSequence;
        rfcVar.p = str;
        return rfcVar;
    }

    public static rfc C(int i, CharSequence charSequence) {
        rfc rfcVar = new rfc(7);
        rfcVar.d = i;
        rfcVar.m = charSequence;
        return rfcVar;
    }

    public static rfc D(CharSequence charSequence) {
        rfc rfcVar = new rfc(7);
        rfcVar.m = charSequence;
        return rfcVar;
    }

    public static rfc E(int i) {
        rfc rfcVar = new rfc(28);
        rfcVar.A = i;
        return rfcVar;
    }

    public static rfc F(int i, int i2) {
        rfc rfcVar = new rfc(28);
        rfcVar.d = i;
        rfcVar.A = i2;
        return rfcVar;
    }

    public static rfc G(int i, String str) {
        rfc rfcVar = new rfc(39);
        rfcVar.d = i;
        rfcVar.m = str;
        rfcVar.A = 1;
        return rfcVar;
    }

    public static qfc H(int i) {
        LongSparseArray longSparseArray = L;
        if (longSparseArray == null) {
            return null;
        }
        return (qfc) longSparseArray.get(i);
    }

    public static rfc L(Class cls) {
        if (M == null) {
            M = new HashMap();
        }
        if (L == null) {
            L = new LongSparseArray();
        }
        qfc qfcVar = (qfc) M.get(cls);
        if (qfcVar != null) {
            return new rfc(qfcVar.a);
        }
        ucc.e(cls, "UItemFactory was not setuped: ");
        return null;
    }

    public static rfc b(String str) {
        rfc rfcVar = new rfc(1);
        rfcVar.m = str;
        return rfcVar;
    }

    public static rfc c(int i, int i2, String str) {
        rfc rfcVar = new rfc(3);
        rfcVar.d = i;
        rfcVar.k = i2;
        rfcVar.m = str;
        return rfcVar;
    }

    public static rfc d(int i, int i2, String str, String str2) {
        rfc rfcVar = new rfc(3);
        rfcVar.d = i;
        rfcVar.k = i2;
        rfcVar.m = str;
        rfcVar.o = str2;
        return rfcVar;
    }

    public static rfc e(int i, String str) {
        rfc rfcVar = new rfc(3);
        rfcVar.d = i;
        rfcVar.m = str;
        return rfcVar;
    }

    public static rfc f(String str, CharSequence charSequence, int i) {
        rfc rfcVar = new rfc(3);
        rfcVar.d = i;
        rfcVar.m = str;
        rfcVar.o = charSequence;
        return rfcVar;
    }

    public static rfc g(CharSequence charSequence) {
        rfc rfcVar = new rfc(7);
        rfcVar.m = charSequence;
        rfcVar.r = true;
        return rfcVar;
    }

    public static rfc h(int i, int i2, o8b o8bVar) {
        rfc rfcVar = new rfc(i + 18);
        rfcVar.A = i2;
        rfcVar.H = o8bVar;
        return rfcVar;
    }

    public static rfc i(int i, CharSequence charSequence) {
        rfc rfcVar = new rfc(4);
        rfcVar.d = i;
        rfcVar.m = charSequence;
        return rfcVar;
    }

    public static rfc j(int i, View view) {
        rfc rfcVar = new rfc(-1);
        rfcVar.d = i;
        rfcVar.c = view;
        rfcVar.A = -1;
        return rfcVar;
    }

    public static rfc k(View view) {
        rfc rfcVar = new rfc(-1);
        rfcVar.c = view;
        rfcVar.A = -1;
        return rfcVar;
    }

    public static rfc l(int i, View view) {
        rfc rfcVar = new rfc(-4);
        rfcVar.d = i;
        rfcVar.c = view;
        rfcVar.A = -1;
        return rfcVar;
    }

    public static rfc m(View view) {
        rfc rfcVar = new rfc(-4);
        rfcVar.c = view;
        rfcVar.A = -1;
        return rfcVar;
    }

    public static rfc n(View view, int i) {
        rfc rfcVar = new rfc(-4);
        rfcVar.c = view;
        rfcVar.A = i;
        return rfcVar;
    }

    public static rfc o(int i, String str, String str2) {
        rfc rfcVar = new rfc(40);
        rfcVar.d = i;
        rfcVar.m = str;
        rfcVar.p = str2;
        return rfcVar;
    }

    public static rfc p(int i) {
        rfc rfcVar = new rfc(34);
        rfcVar.A = i;
        return rfcVar;
    }

    public static rfc q(int i, int i2) {
        rfc rfcVar = new rfc(34);
        rfcVar.d = i;
        rfcVar.A = i2;
        return rfcVar;
    }

    public static rfc r(View view, boolean z) {
        rfc rfcVar = new rfc(-3);
        rfcVar.c = view;
        rfcVar.A = 0;
        rfcVar.z = z ? 1 : 0;
        return rfcVar;
    }

    public static rfc s(String str) {
        rfc rfcVar = new rfc(31);
        rfcVar.m = str;
        return rfcVar;
    }

    public static rfc t(String str, String str2, View.OnClickListener onClickListener) {
        rfc rfcVar = new rfc(31);
        rfcVar.m = str;
        rfcVar.n = str2;
        rfcVar.E = onClickListener;
        return rfcVar;
    }

    public static rfc u(int i, String str) {
        rfc rfcVar = new rfc(0);
        rfcVar.d = i;
        rfcVar.m = str;
        return rfcVar;
    }

    public static rfc v(String str) {
        rfc rfcVar = new rfc(0);
        rfcVar.m = str;
        return rfcVar;
    }

    public static rfc w(gk1 gk1Var) {
        rfc rfcVar = new rfc(24);
        rfcVar.H = gk1Var;
        return rfcVar;
    }

    public static rfc x(TLObject tLObject) {
        rfc rfcVar = new rfc(32);
        rfcVar.H = tLObject;
        return rfcVar;
    }

    public static rfc y(int i, CharSequence charSequence) {
        rfc rfcVar = new rfc(10);
        rfcVar.d = i;
        rfcVar.m = charSequence;
        return rfcVar;
    }

    public static rfc z(int i, String str, String str2) {
        rfc rfcVar = new rfc(44);
        rfcVar.d = i;
        rfcVar.m = str;
        rfcVar.o = str2;
        return rfcVar;
    }

    public final boolean I(Class cls) {
        HashMap hashMap;
        qfc qfcVar;
        if (this.a >= 10000 && (hashMap = M) != null && (qfcVar = (qfc) hashMap.get(cls)) != null && qfcVar.a == this.a) {
            return true;
        }
        return false;
    }

    public final boolean J(defpackage.rfc r4) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.rfc.J(rfc):boolean");
    }

    public final boolean K(rfc rfcVar) {
        if (this.d == rfcVar.d && this.i == rfcVar.i && this.y == rfcVar.y && this.k == rfcVar.k && this.j == rfcVar.j && this.t == rfcVar.t && this.s == rfcVar.s && this.u == rfcVar.u && this.r == rfcVar.r && this.c == rfcVar.c && TextUtils.equals(this.m, rfcVar.m) && TextUtils.equals(this.n, rfcVar.n) && TextUtils.equals(this.o, rfcVar.o) && this.c == rfcVar.c && this.A == rfcVar.A && Math.abs(this.B - rfcVar.B) < 0.01f && this.C == rfcVar.C && this.l == rfcVar.l && Objects.equals(this.H, rfcVar.H) && Objects.equals(this.I, rfcVar.I)) {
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
        qfc H;
        if (this != kaVar) {
            if (rfc.class == kaVar.getClass()) {
                rfc rfcVar = (rfc) kaVar;
                int i = this.a;
                if (i == rfcVar.a) {
                    if (i == 31) {
                        if (TextUtils.equals(this.m, rfcVar.m) && TextUtils.equals(this.n, rfcVar.n)) {
                            return true;
                        }
                        return false;
                    } else if (i == 28) {
                        if (this.A == rfcVar.A) {
                            return true;
                        }
                        return false;
                    } else if (i != 35 && i != 37) {
                        if (i >= 10000 && (H = H(i)) != null) {
                            return H.c(this, rfcVar);
                        }
                        return J(rfcVar);
                    } else if (this.d == rfcVar.d && TextUtils.equals(this.m, rfcVar.m) && this.e == rfcVar.e) {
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
        qfc H;
        if (this != obj) {
            if (obj != null && rfc.class == obj.getClass()) {
                rfc rfcVar = (rfc) obj;
                int i = this.a;
                if (i == rfcVar.a) {
                    if (i != 36 && i != 35) {
                        if (i == 28) {
                            if (this.d == rfcVar.d) {
                                return true;
                            }
                            return false;
                        } else if (i == 31) {
                            return TextUtils.equals(this.m, rfcVar.m);
                        } else {
                            if (i >= 10000 && (H = H(i)) != null) {
                                return H.e(this, rfcVar);
                            }
                            return K(rfcVar);
                        }
                    } else if (this.d == rfcVar.d) {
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
