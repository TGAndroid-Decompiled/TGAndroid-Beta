package defpackage;

import android.content.Context;
import android.text.TextUtils;
import android.util.SparseArray;
import android.view.View;
import android.view.ViewGroup;
import java.io.File;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Locale;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public final class g52 extends vf9 {
    public nl4 E;
    public long F;
    public long G;
    public int H;
    public String J;
    public String K;
    public String L;
    public boolean T;
    public int U;
    public boolean W;
    public final h52 Y;
    public final Context r;
    public b52 w;
    public kz1 x;
    public long y;
    public ArrayList s = new ArrayList();
    public final ok4 I = new ok4(0, 0);
    public final ArrayList M = new ArrayList();
    public final ArrayList N = new ArrayList();
    public final ArrayList O = new ArrayList();
    public final SparseArray P = new SparseArray();
    public final ArrayList Q = new ArrayList();
    public final HashMap R = new HashMap();
    public final ArrayList S = new ArrayList();
    public final qo V = new qo((int[]) null);
    public final p1 X = new p1(this, (byte) 17);

    public g52(h52 h52Var, Context context) {
        this.Y = h52Var;
        this.r = context;
    }

    @Override
    public final String F(int i) {
        return null;
    }

    @Override
    public final void G(ag9 ag9Var, float f, int[] iArr) {
        iArr[0] = 0;
        iArr[1] = 0;
    }

    @Override
    public final int M(int i) {
        if (i == 0) {
            return this.s.size();
        }
        int i2 = i - 1;
        ArrayList arrayList = this.Q;
        int i3 = 1;
        if (i2 >= arrayList.size()) {
            return 1;
        }
        ArrayList arrayList2 = (ArrayList) this.R.get(arrayList.get(i2));
        if (arrayList2 == null) {
            return 0;
        }
        int size = arrayList2.size();
        if (i2 == 0 && this.s.isEmpty()) {
            i3 = 0;
        }
        return size + i3;
    }

    @Override
    public final Object O(int i, int i2) {
        ArrayList arrayList;
        int i3;
        if (i == 0) {
            if (i2 < this.s.size()) {
                return this.s.get(i2);
            }
            return null;
        }
        int i4 = i - 1;
        ArrayList arrayList2 = this.Q;
        if (i4 < arrayList2.size() && (arrayList = (ArrayList) this.R.get(arrayList2.get(i4))) != null) {
            if (i4 == 0 && this.s.isEmpty()) {
                i3 = 0;
            } else {
                i3 = 1;
            }
            int i5 = i2 - i3;
            if (i5 >= 0 && i5 < arrayList.size()) {
                return arrayList.get(i5);
            }
            return null;
        }
        return null;
    }

    @Override
    public final int P(int i, int i2) {
        if (i == 0) {
            return 1;
        }
        if (i == R() - 1) {
            return 3;
        }
        int i3 = i - 1;
        if (i3 < this.Q.size()) {
            if ((i3 != 0 || !this.s.isEmpty()) && i2 == 0) {
                return 0;
            }
            return 4;
        }
        return 2;
    }

    @Override
    public final int R() {
        ArrayList arrayList = this.Q;
        if (arrayList.isEmpty()) {
            return 2;
        }
        return arrayList.size() + (!this.W ? 1 : 0) + 2;
    }

    @Override
    public final View T(int i, View view) {
        String e0;
        rxb rxbVar = this.Y.c;
        sb5 sb5Var = (sb5) view;
        if (sb5Var == null) {
            sb5Var = new sb5(this.r, rxbVar);
            sb5Var.setBackgroundColor(vxb.u0(vxb.Y6, rxbVar) & (-218103809));
        }
        if (i != 0 && (i != 1 || !this.s.isEmpty())) {
            int i2 = i - 1;
            ArrayList arrayList = this.Q;
            if (i2 < arrayList.size()) {
                sb5Var.setAlpha(1.0f);
                ArrayList arrayList2 = (ArrayList) this.R.get((String) arrayList.get(i2));
                if (arrayList2 != null) {
                    xa7 xa7Var = (xa7) arrayList2.get(0);
                    if (i2 == 0 && !this.s.isEmpty()) {
                        e0 = fi6.M0(2131749273, null);
                    } else {
                        e0 = fi6.e0(xa7Var.k.date, false);
                    }
                    sb5Var.setText(e0);
                }
            }
            return view;
        }
        sb5Var.setAlpha(0.0f);
        return sb5Var;
    }

    @Override
    public final void W(int i, int i2, bh9 bh9Var) {
        String e0;
        boolean z;
        int i3 = i2;
        int i4 = bh9Var.f;
        View view = bh9Var.a;
        if (i4 != 2 && i4 != 3) {
            HashMap hashMap = this.R;
            ArrayList arrayList = this.Q;
            boolean z2 = false;
            if (i4 != 0) {
                if (i4 == 1 || i4 == 4) {
                    foa foaVar = (foa) view;
                    if (i == 0) {
                        a52 a52Var = (a52) O(S(i3), Q(i3));
                        int i5 = a52Var.a;
                        if (i5 != 0) {
                            foaVar.d(a52Var.b, a52Var.c, null, null, i5, false);
                        } else {
                            foaVar.d(a52Var.b, a52Var.c, a52Var.d.toUpperCase().substring(0, Math.min(a52Var.d.length(), 4)), a52Var.e, 0, false);
                        }
                        File file = a52Var.f;
                        h52 h52Var = this.Y;
                        if (file != null) {
                            foaVar.b(h52Var.g0.containsKey(file.toString()), !h52Var.j0);
                            return;
                        } else {
                            foaVar.b(false, !h52Var.j0);
                            return;
                        }
                    }
                    int i6 = i - 1;
                    if (i6 != 0 || !this.s.isEmpty()) {
                        i3--;
                    }
                    ArrayList arrayList2 = (ArrayList) hashMap.get((String) arrayList.get(i6));
                    if (arrayList2 != null) {
                        xa7 xa7Var = (xa7) arrayList2.get(i3);
                        if (foaVar.getMessage() != null && foaVar.getMessage().f1() == xa7Var.f1()) {
                            z = true;
                        } else {
                            z = false;
                        }
                        if (i3 != arrayList2.size() - 1 || (i6 == arrayList.size() - 1 && this.T)) {
                            z2 = true;
                        }
                        foaVar.c(xa7Var, z2);
                        foaVar.getViewTreeObserver().addOnPreDrawListener(new f52(this, foaVar, xa7Var, z, (byte) 0));
                        return;
                    }
                    return;
                }
                return;
            }
            int i7 = i - 1;
            ArrayList arrayList3 = (ArrayList) hashMap.get((String) arrayList.get(i7));
            if (arrayList3 != null) {
                xa7 xa7Var2 = (xa7) arrayList3.get(0);
                if (i7 == 0 && !this.s.isEmpty()) {
                    e0 = fi6.M0(2131749273, null);
                } else {
                    e0 = fi6.e0(xa7Var2.k.date, false);
                }
                ((sb5) view).setText(e0);
            }
        }
    }

    public final void Y(String str, boolean z) {
        long j;
        h52 h52Var = this.Y;
        z42 z42Var = h52Var.M;
        v42 v42Var = h52Var.K;
        kz1 kz1Var = this.x;
        if (kz1Var != null) {
            bm.r(kz1Var);
            this.x = null;
        }
        if (TextUtils.isEmpty(str)) {
            if (!this.s.isEmpty()) {
                this.s.clear();
            }
            if (v42Var.getAdapter() != z42Var) {
                v42Var.setAdapter(z42Var);
            }
            f();
        } else {
            kz1 kz1Var2 = new kz1(this, str, (byte) 13);
            this.x = kz1Var2;
            bm.g3(kz1Var2, 300L);
        }
        if (!h52Var.l0 && z42Var.f.isEmpty()) {
            int i = 0;
            long j2 = 0;
            long j3 = 0;
            long j4 = 0;
            while (true) {
                ArrayList arrayList = this.S;
                if (i < arrayList.size()) {
                    nl4 nl4Var = (nl4) arrayList.get(i);
                    byte b = nl4Var.d;
                    if (b == 4) {
                        TLObject tLObject = nl4Var.f;
                        if (tLObject instanceof TLRPC.User) {
                            j = ((TLRPC.User) tLObject).id;
                        } else if (tLObject instanceof TLRPC.Chat) {
                            j = -((TLRPC.Chat) tLObject).id;
                        }
                        j2 = j;
                    } else if (b == 6) {
                        ll4 ll4Var = nl4Var.g;
                        j3 = ll4Var.b;
                        j4 = ll4Var.c;
                    }
                    i++;
                } else {
                    Z(j2, j3, j4, pl4.l3[2], str, z);
                    return;
                }
            }
        }
    }

    public final void Z(final long j, final long j2, final long j3, nl4 nl4Var, final String str, boolean z) {
        final boolean z2;
        boolean z3;
        long j4;
        h52 h52Var = this.Y;
        v42 v42Var = h52Var.K;
        u42 u42Var = h52Var.a0;
        Locale locale = Locale.ENGLISH;
        byte b = nl4Var.d;
        final String str2 = j + j2 + j3 + ((int) b) + str;
        String str3 = this.J;
        if (str3 != null && str3.equals(str2)) {
            z2 = true;
        } else {
            z2 = false;
        }
        if (!z2 && z) {
            z3 = true;
        } else {
            z3 = false;
        }
        this.E = nl4Var;
        this.y = j;
        this.F = j2;
        this.G = j3;
        b52 b52Var = this.w;
        if (b52Var != null) {
            bm.r(b52Var);
        }
        p1 p1Var = this.X;
        bm.r(p1Var);
        if (z2 && z) {
            return;
        }
        ArrayList arrayList = this.N;
        ArrayList arrayList2 = this.M;
        ArrayList arrayList3 = this.O;
        if (z3) {
            arrayList3.clear();
            this.Q.clear();
            this.R.clear();
            this.T = true;
            u42Var.setVisibility(0);
            f();
            this.U++;
            if (v42Var.getPinnedHeader() != null) {
                v42Var.getPinnedHeader().setAlpha(0.0f);
            }
            arrayList2.clear();
            arrayList.clear();
        }
        this.T = true;
        f();
        if (!z2) {
            p1Var.run();
            u42Var.e(true, !z);
        }
        if (TextUtils.isEmpty(str)) {
            arrayList.clear();
            arrayList2.clear();
            a0(null, null, false);
            return;
        }
        final int i = 1 + this.U;
        this.U = i;
        final k5 a = k5.a(wkc.t0);
        ?? r0 = new Runnable() {
            @Override
            public final void run() {
                k5 k5Var;
                int i2;
                long j5;
                final ArrayList arrayList4;
                long j6;
                TLRPC.TL_messages_searchGlobal tL_messages_searchGlobal;
                k5 k5Var2 = a;
                int i3 = k5Var2.a;
                final g52 g52Var = g52.this;
                ArrayList arrayList5 = g52Var.O;
                final long j7 = j;
                int i4 = (j7 > 0L ? 1 : (j7 == 0L ? 0 : -1));
                final String str4 = str;
                final long j8 = j2;
                long j9 = j3;
                final boolean z4 = z2;
                if (i4 != 0) {
                    TLRPC.TL_messages_search tL_messages_search = new TLRPC.TL_messages_search();
                    tL_messages_search.q = str4;
                    tL_messages_search.limit = 20;
                    tL_messages_search.filter = g52Var.E.e;
                    tL_messages_search.peer = ij7.s1(i3).j1(j7);
                    if (j8 > 0) {
                        tL_messages_search.min_date = (int) (j8 / 1000);
                    }
                    if (j9 > 0) {
                        tL_messages_search.max_date = (int) (j9 / 1000);
                    }
                    if (z4 && str4.equals(g52Var.K) && !arrayList5.isEmpty()) {
                        tL_messages_search.offset_id = ((xa7) o40.h(1, arrayList5)).f1();
                    } else {
                        tL_messages_search.offset_id = 0;
                    }
                    k5Var = k5Var2;
                    arrayList4 = null;
                    tL_messages_searchGlobal = tL_messages_search;
                } else {
                    if (!TextUtils.isEmpty(str4)) {
                        ArrayList arrayList6 = new ArrayList();
                        j5 = j9;
                        k5Var = k5Var2;
                        i2 = 20;
                        wl7.a0(i3).O0(0, str4, arrayList6, new ArrayList(), new ArrayList(), null, -1);
                        arrayList4 = arrayList6;
                    } else {
                        k5Var = k5Var2;
                        i2 = 20;
                        j5 = j9;
                        arrayList4 = null;
                    }
                    TLRPC.TL_messages_searchGlobal tL_messages_searchGlobal2 = new TLRPC.TL_messages_searchGlobal();
                    tL_messages_searchGlobal2.limit = i2;
                    tL_messages_searchGlobal2.q = str4;
                    tL_messages_searchGlobal2.filter = g52Var.E.e;
                    if (j8 > 0) {
                        tL_messages_searchGlobal2.min_date = (int) (j8 / 1000);
                    }
                    if (j5 > 0) {
                        tL_messages_searchGlobal2.max_date = (int) (j5 / 1000);
                    }
                    if (z4 && str4.equals(g52Var.K) && !arrayList5.isEmpty()) {
                        xa7 xa7Var = (xa7) o40.h(1, arrayList5);
                        tL_messages_searchGlobal2.offset_id = xa7Var.f1();
                        tL_messages_searchGlobal2.offset_rate = g52Var.H;
                        TLRPC.Peer peer = xa7Var.k.peer_id;
                        long j10 = peer.channel_id;
                        if (j10 == 0) {
                            j10 = peer.chat_id;
                            if (j10 == 0) {
                                j6 = peer.user_id;
                                tL_messages_searchGlobal2.offset_peer = ij7.s1(i3).j1(j6);
                                tL_messages_searchGlobal = tL_messages_searchGlobal2;
                            }
                        }
                        j6 = -j10;
                        tL_messages_searchGlobal2.offset_peer = ij7.s1(i3).j1(j6);
                        tL_messages_searchGlobal = tL_messages_searchGlobal2;
                    } else {
                        tL_messages_searchGlobal2.offset_rate = 0;
                        tL_messages_searchGlobal2.offset_id = 0;
                        tL_messages_searchGlobal2.offset_peer = new TLRPC.TL_inputPeerEmpty();
                        tL_messages_searchGlobal = tL_messages_searchGlobal2;
                    }
                }
                g52Var.K = str4;
                g52Var.J = str2;
                final ArrayList arrayList7 = new ArrayList();
                pl4.I1(g52Var.K, arrayList7);
                ConnectionsManager connectionsManager = ConnectionsManager.getInstance(i3);
                final int i5 = i;
                final k5 k5Var3 = k5Var;
                connectionsManager.sendRequest(tL_messages_searchGlobal, new RequestDelegate() {
                    @Override
                    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
                        ArrayList arrayList8 = new ArrayList();
                        k5 k5Var4 = k5Var3;
                        String str5 = str4;
                        if (tL_error == null) {
                            TLRPC.messages_Messages messages_messages = (TLRPC.messages_Messages) tLObject;
                            int size = messages_messages.messages.size();
                            for (int i6 = 0; i6 < size; i6++) {
                                xa7 xa7Var2 = new xa7(k5Var4.a, messages_messages.messages.get(i6), false, true);
                                xa7Var2.O5(str5, true);
                                arrayList8.add(xa7Var2);
                            }
                        }
                        bm.f3(new qh1(g52.this, i5, tL_error, tLObject, k5Var4, z4, str5, arrayList8, j7, j8, arrayList4, arrayList7));
                    }
                });
            }
        };
        this.w = r0;
        if (z2 && !arrayList3.isEmpty()) {
            j4 = 0;
        } else {
            j4 = 350;
        }
        bm.g3(r0, j4);
        h52Var.V.setViewType(3);
    }

    public final void a0(java.util.ArrayList r12, java.util.ArrayList r13, boolean r14) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.g52.a0(java.util.ArrayList, java.util.ArrayList, boolean):void");
    }

    @Override
    public final void f() {
        X(false);
        this.Y.m0();
    }

    @Override
    public final bh9 x(ViewGroup viewGroup, int i) {
        sb5 sb5Var;
        View view;
        rxb rxbVar = this.Y.c;
        Context context = this.r;
        if (i != 0) {
            int i2 = 2;
            if (i != 1) {
                if (i != 2) {
                    if (i != 4) {
                        view = new View(context);
                        view.setTag(-33024);
                        return a37.h(view, view, -1, -2);
                    }
                } else {
                    oo4 oo4Var = new oo4(context, rxbVar);
                    oo4Var.setViewType(3);
                    oo4Var.setIsSingleCell(true);
                    sb5Var = oo4Var;
                }
            }
            if (i == 1) {
                i2 = 1;
            }
            foa foaVar = new foa(i2, rxbVar, context);
            foaVar.setDrawDownloadIcon(false);
            view = foaVar;
            return a37.h(view, view, -1, -2);
        }
        sb5Var = new sb5(context, rxbVar);
        view = sb5Var;
        return a37.h(view, view, -1, -2);
    }
}
