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
public final class a52 extends ff9 {
    public km4 H;
    public long I;
    public long J;
    public int K;
    public String M;
    public String N;
    public String O;
    public boolean W;
    public int X;
    public boolean Z;
    public final b52 b0;
    public final Context r;
    public v42 w;
    public az1 x;
    public long y;
    public ArrayList s = new ArrayList();
    public final nl4 L = new nl4(0, 0);
    public final ArrayList P = new ArrayList();
    public final ArrayList Q = new ArrayList();
    public final ArrayList R = new ArrayList();
    public final SparseArray S = new SparseArray();
    public final ArrayList T = new ArrayList();
    public final HashMap U = new HashMap();
    public final ArrayList V = new ArrayList();
    public final cp Y = new cp((int[]) null);
    public final o1 a0 = new o1(this, (byte) 18);

    public a52(b52 b52Var, Context context) {
        this.b0 = b52Var;
        this.r = context;
    }

    @Override
    public final String F(int i) {
        return null;
    }

    @Override
    public final void G(kf9 kf9Var, float f, int[] iArr) {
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
        wie wieVar = this.b0.c;
        id5 id5Var = (id5) view;
        if (id5Var == null) {
            id5Var = new id5(this.r, wieVar);
            id5Var.setBackgroundColor(aje.u0(aje.Y6, wieVar) & (-218103809));
        }
        if (i != 0 && (i != 1 || !this.s.isEmpty())) {
            int i2 = i - 1;
            ArrayList arrayList = this.T;
            if (i2 < arrayList.size()) {
                id5Var.setAlpha(1.0f);
                ArrayList arrayList2 = (ArrayList) this.U.get((String) arrayList.get(i2));
                if (arrayList2 != null) {
                    xa7 xa7Var = (xa7) arrayList2.get(0);
                    if (i2 == 0 && !this.s.isEmpty()) {
                        e0 = ki6.M0(2131749194, null);
                    } else {
                        e0 = ki6.e0(xa7Var.k.date, false);
                    }
                    id5Var.setText(e0);
                }
            }
            return view;
        }
        id5Var.setAlpha(0.0f);
        return id5Var;
    }

