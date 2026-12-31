package defpackage;

import android.app.Activity;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import java.util.ArrayList;
import java.util.HashSet;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.TLObject;
public abstract class in3 extends qb9 {
    public String A0;
    public bm6 B0;
    public final ArrayList C0;
    public boolean D0;
    public zi4 E0;
    public int F0;
    public boolean G0;
    public String H;
    public int H0;
    public nve I0;
    public int J0;
    public boolean K0;
    public boolean L0;
    public String Q;
    public boolean R;
    public int T;
    public String V;
    public int W;
    public int X;
    public nj3 Y;
    public final byte Z;
    public boolean a0;
    public boolean b0;
    public boolean d;
    public String d0;
    public final Activity e;
    public byte e0;
    public rm3 f;
    public String f0;
    public int g0;
    public rm3 h;
    public int h0;
    public int i0;
    public int j0;
    public int k0;
    public final int l0;
    public final ad3 m0;
    public final an3 n0;
    public pve o0;
    public final long p0;
    public rg7 r;
    public long r0;
    public View s0;
    public jf3 t0;
    public ArrayList u0;
    public final jl3 v0;
    public int w;
    public final int w0;
    public int x;
    public ArrayList x0;
    public final ArrayList y0;
    public final ArrayList z0;
    public fn3 c = fn3.d;
    public int n = -1;
    public ArrayList s = new ArrayList();
    public final ArrayList y = new ArrayList();
    public final ArrayList I = new ArrayList();
    public final ArrayList J = new ArrayList();
    public ArrayList K = new ArrayList();
    public final ArrayList L = new ArrayList();
    public final ArrayList M = new ArrayList();
    public final ArrayList N = new ArrayList();
    public final ArrayList O = new ArrayList();
    public final HashSet P = new HashSet();
    public int S = 0;
    public int U = 0;
    public int c0 = -1;
    public boolean q0 = false;

    public in3(Activity activity, jl3 jl3Var, int i, int i2, ad3 ad3Var, boolean z) {
        int i3 = zhf.w0;
        this.w0 = i3;
        this.x0 = new ArrayList();
        this.y0 = new ArrayList();
        this.z0 = new ArrayList();
        this.A0 = null;
        this.B0 = new bm6();
        this.C0 = new ArrayList();
        this.J0 = -1;
        this.K0 = true;
        this.L0 = true;
        this.m0 = ad3Var;
        this.v0 = jl3Var;
        e1a e1aVar = (e1a) this;
        an3 an3Var = new an3(e1aVar);
        this.n0 = an3Var;
        an3Var.a = new bn3(e1aVar, (byte) 0);
        an3Var.p = z;
        this.e = activity;
        this.Z = i;
        this.l0 = i2;
        this.p0 = zhf.h(i3).e();
        if (i2 != 15) {
            wi7.c0(i3).a.b(new nu(i3, i2, new zm3(this), (byte) 5));
        }
        cw6.e0(i3).Q0(true);
    }

    public static boolean X(String str, String str2) {
        if (str2 != null && str != null) {
            String[] split = str.toLowerCase().split(" ");
            for (int i = 0; i < split.length; i++) {
                String str3 = split[i];
                if (str3 != null && (str3.startsWith(str2) || str2.startsWith(split[i]))) {
                    return true;
                }
            }
        }
        return false;
    }

    @Override
    public final boolean D(rc9 rc9Var) {
        int i = rc9Var.f;
        if (i != 1 && i != 4 && i != 10) {
            return true;
        }
        return false;
    }

