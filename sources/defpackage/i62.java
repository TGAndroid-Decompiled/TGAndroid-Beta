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
public final class i62 extends wm9 {
    public hp4 H;
    public long I;
    public long J;
    public int K;
    public String M;
    public String N;
    public String O;
    public boolean W;
    public int X;
    public boolean Z;
    public final j62 b0;
    public final Context r;
    public d62 w;
    public e02 x;
    public long y;
    public ArrayList s = new ArrayList();
    public final ho4 L = new ho4(0, 0);
    public final ArrayList P = new ArrayList();
    public final ArrayList Q = new ArrayList();
    public final ArrayList R = new ArrayList();
    public final SparseArray S = new SparseArray();
    public final ArrayList T = new ArrayList();
    public final HashMap U = new HashMap();
    public final ArrayList V = new ArrayList();
    public final ro Y = new ro((int[]) null);
    public final o1 a0 = new o1(this, (byte) 17);

    public i62(j62 j62Var, Context context) {
        this.b0 = j62Var;
        this.r = context;
    }

    @Override
    public final String F(int i) {
        return null;
    }

    @Override
    public final void G(bn9 bn9Var, float f, int[] iArr) {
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
        f6c f6cVar = this.b0.c;
        og5 og5Var = (og5) view;
        if (og5Var == null) {
            og5Var = new og5(this.r, f6cVar);
            og5Var.setBackgroundColor(j6c.u0(j6c.Y6, f6cVar) & (-218103809));
        }
        if (i != 0 && (i != 1 || !this.s.isEmpty())) {
            int i2 = i - 1;
            ArrayList arrayList = this.T;
            if (i2 < arrayList.size()) {
                og5Var.setAlpha(1.0f);
                ArrayList arrayList2 = (ArrayList) this.U.get((String) arrayList.get(i2));
                if (arrayList2 != null) {
                    ug7 ug7Var = (ug7) arrayList2.get(0);
                    if (i2 == 0 && !this.s.isEmpty()) {
                        e0 = on6.M0(2131749237, null);
                    } else {
                        e0 = on6.e0(ug7Var.k.date, false);
                    }
                    og5Var.setText(e0);
                }
            }
            return view;
        }
        og5Var.setAlpha(0.0f);
        return og5Var;
    }

    @Override
    public final void W(int i, int i2, co9 co9Var) {
        String e0;
        boolean z;
        int i3 = i2;
        int i4 = co9Var.f;
        View view = co9Var.a;
        if (i4 != 2 && i4 != 3) {
            HashMap hashMap = this.U;
            ArrayList arrayList = this.T;
            boolean z2 = false;
            if (i4 != 0) {
                if (i4 == 1 || i4 == 4) {
                    jwa jwaVar = (jwa) view;
                    if (i == 0) {
                        c62 c62Var = (c62) O(S(i3), Q(i3));
                        int i5 = c62Var.a;
                        if (i5 != 0) {
                            jwaVar.d(c62Var.b, c62Var.c, null, null, i5, false);
                        } else {
                            jwaVar.d(c62Var.b, c62Var.c, c62Var.d.toUpperCase().substring(0, Math.min(c62Var.d.length(), 4)), c62Var.e, 0, false);
                        }
                        File file = c62Var.f;
                        j62 j62Var = this.b0;
                        if (file != null) {
                            jwaVar.b(j62Var.j0.containsKey(file.toString()), !j62Var.m0);
                            return;
                        } else {
                            jwaVar.b(false, !j62Var.m0);
                            return;
                        }
                    }
                    int i6 = i - 1;
                    if (i6 != 0 || !this.s.isEmpty()) {
                        i3--;
                    }
                    ArrayList arrayList2 = (ArrayList) hashMap.get((String) arrayList.get(i6));
                    if (arrayList2 != null) {
                        ug7 ug7Var = (ug7) arrayList2.get(i3);
                        if (jwaVar.getMessage() != null && jwaVar.getMessage().f1() == ug7Var.f1()) {
                            z = true;
                        } else {
                            z = false;
                        }
                        if (i3 != arrayList2.size() - 1 || (i6 == arrayList.size() - 1 && this.W)) {
                            z2 = true;
                        }
                        jwaVar.c(ug7Var, z2);
                        jwaVar.getViewTreeObserver().addOnPreDrawListener(new h62(this, jwaVar, ug7Var, z, (byte) 0));
                        return;
                    }
                    return;
                }
                return;
            }
            int i7 = i - 1;
            ArrayList arrayList3 = (ArrayList) hashMap.get((String) arrayList.get(i7));
            if (arrayList3 != null) {
                ug7 ug7Var2 = (ug7) arrayList3.get(0);
                if (i7 == 0 && !this.s.isEmpty()) {
                    e0 = on6.M0(2131749237, null);
                } else {
                    e0 = on6.e0(ug7Var2.k.date, false);
                }
                ((og5) view).setText(e0);
            }
        }
    }

