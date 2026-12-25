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
import org.telegram.tlgen.TLMethod_messages_search;
import org.telegram.tlgen.TLMethod_messages_searchGlobal;
public final class d72 extends pn9 {
    public lq4 H;
    public long I;
    public long J;
    public int K;
    public String M;
    public String N;
    public String O;
    public boolean W;
    public int X;
    public boolean Z;
    public final e72 b0;
    public final Context r;
    public y62 w;
    public a12 x;
    public long y;
    public ArrayList s = new ArrayList();
    public final mp4 L = new mp4(0, 0);
    public final ArrayList P = new ArrayList();
    public final ArrayList Q = new ArrayList();
    public final ArrayList R = new ArrayList();
    public final SparseArray S = new SparseArray();
    public final ArrayList T = new ArrayList();
    public final HashMap U = new HashMap();
    public final ArrayList V = new ArrayList();
    public final rp Y = new rp((int[]) null);
    public final o1 a0 = new o1(this, (byte) 17);

    public d72(e72 e72Var, Context context) {
        this.b0 = e72Var;
        this.r = context;
    }

    @Override
    public final String F(int i) {
        return null;
    }

    @Override
    public final void G(un9 un9Var, float f, int[] iArr) {
        iArr[0] = 0;
        iArr[1] = 0;
    }

