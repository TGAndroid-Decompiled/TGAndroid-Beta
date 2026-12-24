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
public final class a52 extends wh9 {
    public ml4 E;
    public long F;
    public long G;
    public int H;
    public String J;
    public String K;
    public String L;
    public boolean T;
    public int U;
    public boolean W;
    public final b52 Y;
    public final Context r;
    public v42 w;
    public dz1 x;
    public long y;
    public ArrayList s = new ArrayList();
    public final nk4 I = new nk4(0, 0);
    public final ArrayList M = new ArrayList();
    public final ArrayList N = new ArrayList();
    public final ArrayList O = new ArrayList();
    public final SparseArray P = new SparseArray();
    public final ArrayList Q = new ArrayList();
    public final HashMap R = new HashMap();
    public final ArrayList S = new ArrayList();
    public final qo V = new qo((int[]) null);
    public final p1 X = new p1(this, (byte) 17);

    public a52(b52 b52Var, Context context) {
        this.Y = b52Var;
        this.r = context;
    }

    @Override
    public final String F(int i) {
        return null;
    }

    @Override
    public final void G(bi9 bi9Var, float f, int[] iArr) {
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
        k0c k0cVar = this.Y.c;
        ec5 ec5Var = (ec5) view;
        if (ec5Var == null) {
            ec5Var = new ec5(this.r, k0cVar);
            ec5Var.setBackgroundColor(p0c.u0(p0c.Y6, k0cVar) & (-218103809));
        }
        if (i != 0 && (i != 1 || !this.s.isEmpty())) {
            int i2 = i - 1;
            ArrayList arrayList = this.Q;
            if (i2 < arrayList.size()) {
                ec5Var.setAlpha(1.0f);
                ArrayList arrayList2 = (ArrayList) this.R.get((String) arrayList.get(i2));
                if (arrayList2 != null) {
                    fc7 fc7Var = (fc7) arrayList2.get(0);
                    if (i2 == 0 && !this.s.isEmpty()) {
                        e0 = wi6.M0(2131749224, null);
                    } else {
                        e0 = wi6.e0(fc7Var.k.date, false);
                    }
                    ec5Var.setText(e0);
                }
            }
            return view;
        }
        ec5Var.setAlpha(0.0f);
        return ec5Var;
    }

    @Override
    public final void W(int i, int i2, cj9 cj9Var) {
        String e0;
        boolean z;
        int i3 = i2;
        int i4 = cj9Var.f;
        View view = cj9Var.a;
        if (i4 != 2 && i4 != 3) {
            HashMap hashMap = this.R;
            ArrayList arrayList = this.Q;
            boolean z2 = false;
            if (i4 != 0) {
                if (i4 == 1 || i4 == 4) {
                    jqa jqaVar = (jqa) view;
                    if (i == 0) {
                        u42 u42Var = (u42) O(S(i3), Q(i3));
                        int i5 = u42Var.a;
                        if (i5 != 0) {
                            jqaVar.d(u42Var.b, u42Var.c, null, null, i5, false);
                        } else {
                            jqaVar.d(u42Var.b, u42Var.c, u42Var.d.toUpperCase().substring(0, Math.min(u42Var.d.length(), 4)), u42Var.e, 0, false);
                        }
                        File file = u42Var.f;
                        b52 b52Var = this.Y;
                        if (file != null) {
                            jqaVar.b(b52Var.g0.containsKey(file.toString()), !b52Var.j0);
                            return;
                        } else {
                            jqaVar.b(false, !b52Var.j0);
                            return;
                        }
                    }
                    int i6 = i - 1;
                    if (i6 != 0 || !this.s.isEmpty()) {
                        i3--;
                    }
                    ArrayList arrayList2 = (ArrayList) hashMap.get((String) arrayList.get(i6));
                    if (arrayList2 != null) {
                        fc7 fc7Var = (fc7) arrayList2.get(i3);
                        if (jqaVar.getMessage() != null && jqaVar.getMessage().i1() == fc7Var.i1()) {
                            z = true;
                        } else {
                            z = false;
                        }
                        if (i3 != arrayList2.size() - 1 || (i6 == arrayList.size() - 1 && this.T)) {
                            z2 = true;
                        }
                        jqaVar.c(fc7Var, z2);
                        jqaVar.getViewTreeObserver().addOnPreDrawListener(new z42(this, jqaVar, fc7Var, z, (byte) 0));
                        return;
                    }
                    return;
                }
                return;
            }
            int i7 = i - 1;
            ArrayList arrayList3 = (ArrayList) hashMap.get((String) arrayList.get(i7));
            if (arrayList3 != null) {
                fc7 fc7Var2 = (fc7) arrayList3.get(0);
                if (i7 == 0 && !this.s.isEmpty()) {
                    e0 = wi6.M0(2131749224, null);
                } else {
                    e0 = wi6.e0(fc7Var2.k.date, false);
                }
                ((ec5) view).setText(e0);
            }
        }
    }

