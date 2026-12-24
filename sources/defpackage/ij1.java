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
public final class ij1 implements Runnable {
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

    public ij1(f81 f81Var, TLObject tLObject, int i, long j, i01 i01Var, TL_payments.starRefProgram starrefprogram, long j2, boolean z, Context context, h8c h8cVar, TLRPC.User user, TLRPC.TL_error tL_error) {
        this.n = f81Var;
        this.d = tLObject;
        this.b = i;
        this.f = j;
        this.r = i01Var;
        this.s = starrefprogram;
        this.h = j2;
        this.e = z;
        this.w = context;
        this.x = h8cVar;
        this.y = user;
        this.c = tL_error;
    }

    @Override
    public final void run() {
        boolean z;
        TL_payments.connectedBotStarRef connectedbotstarref;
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
                i01 i01Var = (i01) obj5;
                TL_payments.starRefProgram starrefprogram = (TL_payments.starRefProgram) obj4;
                Context context = (Context) obj3;
                h8c h8cVar = (h8c) obj2;
                TLRPC.User user = (TLRPC.User) obj;
                ((f81) obj6).setLoading(false);
                if (tLObject instanceof TL_payments.connectedStarRefBots) {
                    TL_payments.connectedStarRefBots connectedstarrefbots = (TL_payments.connectedStarRefBots) tLObject;
                    int i = this.b;
                    gw0 g = gw0.g(i);
                    long j2 = this.f;
                    dw0 d = g.d(j2);
                    int i2 = d.a;
                    pq7.v1(i2).o4(connectedstarrefbots.users, false);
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
                    d.c = connectedstarrefbots.count;
                    arrayList2.addAll(connectedstarrefbots.connected_bots);
                    if (!connectedstarrefbots.connected_bots.isEmpty() && arrayList2.size() < d.c) {
                        z = false;
                    } else {
                        z = true;
                    }
                    d.d = z;
                    d.h = false;
                    j38.f(i2).k(244, Long.valueOf(d.b));
                    d.a();
                    i01Var.dismiss();
                    int i3 = 0;
                    while (true) {
                        if (i3 < connectedstarrefbots.connected_bots.size()) {
                            connectedbotstarref = connectedstarrefbots.connected_bots.get(i3);
                            if (connectedbotstarref.bot_id != starrefprogram.bot_id) {
                                i3++;
                            }
                        } else {
                            connectedbotstarref = null;
                        }
                    }
                    if ((j != j2 || z3) && (T = LaunchActivity.T()) != null && (!(T instanceof rj1) || ((rj1) T).V != j2)) {
                        T.presentFragment(new rj1(j2));
                    }
                    if (connectedbotstarref != null) {
                        ew0 e = gw0.g(i).e(j2);
                        long j3 = connectedbotstarref.bot_id;
                        ArrayList arrayList3 = e.e;
                        int i4 = 0;
                        while (true) {
                            if (i4 < arrayList3.size()) {
                                if (((TL_payments.starRefProgram) arrayList3.get(i4)).bot_id == j3) {
                                    arrayList3.remove(i4);
                                    e.c--;
                                    j38.f(e.a).k(243, Long.valueOf(e.b));
                                } else {
                                    i4++;
                                }
                            }
                        }
                        new d61(rj1.S0(context, i, connectedbotstarref, j2, h8cVar).H, h8cVar).V(Arrays.asList(user), xo6.M0(2131754320, null), xo6.M0(2131754321, null), null).j();
                        return;
                    }
                    return;
                } else if (tL_error != null) {
                    j19.v(i01Var.H, h8cVar, tL_error, false);
                    return;
                } else {
                    return;
                }
            default:
                f72 f72Var = (f72) obj6;
                k5 k5Var = (k5) obj5;
                String str = (String) obj4;
                ArrayList arrayList4 = (ArrayList) obj3;
                ArrayList arrayList5 = (ArrayList) obj2;
                ArrayList arrayList6 = (ArrayList) obj;
                ArrayList arrayList7 = f72Var.T;
                SparseArray sparseArray = f72Var.S;
                ArrayList arrayList8 = f72Var.Q;
                HashMap hashMap = f72Var.U;
                ArrayList arrayList9 = f72Var.P;
                ArrayList arrayList10 = f72Var.R;
                g72 g72Var = f72Var.b0;
                if (this.b == f72Var.X) {
                    f72Var.W = false;
                    t62 t62Var = g72Var.d0;
                    if (tL_error != null) {
                        t62Var.d.setText(xo6.M0(2131745359, null));
                        t62Var.e.setVisibility(0);
                        t62Var.e.setText(xo6.M0(2131745366, null));
                        t62Var.e(false, true);
                        return;
                    }
                    u62 u62Var = g72Var.N;
                    t62Var.e(false, true);
                    TLRPC.messages_Messages messages_messages = (TLRPC.messages_Messages) tLObject;
                    f72Var.K = messages_messages.next_rate;
                    int i5 = k5Var.a;
                    u62 u62Var2 = u62Var;
                    et7.a0(i5).q1(messages_messages.users, messages_messages.chats, true, true);
                    pq7.v1(i5).o4(messages_messages.users, false);
                    pq7.v1(i5).h4(messages_messages.chats, false);
                    if (!z3) {
                        arrayList10.clear();
                        sparseArray.clear();
                        arrayList7.clear();
                        hashMap.clear();
                    }
                    int i6 = messages_messages.count;
                    f72Var.O = str;
                    int size = arrayList4.size();
                    int i7 = 0;
                    while (i7 < size) {
                        fi7 fi7Var = (fi7) arrayList4.get(i7);
                        String str2 = fi7Var.Y;
                        ArrayList arrayList11 = (ArrayList) hashMap.get(str2);
                        ArrayList arrayList12 = arrayList4;
                        if (arrayList11 == null) {
                            arrayList = new ArrayList();
                            hashMap.put(str2, arrayList);
                            arrayList7.add(str2);
                        } else {
                            arrayList = arrayList11;
                        }
                        arrayList.add(fi7Var);
                        arrayList10.add(fi7Var);
                        sparseArray.put(fi7Var.i1(), fi7Var);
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
                    f72Var.Z = z2;
                    if (arrayList10.isEmpty()) {
                        if (TextUtils.isEmpty(f72Var.O) && this.f == 0 && j == 0) {
                            e9b e9bVar = t62Var.d;
                            vj6 vj6Var = t62Var.e;
                            e9bVar.setText(xo6.M0(2131745360, null));
                            vj6Var.setVisibility(0);
                            vj6Var.setText(xo6.M0(2131745365, null));
                        } else {
                            e9b e9bVar2 = t62Var.d;
                            vj6 vj6Var2 = t62Var.e;
                            e9bVar2.setText(xo6.M0(2131745359, null));
                            vj6Var2.setVisibility(0);
                            vj6Var2.setText(xo6.M0(2131745366, null));
                        }
                    }
                    if (!z3) {
                        arrayList9.clear();
                        if (arrayList5 != null) {
                            arrayList9.addAll(arrayList5);
                        }
                        if (str.length() >= 3 && (xo6.M0(2131745460, null).toLowerCase().startsWith(str) || "saved messages".startsWith(str))) {
                            int i8 = 0;
                            while (true) {
                                if (i8 < arrayList9.size()) {
                                    if (!(arrayList9.get(i8) instanceof TLRPC.User) || hwc.h(hwc.w0).f().id != ((TLRPC.User) arrayList9.get(i8)).id) {
                                        i8++;
                                    }
                                } else {
                                    arrayList9.add(0, hwc.h(hwc.w0).f());
                                }
                            }
                        }
                        arrayList8.clear();
                        arrayList8.addAll(arrayList6);
                        f72Var.a0(arrayList9, arrayList8, TextUtils.isEmpty(f72Var.O));
                    }
                    int i9 = -1;
                    int i10 = 0;
                    pt4 pt4Var = null;
                    while (true) {
                        u62 u62Var3 = u62Var2;
                        if (i10 < size) {
                            View childAt = u62Var3.getChildAt(i10);
                            if (childAt instanceof pt4) {
                                i9 = RecyclerView.U(childAt);
                                pt4Var = childAt;
                            }
                            i10++;
                            u62Var2 = u62Var3;
                        } else {
                            if (pt4Var != null) {
                                u62Var3.removeView(pt4Var);
                            }
                            if ((g72Var.b0.getVisibility() == 0 && u62Var3.getChildCount() <= 1) || pt4Var != null) {
                                g72Var.getViewTreeObserver().addOnPreDrawListener(new d72(f72Var, pt4Var, i9, (byte) 0));
                            }
                            f72Var.f();
                            return;
                        }
                    }
                } else {
                    return;
                }
                break;
        }
    }

    public ij1(f72 f72Var, int i, TLRPC.TL_error tL_error, TLObject tLObject, k5 k5Var, boolean z, String str, ArrayList arrayList, long j, long j2, ArrayList arrayList2, ArrayList arrayList3) {
        this.n = f72Var;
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