    @Override
    public final void W(int i, int i2, kg9 kg9Var) {
        String e0;
        boolean z;
        int i3 = i2;
        int i4 = kg9Var.f;
        View view = kg9Var.a;
        if (i4 != 2 && i4 != 3) {
            HashMap hashMap = this.U;
            ArrayList arrayList = this.T;
            boolean z2 = false;
            if (i4 != 0) {
                if (i4 == 1 || i4 == 4) {
                    hna hnaVar = (hna) view;
                    if (i == 0) {
                        u42 u42Var = (u42) O(S(i3), Q(i3));
                        int i5 = u42Var.a;
                        if (i5 != 0) {
                            hnaVar.d(u42Var.b, u42Var.c, null, null, i5, false);
                        } else {
                            hnaVar.d(u42Var.b, u42Var.c, u42Var.d.toUpperCase().substring(0, Math.min(u42Var.d.length(), 4)), u42Var.e, 0, false);
                        }
                        File file = u42Var.f;
                        b52 b52Var = this.b0;
                        if (file != null) {
                            hnaVar.b(b52Var.j0.containsKey(file.toString()), !b52Var.m0);
                            return;
                        } else {
                            hnaVar.b(false, !b52Var.m0);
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
                        if (hnaVar.getMessage() != null && hnaVar.getMessage().j1() == xa7Var.j1()) {
                            z = true;
                        } else {
                            z = false;
                        }
                        if (i3 != arrayList2.size() - 1 || (i6 == arrayList.size() - 1 && this.W)) {
                            z2 = true;
                        }
                        hnaVar.c(xa7Var, z2);
                        hnaVar.getViewTreeObserver().addOnPreDrawListener(new z42(this, hnaVar, xa7Var, z, (byte) 0));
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
                    e0 = ki6.M0(2131749194, null);
                } else {
                    e0 = ki6.e0(xa7Var2.k.date, false);
                }
                ((id5) view).setText(e0);
            }
        }
    }

    public final void Y(String str, boolean z) {
        long j;
        b52 b52Var = this.b0;
        t42 t42Var = b52Var.P;
        p42 p42Var = b52Var.N;
        az1 az1Var = this.x;
        if (az1Var != null) {
            nm.r(az1Var);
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
            az1 az1Var2 = new az1(this, str, (byte) 15);
            this.x = az1Var2;
            nm.i3(az1Var2, 300L);
        }
        if (!b52Var.o0 && t42Var.f.isEmpty()) {
            int i = 0;
            long j2 = 0;
            long j3 = 0;
            long j4 = 0;
            while (true) {
                ArrayList arrayList = this.V;
                if (i < arrayList.size()) {
                    km4 km4Var = (km4) arrayList.get(i);
                    byte b = km4Var.d;
                    if (b == 4) {
                        TLObject tLObject = km4Var.f;
                        if (tLObject instanceof qzc) {
                            j = ((qzc) tLObject).id;
                        } else if (tLObject instanceof tub) {
                            j = -((tub) tLObject).id;
                        }
                        j2 = j;
                    } else if (b == 6) {
                        im4 im4Var = km4Var.g;
                        j3 = im4Var.b;
                        j4 = im4Var.c;
                    }
                    i++;
                } else {
                    Z(j2, j3, j4, mm4.n3[2], str, z);
                    return;
                }
            }
        }
    }

    public final void Z(final long j, final long j2, final long j3, km4 km4Var, final String str, boolean z) {
        final boolean z2;
        boolean z3;
        long j4;
        b52 b52Var = this.b0;
        p42 p42Var = b52Var.N;
        o42 o42Var = b52Var.d0;
        Locale locale = Locale.ENGLISH;
        byte b = km4Var.d;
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
        this.H = km4Var;
        this.y = j;
        this.I = j2;
        this.J = j3;
        v42 v42Var = this.w;
        if (v42Var != null) {
            nm.r(v42Var);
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
            o42Var.setVisibility(0);
            f();
            this.X++;
            if (p42Var.getPinnedHeader() != null) {
                p42Var.getPinnedHeader().setAlpha(0.0f);
            }
            arrayList2.clear();
            arrayList.clear();
        }
        this.W = true;
        f();
        if (!z2) {
            o1Var.run();
            o42Var.e(true, !z);
        }
        if (TextUtils.isEmpty(str)) {
            arrayList.clear();
            arrayList2.clear();
            a0(null, null, false);
            return;
        }
        final int i = 1 + this.X;
        this.X = i;
        final j5 a = j5.a(b6f.w0);
        ?? r0 = new Runnable() {
            @Override
            public final void run() {
                j5 j5Var;
                int i2;
                long j5;
                final ArrayList arrayList4;
                long j6;
                n2e n2eVar;
                j5 j5Var2 = a;
                int i3 = j5Var2.a;
                final a52 a52Var = a52.this;
                ArrayList arrayList5 = a52Var.R;
                final long j7 = j;
                int i4 = (j7 > 0L ? 1 : (j7 == 0L ? 0 : -1));
                final String str4 = str;
                final long j8 = j2;
                long j9 = j3;
                final boolean z4 = z2;
                if (i4 != 0) {
                    n2e n2eVar2 = new n2e();
                    n2eVar2.q = str4;
                    n2eVar2.limit = 20;
                    n2eVar2.filter = a52Var.H.e;
                    n2eVar2.peer = gj7.w1(i3).n1(j7);
                    if (j8 > 0) {
                        n2eVar2.min_date = (int) (j8 / 1000);
                    }
                    if (j9 > 0) {
                        n2eVar2.max_date = (int) (j9 / 1000);
                    }
                    if (z4 && str4.equals(a52Var.N) && !arrayList5.isEmpty()) {
                        n2eVar2.offset_id = ((xa7) h50.g(1, arrayList5)).j1();
                    } else {
                        n2eVar2.offset_id = 0;
                    }
                    j5Var = j5Var2;
                    arrayList4 = null;
                    n2eVar = n2eVar2;
                } else {
                    if (!TextUtils.isEmpty(str4)) {
                        ArrayList arrayList6 = new ArrayList();
                        j5 = j9;
                        j5Var = j5Var2;
                        i2 = 20;
                        xl7.b0(i3).Q0(0, str4, arrayList6, new ArrayList(), new ArrayList(), null, -1);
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
                    tLMethod.filter = a52Var.H.e;
                    if (j8 > 0) {
                        tLMethod.min_date = (int) (j8 / 1000);
                    }
                    if (j5 > 0) {
                        tLMethod.max_date = (int) (j5 / 1000);
                    }
                    if (z4 && str4.equals(a52Var.N) && !arrayList5.isEmpty()) {
                        xa7 xa7Var = (xa7) h50.g(1, arrayList5);
                        tLMethod.offset_id = xa7Var.j1();
                        tLMethod.offset_rate = a52Var.K;
                        cic cicVar = xa7Var.k.peer_id;
                        long j10 = cicVar.channel_id;
                        if (j10 == 0) {
                            j10 = cicVar.chat_id;
                            if (j10 == 0) {
                                j6 = cicVar.user_id;
                                tLMethod.offset_peer = gj7.w1(i3).n1(j6);
                                n2eVar = tLMethod;
                            }
                        }
                        j6 = -j10;
                        tLMethod.offset_peer = gj7.w1(i3).n1(j6);
                        n2eVar = tLMethod;
                    } else {
                        tLMethod.offset_rate = 0;
                        tLMethod.offset_id = 0;
                        tLMethod.offset_peer = new TLObject();
                        n2eVar = tLMethod;
                    }
                }
                a52Var.N = str4;
                a52Var.M = str2;
                final ArrayList arrayList7 = new ArrayList();
                mm4.K1(a52Var.N, arrayList7);
                ConnectionsManager connectionsManager = ConnectionsManager.getInstance(i3);
                final int i5 = i;
                final j5 j5Var3 = j5Var;
                connectionsManager.sendRequest(n2eVar, new RequestDelegate() {
                    @Override
                    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
                        ArrayList arrayList8 = new ArrayList();
                        j5 j5Var4 = j5Var3;
                        String str5 = str4;
                        if (tL_error == null) {
                            pcd pcdVar = (pcd) tLObject;
                            int size = pcdVar.messages.size();
                            for (int i6 = 0; i6 < size; i6++) {
                                xa7 xa7Var2 = new xa7(j5Var4.a, pcdVar.messages.get(i6), false, true);
                                xa7Var2.Z5(str5, true);
                                arrayList8.add(xa7Var2);
                            }
                        }
                        nm.h3(new oh1(a52.this, i5, tL_error, tLObject, j5Var4, z4, str5, arrayList8, j7, j8, arrayList4, arrayList7));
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
        b52Var.b0.setViewType(3);
    }

    public final void a0(java.util.ArrayList r12, java.util.ArrayList r13, boolean r14) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.a52.a0(java.util.ArrayList, java.util.ArrayList, boolean):void");
    }

    @Override
    public final void f() {
        X(false);
        this.b0.m0();
    }

    @Override
    public final kg9 x(ViewGroup viewGroup, int i) {
        id5 id5Var;
        View view;
        wie wieVar = this.b0.c;
        Context context = this.r;
        if (i != 0) {
            int i2 = 2;
            if (i != 1) {
                if (i != 2) {
                    if (i != 4) {
                        view = new View(context);
                        view.setTag(-33024);
                        return ss6.i(view, view, -1, -2);
                    }
                } else {
                    kp4 kp4Var = new kp4(context, wieVar);
                    kp4Var.setViewType(3);
                    kp4Var.setIsSingleCell(true);
                    id5Var = kp4Var;
                }
            }
            if (i == 1) {
                i2 = 1;
            }
            hna hnaVar = new hna(i2, wieVar, context);
            hnaVar.setDrawDownloadIcon(false);
            view = hnaVar;
            return ss6.i(view, view, -1, -2);
        }
        id5Var = new id5(context, wieVar);
        view = id5Var;
        return ss6.i(view, view, -1, -2);
    }
}