    public final void Y(String str, boolean z) {
        long j;
        j62 j62Var = this.b0;
        b62 b62Var = j62Var.P;
        x52 x52Var = j62Var.N;
        e02 e02Var = this.x;
        if (e02Var != null) {
            cm.r(e02Var);
            this.x = null;
        }
        if (TextUtils.isEmpty(str)) {
            if (!this.s.isEmpty()) {
                this.s.clear();
            }
            if (x52Var.getAdapter() != b62Var) {
                x52Var.setAdapter(b62Var);
            }
            f();
        } else {
            e02 e02Var2 = new e02(this, str, (byte) 14);
            this.x = e02Var2;
            cm.g3(e02Var2, 300L);
        }
        if (!j62Var.o0 && b62Var.f.isEmpty()) {
            int i = 0;
            long j2 = 0;
            long j3 = 0;
            long j4 = 0;
            while (true) {
                ArrayList arrayList = this.V;
                if (i < arrayList.size()) {
                    hp4 hp4Var = (hp4) arrayList.get(i);
                    byte b = hp4Var.d;
                    if (b == 4) {
                        TLObject tLObject = hp4Var.f;
                        if (tLObject instanceof TLRPC.User) {
                            j = ((TLRPC.User) tLObject).id;
                        } else if (tLObject instanceof TLRPC.Chat) {
                            j = -((TLRPC.Chat) tLObject).id;
                        }
                        j2 = j;
                    } else if (b == 6) {
                        fp4 fp4Var = hp4Var.g;
                        j3 = fp4Var.b;
                        j4 = fp4Var.c;
                    }
                    i++;
                } else {
                    Z(j2, j3, j4, jp4.o3[2], str, z);
                    return;
                }
            }
        }
    }

