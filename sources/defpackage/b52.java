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
public final class b52 extends gc9 {
    public jk4 E;
    public long F;
    public long G;
    public int H;
    public String J;
    public String K;
    public String L;
    public boolean T;
    public int U;
    public boolean W;
    public final c52 Y;
    public final Context r;
    public w42 w;
    public fz1 x;
    public long y;
    public ArrayList s = new ArrayList();
    public final lj4 I = new lj4(0, 0);
    public final ArrayList M = new ArrayList();
    public final ArrayList N = new ArrayList();
    public final ArrayList O = new ArrayList();
    public final SparseArray P = new SparseArray();
    public final ArrayList Q = new ArrayList();
    public final HashMap R = new HashMap();
    public final ArrayList S = new ArrayList();
    public final bo V = new bo((int[]) null);
    public final p1 X = new p1(this, (byte) 17);

    public b52(c52 c52Var, Context context) {
        this.Y = c52Var;
        this.r = context;
    }

    @Override
    public final String F(int i) {
        return null;
    }

    @Override
    public final void G(lc9 lc9Var, float f, int[] iArr) {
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
        rtb rtbVar = this.Y.c;
        g95 g95Var = (g95) view;
        if (g95Var == null) {
            g95Var = new g95(this.r, rtbVar);
            g95Var.setBackgroundColor(wtb.v0(wtb.e7, rtbVar) & (-218103809));
        }
        if (i != 0 && (i != 1 || !this.s.isEmpty())) {
            int i2 = i - 1;
            ArrayList arrayList = this.Q;
            if (i2 < arrayList.size()) {
                g95Var.setAlpha(1.0f);
                ArrayList arrayList2 = (ArrayList) this.R.get((String) arrayList.get(i2));
                if (arrayList2 != null) {
                    s87 s87Var = (s87) arrayList2.get(0);
                    if (i2 == 0 && !this.s.isEmpty()) {
                        e0 = of6.M0(2131749298, null);
                    } else {
                        e0 = of6.e0(s87Var.k.date, false);
                    }
                    g95Var.setText(e0);
                }
            }
            return view;
        }
        g95Var.setAlpha(0.0f);
        return g95Var;
    }

    @Override
    public final void W(int i, int i2, od9 od9Var) {
        String e0;
        boolean z;
        int i3 = i2;
        int i4 = od9Var.f;
        View view = od9Var.a;
        if (i4 != 2 && i4 != 3) {
            HashMap hashMap = this.R;
            ArrayList arrayList = this.Q;
            boolean z2 = false;
            if (i4 != 0) {
                if (i4 == 1 || i4 == 4) {
                    nka nkaVar = (nka) view;
                    if (i == 0) {
                        v42 v42Var = (v42) O(S(i3), Q(i3));
                        int i5 = v42Var.a;
                        if (i5 != 0) {
                            nkaVar.d(v42Var.b, v42Var.c, null, null, i5, false);
                        } else {
                            nkaVar.d(v42Var.b, v42Var.c, v42Var.d.toUpperCase().substring(0, Math.min(v42Var.d.length(), 4)), v42Var.e, 0, false);
                        }
                        File file = v42Var.f;
                        c52 c52Var = this.Y;
                        if (file != null) {
                            nkaVar.b(c52Var.g0.containsKey(file.toString()), !c52Var.j0);
                            return;
                        } else {
                            nkaVar.b(false, !c52Var.j0);
                            return;
                        }
                    }
                    int i6 = i - 1;
                    if (i6 != 0 || !this.s.isEmpty()) {
                        i3--;
                    }
                    ArrayList arrayList2 = (ArrayList) hashMap.get((String) arrayList.get(i6));
                    if (arrayList2 != null) {
                        s87 s87Var = (s87) arrayList2.get(i3);
                        if (nkaVar.getMessage() != null && nkaVar.getMessage().e1() == s87Var.e1()) {
                            z = true;
                        } else {
                            z = false;
                        }
                        if (i3 != arrayList2.size() - 1 || (i6 == arrayList.size() - 1 && this.T)) {
                            z2 = true;
                        }
                        nkaVar.c(s87Var, z2);
                        nkaVar.getViewTreeObserver().addOnPreDrawListener(new a52(this, nkaVar, s87Var, z, (byte) 0));
                        return;
                    }
                    return;
                }
                return;
            }
            int i7 = i - 1;
            ArrayList arrayList3 = (ArrayList) hashMap.get((String) arrayList.get(i7));
            if (arrayList3 != null) {
                s87 s87Var2 = (s87) arrayList3.get(0);
                if (i7 == 0 && !this.s.isEmpty()) {
                    e0 = of6.M0(2131749298, null);
                } else {
                    e0 = of6.e0(s87Var2.k.date, false);
                }
                ((g95) view).setText(e0);
            }
        }
    }

