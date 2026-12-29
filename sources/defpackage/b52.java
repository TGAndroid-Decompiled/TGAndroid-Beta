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
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public final class b52 extends xg9 {
    public lm4 H;
    public long I;
    public long J;
    public int K;
    public String M;
    public String N;
    public String O;
    public boolean W;
    public int X;
    public boolean Z;
    public final c52 b0;
    public final Context r;
    public w42 w;
    public bz1 x;
    public long y;
    public ArrayList s = new ArrayList();
    public final ol4 L = new ol4(0, 0);
    public final ArrayList P = new ArrayList();
    public final ArrayList Q = new ArrayList();
    public final ArrayList R = new ArrayList();
    public final SparseArray S = new SparseArray();
    public final ArrayList T = new ArrayList();
    public final HashMap U = new HashMap();
    public final ArrayList V = new ArrayList();
    public final cp Y = new cp((int[]) null);
    public final o1 a0 = new o1(this, (byte) 18);

    public b52(c52 c52Var, Context context) {
        this.b0 = c52Var;
        this.r = context;
    }

    @Override
    public final String F(int i) {
        return null;
    }

    @Override
    public final void G(ch9 ch9Var, float f, int[] iArr) {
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
        ule uleVar = this.b0.c;
        kd5 kd5Var = (kd5) view;
        if (kd5Var == null) {
            kd5Var = new kd5(this.r, uleVar);
            kd5Var.setBackgroundColor(yle.u0(yle.Y6, uleVar) & (-218103809));
        }
        if (i != 0 && (i != 1 || !this.s.isEmpty())) {
            int i2 = i - 1;
            ArrayList arrayList = this.T;
            if (i2 < arrayList.size()) {
                kd5Var.setAlpha(1.0f);
                ArrayList arrayList2 = (ArrayList) this.U.get((String) arrayList.get(i2));
                if (arrayList2 != null) {
                    dc7 dc7Var = (dc7) arrayList2.get(0);
                    if (i2 == 0 && !this.s.isEmpty()) {
                        e0 = fj6.M0(2131749194, null);
                    } else {
                        e0 = fj6.e0(dc7Var.k.date, false);
                    }
                    kd5Var.setText(e0);
                }
            }
            return view;
        }
        kd5Var.setAlpha(0.0f);
        return kd5Var;
    }

    @Override
    public final void W(int i, int i2, ci9 ci9Var) {
        String e0;
        boolean z;
        int i3 = i2;
        int i4 = ci9Var.f;
        View view = ci9Var.a;
        if (i4 != 2 && i4 != 3) {
            HashMap hashMap = this.U;
            ArrayList arrayList = this.T;
            boolean z2 = false;
            if (i4 != 0) {
                if (i4 == 1 || i4 == 4) {
                    cpa cpaVar = (cpa) view;
                    if (i == 0) {
                        v42 v42Var = (v42) O(S(i3), Q(i3));
                        int i5 = v42Var.a;
                        if (i5 != 0) {
                            cpaVar.d(v42Var.b, v42Var.c, null, null, i5, false);
                        } else {
                            cpaVar.d(v42Var.b, v42Var.c, v42Var.d.toUpperCase().substring(0, Math.min(v42Var.d.length(), 4)), v42Var.e, 0, false);
                        }
                        File file = v42Var.f;
                        c52 c52Var = this.b0;
                        if (file != null) {
                            cpaVar.b(c52Var.j0.containsKey(file.toString()), !c52Var.m0);
                            return;
                        } else {
                            cpaVar.b(false, !c52Var.m0);
                            return;
                        }
                    }
                    int i6 = i - 1;
                    if (i6 != 0 || !this.s.isEmpty()) {
                        i3--;
                    }
                    ArrayList arrayList2 = (ArrayList) hashMap.get((String) arrayList.get(i6));
                    if (arrayList2 != null) {
                        dc7 dc7Var = (dc7) arrayList2.get(i3);
                        if (cpaVar.getMessage() != null && cpaVar.getMessage().j1() == dc7Var.j1()) {
                            z = true;
                        } else {
                            z = false;
                        }
                        if (i3 != arrayList2.size() - 1 || (i6 == arrayList.size() - 1 && this.W)) {
                            z2 = true;
                        }
                        cpaVar.c(dc7Var, z2);
                        cpaVar.getViewTreeObserver().addOnPreDrawListener(new a52(this, cpaVar, dc7Var, z, (byte) 0));
                        return;
                    }
                    return;
                }
                return;
            }
            int i7 = i - 1;
            ArrayList arrayList3 = (ArrayList) hashMap.get((String) arrayList.get(i7));
            if (arrayList3 != null) {
                dc7 dc7Var2 = (dc7) arrayList3.get(0);
                if (i7 == 0 && !this.s.isEmpty()) {
                    e0 = fj6.M0(2131749194, null);
                } else {
                    e0 = fj6.e0(dc7Var2.k.date, false);
                }
                ((kd5) view).setText(e0);
            }
        }
    }

    public final void Y(String str, boolean z) {
        long j;
        c52 c52Var = this.b0;
        u42 u42Var = c52Var.P;
        q42 q42Var = c52Var.N;
        bz1 bz1Var = this.x;
        if (bz1Var != null) {
            nm.r(bz1Var);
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
            bz1 bz1Var2 = new bz1(this, str, (byte) 15);
            this.x = bz1Var2;
            nm.i3(bz1Var2, 300L);
        }
        if (!c52Var.o0 && u42Var.f.isEmpty()) {
            int i = 0;
            long j2 = 0;
            long j3 = 0;
            long j4 = 0;
            while (true) {
                ArrayList arrayList = this.V;
                if (i < arrayList.size()) {
                    lm4 lm4Var = (lm4) arrayList.get(i);
                    byte b = lm4Var.d;
                    if (b == 4) {
                        TLObject tLObject = lm4Var.f;
                        if (tLObject instanceof k2d) {
                            j = ((k2d) tLObject).id;
                        } else if (tLObject instanceof bxb) {
                            j = -((bxb) tLObject).id;
                        }
                        j2 = j;
                    } else if (b == 6) {
                        jm4 jm4Var = lm4Var.g;
                        j3 = jm4Var.b;
                        j4 = jm4Var.c;
                    }
                    i++;
                } else {
                    Z(j2, j3, j4, nm4.n3[2], str, z);
                    return;
                }
            }
        }
    }

    public final void Z(final long j, final long j2, final long j3, lm4 lm4Var, final String str, boolean z) {
        final boolean z2;
        boolean z3;
        long j4;
        c52 c52Var = this.b0;
        q42 q42Var = c52Var.N;
        p42 p42Var = c52Var.d0;
        Locale locale = Locale.ENGLISH;
        byte b = lm4Var.d;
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
        this.H = lm4Var;
        this.y = j;
        this.I = j2;
        this.J = j3;
        w42 w42Var = this.w;
        if (w42Var != null) {
            nm.r(w42Var);
        }
        o1 o1Var = this.a0;
        nm.r(o1Var);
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
            p42Var.setVisibility(0);
            f();
            this.X++;
            if (q42Var.getPinnedHeader() != null) {
                q42Var.getPinnedHeader().setAlpha(0.0f);
            }
            arrayList2.clear();
            arrayList.clear();
        }
        this.W = true;
        f();
        if (!z2) {
            o1Var.run();
            p42Var.e(true, !z);
        }
        if (TextUtils.isEmpty(str)) {
            arrayList.clear();
            arrayList2.clear();
            a0(null, null, false);
            return;
        }
        final int i = 1 + this.X;
        this.X = i;
        final j5 a = j5.a(t9f.w0);
        ?? r0 = new Runnable() {
            @Override
            public final void run() {
                j5 j5Var;
                int i2;
                long j5;
                final ArrayList arrayList4;
                long j6;
                k5e k5eVar;
                j5 j5Var2 = a;
                int i3 = j5Var2.a;
                final b52 b52Var = b52.this;
                ArrayList arrayList5 = b52Var.R;
                final long j7 = j;
                int i4 = (j7 > 0L ? 1 : (j7 == 0L ? 0 : -1));
                final String str4 = str;
                final long j8 = j2;
                long j9 = j3;
                final boolean z4 = z2;
                if (i4 != 0) {
                    k5e k5eVar2 = new k5e();
                    k5eVar2.q = str4;
                    k5eVar2.limit = 20;
                    k5eVar2.filter = b52Var.H.e;
                    k5eVar2.peer = mk7.w1(i3).n1(j7);
                    if (j8 > 0) {
                        k5eVar2.min_date = (int) (j8 / 1000);
                    }
                    if (j9 > 0) {
                        k5eVar2.max_date = (int) (j9 / 1000);
                    }
                    if (z4 && str4.equals(b52Var.N) && !arrayList5.isEmpty()) {
                        k5eVar2.offset_id = ((dc7) h50.g(1, arrayList5)).j1();
                    } else {
                        k5eVar2.offset_id = 0;
                    }
                    j5Var = j5Var2;
                    arrayList4 = null;
                    k5eVar = k5eVar2;
                } else {
                    if (!TextUtils.isEmpty(str4)) {
                        ArrayList arrayList6 = new ArrayList();
                        j5 = j9;
                        j5Var = j5Var2;
                        i2 = 20;
                        cn7.c0(i3).R0(0, str4, arrayList6, new ArrayList(), new ArrayList(), null, -1);
                        arrayList4 = arrayList6;
                    } else {
                        j5Var = j5Var2;
                        i2 = 20;
                        j5 = j9;
                        arrayList4 = null;
                    }
                    ?? tLMethod = new TLMethod();
                    tLMethod.limit = i2;
                    tLMethod.q = str4;
                    tLMethod.filter = b52Var.H.e;
                    if (j8 > 0) {
                        tLMethod.min_date = (int) (j8 / 1000);
                    }
                    if (j5 > 0) {
                        tLMethod.max_date = (int) (j5 / 1000);
                    }
                    if (z4 && str4.equals(b52Var.N) && !arrayList5.isEmpty()) {
                        dc7 dc7Var = (dc7) h50.g(1, arrayList5);
                        tLMethod.offset_id = dc7Var.j1();
                        tLMethod.offset_rate = b52Var.K;
                        ukc ukcVar = dc7Var.k.peer_id;
                        long j10 = ukcVar.channel_id;
                        if (j10 == 0) {
                            j10 = ukcVar.chat_id;
                            if (j10 == 0) {
                                j6 = ukcVar.user_id;
                                tLMethod.offset_peer = mk7.w1(i3).n1(j6);
                                k5eVar = tLMethod;
                            }
                        }
                        j6 = -j10;
                        tLMethod.offset_peer = mk7.w1(i3).n1(j6);
                        k5eVar = tLMethod;
                    } else {
                        tLMethod.offset_rate = 0;
                        tLMethod.offset_id = 0;
                        tLMethod.offset_peer = new TLObject();
                        k5eVar = tLMethod;
                    }
                }
                b52Var.N = str4;
                b52Var.M = str2;
                final ArrayList arrayList7 = new ArrayList();
                nm4.K1(b52Var.N, arrayList7);
                ConnectionsManager connectionsManager = ConnectionsManager.getInstance(i3);
                final int i5 = i;
                final j5 j5Var3 = j5Var;
                connectionsManager.sendRequest(k5eVar, new RequestDelegate() {
                    @Override
                    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
                        ArrayList arrayList8 = new ArrayList();
                        j5 j5Var4 = j5Var3;
                        String str5 = str4;
                        if (tL_error == null) {
                            ifd ifdVar = (ifd) tLObject;
                            int size = ifdVar.messages.size();
                            for (int i6 = 0; i6 < size; i6++) {
                                dc7 dc7Var2 = new dc7(j5Var4.a, ifdVar.messages.get(i6), false, true);
                                dc7Var2.a6(str5, true);
                                arrayList8.add(dc7Var2);
                            }
                        }
                        nm.h3(new ph1(b52.this, i5, tL_error, tLObject, j5Var4, z4, str5, arrayList8, j7, j8, arrayList4, arrayList7));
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
        nm.i3(r0, j4);
        c52Var.b0.setViewType(3);
    }

    public final void a0(java.util.ArrayList r12, java.util.ArrayList r13, boolean r14) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.b52.a0(java.util.ArrayList, java.util.ArrayList, boolean):void");
    }

    @Override
    public final void f() {
        X(false);
        this.b0.m0();
    }

    @Override
    public final ci9 x(ViewGroup viewGroup, int i) {
        kd5 kd5Var;
        View view;
        ule uleVar = this.b0.c;
        Context context = this.r;
        if (i != 0) {
            int i2 = 2;
            if (i != 1) {
                if (i != 2) {
                    if (i != 4) {
                        view = new View(context);
                        view.setTag(-33024);
                        return zt6.i(view, view, -1, -2);
                    }
                } else {
                    lp4 lp4Var = new lp4(context, uleVar);
                    lp4Var.setViewType(3);
                    lp4Var.setIsSingleCell(true);
                    kd5Var = lp4Var;
                }
            }
            if (i == 1) {
                i2 = 1;
            }
            cpa cpaVar = new cpa(i2, uleVar, context);
            cpaVar.setDrawDownloadIcon(false);
            view = cpaVar;
            return zt6.i(view, view, -1, -2);
        }
        kd5Var = new kd5(context, uleVar);
        view = kd5Var;
        return zt6.i(view, view, -1, -2);
    }
}