    public final void Z(final long j, final long j2, final long j3, hp4 hp4Var, final String str, boolean z) {
        final boolean z2;
        boolean z3;
        long j4;
        j62 j62Var = this.b0;
        x52 x52Var = j62Var.N;
        w52 w52Var = j62Var.d0;
        Locale locale = Locale.ENGLISH;
        byte b = hp4Var.d;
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
        this.H = hp4Var;
        this.y = j;
        this.I = j2;
        this.J = j3;
        d62 d62Var = this.w;
        if (d62Var != null) {
            cm.r(d62Var);
        }
        o1 o1Var = this.a0;
        cm.r(o1Var);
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
            w52Var.setVisibility(0);
            f();
            this.X++;
            if (x52Var.getPinnedHeader() != null) {
                x52Var.getPinnedHeader().setAlpha(0.0f);
            }
            arrayList2.clear();
            arrayList.clear();
        }
        this.W = true;
        f();
        if (!z2) {
            o1Var.run();
            w52Var.e(true, !z);
        }
        if (TextUtils.isEmpty(str)) {
            arrayList.clear();
            arrayList2.clear();
            a0(null, null, false);
            return;
        }
        final int i = 1 + this.X;
        this.X = i;
        final k5 a = k5.a(ztc.w0);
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
                final i62 i62Var = i62.this;
                ArrayList arrayList5 = i62Var.R;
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
                    tL_messages_search.filter = i62Var.H.e;
                    tL_messages_search.peer = ep7.s1(i3).j1(j7);
                    if (j8 > 0) {
                        tL_messages_search.min_date = (int) (j8 / 1000);
                    }
                    if (j9 > 0) {
                        tL_messages_search.max_date = (int) (j9 / 1000);
                    }
                    if (z4 && str4.equals(i62Var.N) && !arrayList5.isEmpty()) {
                        tL_messages_search.offset_id = ((ug7) y40.g(1, arrayList5)).f1();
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
                        sr7.a0(i3).P0(0, str4, arrayList6, new ArrayList(), new ArrayList(), null, -1);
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
                    tL_messages_searchGlobal2.filter = i62Var.H.e;
                    if (j8 > 0) {
                        tL_messages_searchGlobal2.min_date = (int) (j8 / 1000);
                    }
                    if (j5 > 0) {
                        tL_messages_searchGlobal2.max_date = (int) (j5 / 1000);
                    }
                    if (z4 && str4.equals(i62Var.N) && !arrayList5.isEmpty()) {
                        ug7 ug7Var = (ug7) y40.g(1, arrayList5);
                        tL_messages_searchGlobal2.offset_id = ug7Var.f1();
                        tL_messages_searchGlobal2.offset_rate = i62Var.K;
                        TLRPC.Peer peer = ug7Var.k.peer_id;
                        long j10 = peer.channel_id;
                        if (j10 == 0) {
                            j10 = peer.chat_id;
                            if (j10 == 0) {
                                j6 = peer.user_id;
                                tL_messages_searchGlobal2.offset_peer = ep7.s1(i3).j1(j6);
                                tL_messages_searchGlobal = tL_messages_searchGlobal2;
                            }
                        }
                        j6 = -j10;
                        tL_messages_searchGlobal2.offset_peer = ep7.s1(i3).j1(j6);
                        tL_messages_searchGlobal = tL_messages_searchGlobal2;
                    } else {
                        tL_messages_searchGlobal2.offset_rate = 0;
                        tL_messages_searchGlobal2.offset_id = 0;
                        tL_messages_searchGlobal2.offset_peer = new TLRPC.TL_inputPeerEmpty();
                        tL_messages_searchGlobal = tL_messages_searchGlobal2;
                    }
                }
                i62Var.N = str4;
                i62Var.M = str2;
                final ArrayList arrayList7 = new ArrayList();
                jp4.I1(i62Var.N, arrayList7);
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
                                ug7 ug7Var2 = new ug7(k5Var4.a, messages_messages.messages.get(i6), false, true);
                                ug7Var2.R5(str5, true);
                                arrayList8.add(ug7Var2);
                            }
                        }
                        cm.f3(new ki1(i62.this, i5, tL_error, tLObject, k5Var4, z4, str5, arrayList8, j7, j8, arrayList4, arrayList7));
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
        cm.g3(r0, j4);
        j62Var.b0.setViewType(3);
    }

    public final void a0(java.util.ArrayList r12, java.util.ArrayList r13, boolean r14) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.i62.a0(java.util.ArrayList, java.util.ArrayList, boolean):void");
    }

    @Override
    public final void f() {
        X(false);
        this.b0.l0();
    }

    @Override
    public final co9 x(ViewGroup viewGroup, int i) {
        og5 og5Var;
        View view;
        f6c f6cVar = this.b0.c;
        Context context = this.r;
        if (i != 0) {
            int i2 = 2;
            if (i != 1) {
                if (i != 2) {
                    if (i != 4) {
                        view = new View(context);
                        view.setTag(-33024);
                        return ny6.g(view, view, -1, -2);
                    }
                } else {
                    js4 js4Var = new js4(context, f6cVar);
                    js4Var.setViewType(3);
                    js4Var.setIsSingleCell(true);
                    og5Var = js4Var;
                }
            }
            if (i == 1) {
                i2 = 1;
            }
            jwa jwaVar = new jwa(i2, f6cVar, context);
            jwaVar.setDrawDownloadIcon(false);
            view = jwaVar;
            return ny6.g(view, view, -1, -2);
        }
        og5Var = new og5(context, f6cVar);
        view = og5Var;
        return ny6.g(view, view, -1, -2);
    }
}