    public final void Y(String str, boolean z) {
        long j;
        b52 b52Var = this.Y;
        t42 t42Var = b52Var.M;
        p42 p42Var = b52Var.K;
        dz1 dz1Var = this.x;
        if (dz1Var != null) {
            bm.r(dz1Var);
            this.x = null;
        }
        if (TextUtils.isEmpty(str)) {
            if (!this.s.isEmpty()) {
                this.s.clear();
            }
            if (p42Var.getAdapter() != t42Var) {
                p42Var.setAdapter(t42Var);
            }
            f();
        } else {
            dz1 dz1Var2 = new dz1(this, str, (byte) 13);
            this.x = dz1Var2;
            bm.h3(dz1Var2, 300L);
        }
        if (!b52Var.l0 && t42Var.f.isEmpty()) {
            int i = 0;
            long j2 = 0;
            long j3 = 0;
            long j4 = 0;
            while (true) {
                ArrayList arrayList = this.S;
                if (i < arrayList.size()) {
                    ml4 ml4Var = (ml4) arrayList.get(i);
                    byte b = ml4Var.d;
                    if (b == 4) {
                        TLObject tLObject = ml4Var.f;
                        if (tLObject instanceof TLRPC.User) {
                            j = ((TLRPC.User) tLObject).id;
                        } else if (tLObject instanceof TLRPC.Chat) {
                            j = -((TLRPC.Chat) tLObject).id;
                        }
                        j2 = j;
                    } else if (b == 6) {
                        kl4 kl4Var = ml4Var.g;
                        j3 = kl4Var.b;
                        j4 = kl4Var.c;
                    }
                    i++;
                } else {
                    Z(j2, j3, j4, ol4.k3[2], str, z);
                    return;
                }
            }
        }
    }