    public final void E() {
        StringBuilder sb;
        boolean z = this.R;
        ArrayList arrayList = this.y0;
        ArrayList arrayList2 = this.z0;
        String str = null;
        if (z) {
            sb = null;
            while (arrayList2.size() > 0) {
                hn3 hn3Var = (hn3) arrayList2.remove(0);
                this.x0.remove(hn3Var);
                arrayList.remove(hn3Var);
                this.B0.l(hn3Var.c);
                if (sb == null) {
                    sb = new StringBuilder("did IN (");
                    sb.append(hn3Var.c);
                } else {
                    sb.append(", ");
                    sb.append(hn3Var.c);
                }
            }
            if (sb == null) {
                sb = new StringBuilder("1");
            } else {
                sb.append(")");
            }
        } else {
            arrayList2.clear();
            arrayList.clear();
            this.x0.clear();
            this.B0.b();
            sb = new StringBuilder("1");
        }
        String str2 = this.Q;
        if (str2 != null) {
            str = str2.trim();
        }
        G(str);
        f();
        boolean z2 = this.R;
        int i = this.w0;
        if (!z2) {
            wi7.c0(i).a.b(new lx0(i, (byte) 4));
        } else {
            wi7.c0(i).a.b(new jf3((e1a) this, sb, (byte) 12));
        }
    }

    public final boolean F(Object obj) {
        if (this.l0 != 14) {
            return true;
        }
        boolean z = obj instanceof s8d;
        jl3 jl3Var = this.v0;
        if (z) {
            if (((s8d) obj).bot) {
                return jl3Var.F2;
            }
            return jl3Var.E2;
        } else if (!(obj instanceof iqb)) {
            return false;
        } else {
            iqb iqbVar = (iqb) obj;
            if (gd2.T(iqbVar)) {
                return jl3Var.D2;
            }
            if (gd2.n0(iqbVar)) {
                if (jl3Var.A2 || jl3Var.B2) {
                    return true;
                }
                return false;
            } else if (jl3Var.A2 || jl3Var.C2) {
                return true;
            } else {
                return false;
            }
        }
    }

    public final void G(String str) {
        nj3 nj3Var;
        String str2;
        String str3;
        this.A0 = str;
        ArrayList arrayList = this.z0;
        arrayList.clear();
        if (TextUtils.isEmpty(str)) {
            ArrayList arrayList2 = this.y0;
            arrayList2.clear();
            int size = this.x0.size();
            for (int i = 0; i < size; i++) {
                nj3 nj3Var2 = this.Y;
                if ((nj3Var2 == null || nj3Var2.a() != ((hn3) this.x0.get(i)).c) && F(((hn3) this.x0.get(i)).a)) {
                    arrayList2.add((hn3) this.x0.get(i));
                }
            }
            return;
        }
        String lowerCase = str.toLowerCase();
        int size2 = this.x0.size();
        for (int i2 = 0; i2 < size2; i2++) {
            hn3 hn3Var = (hn3) this.x0.get(i2);
            if (hn3Var != null && hn3Var.a != null && (((nj3Var = this.Y) == null || nj3Var.a() != hn3Var.c) && F(((hn3) this.x0.get(i2)).a))) {
                TLObject tLObject = hn3Var.a;
                if (tLObject instanceof iqb) {
                    iqb iqbVar = (iqb) tLObject;
                    if (iqbVar.monoforum) {
                        str2 = xq4.i(this.w0, iqbVar, false);
                    } else {
                        str2 = iqbVar.title;
                    }
                    str3 = ((iqb) hn3Var.a).username;
                } else if (tLObject instanceof s8d) {
                    str2 = iif.r((s8d) tLObject);
                    str3 = ((s8d) hn3Var.a).username;
                } else if (tLObject instanceof bsb) {
                    str2 = ((bsb) tLObject).title;
                    str3 = null;
                } else {
                    str2 = null;
                    str3 = null;
                }
                if ((str2 != null && X(str2.toLowerCase(), lowerCase)) || (str3 != null && X(str3.toLowerCase(), lowerCase))) {
                    arrayList.add(hn3Var);
                }
                if (arrayList.size() >= 5) {
                    return;
                }
            }
        }
    }

