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
public final class f72 extends po9 {
    public nq4 H;
    public long I;
    public long J;
    public int K;
    public String M;
    public String N;
    public String O;
    public boolean W;
    public int X;
    public boolean Z;
    public final g72 b0;
    public final Context r;
    public a72 w;
    public c12 x;
    public long y;
    public ArrayList s = new ArrayList();
    public final op4 L = new op4(0, 0);
    public final ArrayList P = new ArrayList();
    public final ArrayList Q = new ArrayList();
    public final ArrayList R = new ArrayList();
    public final SparseArray S = new SparseArray();
    public final ArrayList T = new ArrayList();
    public final HashMap U = new HashMap();
    public final ArrayList V = new ArrayList();
    public final rp Y = new rp((int[]) null);
    public final o1 a0 = new o1(this, (byte) 17);

    public f72(g72 g72Var, Context context) {
        this.b0 = g72Var;
        this.r = context;
    }

    @Override
    public final String F(int i) {
        return null;
    }

    @Override
    public final void G(uo9 uo9Var, float f, int[] iArr) {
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
        h8c h8cVar = this.b0.c;
        vh5 vh5Var = (vh5) view;
        if (vh5Var == null) {
            vh5Var = new vh5(this.r, h8cVar);
            vh5Var.setBackgroundColor(l8c.u0(l8c.Y6, h8cVar) & (-218103809));
        }
        if (i != 0 && (i != 1 || !this.s.isEmpty())) {
            int i2 = i - 1;
            ArrayList arrayList = this.T;
            if (i2 < arrayList.size()) {
                vh5Var.setAlpha(1.0f);
                ArrayList arrayList2 = (ArrayList) this.U.get((String) arrayList.get(i2));
                if (arrayList2 != null) {
                    fi7 fi7Var = (fi7) arrayList2.get(0);
                    if (i2 == 0 && !this.s.isEmpty()) {
                        e0 = xo6.M0(2131749191, null);
                    } else {
                        e0 = xo6.e0(fi7Var.k.date, false);
                    }
                    vh5Var.setText(e0);
                }
            }
            return view;
        }
        vh5Var.setAlpha(0.0f);
        return vh5Var;
    }

    @Override
    public final void W(int i, int i2, vp9 vp9Var) {
        String e0;
        boolean z;
        int i3 = i2;
        int i4 = vp9Var.f;
        View view = vp9Var.a;
        if (i4 != 2 && i4 != 3) {
            HashMap hashMap = this.U;
            ArrayList arrayList = this.T;
            boolean z2 = false;
            if (i4 != 0) {
                if (i4 == 1 || i4 == 4) {
                    aya ayaVar = (aya) view;
                    if (i == 0) {
                        z62 z62Var = (z62) O(S(i3), Q(i3));
                        int i5 = z62Var.a;
                        if (i5 != 0) {
                            ayaVar.d(z62Var.b, z62Var.c, null, null, i5, false);
                        } else {
                            ayaVar.d(z62Var.b, z62Var.c, z62Var.d.toUpperCase().substring(0, Math.min(z62Var.d.length(), 4)), z62Var.e, 0, false);
                        }
                        File file = z62Var.f;
                        g72 g72Var = this.b0;
                        if (file != null) {
                            ayaVar.b(g72Var.j0.containsKey(file.toString()), !g72Var.m0);
                            return;
                        } else {
                            ayaVar.b(false, !g72Var.m0);
                            return;
                        }
                    }
                    int i6 = i - 1;
                    if (i6 != 0 || !this.s.isEmpty()) {
                        i3--;
                    }
                    ArrayList arrayList2 = (ArrayList) hashMap.get((String) arrayList.get(i6));
                    if (arrayList2 != null) {
                        fi7 fi7Var = (fi7) arrayList2.get(i3);
                        if (ayaVar.getMessage() != null && ayaVar.getMessage().i1() == fi7Var.i1()) {
                            z = true;
                        } else {
                            z = false;
                        }
                        if (i3 != arrayList2.size() - 1 || (i6 == arrayList.size() - 1 && this.W)) {
                            z2 = true;
                        }
                        ayaVar.c(fi7Var, z2);
                        ayaVar.getViewTreeObserver().addOnPreDrawListener(new e72(this, ayaVar, fi7Var, z, (byte) 0));
                        return;
                    }
                    return;
                }
                return;
            }
            int i7 = i - 1;
            ArrayList arrayList3 = (ArrayList) hashMap.get((String) arrayList.get(i7));
            if (arrayList3 != null) {
                fi7 fi7Var2 = (fi7) arrayList3.get(0);
                if (i7 == 0 && !this.s.isEmpty()) {
                    e0 = xo6.M0(2131749191, null);
                } else {
                    e0 = xo6.e0(fi7Var2.k.date, false);
                }
                ((vh5) view).setText(e0);
            }
        }
    }