    public final void Y(String str, boolean z) {
        long j;
        c52 c52Var = this.Y;
        u42 u42Var = c52Var.M;
        q42 q42Var = c52Var.K;
        fz1 fz1Var = this.x;
        if (fz1Var != null) {
            ol.r(fz1Var);
            this.x = null;
        }
        if (TextUtils.isEmpty(str)) {
            if (!this.s.isEmpty()) {
                this.s.clear();
            }
            if (q42Var.getAdapter() != u42Var) {
                q42Var.setAdapter(u42Var);
            }
            f();
        } else {
            fz1 fz1Var2 = new fz1(this, str, (byte) 14);
            this.x = fz1Var2;
            ol.e3(fz1Var2, 300L);
        }
        if (!c52Var.l0 && u42Var.f.isEmpty()) {
            int i = 0;
            long j2 = 0;
            long j3 = 0;
            long j4 = 0;
            while (true) {
                ArrayList arrayList = this.S;
                if (i < arrayList.size()) {
                    jk4 jk4Var = (jk4) arrayList.get(i);
                    byte b = jk4Var.d;
                    if (b == 4) {
                        TLObject tLObject = jk4Var.f;
                        if (tLObject instanceof TLRPC.User) {
                            j = ((TLRPC.User) tLObject).id;
                        } else if (tLObject instanceof TLRPC.Chat) {
                            j = -((TLRPC.Chat) tLObject).id;
                        }
                        j2 = j;
                    } else if (b == 6) {
                        hk4 hk4Var = jk4Var.g;
                        j3 = hk4Var.b;
                        j4 = hk4Var.c;
                    }
                    i++;
                } else {
                    Z(j2, j3, j4, lk4.k3[2], str, z);
                    return;
                }
            }
        }
    }