    public final SpannableStringBuilder H(fn3 fn3Var) {
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(rf6.M0(fn3Var.c, null));
        spannableStringBuilder.append((CharSequence) "v");
        spannableStringBuilder.setSpan(new fn2(2131230877, 0), spannableStringBuilder.length() - 1, spannableStringBuilder.length(), 33);
        return spannableStringBuilder;
    }

    public final Object I(int i) {
        int size;
        int i2;
        int size2;
        ArrayList arrayList;
        int i3;
        iqb O0;
        int i4;
        ArrayList arrayList2 = this.y;
        if (!arrayList2.isEmpty()) {
            if (i > 0 && i - 1 < arrayList2.size()) {
                return arrayList2.get(i4);
            }
            i = os2.l(1, i, arrayList2);
        }
        ArrayList arrayList3 = this.N;
        if (!arrayList3.isEmpty()) {
            if (i > 0) {
                return arrayList3.get(i - 1);
            }
            return null;
        }
        if (O()) {
            ?? L = L();
            if (this.R) {
                arrayList = this.z0;
            } else {
                arrayList = this.y0;
            }
            if (i > L && (i3 = (i - 1) - (L == true ? 1 : 0)) < arrayList.size()) {
                TLObject tLObject = ((hn3) arrayList.get(i3)).a;
                boolean z = tLObject instanceof s8d;
                int i5 = this.w0;
                if (z) {
                    s8d b2 = gg7.w1(i5).b2(Long.valueOf(((s8d) tLObject).id));
                    if (b2 != null) {
                        return b2;
                    }
                    return tLObject;
                } else if ((tLObject instanceof iqb) && (O0 = gg7.w1(i5).O0(Long.valueOf(((iqb) tLObject).id))) != null) {
                    return O0;
                } else {
                    return tLObject;
                }
            }
            i -= J();
        }
        ArrayList arrayList4 = this.J;
        if (!arrayList4.isEmpty()) {
            if (i > 0 && i <= arrayList4.size()) {
                return arrayList4.get(i - 1);
            }
            i = os2.l(1, i, arrayList4);
        }
        ArrayList arrayList5 = this.I;
        if (!arrayList5.isEmpty()) {
            if (i > 0 && i <= arrayList5.size()) {
                return arrayList5.get(i - 1);
            }
            i = os2.l(1, i, arrayList5);
        }
        an3 an3Var = this.n0;
        ArrayList arrayList6 = an3Var.e;
        ArrayList arrayList7 = an3Var.d;
        ArrayList arrayList8 = an3Var.j;
        int size3 = this.s.size();
        int size4 = arrayList7.size();
        if (size3 + size4 > 0 && (J() > 0 || !arrayList4.isEmpty() || !arrayList2.isEmpty())) {
            if (i != 0) {
                i--;
            } else {
                return null;
            }
        }
        int size5 = arrayList8.size();
        int i6 = 3;
        if (size5 > 3 && this.L0) {
            size5 = 3;
        }
        int size6 = arrayList6.size();
        if (size6 <= 3 || !this.K0) {
            i6 = size6;
        }
        boolean isEmpty = arrayList6.isEmpty();
        int i7 = 0;
        ArrayList arrayList9 = this.O;
        if (isEmpty && arrayList9.isEmpty()) {
            size = 0;
        } else {
            size = arrayList9.size() + i6 + 1;
        }
        if (i >= 0 && i < size3) {
            return this.s.get(i);
        }
        int i8 = i - size3;
        if (i8 >= 0 && i8 < size4) {
            return arrayList7.get(i8);
        }
        int i9 = i8 - size4;
        if (i9 >= 0 && i9 < size5) {
            return arrayList8.get(i9);
        }
        int i10 = i9 - size5;
        if (i10 > 0 && i10 < size) {
            int i11 = i10 - 1;
            if (i11 >= 0 && i11 < arrayList9.size()) {
                return arrayList9.get(i11);
            }
            i2 = i11 - arrayList9.size();
            if (i2 >= 0 && i2 < arrayList6.size()) {
                return arrayList6.get(i2);
            }
        } else {
            i2 = i10 - size;
        }
        ArrayList arrayList10 = this.L;
        if (arrayList10.isEmpty()) {
            size2 = 0;
        } else {
            size2 = arrayList10.size() + 1;
        }
        if (i2 > 0 && i2 <= arrayList10.size()) {
            return arrayList10.get(i2 - 1);
        }
        if (!this.b0 && !arrayList10.isEmpty()) {
            i7 = 1;
        }
        int i12 = i2 - (size2 + i7);
        ArrayList arrayList11 = this.M;
        if (!arrayList11.isEmpty()) {
            arrayList11.size();
        }
        if (i12 > 0 && i12 <= arrayList11.size()) {
            return arrayList11.get(i12 - 1);
        }
        return null;
    }

