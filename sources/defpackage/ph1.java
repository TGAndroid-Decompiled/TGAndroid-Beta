package defpackage;

import android.content.Context;
import android.text.TextUtils;
import android.util.SparseArray;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
public final class ph1 implements Runnable {
    public final byte a = 1;
    public final int b;
    public final TLRPC.TL_error c;
    public final TLObject d;
    public final boolean e;
    public final long f;
    public final long h;
    public final Object n;
    public final Object r;
    public final Object s;
    public final Object w;
    public final Object x;
    public final Object y;

    public ph1(w61 w61Var, TLObject tLObject, int i, long j, dz0 dz0Var, ctc ctcVar, long j2, boolean z, Context context, ule uleVar, k2d k2dVar, TLRPC.TL_error tL_error) {
        this.n = w61Var;
        this.d = tLObject;
        this.b = i;
        this.f = j;
        this.r = dz0Var;
        this.s = ctcVar;
        this.h = j2;
        this.e = z;
        this.w = context;
        this.x = uleVar;
        this.y = k2dVar;
        this.c = tL_error;
    }

    @Override
    public final void run() {
        boolean z;
        yzb yzbVar;
        e T;
        boolean z2;
        ArrayList arrayList;
        byte b = this.a;
        Object obj = this.y;
        Object obj2 = this.x;
        long j = this.h;
        Object obj3 = this.w;
        Object obj4 = this.s;
        boolean z3 = this.e;
        Object obj5 = this.r;
        TLObject tLObject = this.d;
        TLRPC.TL_error tL_error = this.c;
        Object obj6 = this.n;
        switch (b) {
            case 0:
                dz0 dz0Var = (dz0) obj5;
                ctc ctcVar = (ctc) obj4;
                Context context = (Context) obj3;
                ule uleVar = (ule) obj2;
                k2d k2dVar = (k2d) obj;
                ((w61) obj6).setLoading(false);
                if (tLObject instanceof nhd) {
                    nhd nhdVar = (nhd) tLObject;
                    int i = this.b;
                    bv0 g = bv0.g(i);
                    long j2 = this.f;
                    yu0 d = g.d(j2);
                    int i2 = d.a;
                    mk7.w1(i2).o4(nhdVar.users, false);
                    d.c = 0;
                    d.h = false;
                    d.d = false;
                    ArrayList arrayList2 = d.e;
                    arrayList2.clear();
                    if (d.i != 0) {
                        ConnectionsManager.getInstance(i2).cancelRequest(d.i, true);
                        d.i = 0;
                    }
                    d.g = false;
                    d.c = nhdVar.count;
                    arrayList2.addAll(nhdVar.connected_bots);
                    if (!nhdVar.connected_bots.isEmpty() && arrayList2.size() < d.c) {
                        z = false;
                    } else {
                        z = true;
                    }
                    d.d = z;
                    d.h = false;
                    ex7.f(i2).k(244, Long.valueOf(d.b));
                    d.a();
                    dz0Var.dismiss();
                    int i3 = 0;
                    while (true) {
                        if (i3 < nhdVar.connected_bots.size()) {
                            yzbVar = nhdVar.connected_bots.get(i3);
                            if (yzbVar.bot_id != ctcVar.bot_id) {
                                i3++;
                            }
                        } else {
                            yzbVar = null;
                        }
                    }
                    if ((j != j2 || z3) && (T = LaunchActivity.T()) != null && (!(T instanceof bi1) || ((bi1) T).V != j2)) {
                        T.presentFragment(new bi1(j2));
                    }
                    if (yzbVar != null) {
                        zu0 e = bv0.g(i).e(j2);
                        long j3 = yzbVar.bot_id;
                        ArrayList arrayList3 = e.e;
                        int i4 = 0;
                        while (true) {
                            if (i4 < arrayList3.size()) {
                                if (((ctc) arrayList3.get(i4)).bot_id == j3) {
                                    arrayList3.remove(i4);
                                    e.c--;
                                    ex7.f(e.a).k(243, Long.valueOf(e.b));
                                } else {
                                    i4++;
                                }
                            }
                        }
                        new v41(bi1.S0(context, i, yzbVar, j2, uleVar).H, uleVar).V(Arrays.asList(k2dVar), fj6.M0(2131754320, null), fj6.M0(2131754321, null), null).j();
                        return;
                    }
                    return;
                } else if (tL_error != null) {
                    nu8.v(dz0Var.H, uleVar, tL_error, false);
                    return;
                } else {
                    return;
                }
            default:
                b52 b52Var = (b52) obj6;
                j5 j5Var = (j5) obj5;
                String str = (String) obj4;
                ArrayList arrayList4 = (ArrayList) obj3;
                ArrayList arrayList5 = (ArrayList) obj2;
                ArrayList arrayList6 = (ArrayList) obj;
                ArrayList arrayList7 = b52Var.T;
                SparseArray sparseArray = b52Var.S;
                ArrayList arrayList8 = b52Var.Q;
                HashMap hashMap = b52Var.U;
                ArrayList arrayList9 = b52Var.P;
                ArrayList arrayList10 = b52Var.R;
                c52 c52Var = b52Var.b0;
                if (this.b == b52Var.X) {
                    b52Var.W = false;
                    p42 p42Var = c52Var.d0;
                    if (tL_error != null) {
                        p42Var.d.setText(fj6.M0(2131745329, null));
                        p42Var.e.setVisibility(0);
                        p42Var.e.setText(fj6.M0(2131745336, null));
                        p42Var.e(false, true);
                        return;
                    }
                    q42 q42Var = c52Var.N;
                    p42Var.e(false, true);
                    ifd ifdVar = (ifd) tLObject;
                    b52Var.K = ifdVar.next_rate;
                    int i5 = j5Var.a;
                    q42 q42Var2 = q42Var;
                    cn7.c0(i5).s1(ifdVar.users, ifdVar.chats, true, true);
                    mk7.w1(i5).o4(ifdVar.users, false);
                    mk7.w1(i5).h4(ifdVar.chats, false);
                    if (!z3) {
                        arrayList10.clear();
                        sparseArray.clear();
                        arrayList7.clear();
                        hashMap.clear();
                    }
                    int i6 = ifdVar.count;
                    b52Var.O = str;
                    int size = arrayList4.size();
                    int i7 = 0;
                    while (i7 < size) {
                        dc7 dc7Var = (dc7) arrayList4.get(i7);
                        String str2 = dc7Var.Y;
                        ArrayList arrayList11 = (ArrayList) hashMap.get(str2);
                        ArrayList arrayList12 = arrayList4;
                        if (arrayList11 == null) {
                            arrayList = new ArrayList();
                            hashMap.put(str2, arrayList);
                            arrayList7.add(str2);
                        } else {
                            arrayList = arrayList11;
                        }
                        arrayList.add(dc7Var);
                        arrayList10.add(dc7Var);
                        sparseArray.put(dc7Var.j1(), dc7Var);
                        i7++;
                        arrayList4 = arrayList12;
                    }
                    if (arrayList10.size() > i6) {
                        i6 = arrayList10.size();
                    }
                    if (arrayList10.size() >= i6) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    b52Var.Z = z2;
                    if (arrayList10.isEmpty()) {
                        if (TextUtils.isEmpty(b52Var.O) && this.f == 0 && j == 0) {
                            qza qzaVar = p42Var.d;
                            od6 od6Var = p42Var.e;
                            qzaVar.setText(fj6.M0(2131745330, null));
                            od6Var.setVisibility(0);
                            od6Var.setText(fj6.M0(2131745335, null));
                        } else {
                            qza qzaVar2 = p42Var.d;
                            od6 od6Var2 = p42Var.e;
                            qzaVar2.setText(fj6.M0(2131745329, null));
                            od6Var2.setVisibility(0);
                            od6Var2.setText(fj6.M0(2131745336, null));
                        }
                    }
                    if (!z3) {
                        arrayList9.clear();
                        if (arrayList5 != null) {
                            arrayList9.addAll(arrayList5);
                        }
                        if (str.length() >= 3 && (fj6.M0(2131745430, null).toLowerCase().startsWith(str) || "saved messages".startsWith(str))) {
                            int i8 = 0;
                            while (true) {
                                if (i8 < arrayList9.size()) {
                                    if (!(arrayList9.get(i8) instanceof k2d) || t9f.h(t9f.w0).f().id != ((k2d) arrayList9.get(i8)).id) {
                                        i8++;
                                    }
                                } else {
                                    arrayList9.add(0, t9f.h(t9f.w0).f());
                                }
                            }
                        }
                        arrayList8.clear();
                        arrayList8.addAll(arrayList6);
                        b52Var.a0(arrayList9, arrayList8, TextUtils.isEmpty(b52Var.O));
                    }
                    int i9 = -1;
                    int i10 = 0;
                    lp4 lp4Var = null;
                    while (true) {
                        q42 q42Var3 = q42Var2;
                        if (i10 < size) {
                            View childAt = q42Var3.getChildAt(i10);
                            if (childAt instanceof lp4) {
                                i9 = RecyclerView.U(childAt);
                                lp4Var = childAt;
                            }
                            i10++;
                            q42Var2 = q42Var3;
                        } else {
                            if (lp4Var != null) {
                                q42Var3.removeView(lp4Var);
                            }
                            if ((c52Var.b0.getVisibility() == 0 && q42Var3.getChildCount() <= 1) || lp4Var != null) {
                                c52Var.getViewTreeObserver().addOnPreDrawListener(new z42(b52Var, lp4Var, i9, (byte) 0));
                            }
                            b52Var.f();
                            return;
                        }
                    }
                } else {
                    return;
                }
                break;
        }
    }

    public ph1(b52 b52Var, int i, TLRPC.TL_error tL_error, TLObject tLObject, j5 j5Var, boolean z, String str, ArrayList arrayList, long j, long j2, ArrayList arrayList2, ArrayList arrayList3) {
        this.n = b52Var;
        this.b = i;
        this.c = tL_error;
        this.d = tLObject;
        this.r = j5Var;
        this.e = z;
        this.s = str;
        this.w = arrayList;
        this.f = j;
        this.h = j2;
        this.x = arrayList2;
        this.y = arrayList3;
    }
}