    public final void Z(final long j, final long j2, final long j3, jk4 jk4Var, final String str, boolean z) {
        final boolean z2;
        boolean z3;
        long j4;
        c52 c52Var = this.Y;
        q42 q42Var = c52Var.K;
        p42 p42Var = c52Var.a0;
        Locale locale = Locale.ENGLISH;
        byte b = jk4Var.d;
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
        this.E = jk4Var;
        this.y = j;
        this.F = j2;
        this.G = j3;
        w42 w42Var = this.w;
        if (w42Var != null) {
            ol.r(w42Var);
        }
        p1 p1Var = this.X;
        ol.r(p1Var);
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
            p42Var.setVisibility(0);
            f();
            this.U++;
            if (q42Var.getPinnedHeader() != null) {
                q42Var.getPinnedHeader().setAlpha(0.0f);
            }
            arrayList2.clear();
            arrayList.clear();
        }
        this.T = true;
        f();
        if (!z2) {
            p1Var.run();
            p42Var.e(true, !z);
        }
        if (TextUtils.isEmpty(str)) {
            arrayList.clear();
            arrayList2.clear();
            a0(null, null, false);
            return;
        }
        final int i = 1 + this.U;
        this.U = i;
        final k5 a = k5.a(xgc.t0);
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
                final b52 b52Var = b52.this;
                ArrayList arrayList5 = b52Var.O;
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
                    tL_messages_search.filter = b52Var.E.e;
                    tL_messages_search.peer = yg7.s1(i3).j1(j7);
                    if (j8 > 0) {
                        tL_messages_search.min_date = (int) (j8 / 1000);
                    }
                    if (j9 > 0) {
                        tL_messages_search.max_date = (int) (j9 / 1000);
                    }
                    if (z4 && str4.equals(b52Var.K) && !arrayList5.isEmpty()) {
                        tL_messages_search.offset_id = ((s87) z00.g(1, arrayList5)).e1();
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
                        oj7.a0(i3).M0(0, str4, arrayList6, new ArrayList(), new ArrayList(), null, -1);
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
                    tL_messages_searchGlobal2.filter = b52Var.E.e;
                    if (j8 > 0) {
                        tL_messages_searchGlobal2.min_date = (int) (j8 / 1000);
                    }
                    if (j5 > 0) {
                        tL_messages_searchGlobal2.max_date = (int) (j5 / 1000);
                    }
                    if (z4 && str4.equals(b52Var.K) && !arrayList5.isEmpty()) {
                        s87 s87Var = (s87) z00.g(1, arrayList5);
                        tL_messages_searchGlobal2.offset_id = s87Var.e1();
                        tL_messages_searchGlobal2.offset_rate = b52Var.H;
                        TLRPC.Peer peer = s87Var.k.peer_id;
                        long j10 = peer.channel_id;
                        if (j10 == 0) {
                            j10 = peer.chat_id;
                            if (j10 == 0) {
                                j6 = peer.user_id;
                                tL_messages_searchGlobal2.offset_peer = yg7.s1(i3).j1(j6);
                                tL_messages_searchGlobal = tL_messages_searchGlobal2;
                            }
                        }
                        j6 = -j10;
                        tL_messages_searchGlobal2.offset_peer = yg7.s1(i3).j1(j6);
                        tL_messages_searchGlobal = tL_messages_searchGlobal2;
                    } else {
                        tL_messages_searchGlobal2.offset_rate = 0;
                        tL_messages_searchGlobal2.offset_id = 0;
                        tL_messages_searchGlobal2.offset_peer = new TLRPC.TL_inputPeerEmpty();
                        tL_messages_searchGlobal = tL_messages_searchGlobal2;
                    }
                }
                b52Var.K = str4;
                b52Var.J = str2;
                final ArrayList arrayList7 = new ArrayList();
                lk4.I1(b52Var.K, arrayList7);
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
                                s87 s87Var2 = new s87(k5Var4.a, messages_messages.messages.get(i6), false, true);
                                s87Var2.K5(str5, true);
                                arrayList8.add(s87Var2);
                            }
                        }
                        ol.d3(new fh1(b52.this, i5, tL_error, tLObject, k5Var4, z4, str5, arrayList8, j7, j8, arrayList4, arrayList7));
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
        ol.e3(r0, j4);
        c52Var.V.setViewType(3);
    }

    public final void a0(java.util.ArrayList r12, java.util.ArrayList r13, boolean r14) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.b52.a0(java.util.ArrayList, java.util.ArrayList, boolean):void");
    }

    @Override
    public final void f() {
        X(false);
        this.Y.l0();
    }

    @Override
    public final od9 x(ViewGroup viewGroup, int i) {
        g95 g95Var;
        View view;
        rtb rtbVar = this.Y.c;
        Context context = this.r;
        if (i != 0) {
            int i2 = 2;
            if (i != 1) {
                if (i != 2) {
                    if (i != 4) {
                        view = new View(context);
                        view.setTag(-33024);
                        return my6.h(view, view, -1, -2);
                    }
                } else {
                    kn4 kn4Var = new kn4(context, rtbVar);
                    kn4Var.setViewType(3);
                    kn4Var.setIsSingleCell(true);
                    g95Var = kn4Var;
                }
            }
            if (i == 1) {
                i2 = 1;
            }
            nka nkaVar = new nka(i2, rtbVar, context);
            nkaVar.setDrawDownloadIcon(false);
            view = nkaVar;
            return my6.h(view, view, -1, -2);
        }
        g95Var = new g95(context, rtbVar);
        view = g95Var;
        return my6.h(view, view, -1, -2);
    }
}