    public final void Z(final long j, final long j2, final long j3, ml4 ml4Var, final String str, boolean z) {
        final boolean z2;
        boolean z3;
        long j4;
        b52 b52Var = this.Y;
        p42 p42Var = b52Var.K;
        o42 o42Var = b52Var.a0;
        Locale locale = Locale.ENGLISH;
        byte b = ml4Var.d;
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
        this.E = ml4Var;
        this.y = j;
        this.F = j2;
        this.G = j3;
        v42 v42Var = this.w;
        if (v42Var != null) {
            bm.r(v42Var);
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
            o42Var.setVisibility(0);
            f();
            this.U++;
            if (p42Var.getPinnedHeader() != null) {
                p42Var.getPinnedHeader().setAlpha(0.0f);
            }
            arrayList2.clear();
            arrayList.clear();
        }
        this.T = true;
        f();
        if (!z2) {
            p1Var.run();
            o42Var.e(true, !z);
        }
        if (TextUtils.isEmpty(str)) {
            arrayList.clear();
            arrayList2.clear();
            a0(null, null, false);
            return;
        }
        final int i = 1 + this.U;
        this.U = i;
        final k5 a = k5.a(znc.t0);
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
                final a52 a52Var = a52.this;
                ArrayList arrayList5 = a52Var.O;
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
                    tLMethod_messages_search.filter = a52Var.E.e;
                    tLMethod_messages_search.peer = pk7.u1(i3).l1(j7);
                    if (j8 > 0) {
                        tLMethod_messages_search.min_date = (int) (j8 / 1000);
                    }
                    if (j9 > 0) {
                        tLMethod_messages_search.max_date = (int) (j9 / 1000);
                    }
                    if (z4 && str4.equals(a52Var.K) && !arrayList5.isEmpty()) {
                        tLMethod_messages_search.offset_id = ((fc7) o40.h(1, arrayList5)).i1();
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
                        en7.a0(i3).P0(0, str4, arrayList6, new ArrayList(), new ArrayList(), null, -1);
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
                    tLMethod_messages_searchGlobal2.filter = a52Var.E.e;
                    if (j8 > 0) {
                        tLMethod_messages_searchGlobal2.min_date = (int) (j8 / 1000);
                    }
                    if (j5 > 0) {
                        tLMethod_messages_searchGlobal2.max_date = (int) (j5 / 1000);
                    }
                    if (z4 && str4.equals(a52Var.K) && !arrayList5.isEmpty()) {
                        fc7 fc7Var = (fc7) o40.h(1, arrayList5);
                        tLMethod_messages_searchGlobal2.offset_id = fc7Var.i1();
                        tLMethod_messages_searchGlobal2.offset_rate = a52Var.H;
                        TLRPC.Peer peer = fc7Var.k.peer_id;
                        long j10 = peer.channel_id;
                        if (j10 == 0) {
                            j10 = peer.chat_id;
                            if (j10 == 0) {
                                j6 = peer.user_id;
                                tLMethod_messages_searchGlobal2.offset_peer = pk7.u1(i3).l1(j6);
                                tLMethod_messages_searchGlobal = tLMethod_messages_searchGlobal2;
                            }
                        }
                        j6 = -j10;
                        tLMethod_messages_searchGlobal2.offset_peer = pk7.u1(i3).l1(j6);
                        tLMethod_messages_searchGlobal = tLMethod_messages_searchGlobal2;
                    } else {
                        tLMethod_messages_searchGlobal2.offset_rate = 0;
                        tLMethod_messages_searchGlobal2.offset_id = 0;
                        tLMethod_messages_searchGlobal2.offset_peer = new TLRPC.TL_inputPeerEmpty();
                        tLMethod_messages_searchGlobal = tLMethod_messages_searchGlobal2;
                    }
                }
                a52Var.K = str4;
                a52Var.J = str2;
                final ArrayList arrayList7 = new ArrayList();
                ol4.J1(a52Var.K, arrayList7);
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
                                fc7 fc7Var2 = new fc7(k5Var4.a, messages_messages.messages.get(i6), false, true);
                                fc7Var2.W5(str5, true);
                                arrayList8.add(fc7Var2);
                            }
                        }
                        bm.g3(new nh1(a52.this, i5, tL_error, tLObject, k5Var4, z4, str5, arrayList8, j7, j8, arrayList4, arrayList7));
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
        bm.h3(r0, j4);
        b52Var.V.setViewType(3);
    }

    public final void a0(java.util.ArrayList r12, java.util.ArrayList r13, boolean r14) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.a52.a0(java.util.ArrayList, java.util.ArrayList, boolean):void");
    }

    @Override
    public final void f() {
        X(false);
        this.Y.l0();
    }

    @Override
    public final cj9 x(ViewGroup viewGroup, int i) {
        ec5 ec5Var;
        View view;
        k0c k0cVar = this.Y.c;
        Context context = this.r;
        if (i != 0) {
            int i2 = 2;
            if (i != 1) {
                if (i != 2) {
                    if (i != 4) {
                        view = new View(context);
                        view.setTag(-33024);
                        return j47.h(view, view, -1, -2);
                    }
                } else {
                    po4 po4Var = new po4(context, k0cVar);
                    po4Var.setViewType(3);
                    po4Var.setIsSingleCell(true);
                    ec5Var = po4Var;
                }
            }
            if (i == 1) {
                i2 = 1;
            }
            jqa jqaVar = new jqa(i2, k0cVar, context);
            jqaVar.setDrawDownloadIcon(false);
            view = jqaVar;
            return j47.h(view, view, -1, -2);
        }
        ec5Var = new ec5(context, k0cVar);
        view = ec5Var;
        return j47.h(view, view, -1, -2);
    }
}