    public final void Y(String str, boolean z) {
        long j;
        g72 g72Var = this.b0;
        y62 y62Var = g72Var.P;
        u62 u62Var = g72Var.N;
        c12 c12Var = this.x;
        if (c12Var != null) {
            cn.r(c12Var);
            this.x = null;
        }
        if (TextUtils.isEmpty(str)) {
            if (!this.s.isEmpty()) {
                this.s.clear();
            }
            if (u62Var.getAdapter() != y62Var) {
                u62Var.setAdapter(y62Var);
            }
            f();
        } else {
            c12 c12Var2 = new c12(this, str, (byte) 15);
            this.x = c12Var2;
            cn.h3(c12Var2, 300L);
        }
        if (!g72Var.o0 && y62Var.f.isEmpty()) {
            int i = 0;
            long j2 = 0;
            long j3 = 0;
            long j4 = 0;
            while (true) {
                ArrayList arrayList = this.V;
                if (i < arrayList.size()) {
                    nq4 nq4Var = (nq4) arrayList.get(i);
                    byte b = nq4Var.d;
                    if (b == 4) {
                        TLObject tLObject = nq4Var.f;
                        if (tLObject instanceof TLRPC.User) {
                            j = ((TLRPC.User) tLObject).id;
                        } else if (tLObject instanceof TLRPC.Chat) {
                            j = -((TLRPC.Chat) tLObject).id;
                        }
                        j2 = j;
                    } else if (b == 6) {
                        lq4 lq4Var = nq4Var.g;
                        j3 = lq4Var.b;
                        j4 = lq4Var.c;
                    }
                    i++;
                } else {
                    Z(j2, j3, j4, pq4.n3[2], str, z);
                    return;
                }
            }
        }
    }