    @Override
    public final int M(int i) {
        if (i == 0) {
            return this.s.size();
        }
        int i2 = i - 1;
        ArrayList arrayList = this.T;
        int i3 = 1;
        if (i2 >= arrayList.size()) {
            return 1;
        }
        ArrayList arrayList2 = (ArrayList) this.U.get(arrayList.get(i2));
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
        ArrayList arrayList2 = this.T;
        if (i4 < arrayList2.size() && (arrayList = (ArrayList) this.U.get(arrayList2.get(i4))) != null) {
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
        if (i3 < this.T.size()) {
            if ((i3 != 0 || !this.s.isEmpty()) && i2 == 0) {
                return 0;
            }
            return 4;
        }
        return 2;
    }

    @Override
    public final int R() {
        ArrayList arrayList = this.T;
        if (arrayList.isEmpty()) {
            return 2;
        }
        return arrayList.size() + (!this.Z ? 1 : 0) + 2;
    }

    @Override
    public final View T(int i, View view) {
        String e0;
        z6c z6cVar = this.b0.c;
        rh5 rh5Var = (rh5) view;
        if (rh5Var == null) {
            rh5Var = new rh5(this.r, z6cVar);
            rh5Var.setBackgroundColor(d7c.u0(d7c.Y6, z6cVar) & (-218103809));
        }
        if (i != 0 && (i != 1 || !this.s.isEmpty())) {
            int i2 = i - 1;
            ArrayList arrayList = this.T;
            if (i2 < arrayList.size()) {
                rh5Var.setAlpha(1.0f);
                ArrayList arrayList2 = (ArrayList) this.U.get((String) arrayList.get(i2));
                if (arrayList2 != null) {
                    qh7 qh7Var = (qh7) arrayList2.get(0);
                    if (i2 == 0 && !this.s.isEmpty()) {
                        e0 = uo6.M0(2131749194, null);
                    } else {
                        e0 = uo6.e0(qh7Var.k.date, false);
                    }
                    rh5Var.setText(e0);
                }
            }
            return view;
        }
        rh5Var.setAlpha(0.0f);
        return rh5Var;
    }

    @Override
    public final void W(int i, int i2, vo9 vo9Var) {
        String e0;
        boolean z;
        int i3 = i2;
        int i4 = vo9Var.f;
        View view = vo9Var.a;
        if (i4 != 2 && i4 != 3) {
            HashMap hashMap = this.U;
            ArrayList arrayList = this.T;
            boolean z2 = false;
            if (i4 != 0) {
                if (i4 == 1 || i4 == 4) {
                    zwa zwaVar = (zwa) view;
                    if (i == 0) {
                        x62 x62Var = (x62) O(S(i3), Q(i3));
                        int i5 = x62Var.a;
                        if (i5 != 0) {
                            zwaVar.d(x62Var.b, x62Var.c, null, null, i5, false);
                        } else {
                            zwaVar.d(x62Var.b, x62Var.c, x62Var.d.toUpperCase().substring(0, Math.min(x62Var.d.length(), 4)), x62Var.e, 0, false);
                        }
                        File file = x62Var.f;
                        e72 e72Var = this.b0;
                        if (file != null) {
                            zwaVar.b(e72Var.j0.containsKey(file.toString()), !e72Var.m0);
                            return;
                        } else {
                            zwaVar.b(false, !e72Var.m0);
                            return;
                        }
                    }
                    int i6 = i - 1;
                    if (i6 != 0 || !this.s.isEmpty()) {
                        i3--;
                    }
                    ArrayList arrayList2 = (ArrayList) hashMap.get((String) arrayList.get(i6));
                    if (arrayList2 != null) {
                        qh7 qh7Var = (qh7) arrayList2.get(i3);
                        if (zwaVar.getMessage() != null && zwaVar.getMessage().i1() == qh7Var.i1()) {
                            z = true;
                        } else {
                            z = false;
                        }
                        if (i3 != arrayList2.size() - 1 || (i6 == arrayList.size() - 1 && this.W)) {
                            z2 = true;
                        }
                        zwaVar.c(qh7Var, z2);
                        zwaVar.getViewTreeObserver().addOnPreDrawListener(new c72(this, zwaVar, qh7Var, z, (byte) 0));
                        return;
                    }
                    return;
                }
                return;
            }
            int i7 = i - 1;
            ArrayList arrayList3 = (ArrayList) hashMap.get((String) arrayList.get(i7));
            if (arrayList3 != null) {
                qh7 qh7Var2 = (qh7) arrayList3.get(0);
                if (i7 == 0 && !this.s.isEmpty()) {
                    e0 = uo6.M0(2131749194, null);
                } else {
                    e0 = uo6.e0(qh7Var2.k.date, false);
                }
                ((rh5) view).setText(e0);
            }
        }
    }

    public final void Y(String str, boolean z) {
        long j;
        e72 e72Var = this.b0;
        w62 w62Var = e72Var.P;
        s62 s62Var = e72Var.N;
        a12 a12Var = this.x;
        if (a12Var != null) {
            cn.r(a12Var);
            this.x = null;
        }
        if (TextUtils.isEmpty(str)) {
            if (!this.s.isEmpty()) {
                this.s.clear();
            }
            if (s62Var.getAdapter() != w62Var) {
                s62Var.setAdapter(w62Var);
            }
            f();
        } else {
            a12 a12Var2 = new a12(this, str, (byte) 15);
            this.x = a12Var2;
            cn.h3(a12Var2, 300L);
        }
        if (!e72Var.o0 && w62Var.f.isEmpty()) {
            int i = 0;
            long j2 = 0;
            long j3 = 0;
            long j4 = 0;
            while (true) {
                ArrayList arrayList = this.V;
                if (i < arrayList.size()) {
                    lq4 lq4Var = (lq4) arrayList.get(i);
                    byte b = lq4Var.d;
                    if (b == 4) {
                        TLObject tLObject = lq4Var.f;
                        if (tLObject instanceof TLRPC.User) {
                            j = ((TLRPC.User) tLObject).id;
                        } else if (tLObject instanceof TLRPC.Chat) {
                            j = -((TLRPC.Chat) tLObject).id;
                        }
                        j2 = j;
                    } else if (b == 6) {
                        jq4 jq4Var = lq4Var.g;
                        j3 = jq4Var.b;
                        j4 = jq4Var.c;
                    }
                    i++;
                } else {
                    Z(j2, j3, j4, nq4.n3[2], str, z);
                    return;
                }
            }
        }
    }

    public final void Z(final long j, final long j2, final long j3, lq4 lq4Var, final String str, boolean z) {
        final boolean z2;
        boolean z3;
        long j4;
        e72 e72Var = this.b0;
        s62 s62Var = e72Var.N;
        r62 r62Var = e72Var.d0;
        Locale locale = Locale.ENGLISH;
        byte b = lq4Var.d;
        final String str2 = j + j2 + j3 + ((int) b) + str;
        String str3 = this.M;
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
        this.H = lq4Var;
        this.y = j;
        this.I = j2;
        this.J = j3;
        y62 y62Var = this.w;
        if (y62Var != null) {
            cn.r(y62Var);
        }
        o1 o1Var = this.a0;
        cn.r(o1Var);
        if (z2 && z) {
            return;
        }
        ArrayList arrayList = this.Q;
        ArrayList arrayList2 = this.P;
        ArrayList arrayList3 = this.R;
        if (z3) {
            arrayList3.clear();
            this.T.clear();
            this.U.clear();
            this.W = true;
            r62Var.setVisibility(0);
            f();
            this.X++;
            if (s62Var.getPinnedHeader() != null) {
                s62Var.getPinnedHeader().setAlpha(0.0f);
            }
            arrayList2.clear();
            arrayList.clear();
        }
        this.W = true;
        f();
        if (!z2) {
            o1Var.run();
            r62Var.e(true, !z);
        }
        if (TextUtils.isEmpty(str)) {
            arrayList.clear();
            arrayList2.clear();
            a0(null, null, false);
            return;
        }
        final int i = 1 + this.X;
        this.X = i;
        final k5 a = k5.a(yuc.w0);
        ?? r0 = new Runnable() {
            @Override
            public final void run() {
                k5 k5Var;
                int i2;
                long j5;
                final ArrayList arrayList4;
                long j6;
                TLMethod_messages_searchGlobal tLMethod_messages_searchGlobal;
                k5 k5Var2 = a;
                int i3 = k5Var2.a;
                final d72 d72Var = d72.this;
                ArrayList arrayList5 = d72Var.R;
                final long j7 = j;
                int i4 = (j7 > 0L ? 1 : (j7 == 0L ? 0 : -1));
                final String str4 = str;
                final long j8 = j2;
                long j9 = j3;
                final boolean z4 = z2;
                if (i4 != 0) {
                    TLMethod_messages_search tLMethod_messages_search = new TLMethod_messages_search();
                    tLMethod_messages_search.q = str4;
                    tLMethod_messages_search.limit = 20;
                    tLMethod_messages_search.filter = d72Var.H.e;
                    tLMethod_messages_search.peer = cq7.w1(i3).n1(j7);
                    if (j8 > 0) {
                        tLMethod_messages_search.min_date = (int) (j8 / 1000);
                    }
                    if (j9 > 0) {
                        tLMethod_messages_search.max_date = (int) (j9 / 1000);
                    }
                    if (z4 && str4.equals(d72Var.N) && !arrayList5.isEmpty()) {
                        tLMethod_messages_search.offset_id = ((qh7) y50.g(1, arrayList5)).i1();
                    } else {
                        tLMethod_messages_search.offset_id = 0;
                    }
                    k5Var = k5Var2;
                    arrayList4 = null;
                    tLMethod_messages_searchGlobal = tLMethod_messages_search;
                } else {
                    if (!TextUtils.isEmpty(str4)) {
                        ArrayList arrayList6 = new ArrayList();
                        j5 = j9;
                        k5Var = k5Var2;
                        i2 = 20;
                        qs7.a0(i3).P0(0, str4, arrayList6, new ArrayList(), new ArrayList(), null, -1);
                        arrayList4 = arrayList6;
                    } else {
                        k5Var = k5Var2;
                        i2 = 20;
                        j5 = j9;
                        arrayList4 = null;
                    }
                    TLMethod_messages_searchGlobal tLMethod_messages_searchGlobal2 = new TLMethod_messages_searchGlobal();
                    tLMethod_messages_searchGlobal2.limit = i2;
                    tLMethod_messages_searchGlobal2.q = str4;
                    tLMethod_messages_searchGlobal2.filter = d72Var.H.e;
                    if (j8 > 0) {
                        tLMethod_messages_searchGlobal2.min_date = (int) (j8 / 1000);
                    }
                    if (j5 > 0) {
                        tLMethod_messages_searchGlobal2.max_date = (int) (j5 / 1000);
                    }
                    if (z4 && str4.equals(d72Var.N) && !arrayList5.isEmpty()) {
                        qh7 qh7Var = (qh7) y50.g(1, arrayList5);
                        tLMethod_messages_searchGlobal2.offset_id = qh7Var.i1();
                        tLMethod_messages_searchGlobal2.offset_rate = d72Var.K;
                        TLRPC.Peer peer = qh7Var.k.peer_id;
                        long j10 = peer.channel_id;
                        if (j10 == 0) {
                            j10 = peer.chat_id;
                            if (j10 == 0) {
                                j6 = peer.user_id;
                                tLMethod_messages_searchGlobal2.offset_peer = cq7.w1(i3).n1(j6);
                                tLMethod_messages_searchGlobal = tLMethod_messages_searchGlobal2;
                            }
                        }
                        j6 = -j10;
                        tLMethod_messages_searchGlobal2.offset_peer = cq7.w1(i3).n1(j6);
                        tLMethod_messages_searchGlobal = tLMethod_messages_searchGlobal2;
                    } else {
                        tLMethod_messages_searchGlobal2.offset_rate = 0;
                        tLMethod_messages_searchGlobal2.offset_id = 0;
                        tLMethod_messages_searchGlobal2.offset_peer = new TLRPC.TL_inputPeerEmpty();
                        tLMethod_messages_searchGlobal = tLMethod_messages_searchGlobal2;
                    }
                }
                d72Var.N = str4;
                d72Var.M = str2;
                final ArrayList arrayList7 = new ArrayList();
                nq4.K1(d72Var.N, arrayList7);
                ConnectionsManager connectionsManager = ConnectionsManager.getInstance(i3);
                final int i5 = i;
                final k5 k5Var3 = k5Var;
                connectionsManager.sendRequest(tLMethod_messages_searchGlobal, new RequestDelegate() {
                    @Override
                    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
                        ArrayList arrayList8 = new ArrayList();
                        k5 k5Var4 = k5Var3;
                        String str5 = str4;
                        if (tL_error == null) {
                            TLRPC.messages_Messages messages_messages = (TLRPC.messages_Messages) tLObject;
                            int size = messages_messages.messages.size();
                            for (int i6 = 0; i6 < size; i6++) {
                                qh7 qh7Var2 = new qh7(k5Var4.a, messages_messages.messages.get(i6), false, true);
                                qh7Var2.Y5(str5, true);
                                arrayList8.add(qh7Var2);
                            }
                        }
                        cn.g3(new gj1(d72.this, i5, tL_error, tLObject, k5Var4, z4, str5, arrayList8, j7, j8, arrayList4, arrayList7));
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
        cn.h3(r0, j4);
        e72Var.b0.setViewType(3);
    }

    public final void a0(java.util.ArrayList r12, java.util.ArrayList r13, boolean r14) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.d72.a0(java.util.ArrayList, java.util.ArrayList, boolean):void");
    }

    @Override
    public final void f() {
        X(false);
        this.b0.l0();
    }

    @Override
    public final vo9 x(ViewGroup viewGroup, int i) {
        rh5 rh5Var;
        View view;
        z6c z6cVar = this.b0.c;
        Context context = this.r;
        if (i != 0) {
            int i2 = 2;
            if (i != 1) {
                if (i != 2) {
                    if (i != 4) {
                        view = new View(context);
                        view.setTag(-33024);
                        return jz6.h(view, view, -1, -2);
                    }
                } else {
                    nt4 nt4Var = new nt4(context, z6cVar);
                    nt4Var.setViewType(3);
                    nt4Var.setIsSingleCell(true);
                    rh5Var = nt4Var;
                }
            }
            if (i == 1) {
                i2 = 1;
            }
            zwa zwaVar = new zwa(i2, z6cVar, context);
            zwaVar.setDrawDownloadIcon(false);
            view = zwaVar;
            return jz6.h(view, view, -1, -2);
        }
        rh5Var = new rh5(context, z6cVar);
        view = rh5Var;
        return jz6.h(view, view, -1, -2);
    }
}
