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
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public abstract class ar3 extends an9 {
    public String A0;
    public cu6 B0;
    public final ArrayList C0;
    public boolean D0;
    public fo4 E0;
    public int F0;
    public boolean G0;
    public String H;
    public int H0;
    public y6c I0;
    public int J0;
    public boolean K0;
    public boolean L0;
    public String Q;
    public boolean R;
    public int T;
    public String V;
    public int W;
    public int X;
    public ko3 Y;
    public final byte Z;
    public boolean a0;
    public boolean b0;
    public boolean d;
    public String d0;
    public final Activity e;
    public byte e0;
    public kq3 f;
    public String f0;
    public int g0;
    public kq3 h;
    public int h0;
    public int i0;
    public int j0;
    public int k0;
    public final int l0;
    public final pg3 m0;
    public final tq3 n0;
    public a7c o0;
    public final long p0;
    public ir7 r;
    public long r0;
    public View s0;
    public gj3 t0;
    public ArrayList u0;
    public final bp3 v0;
    public int w;
    public final int w0;
    public int x;
    public ArrayList x0;
    public final ArrayList y0;
    public final ArrayList z0;
    public xq3 c = xq3.d;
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

    public ar3(Activity activity, bp3 bp3Var, int i, int i2, pg3 pg3Var, boolean z) {
        int i3 = ztc.w0;
        this.w0 = i3;
        this.x0 = new ArrayList();
        this.y0 = new ArrayList();
        this.z0 = new ArrayList();
        this.A0 = null;
        this.B0 = new cu6();
        this.C0 = new ArrayList();
        this.J0 = -1;
        this.K0 = true;
        this.L0 = true;
        this.m0 = pg3Var;
        this.v0 = bp3Var;
        wda wdaVar = (wda) this;
        tq3 tq3Var = new tq3(wdaVar);
        this.n0 = tq3Var;
        tq3Var.a = new sud(wdaVar, (byte) 28);
        tq3Var.p = z;
        this.e = activity;
        this.Z = i;
        this.l0 = i2;
        this.p0 = ztc.h(i3).e();
        if (i2 != 15) {
            sr7.a0(i3).a.b(new cu(i3, i2, new sq3(this), (byte) 6));
        }
        l47.d0(i3).P0(true);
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
    public final boolean D(co9 co9Var) {
        int i = co9Var.f;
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
                zq3 zq3Var = (zq3) arrayList2.remove(0);
                this.x0.remove(zq3Var);
                arrayList.remove(zq3Var);
                this.B0.l(zq3Var.c);
                if (sb == null) {
                    sb = new StringBuilder("did IN (");
                    sb.append(zq3Var.c);
                } else {
                    sb.append(", ");
                    sb.append(zq3Var.c);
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
            sr7.a0(i).a.b(new cy0(i, (byte) 4));
        } else {
            sr7.a0(i).a.b(new gj3((wda) this, sb, (byte) 11));
        }
    }

    public final boolean F(Object obj) {
        if (this.l0 != 14) {
            return true;
        }
        boolean z = obj instanceof TLRPC.User;
        bp3 bp3Var = this.v0;
        if (z) {
            if (((TLRPC.User) obj).bot) {
                return bp3Var.F2;
            }
            return bp3Var.E2;
        } else if (!(obj instanceof TLRPC.Chat)) {
            return false;
        } else {
            TLRPC.Chat chat = (TLRPC.Chat) obj;
            if (dg2.T(chat)) {
                return bp3Var.D2;
            }
            if (dg2.n0(chat)) {
                if (bp3Var.A2 || bp3Var.B2) {
                    return true;
                }
                return false;
            } else if (bp3Var.A2 || bp3Var.C2) {
                return true;
            } else {
                return false;
            }
        }
    }

    public final void G(String str) {
        ko3 ko3Var;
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
                ko3 ko3Var2 = this.Y;
                if ((ko3Var2 == null || ko3Var2.a() != ((zq3) this.x0.get(i)).c) && F(((zq3) this.x0.get(i)).a)) {
                    arrayList2.add((zq3) this.x0.get(i));
                }
            }
            return;
        }
        String lowerCase = str.toLowerCase();
        int size2 = this.x0.size();
        for (int i2 = 0; i2 < size2; i2++) {
            zq3 zq3Var = (zq3) this.x0.get(i2);
            if (zq3Var != null && zq3Var.a != null && (((ko3Var = this.Y) == null || ko3Var.a() != zq3Var.c) && F(((zq3) this.x0.get(i2)).a))) {
                TLObject tLObject = zq3Var.a;
                if (tLObject instanceof TLRPC.Chat) {
                    TLRPC.Chat chat = (TLRPC.Chat) tLObject;
                    if (chat.monoforum) {
                        str2 = lw4.i(this.w0, chat, false);
                    } else {
                        str2 = chat.title;
                    }
                    str3 = ((TLRPC.Chat) zq3Var.a).username;
                } else if (tLObject instanceof TLRPC.User) {
                    str2 = muc.r((TLRPC.User) tLObject);
                    str3 = ((TLRPC.User) zq3Var.a).username;
                } else if (tLObject instanceof TLRPC.ChatInvite) {
                    str2 = ((TLRPC.ChatInvite) tLObject).title;
                    str3 = null;
                } else {
                    str2 = null;
                    str3 = null;
                }
                if ((str2 != null && X(str2.toLowerCase(), lowerCase)) || (str3 != null && X(str3.toLowerCase(), lowerCase))) {
                    arrayList.add(zq3Var);
                }
                if (arrayList.size() >= 5) {
                    return;
                }
            }
        }
    }

    public final SpannableStringBuilder H(xq3 xq3Var) {
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(on6.M0(xq3Var.c, null));
        spannableStringBuilder.append((CharSequence) "v");
        spannableStringBuilder.setSpan(new mq2(2131230876, 0), spannableStringBuilder.length() - 1, spannableStringBuilder.length(), 33);
        return spannableStringBuilder;
    }

    public final Object I(int i) {
        int size;
        int i2;
        int size2;
        ArrayList arrayList;
        int i3;
        TLRPC.Chat M0;
        int i4;
        ArrayList arrayList2 = this.y;
        if (!arrayList2.isEmpty()) {
            if (i > 0 && i - 1 < arrayList2.size()) {
                return arrayList2.get(i4);
            }
            i = xv2.l(1, i, arrayList2);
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
                TLObject tLObject = ((zq3) arrayList.get(i3)).a;
                boolean z = tLObject instanceof TLRPC.User;
                int i5 = this.w0;
                if (z) {
                    TLRPC.User X1 = ep7.s1(i5).X1(Long.valueOf(((TLRPC.User) tLObject).id));
                    if (X1 != null) {
                        return X1;
                    }
                    return tLObject;
                } else if ((tLObject instanceof TLRPC.Chat) && (M0 = ep7.s1(i5).M0(Long.valueOf(((TLRPC.Chat) tLObject).id))) != null) {
                    return M0;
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
            i = xv2.l(1, i, arrayList4);
        }
        ArrayList arrayList5 = this.I;
        if (!arrayList5.isEmpty()) {
            if (i > 0 && i <= arrayList5.size()) {
                return arrayList5.get(i - 1);
            }
            i = xv2.l(1, i, arrayList5);
        }
        tq3 tq3Var = this.n0;
        ArrayList arrayList6 = tq3Var.e;
        ArrayList arrayList7 = tq3Var.d;
        ArrayList arrayList8 = tq3Var.j;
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
        if (!this.R && !l47.d0(this.w0).m1.isEmpty()) {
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
                i = xv2.l(1, i, arrayList2);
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
            tq3 tq3Var = this.n0;
            ArrayList arrayList3 = tq3Var.e;
            ArrayList arrayList4 = tq3Var.d;
            int size3 = this.s.size();
            int size4 = arrayList4.size();
            int size5 = tq3Var.j.size();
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
                    if (this.c != xq3.d || this.d) {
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
        ko3 ko3Var = this.Y;
        if (ko3Var != null && ko3Var.a() != 0 && !this.b0) {
            U(this.k0, this.d0);
            return;
        }
        V(this.k0, this.d0);
    }

    public final void Q(long j, TLObject tLObject) {
        zq3 zq3Var;
        String str;
        zq3 zq3Var2 = (zq3) this.B0.f(j);
        if (zq3Var2 == null) {
            Object obj = new Object();
            this.B0.k(j, obj);
            zq3Var = obj;
        } else {
            this.x0.remove(zq3Var2);
            zq3Var = zq3Var2;
        }
        this.x0.add(0, zq3Var);
        zq3Var.c = j;
        zq3Var.a = tLObject;
        zq3Var.b = (int) (System.currentTimeMillis() / 1000);
        String str2 = this.Q;
        if (str2 != null) {
            str = str2.trim();
        } else {
            str = null;
        }
        G(str);
        f();
        int i = this.w0;
        sr7.a0(i).a.b(new bo0(i, j, (byte) 2));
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
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ar3.T(int, java.lang.String):void");
    }

    public final void U(int i, String str) {
        ko3 ko3Var = this.Y;
        if (ko3Var != null && ko3Var.a() != 0 && this.Z != 0) {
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
                    TLRPC.TL_messages_search tL_messages_search = new TLRPC.TL_messages_search();
                    tL_messages_search.limit = 20;
                    tL_messages_search.q = str;
                    tL_messages_search.filter = new TLRPC.TL_inputMessagesFilterEmpty();
                    tL_messages_search.peer = ep7.s1(i3).j1(a);
                    if (str.equals(this.d0) && !arrayList.isEmpty()) {
                        tL_messages_search.add_offset = arrayList.size();
                    }
                    this.d0 = str;
                    int i4 = 1 + this.X;
                    this.X = i4;
                    this.U = ConnectionsManager.getInstance(i3).sendRequest(tL_messages_search, new oq3(this, str, i4, i, tL_messages_search, (byte) 0), 2);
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
                        ko3 ko3Var = this.Y;
                        if (ko3Var != null) {
                            if (i4 > 0) {
                                z4 = true;
                            }
                            ko3Var.d(z4, true);
                            this.Y.c();
                            return;
                        }
                        return;
                    }
                    TLRPC.TL_messages_searchGlobal tL_messages_searchGlobal = new TLRPC.TL_messages_searchGlobal();
                    byte b = this.c.a;
                    if ((b & 2) != 0) {
                        z = true;
                    } else {
                        z = false;
                    }
                    tL_messages_searchGlobal.broadcasts_only = z;
                    if ((b & 4) != 0) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    tL_messages_searchGlobal.groups_only = z2;
                    if ((b & 8) != 0) {
                        z3 = true;
                    } else {
                        z3 = false;
                    }
                    tL_messages_searchGlobal.users_only = z3;
                    tL_messages_searchGlobal.limit = 20;
                    tL_messages_searchGlobal.q = str;
                    tL_messages_searchGlobal.filter = new TLRPC.TL_inputMessagesFilterEmpty();
                    tL_messages_searchGlobal.flags |= 1;
                    tL_messages_searchGlobal.folder_id = this.G0 ? 1 : 0;
                    if (!str.equals(this.d0)) {
                        this.d = false;
                    }
                    if (str.equals(this.d0) && this.e0 == this.c.a && !arrayList.isEmpty() && this.k0 == this.h0) {
                        ug7 ug7Var = (ug7) y40.g(1, arrayList);
                        tL_messages_searchGlobal.offset_id = ug7Var.f1();
                        tL_messages_searchGlobal.offset_rate = this.g0;
                        tL_messages_searchGlobal.offset_peer = ep7.s1(i3).j1(ug7.C1(ug7Var.k.peer_id));
                    } else {
                        tL_messages_searchGlobal.offset_rate = 0;
                        tL_messages_searchGlobal.offset_id = 0;
                        tL_messages_searchGlobal.offset_peer = new TLRPC.TL_inputPeerEmpty();
                    }
                    this.d0 = str;
                    this.e0 = this.c.a;
                    int i5 = this.T + 1;
                    this.T = i5;
                    this.S = ConnectionsManager.getInstance(i3).sendRequest(tL_messages_searchGlobal, new oq3(this, str, i5, i, tL_messages_searchGlobal, (byte) 1), 2);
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
        ko3 ko3Var = this.Y;
        if (ko3Var != null && ko3Var.a() != 0) {
            if (!TextUtils.isEmpty(str)) {
                ArrayList l = ep7.s1(this.w0).m4.l(-this.Y.a());
                String trim = str.trim();
                for (int i = 0; i < l.size(); i++) {
                    if (l.get(i) != null && ((TLRPC.TL_forumTopic) l.get(i)).title.toLowerCase().contains(trim)) {
                        arrayList.add((TLRPC.TL_forumTopic) l.get(i));
                        ((TLRPC.TL_forumTopic) l.get(i)).searchQuery = trim;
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
        tq3 tq3Var = this.n0;
        int size2 = tq3Var.d.size();
        int i4 = i + size + size2;
        int size3 = tq3Var.e.size();
        if (size3 > 3 && this.K0) {
            size3 = 3;
        }
        int size4 = this.O.size() + size3;
        int size5 = tq3Var.j.size();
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
        if ((this.c != xq3.d || this.d) && arrayList6.isEmpty()) {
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
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ar3.d(int):int");
    }

    @Override
    public final void t(defpackage.co9 r29, int r30) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ar3.t(co9, int):void");
    }

    @Override
    public final co9 x(ViewGroup viewGroup, int i) {
        boolean z;
        y6c y6cVar;
        int i2 = this.l0;
        boolean z2 = false;
        Activity activity = this.e;
        switch (i) {
            case 0:
                cb9 cb9Var = new cb9(activity, null);
                if (i2 == 3) {
                    z2 = true;
                }
                cb9Var.p0 = z2;
                y6cVar = cb9Var;
                break;
            case 1:
                y6cVar = new og5(activity, null);
                break;
            case 2:
            case 9:
                y6cVar = new uq3((byte) 0, activity, true);
                break;
            case 3:
                y6cVar = new tgc(activity);
                break;
            case 4:
                js4 js4Var = new js4(activity, null);
                js4Var.setViewType(1);
                js4Var.setIsSingleCell(true);
                y6cVar = js4Var;
                break;
            case 5:
                TextView textView = new TextView(activity);
                textView.setGravity(16);
                textView.setPadding(cm.M(16.0f), 0, cm.M(16.0f), 0);
                textView.setTextSize(1, 17.0f);
                m7c.X(textView, j6c.A6, null);
                y6cVar = textView;
                break;
            case 6:
                a7c a7cVar = new a7c(activity, null, (byte) 6);
                m7c.l(a7cVar, 20, j6c.c6, null);
                a7cVar.setTag(9);
                a7cVar.setItemAnimator(null);
                a7cVar.setLayoutAnimation(null);
                zs zsVar = new zs((byte) 5);
                zsVar.i1(0);
                a7cVar.setLayoutManager(zsVar);
                if (i2 == 3) {
                    z = true;
                } else {
                    z = false;
                }
                a7cVar.setAdapter(new vq3(this.w0, null, this.e, false, z));
                a7cVar.setOnItemClickListener(new t(this, (byte) 21));
                a7cVar.setOnItemLongClickListener(new sq3(this));
                this.o0 = a7cVar;
                y6cVar = a7cVar;
                break;
            case 7:
            default:
                y6cVar = new b3c(16, activity, false);
                break;
            case 8:
                y6cVar = new cb9(activity, null);
                break;
            case 10:
                qq3 qq3Var = new qq3(this, (byte) 1);
                y6c y6cVar2 = new y6c(activity, (byte) 4);
                y6cVar2.setOrientation(1);
                xf0 xf0Var = new xf0(activity);
                xf0Var.setImageDrawable(new bi9(2131624331, cm.M(120.0f), cm.M(120.0f)));
                y6cVar2.addView(xf0Var, zdf.t(120, 120, 1, 0, 27, 0, 0));
                TextView textView2 = new TextView(activity);
                textView2.setTextSize(1, 17.0f);
                int i3 = j6c.A6;
                m7c.X(textView2, i3, null);
                textView2.setTypeface(cm.o());
                textView2.setText(on6.M0(2131745353, null));
                textView2.setGravity(17);
                y6cVar2.addView(textView2, zdf.t(-1, -2, 1, 0, 8, 0, 9));
                TextView textView3 = new TextView(activity);
                y6cVar2.b = textView3;
                textView3.setTextSize(1, 14.0f);
                m7c.X(textView3, i3, null);
                textView3.setText(on6.a0(null, null, 2131745354, ""));
                textView3.setGravity(17);
                y6cVar2.addView(textView3, zdf.t(-1, -2, 1, 0, 0, 0, 14));
                TextView textView4 = new TextView(activity);
                textView4.setPadding(cm.M(12.0f), cm.M(4.0f), cm.M(12.0f), cm.M(4.0f));
                xv2.q(14.0f, 1, 2131745355, textView4, null);
                int i4 = j6c.xi;
                m7c.X(textView4, i4, null);
                int p1 = j6c.p1(0.15f, j6c.v0(null, i4, false));
                w2a g0 = j6c.g0(6, 6, 6, 6, 0, p1, p1);
                i7c K = m7c.K(0.15f, i4);
                textView4.setBackground(g0);
                m7c.j(textView4, g0, null, K, null);
                textView4.setOnClickListener(new kk3(qq3Var, (byte) 4));
                y6cVar2.addView(textView4, zdf.t(-2, -2, 1, 0, 0, 0, 38));
                this.I0 = y6cVar2;
                textView3.setText(on6.a0(null, null, 2131745354, this.d0));
                y6cVar = y6cVar2;
                break;
        }
        if (i == 5) {
            y6cVar.setLayoutParams(new on9(-1, cm.M(86.0f)));
        } else {
            y6cVar.setLayoutParams(new on9(-1, -2));
        }
        return new co9(y6cVar);
    }
}