    public final void Z(final long j, final long j2, final long j3, nq4 nq4Var, final String str, boolean z) {
        final boolean z2;
        boolean z3;
        long j4;
        g72 g72Var = this.b0;
        u62 u62Var = g72Var.N;
        t62 t62Var = g72Var.d0;
        Locale locale = Locale.ENGLISH;
        byte b = nq4Var.d;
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
        this.H = nq4Var;
        this.y = j;
        this.I = j2;
        this.J = j3;
        a72 a72Var = this.w;
        if (a72Var != null) {
            cn.r(a72Var);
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
            t62Var.setVisibility(0);
            f();
            this.X++;
            if (u62Var.getPinnedHeader() != null) {
                u62Var.getPinnedHeader().setAlpha(0.0f);
            }
            arrayList2.clear();
            arrayList.clear();
        }
        this.W = true;
        f();
        if (!z2) {
            o1Var.run();
            t62Var.e(true, !z);
        }
        if (TextUtils.isEmpty(str)) {
            arrayList.clear();
            arrayList2.clear();
            a0(null, null, false);
            return;
        }
        final int i = 1 + this.X;
        this.X = i;
        final k5 a = k5.a(hwc.w0);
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
                final f72 f72Var = f72.this;
                ArrayList arrayList5 = f72Var.R;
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
                    tLMethod_messages_search.filter = f72Var.H.e;
                    tLMethod_messages_search.peer = pq7.v1(i3).m1(j7);
                    if (j8 > 0) {
                        tLMethod_messages_search.min_date = (int) (j8 / 1000);
                    }
                    if (j9 > 0) {
                        tLMethod_messages_search.max_date = (int) (j9 / 1000);
                    }
                    if (z4 && str4.equals(f72Var.N) && !arrayList5.isEmpty()) {
                        tLMethod_messages_search.offset_id = ((fi7) y50.g(1, arrayList5)).i1();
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
                        et7.a0(i3).P0(0, str4, arrayList6, new ArrayList(), new ArrayList(), null, -1);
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
                    tLMethod_messages_searchGlobal2.filter = f72Var.H.e;
                    if (j8 > 0) {
                        tLMethod_messages_searchGlobal2.min_date = (int) (j8 / 1000);
                    }
                    if (j5 > 0) {
                        tLMethod_messages_searchGlobal2.max_date = (int) (j5 / 1000);
                    }
                    if (z4 && str4.equals(f72Var.N) && !arrayList5.isEmpty()) {
                        fi7 fi7Var = (fi7) y50.g(1, arrayList5);
                        tLMethod_messages_searchGlobal2.offset_id = fi7Var.i1();
                        tLMethod_messages_searchGlobal2.offset_rate = f72Var.K;
                        TLRPC.Peer peer = fi7Var.k.peer_id;
                        long j10 = peer.channel_id;
                        if (j10 == 0) {
                            j10 = peer.chat_id;
                            if (j10 == 0) {
                                j6 = peer.user_id;
                                tLMethod_messages_searchGlobal2.offset_peer = pq7.v1(i3).m1(j6);
                                tLMethod_messages_searchGlobal = tLMethod_messages_searchGlobal2;
                            }
                        }
                        j6 = -j10;
                        tLMethod_messages_searchGlobal2.offset_peer = pq7.v1(i3).m1(j6);
                        tLMethod_messages_searchGlobal = tLMethod_messages_searchGlobal2;
                    } else {
                        tLMethod_messages_searchGlobal2.offset_rate = 0;
                        tLMethod_messages_searchGlobal2.offset_id = 0;
                        tLMethod_messages_searchGlobal2.offset_peer = new TLRPC.TL_inputPeerEmpty();
                        tLMethod_messages_searchGlobal = tLMethod_messages_searchGlobal2;
                    }
                }
                f72Var.N = str4;
                f72Var.M = str2;
                final ArrayList arrayList7 = new ArrayList();
                pq4.J1(f72Var.N, arrayList7);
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
                                fi7 fi7Var2 = new fi7(k5Var4.a, messages_messages.messages.get(i6), false, true);
                                fi7Var2.Y5(str5, true);
                                arrayList8.add(fi7Var2);
                            }
                        }
                        cn.g3(new ij1(f72.this, i5, tL_error, tLObject, k5Var4, z4, str5, arrayList8, j7, j8, arrayList4, arrayList7));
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
        g72Var.b0.setViewType(3);
    }

    public final void a0(java.util.ArrayList r12, java.util.ArrayList r13, boolean r14) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.f72.a0(java.util.ArrayList, java.util.ArrayList, boolean):void");
    }

    @Override
    public final void f() {
        X(false);
        this.b0.l0();
    }

    @Override
    public final vp9 x(ViewGroup viewGroup, int i) {
        vh5 vh5Var;
        View view;
        h8c h8cVar = this.b0.c;
        Context context = this.r;
        if (i != 0) {
            int i2 = 2;
            if (i != 1) {
                if (i != 2) {
                    if (i != 4) {
                        view = new View(context);
                        view.setTag(-33024);
                        return yz6.g(view, view, -1, -2);
                    }
                } else {
                    pt4 pt4Var = new pt4(context, h8cVar);
                    pt4Var.setViewType(3);
                    pt4Var.setIsSingleCell(true);
                    vh5Var = pt4Var;
                }
            }
            if (i == 1) {
                i2 = 1;
            }
            aya ayaVar = new aya(i2, h8cVar, context);
            ayaVar.setDrawDownloadIcon(false);
            view = ayaVar;
            return yz6.g(view, view, -1, -2);
        }
        vh5Var = new vh5(context, h8cVar);
        view = vh5Var;
        return yz6.g(view, view, -1, -2);
    }
}
