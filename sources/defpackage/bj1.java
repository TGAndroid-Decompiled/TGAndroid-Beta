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
import org.telegram.tgnet.tl.TL_payments;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
public final class bj1 implements Runnable {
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

    public bj1(z71 z71Var, TLObject tLObject, int i, long j, d01 d01Var, TL_payments.starRefProgram starrefprogram, long j2, boolean z, Context context, krd krdVar, TLRPC.User user, TLRPC.TL_error tL_error) {
        this.n = z71Var;
        this.d = tLObject;
        this.b = i;
        this.f = j;
        this.r = d01Var;
        this.s = starrefprogram;
        this.h = j2;
        this.e = z;
        this.w = context;
        this.x = krdVar;
        this.y = user;
        this.c = tL_error;
    }

    @Override
    public final void run() {
        boolean z;
        j2c j2cVar;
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
                d01 d01Var = (d01) obj5;
                TL_payments.starRefProgram starrefprogram = (TL_payments.starRefProgram) obj4;
                Context context = (Context) obj3;
                krd krdVar = (krd) obj2;
                TLRPC.User user = (TLRPC.User) obj;
                ((z71) obj6).setLoading(false);
                if (tLObject instanceof boc) {
                    boc bocVar = (boc) tLObject;
                    int i = this.b;
                    bw0 g = bw0.g(i);
                    long j2 = this.f;
                    yv0 d = g.d(j2);
                    int i2 = d.a;
                    kq7.w1(i2).q4(bocVar.users, false);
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
                    d.c = bocVar.count;
                    arrayList2.addAll(bocVar.connected_bots);
                    if (!bocVar.connected_bots.isEmpty() && arrayList2.size() < d.c) {
                        z = false;
                    } else {
                        z = true;
                    }
                    d.d = z;
                    d.h = false;
                    e38.f(i2).k(244, Long.valueOf(d.b));
                    d.a();
                    d01Var.dismiss();
                    int i3 = 0;
                    while (true) {
                        if (i3 < bocVar.connected_bots.size()) {
                            j2cVar = bocVar.connected_bots.get(i3);
                            if (j2cVar.bot_id != starrefprogram.bot_id) {
                                i3++;
                            }
                        } else {
                            j2cVar = null;
                        }
                    }
                    if ((j != j2 || z3) && (T = LaunchActivity.T()) != null && (!(T instanceof lj1) || ((lj1) T).V != j2)) {
                        T.presentFragment(new lj1(j2));
                    }
                    if (j2cVar != null) {
                        zv0 e = bw0.g(i).e(j2);
                        long j3 = j2cVar.bot_id;
                        ArrayList arrayList3 = e.e;
                        int i4 = 0;
                        while (true) {
                            if (i4 < arrayList3.size()) {
                                if (((TL_payments.starRefProgram) arrayList3.get(i4)).bot_id == j3) {
                                    arrayList3.remove(i4);
                                    e.c--;
                                    e38.f(e.a).k(243, Long.valueOf(e.b));
                                } else {
                                    i4++;
                                }
                            }
                        }
                        new x51(lj1.S0(context, i, j2cVar, j2, krdVar).H, krdVar).V(Arrays.asList(user), qo6.M0(2131754320, null), qo6.M0(2131754321, null), null).j();
                        return;
                    }
                    return;
                } else if (tL_error != null) {
                    g19.v(d01Var.H, krdVar, tL_error, false);
                    return;
                } else {
                    return;
                }
            default:
                y62 y62Var = (y62) obj6;
                k5 k5Var = (k5) obj5;
                String str = (String) obj4;
                ArrayList arrayList4 = (ArrayList) obj3;
                ArrayList arrayList5 = (ArrayList) obj2;
                ArrayList arrayList6 = (ArrayList) obj;
                ArrayList arrayList7 = y62Var.T;
                SparseArray sparseArray = y62Var.S;
                ArrayList arrayList8 = y62Var.Q;
                HashMap hashMap = y62Var.U;
                ArrayList arrayList9 = y62Var.P;
                ArrayList arrayList10 = y62Var.R;
                z62 z62Var = y62Var.b0;
                if (this.b == y62Var.X) {
                    y62Var.W = false;
                    m62 m62Var = z62Var.d0;
                    if (tL_error != null) {
                        m62Var.d.setText(qo6.M0(2131745362, null));
                        m62Var.e.setVisibility(0);
                        m62Var.e.setText(qo6.M0(2131745369, null));
                        m62Var.e(false, true);
                        return;
                    }
                    n62 n62Var = z62Var.N;
                    m62Var.e(false, true);
                    TLRPC.messages_Messages messages_messages = (TLRPC.messages_Messages) tLObject;
                    y62Var.K = messages_messages.next_rate;
                    int i5 = k5Var.a;
                    n62 n62Var2 = n62Var;
                    at7.b0(i5).r1(messages_messages.users, messages_messages.chats, true, true);
                    kq7.w1(i5).q4(messages_messages.users, false);
                    kq7.w1(i5).j4(messages_messages.chats, false);
                    if (!z3) {
                        arrayList10.clear();
                        sparseArray.clear();
                        arrayList7.clear();
                        hashMap.clear();
                    }
                    int i6 = messages_messages.count;
                    y62Var.O = str;
                    int size = arrayList4.size();
                    int i7 = 0;
                    while (i7 < size) {
                        vh7 vh7Var = (vh7) arrayList4.get(i7);
                        String str2 = vh7Var.Y;
                        ArrayList arrayList11 = (ArrayList) hashMap.get(str2);
                        ArrayList arrayList12 = arrayList4;
                        if (arrayList11 == null) {
                            arrayList = new ArrayList();
                            hashMap.put(str2, arrayList);
                            arrayList7.add(str2);
                        } else {
                            arrayList = arrayList11;
                        }
                        arrayList.add(vh7Var);
                        arrayList10.add(vh7Var);
                        sparseArray.put(vh7Var.i1(), vh7Var);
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
                    y62Var.Z = z2;
                    if (arrayList10.isEmpty()) {
                        if (TextUtils.isEmpty(y62Var.O) && this.f == 0 && j == 0) {
                            x8b x8bVar = m62Var.d;
                            pj6 pj6Var = m62Var.e;
                            x8bVar.setText(qo6.M0(2131745363, null));
                            pj6Var.setVisibility(0);
                            pj6Var.setText(qo6.M0(2131745368, null));
                        } else {
                            x8b x8bVar2 = m62Var.d;
                            pj6 pj6Var2 = m62Var.e;
                            x8bVar2.setText(qo6.M0(2131745362, null));
                            pj6Var2.setVisibility(0);
                            pj6Var2.setText(qo6.M0(2131745369, null));
                        }
                    }
                    if (!z3) {
                        arrayList9.clear();
                        if (arrayList5 != null) {
                            arrayList9.addAll(arrayList5);
                        }
                        if (str.length() >= 3 && (qo6.M0(2131745463, null).toLowerCase().startsWith(str) || "saved messages".startsWith(str))) {
                            int i8 = 0;
                            while (true) {
                                if (i8 < arrayList9.size()) {
                                    if (!(arrayList9.get(i8) instanceof TLRPC.User) || mfe.h(mfe.w0).f().id != ((TLRPC.User) arrayList9.get(i8)).id) {
                                        i8++;
                                    }
                                } else {
                                    arrayList9.add(0, mfe.h(mfe.w0).f());
                                }
                            }
                        }
                        arrayList8.clear();
                        arrayList8.addAll(arrayList6);
                        y62Var.a0(arrayList9, arrayList8, TextUtils.isEmpty(y62Var.O));
                    }
                    int i9 = -1;
                    int i10 = 0;
                    it4 it4Var = null;
                    while (true) {
                        n62 n62Var3 = n62Var2;
                        if (i10 < size) {
                            View childAt = n62Var3.getChildAt(i10);
                            if (childAt instanceof it4) {
                                i9 = RecyclerView.U(childAt);
                                it4Var = childAt;
                            }
                            i10++;
                            n62Var2 = n62Var3;
                        } else {
                            if (it4Var != null) {
                                n62Var3.removeView(it4Var);
                            }
                            if ((z62Var.b0.getVisibility() == 0 && n62Var3.getChildCount() <= 1) || it4Var != null) {
                                z62Var.getViewTreeObserver().addOnPreDrawListener(new w62(y62Var, it4Var, i9, (byte) 0));
                            }
                            y62Var.f();
                            return;
                        }
                    }
                } else {
                    return;
                }
                break;
        }
    }

    public bj1(y62 y62Var, int i, TLRPC.TL_error tL_error, TLObject tLObject, k5 k5Var, boolean z, String str, ArrayList arrayList, long j, long j2, ArrayList arrayList2, ArrayList arrayList3) {
        this.n = y62Var;
        this.b = i;
        this.c = tL_error;
        this.d = tLObject;
        this.r = k5Var;
        this.e = z;
        this.s = str;
        this.w = arrayList;
        this.f = j;
        this.h = j2;
        this.x = arrayList2;
        this.y = arrayList3;
    }
}