    public final int J() {
        ArrayList arrayList;
        int i;
        if (this.R) {
            arrayList = this.z0;
        } else {
            arrayList = this.y0;
        }
        if (!arrayList.isEmpty()) {
            i = arrayList.size() + 1;
        } else {
            i = 0;
        }
        return (L() ? 1 : 0) + i;
    }

    public final int K() {
        int i = 0;
        if (this.H0 == 3) {
            return 0;
        }
        ArrayList arrayList = this.y;
        if (!arrayList.isEmpty()) {
            i = arrayList.size() + 1;
        }
        ArrayList arrayList2 = this.N;
        if (!arrayList2.isEmpty()) {
            return arrayList2.size() + 1 + i;
        }
        if (O()) {
            i += J();
            if (!this.R) {
                return i;
            }
        }
        ArrayList arrayList3 = this.J;
        if (!arrayList3.isEmpty()) {
            i = i + 1 + arrayList3.size();
        }
        ArrayList arrayList4 = this.I;
        if (!arrayList4.isEmpty()) {
            i += arrayList4.size() + 1;
        }
        int size = this.s.size();
        int size2 = this.n0.d.size();
        int i2 = i + size + size2;
        if (size + size2 > 0) {
            if (J() > 0 || !arrayList3.isEmpty() || !arrayList.isEmpty()) {
                return i2 + 1;
            }
            return i2;
        }
        return i2;
    }

    public final boolean L() {
        if (!this.R && !cw6.e0(this.w0).m1.isEmpty()) {
            if (this.l0 != 14 || this.v0.E2) {
                return true;
            }
            return false;
        }
        return false;
    }

    public final boolean M() {
        if (R() && J() > 0) {
            return true;
        }
        return false;
    }

