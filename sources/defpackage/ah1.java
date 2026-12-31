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
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
public final class ah1 implements Runnable {
    public final byte a = 0;
    public final int b;
    public final jxb c;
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

    public ah1(k61 k61Var, TLObject tLObject, int i, long j, sy0 sy0Var, wxc wxcVar, long j2, boolean z, Context context, wue wueVar, s8d s8dVar, jxb jxbVar) {
        this.n = k61Var;
        this.d = tLObject;
        this.b = i;
        this.f = j;
        this.r = sy0Var;
        this.s = wxcVar;
        this.h = j2;
        this.e = z;
        this.w = context;
        this.x = wueVar;
        this.y = s8dVar;
        this.c = jxbVar;
    }

    @Override
    public final void run() {
        boolean z;
        iub iubVar;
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
        jxb jxbVar = this.c;
        Object obj6 = this.n;
        switch (b) {
            case 0:
                sy0 sy0Var = (sy0) obj5;
                wxc wxcVar = (wxc) obj4;
                Context context = (Context) obj3;
                wue wueVar = (wue) obj2;
                s8d s8dVar = (s8d) obj;
                ((k61) obj6).setLoading(false);
                if (tLObject instanceof cqd) {
                    cqd cqdVar = (cqd) tLObject;
                    int i = this.b;
                    qu0 g = qu0.g(i);
                    long j2 = this.f;
                    nu0 d = g.d(j2);
                    int i2 = d.a;
                    gg7.w1(i2).o4(cqdVar.users, false);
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
                    d.c = cqdVar.count;
                    arrayList2.addAll(cqdVar.connected_bots);
                    if (!cqdVar.connected_bots.isEmpty() && arrayList2.size() < d.c) {
                        z = false;
                    } else {
                        z = true;
                    }
                    d.d = z;
                    d.h = false;
                    ws7.f(i2).k(244, Long.valueOf(d.b));
                    d.a();
                    sy0Var.dismiss();
                    int i3 = 0;
                    while (true) {
                        if (i3 < cqdVar.connected_bots.size()) {
                            iubVar = cqdVar.connected_bots.get(i3);
                            if (iubVar.bot_id != wxcVar.bot_id) {
                                i3++;
                            }
                        } else {
                            iubVar = null;
                        }
                    }
                    if ((j != j2 || z3) && (T = LaunchActivity.T()) != null && (!(T instanceof mh1) || ((mh1) T).V != j2)) {
                        T.presentFragment(new mh1(j2));
                    }
                    if (iubVar != null) {
                        ou0 e = qu0.g(i).e(j2);
                        long j3 = iubVar.bot_id;
                        ArrayList arrayList3 = e.e;
                        int i4 = 0;
                        while (true) {
                            if (i4 < arrayList3.size()) {
                                if (((wxc) arrayList3.get(i4)).bot_id == j3) {
                                    arrayList3.remove(i4);
                                    e.c--;
                                    ws7.f(e.a).k(243, Long.valueOf(e.b));
                                } else {
                                    i4++;
                                }
                            }
                        }
                        new j41(mh1.S0(context, i, iubVar, j2, wueVar).H, wueVar).V(Arrays.asList(s8dVar), rf6.M0(2131754320, null), rf6.M0(2131754321, null), null).j();
                        return;
                    }
                    return;
                } else if (jxbVar != null) {
                    qp8.v(sy0Var.H, wueVar, jxbVar, false);
                    return;
                } else {
                    return;
                }
            default:
                x32 x32Var = (x32) obj6;
                l5 l5Var = (l5) obj5;
                String str = (String) obj4;
                ArrayList arrayList4 = (ArrayList) obj3;
                ArrayList arrayList5 = (ArrayList) obj2;
                ArrayList arrayList6 = (ArrayList) obj;
                ArrayList arrayList7 = x32Var.T;
                SparseArray sparseArray = x32Var.S;
                ArrayList arrayList8 = x32Var.Q;
                HashMap hashMap = x32Var.U;
                ArrayList arrayList9 = x32Var.P;
                ArrayList arrayList10 = x32Var.R;
                y32 y32Var = x32Var.b0;
                if (this.b == x32Var.X) {
                    x32Var.W = false;
                    l32 l32Var = y32Var.d0;
                    if (jxbVar != null) {
                        l32Var.d.setText(rf6.M0(2131745329, null));
                        l32Var.e.setVisibility(0);
                        l32Var.e.setText(rf6.M0(2131745336, null));
                        l32Var.e(false, true);
                        return;
                    }
                    m32 m32Var = y32Var.N;
                    l32Var.e(false, true);
                    pnd pndVar = (pnd) tLObject;
                    x32Var.K = pndVar.next_rate;
                    int i5 = l5Var.a;
                    m32 m32Var2 = m32Var;
                    wi7.c0(i5).s1(pndVar.users, pndVar.chats, true, true);
                    gg7.w1(i5).o4(pndVar.users, false);
                    gg7.w1(i5).h4(pndVar.chats, false);
                    if (!z3) {
                        arrayList10.clear();
                        sparseArray.clear();
                        arrayList7.clear();
                        hashMap.clear();
                    }
                    int i6 = pndVar.count;
                    x32Var.O = str;
                    int size = arrayList4.size();
                    int i7 = 0;
                    while (i7 < size) {
                        z77 z77Var = (z77) arrayList4.get(i7);
                        String str2 = z77Var.Y;
                        ArrayList arrayList11 = (ArrayList) hashMap.get(str2);
                        ArrayList arrayList12 = arrayList4;
                        if (arrayList11 == null) {
                            arrayList = new ArrayList();
                            hashMap.put(str2, arrayList);
                            arrayList7.add(str2);
                        } else {
                            arrayList = arrayList11;
                        }
                        arrayList.add(z77Var);
                        arrayList10.add(z77Var);
                        sparseArray.put(z77Var.j1(), z77Var);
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
                    x32Var.Z = z2;
                    if (arrayList10.isEmpty()) {
                        if (TextUtils.isEmpty(x32Var.O) && this.f == 0 && j == 0) {
                            ysa ysaVar = l32Var.d;
                            aa6 aa6Var = l32Var.e;
                            ysaVar.setText(rf6.M0(2131745330, null));
                            aa6Var.setVisibility(0);
                            aa6Var.setText(rf6.M0(2131745335, null));
                        } else {
                            ysa ysaVar2 = l32Var.d;
                            aa6 aa6Var2 = l32Var.e;
                            ysaVar2.setText(rf6.M0(2131745329, null));
                            aa6Var2.setVisibility(0);
                            aa6Var2.setText(rf6.M0(2131745336, null));
                        }
                    }
                    if (!z3) {
                        arrayList9.clear();
                        if (arrayList5 != null) {
                            arrayList9.addAll(arrayList5);
                        }
                        if (str.length() >= 3 && (rf6.M0(2131745430, null).toLowerCase().startsWith(str) || "saved messages".startsWith(str))) {
                            int i8 = 0;
                            while (true) {
                                if (i8 < arrayList9.size()) {
                                    if (!(arrayList9.get(i8) instanceof s8d) || zhf.h(zhf.w0).f().id != ((s8d) arrayList9.get(i8)).id) {
                                        i8++;
                                    }
                                } else {
                                    arrayList9.add(0, zhf.h(zhf.w0).f());
                                }
                            }
                        }
                        arrayList8.clear();
                        arrayList8.addAll(arrayList6);
                        x32Var.a0(arrayList9, arrayList8, TextUtils.isEmpty(x32Var.O));
                    }
                    int i9 = -1;
                    int i10 = 0;
                    zm4 zm4Var = null;
                    while (true) {
                        m32 m32Var3 = m32Var2;
                        if (i10 < size) {
                            View childAt = m32Var3.getChildAt(i10);
                            if (childAt instanceof zm4) {
                                i9 = RecyclerView.U(childAt);
                                zm4Var = childAt;
                            }
                            i10++;
                            m32Var2 = m32Var3;
                        } else {
                            if (zm4Var != null) {
                                m32Var3.removeView(zm4Var);
                            }
                            if ((y32Var.b0.getVisibility() == 0 && m32Var3.getChildCount() <= 1) || zm4Var != null) {
                                y32Var.getViewTreeObserver().addOnPreDrawListener(new v32(x32Var, zm4Var, i9, (byte) 0));
                            }
                            x32Var.f();
                            return;
                        }
                    }
                } else {
                    return;
                }
                break;
        }
    }

    public ah1(x32 x32Var, int i, jxb jxbVar, TLObject tLObject, l5 l5Var, boolean z, String str, ArrayList arrayList, long j, long j2, ArrayList arrayList2, ArrayList arrayList3) {
        this.n = x32Var;
        this.b = i;
        this.c = jxbVar;
        this.d = tLObject;
        this.r = l5Var;
        this.e = z;
        this.s = str;
        this.w = arrayList;
        this.f = j;
        this.h = j2;
        this.x = arrayList2;
        this.y = arrayList3;
    }
}