    public final boolean N(int i) {
        int size;
        int i2;
        int i3;
        int size2;
        ArrayList arrayList;
        if (this.R && this.N.isEmpty()) {
            ArrayList arrayList2 = this.y;
            if (!arrayList2.isEmpty()) {
                i = os2.l(1, i, arrayList2);
            }
            if (O()) {
                ?? L = L();
                if (this.R) {
                    arrayList = this.z0;
                } else {
                    arrayList = this.y0;
                }
                if (i <= L || (i - 1) - (L == true ? 1 : 0) >= arrayList.size()) {
                    i -= J();
                }
            }
            an3 an3Var = this.n0;
            ArrayList arrayList3 = an3Var.e;
            ArrayList arrayList4 = an3Var.d;
            int size3 = this.s.size();
            int size4 = arrayList4.size();
            int size5 = an3Var.j.size();
            int i4 = 3;
            if (size5 > 3 && this.L0) {
                size5 = 3;
            }
            int size6 = arrayList3.size();
            if (size6 <= 3 || !this.K0) {
                i4 = size6;
            }
            boolean isEmpty = arrayList3.isEmpty();
            ArrayList arrayList5 = this.O;
            if (isEmpty && arrayList5.isEmpty()) {
                size = 0;
            } else {
                size = arrayList5.size() + i4 + 1;
            }
            int size7 = this.I.size();
            if (size7 > 0) {
                if (i < 0 || i >= size7) {
                    i -= size7 + 1;
                }
            }
            if (size3 + size4 > 0 && (J() > 0 || !this.J.isEmpty() || !arrayList2.isEmpty())) {
                if (i != 0) {
                    i--;
                }
            }
            if ((i < 0 || i >= size3) && (((i2 = i - size3) < 0 || i2 >= size4) && ((i3 = i2 - size4) <= 0 || i3 >= size5))) {
                int i5 = i3 - size5;
                if (i5 > 0 && i5 < size) {
                    return true;
                }
                int i6 = i5 - size;
                ArrayList arrayList6 = this.L;
                if (arrayList6.isEmpty()) {
                    size2 = 0;
                } else {
                    size2 = arrayList6.size() + 1;
                }
                if (i6 <= 0 || i6 >= size2) {
                    ArrayList arrayList7 = this.M;
                    if (!arrayList7.isEmpty()) {
                        arrayList7.size();
                    }
                    if (this.c != fn3.d || this.d) {
                        arrayList7.isEmpty();
                        return false;
                    }
                }
            }
        }
        return false;
    }

    public final boolean O() {
        if (this.Z != 2 && M()) {
            return true;
        }
        return false;
    }

    public final void P() {
        if ((this.U != 0 && this.S != 0) || this.k0 != this.h0) {
            return;
        }
        nj3 nj3Var = this.Y;
        if (nj3Var != null && nj3Var.a() != 0 && !this.b0) {
            U(this.k0, this.d0);
            return;
        }
        V(this.k0, this.d0);
    }

    public final void Q(long j, TLObject tLObject) {
        hn3 hn3Var;
        String str;
        hn3 hn3Var2 = (hn3) this.B0.f(j);
        if (hn3Var2 == null) {
            Object obj = new Object();
            this.B0.k(j, obj);
            hn3Var = obj;
        } else {
            this.x0.remove(hn3Var2);
            hn3Var = hn3Var2;
        }
        this.x0.add(0, hn3Var);
        hn3Var.c = j;
        hn3Var.a = tLObject;
        hn3Var.b = (int) (System.currentTimeMillis() / 1000);
        String str2 = this.Q;
        if (str2 != null) {
            str = str2.trim();
        } else {
            str = null;
        }
        G(str);
        f();
        int i = this.w0;
        wi7.c0(i).a.b(new vn0(i, j, (byte) 2));
    }

    public final boolean R() {
        int i = this.l0;
        if (i != 2 && i != 4 && i != 5 && i != 6 && i != 1 && i != 11 && i != 15) {
            return true;
        }
        return false;
    }

    public final void S() {
        int K;
        ArrayList arrayList = this.O;
        if (!arrayList.isEmpty() && (K = K()) < b()) {
            int size = arrayList.size();
            arrayList.clear();
            q(K + 1, size);
            int size2 = this.n0.e.size();
            if (this.K0) {
                size2 = Math.min(3, size2);
            }
            if (size2 <= 0) {
                s(K);
            }
        }
    }

    public final void T(int r24, java.lang.String r25) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.in3.T(int, java.lang.String):void");
    }

    public final void U(int i, String str) {
        nj3 nj3Var = this.Y;
        if (nj3Var != null && nj3Var.a() != 0 && this.Z != 0) {
            if (!TextUtils.isEmpty(this.d0) || !TextUtils.isEmpty(str)) {
                int i2 = this.U;
                int i3 = this.w0;
                if (i2 != 0) {
                    ConnectionsManager.getInstance(i3).cancelRequest(this.U, true);
                    this.U = 0;
                }
                boolean isEmpty = TextUtils.isEmpty(str);
                ArrayList arrayList = this.L;
                if (isEmpty) {
                    this.A0 = null;
                    this.M.clear();
                    arrayList.clear();
                    this.X = 0;
                    this.d0 = null;
                    this.R = false;
                    f();
                } else if (this.l0 != 15) {
                    long a = this.Y.a();
                    lee leeVar = new lee();
                    leeVar.limit = 20;
                    leeVar.q = str;
                    leeVar.filter = new ric((byte) 2);
                    leeVar.peer = gg7.w1(i3).n1(a);
                    if (str.equals(this.d0) && !arrayList.isEmpty()) {
                        leeVar.add_offset = arrayList.size();
                    }
                    this.d0 = str;
                    int i4 = 1 + this.X;
                    this.X = i4;
                    this.U = ConnectionsManager.getInstance(i3).sendRequest(leeVar, new vm3(this, str, i4, i, leeVar, (byte) 0), 2);
                }
            }
        }
    }

    public final void V(int i, String str) {
        boolean z;
        boolean z2;
        boolean z3;
        if (this.Z != 0) {
            if (!TextUtils.isEmpty(this.d0) || !TextUtils.isEmpty(str)) {
                int i2 = this.S;
                int i3 = this.w0;
                boolean z4 = false;
                if (i2 != 0) {
                    ConnectionsManager.getInstance(i3).cancelRequest(this.S, true);
                    this.S = 0;
                }
                boolean isEmpty = TextUtils.isEmpty(str);
                ArrayList arrayList = this.M;
                if (!isEmpty && this.Y.a() == 0) {
                    G(str);
                    this.n0.f(this.s, this.z0);
                    if (this.l0 == 15) {
                        int i4 = this.H0 - 1;
                        this.H0 = i4;
                        nj3 nj3Var = this.Y;
                        if (nj3Var != null) {
                            if (i4 > 0) {
                                z4 = true;
                            }
                            nj3Var.d(z4, true);
                            this.Y.c();
                            return;
                        }
                        return;
                    }
                    ?? tLMethod = new TLMethod();
                    byte b = this.c.a;
                    if ((b & 2) != 0) {
                        z = true;
                    } else {
                        z = false;
                    }
                    tLMethod.broadcasts_only = z;
                    if ((b & 4) != 0) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    tLMethod.groups_only = z2;
                    if ((b & 8) != 0) {
                        z3 = true;
                    } else {
                        z3 = false;
                    }
                    tLMethod.users_only = z3;
                    tLMethod.limit = 20;
                    tLMethod.q = str;
                    tLMethod.filter = new ric((byte) 2);
                    tLMethod.flags |= 1;
                    tLMethod.folder_id = this.G0 ? 1 : 0;
                    if (!str.equals(this.d0)) {
                        this.d = false;
                    }
                    if (str.equals(this.d0) && this.e0 == this.c.a && !arrayList.isEmpty() && this.k0 == this.h0) {
                        z77 z77Var = (z77) c50.g(1, arrayList);
                        tLMethod.offset_id = z77Var.j1();
                        tLMethod.offset_rate = this.g0;
                        tLMethod.offset_peer = gg7.w1(i3).n1(z77.G1(z77Var.k.peer_id));
                    } else {
                        tLMethod.offset_rate = 0;
                        tLMethod.offset_id = 0;
                        tLMethod.offset_peer = new TLObject();
                    }
                    this.d0 = str;
                    this.e0 = this.c.a;
                    int i5 = this.T + 1;
                    this.T = i5;
                    this.S = ConnectionsManager.getInstance(i3).sendRequest(tLMethod, new vm3(this, str, i5, i, tLMethod, (byte) 1), 2);
                    return;
                }
                this.A0 = null;
                arrayList.clear();
                this.L.clear();
                this.T = 0;
                this.d0 = null;
                this.e0 = (byte) 0;
                this.R = false;
                f();
            }
        }
    }

    public final void W(String str) {
        ArrayList arrayList = this.J;
        arrayList.clear();
        nj3 nj3Var = this.Y;
        if (nj3Var != null && nj3Var.a() != 0) {
            if (!TextUtils.isEmpty(str)) {
                ArrayList m = gg7.w1(this.w0).m4.m(-this.Y.a());
                String trim = str.trim();
                for (int i = 0; i < m.size(); i++) {
                    if (m.get(i) != null && ((fyb) m.get(i)).title.toLowerCase().contains(trim)) {
                        arrayList.add((fyb) m.get(i));
                        ((fyb) m.get(i)).searchQuery = trim;
                    }
                }
            }
            f();
        }
    }

    @Override
    public final int b() {
        int i;
        int i2 = 0;
        int i3 = 3;
        if (this.H0 == 3) {
            return 0;
        }
        ArrayList arrayList = this.y;
        if (!arrayList.isEmpty()) {
            i = arrayList.size() + 1;
        } else {
            i = 0;
        }
        ArrayList arrayList2 = this.N;
        if (!arrayList2.isEmpty()) {
            return arrayList2.size() + 1 + i;
        }
        if (O()) {
            i += J();
            if (!this.R) {
                return i;
            }
        }
        ArrayList arrayList3 = this.J;
        if (!arrayList3.isEmpty()) {
            i = i + 1 + arrayList3.size();
        }
        ArrayList arrayList4 = this.I;
        if (!arrayList4.isEmpty()) {
            i += arrayList4.size() + 1;
        }
        int size = this.s.size();
        an3 an3Var = this.n0;
        int size2 = an3Var.d.size();
        int i4 = i + size + size2;
        int size3 = an3Var.e.size();
        if (size3 > 3 && this.K0) {
            size3 = 3;
        }
        int size4 = this.O.size() + size3;
        int size5 = an3Var.j.size();
        if (size5 > 3 && this.L0) {
            size5 = 3;
        }
        if (size + size2 > 0 && (J() > 0 || !arrayList3.isEmpty() || !arrayList.isEmpty())) {
            i4++;
        }
        if (size4 != 0) {
            i4 += size4 + 1;
        }
        if (size5 != 0) {
            i4 += size5;
        }
        ArrayList arrayList5 = this.L;
        int size6 = arrayList5.size();
        if (size6 != 0) {
            i4 += size6 + 1 + (!this.b0 ? 1 : 0);
        }
        if (!this.b0) {
            this.c0 = i4;
        }
        ArrayList arrayList6 = this.M;
        int size7 = arrayList6.size();
        if ((this.c != fn3.d || this.d) && arrayList6.isEmpty()) {
            if (!this.d) {
                i3 = 1;
            }
            size7 = i3;
        }
        if (arrayList5.isEmpty() || this.b0) {
            i2 = size7;
        }
        if (i2 != 0) {
            i4 += i2 + 1 + (!this.a0 ? 1 : 0);
        }
        if (this.b0) {
            this.c0 = i4;
        }
        this.F0 = i4;
        return i4;
    }

    @Override
    public final long c(int i) {
        return i;
    }

    @Override
    public final int d(int r14) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.in3.d(int):int");
    }

    @Override
    public final void t(defpackage.rc9 r29, int r30) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.in3.t(rc9, int):void");
    }

    @Override
    public final rc9 x(ViewGroup viewGroup, int i) {
        boolean z;
        nve nveVar;
        int i2 = this.l0;
        boolean z2 = false;
        Activity activity = this.e;
        switch (i) {
            case 0:
                f09 f09Var = new f09(activity, null);
                if (i2 == 3) {
                    z2 = true;
                }
                f09Var.p0 = z2;
                nveVar = f09Var;
                break;
            case 1:
                nveVar = new qa5(activity, null);
                break;
            case 2:
            case 9:
                nveVar = new cn3((byte) 0, activity, true);
                break;
            case 3:
                nveVar = new b5f(activity);
                break;
            case 4:
                zm4 zm4Var = new zm4(activity, null);
                zm4Var.setViewType(1);
                zm4Var.setIsSingleCell(true);
                nveVar = zm4Var;
                break;
            case 5:
                TextView textView = new TextView(activity);
                textView.setGravity(16);
                textView.setPadding(pm.M(16.0f), 0, pm.M(16.0f), 0);
                textView.setTextSize(1, 17.0f);
                bwe.X(textView, ave.A6, null);
                nveVar = textView;
                break;
            case 6:
                pve pveVar = new pve(activity, null, (byte) 6);
                bwe.l(pveVar, 20, ave.c6, null);
                pveVar.setTag(9);
                pveVar.setItemAnimator(null);
                pveVar.setLayoutAnimation(null);
                nt ntVar = new nt((byte) 5);
                ntVar.i1(0);
                pveVar.setLayoutManager(ntVar);
                if (i2 == 3) {
                    z = true;
                } else {
                    z = false;
                }
                pveVar.setAdapter(new dn3(this.w0, null, this.e, false, z));
                pveVar.setOnItemClickListener(new t(this, (byte) 22));
                pveVar.setOnItemLongClickListener(new zm3(this));
                this.o0 = pveVar;
                nveVar = pveVar;
                break;
            case 7:
            default:
                nveVar = new rre(16, activity, false);
                break;
            case 8:
                nveVar = new f09(activity, null);
                break;
            case 10:
                xm3 xm3Var = new xm3(this, (byte) 1);
                nve nveVar2 = new nve(activity, (byte) 5);
                nveVar2.setOrientation(1);
                wf0 wf0Var = new wf0(activity);
                wf0Var.setImageDrawable(new a79(2131624332, pm.M(120.0f), pm.M(120.0f)));
                nveVar2.addView(wf0Var, g2i.t(120, 120, 1, 0, 27, 0, 0));
                TextView textView2 = new TextView(activity);
                textView2.setTextSize(1, 17.0f);
                int i3 = ave.A6;
                bwe.X(textView2, i3, null);
                textView2.setTypeface(pm.o());
                textView2.setText(rf6.M0(2131745278, null));
                textView2.setGravity(17);
                nveVar2.addView(textView2, g2i.t(-1, -2, 1, 0, 8, 0, 9));
                TextView textView3 = new TextView(activity);
                nveVar2.b = textView3;
                textView3.setTextSize(1, 14.0f);
                bwe.X(textView3, i3, null);
                textView3.setText(rf6.a0(null, null, 2131745279, ""));
                textView3.setGravity(17);
                nveVar2.addView(textView3, g2i.t(-1, -2, 1, 0, 0, 0, 14));
                TextView textView4 = new TextView(activity);
                textView4.setPadding(pm.M(12.0f), pm.M(4.0f), pm.M(12.0f), pm.M(4.0f));
                os2.q(14.0f, 1, 2131745280, textView4, null);
                int i4 = ave.xi;
                bwe.X(textView4, i4, null);
                int q1 = ave.q1(0.15f, ave.v0(null, i4, false));
                rq9 h0 = ave.h0(6, 6, 6, 6, 0, q1, q1);
                xve K = bwe.K(0.15f, i4);
                textView4.setBackground(h0);
                bwe.j(textView4, h0, null, K, null);
                textView4.setOnClickListener(new dg3(xm3Var, (byte) 5));
                nveVar2.addView(textView4, g2i.t(-2, -2, 1, 0, 0, 0, 38));
                this.I0 = nveVar2;
                textView3.setText(rf6.a0(null, null, 2131745279, this.d0));
                nveVar = nveVar2;
                break;
        }
        if (i == 5) {
            nveVar.setLayoutParams(new dc9(-1, pm.M(86.0f)));
        } else {
            nveVar.setLayoutParams(new dc9(-1, -2));
        }
        return new rc9(nveVar);
    }
}
