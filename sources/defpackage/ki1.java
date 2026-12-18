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
public final class ki1 implements Runnable {
    public final byte a = 0;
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

    public ki1(f71 f71Var, TLObject tLObject, int i, long j, jz0 jz0Var, TL_payments.starRefProgram starrefprogram, long j2, boolean z, Context context, f6c f6cVar, TLRPC.User user, TLRPC.TL_error tL_error) {
        this.n = f71Var;
        this.d = tLObject;
        this.b = i;
        this.f = j;
        this.r = jz0Var;
        this.s = starrefprogram;
        this.h = j2;
        this.e = z;
        this.w = context;
        this.x = f6cVar;
        this.y = user;
        this.c = tL_error;
    }

    @Override
    public final void run() {
        boolean z;
        TL_payments.connectedBotStarRef connectedbotstarref;
        e S;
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
                jz0 jz0Var = (jz0) obj5;
                TL_payments.starRefProgram starrefprogram = (TL_payments.starRefProgram) obj4;
                Context context = (Context) obj3;
                f6c f6cVar = (f6c) obj2;
                TLRPC.User user = (TLRPC.User) obj;
                ((f71) obj6).setLoading(false);
                if (tLObject instanceof TL_payments.connectedStarRefBots) {
                    TL_payments.connectedStarRefBots connectedstarrefbots = (TL_payments.connectedStarRefBots) tLObject;
                    int i = this.b;
                    hv0 g = hv0.g(i);
                    long j2 = this.f;
                    ev0 d = g.d(j2);
                    int i2 = d.a;
                    ep7.s1(i2).k4(connectedstarrefbots.users, false);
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
                    v18.f(i2).k(241, Long.valueOf(d.b));
                    d.a();
                    jz0Var.dismiss();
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
                    if ((j != j2 || z3) && (S = LaunchActivity.S()) != null && (!(S instanceof ti1) || ((ti1) S).V != j2)) {
                        S.presentFragment(new ti1(j2));
                    }
                    if (connectedbotstarref != null) {
                        fv0 e = hv0.g(i).e(j2);
                        long j3 = connectedbotstarref.bot_id;
                        ArrayList arrayList3 = e.e;
                        int i4 = 0;
                        while (true) {
                            if (i4 < arrayList3.size()) {
                                if (((TL_payments.starRefProgram) arrayList3.get(i4)).bot_id == j3) {
                                    arrayList3.remove(i4);
                                    e.c--;
                                    v18.f(e.a).k(240, Long.valueOf(e.b));
                                } else {
                                    i4++;
                                }
                            }
                        }
                        new d51(ti1.S0(context, i, connectedbotstarref, j2, f6cVar).H, f6cVar).V(Arrays.asList(user), on6.M0(2131754320, null), on6.M0(2131754321, null), null).j();
                        return;
                    }
                    return;
                } else if (tL_error != null) {
                    wz8.v(jz0Var.H, f6cVar, tL_error, false);
                    return;
                } else {
                    return;
                }
            default:
                i62 i62Var = (i62) obj6;
                k5 k5Var = (k5) obj5;
                String str = (String) obj4;
                ArrayList arrayList4 = (ArrayList) obj3;
                ArrayList arrayList5 = (ArrayList) obj2;
                ArrayList arrayList6 = (ArrayList) obj;
                ArrayList arrayList7 = i62Var.T;
                SparseArray sparseArray = i62Var.S;
                ArrayList arrayList8 = i62Var.Q;
                HashMap hashMap = i62Var.U;
                ArrayList arrayList9 = i62Var.P;
                ArrayList arrayList10 = i62Var.R;
                j62 j62Var = i62Var.b0;
                if (this.b == i62Var.X) {
                    i62Var.W = false;
                    w52 w52Var = j62Var.d0;
                    if (tL_error != null) {
                        w52Var.d.setText(on6.M0(2131745404, null));
                        w52Var.e.setVisibility(0);
                        w52Var.e.setText(on6.M0(2131745411, null));
                        w52Var.e(false, true);
                        return;
                    }
                    x52 x52Var = j62Var.N;
                    w52Var.e(false, true);
                    TLRPC.messages_Messages messages_messages = (TLRPC.messages_Messages) tLObject;
                    i62Var.K = messages_messages.next_rate;
                    int i5 = k5Var.a;
                    x52 x52Var2 = x52Var;
                    sr7.a0(i5).q1(messages_messages.users, messages_messages.chats, true, true);
                    ep7.s1(i5).k4(messages_messages.users, false);
                    ep7.s1(i5).d4(messages_messages.chats, false);
                    if (!z3) {
                        arrayList10.clear();
                        sparseArray.clear();
                        arrayList7.clear();
                        hashMap.clear();
                    }
                    int i6 = messages_messages.count;
                    i62Var.O = str;
                    int size = arrayList4.size();
                    int i7 = 0;
                    while (i7 < size) {
                        ug7 ug7Var = (ug7) arrayList4.get(i7);
                        String str2 = ug7Var.Y;
                        ArrayList arrayList11 = (ArrayList) hashMap.get(str2);
                        ArrayList arrayList12 = arrayList4;
                        if (arrayList11 == null) {
                            arrayList = new ArrayList();
                            hashMap.put(str2, arrayList);
                            arrayList7.add(str2);
                        } else {
                            arrayList = arrayList11;
                        }
                        arrayList.add(ug7Var);
                        arrayList10.add(ug7Var);
                        sparseArray.put(ug7Var.f1(), ug7Var);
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
                    i62Var.Z = z2;
                    if (arrayList10.isEmpty()) {
                        if (TextUtils.isEmpty(i62Var.O) && this.f == 0 && j == 0) {
                            h7b h7bVar = w52Var.d;
                            mi6 mi6Var = w52Var.e;
                            h7bVar.setText(on6.M0(2131745405, null));
                            mi6Var.setVisibility(0);
                            mi6Var.setText(on6.M0(2131745410, null));
                        } else {
                            h7b h7bVar2 = w52Var.d;
                            mi6 mi6Var2 = w52Var.e;
                            h7bVar2.setText(on6.M0(2131745404, null));
                            mi6Var2.setVisibility(0);
                            mi6Var2.setText(on6.M0(2131745411, null));
                        }
                    }
                    if (!z3) {
                        arrayList9.clear();
                        if (arrayList5 != null) {
                            arrayList9.addAll(arrayList5);
                        }
                        if (str.length() >= 3 && (on6.M0(2131745505, null).toLowerCase().startsWith(str) || "saved messages".startsWith(str))) {
                            int i8 = 0;
                            while (true) {
                                if (i8 < arrayList9.size()) {
                                    if (!(arrayList9.get(i8) instanceof TLRPC.User) || ztc.h(ztc.w0).f().id != ((TLRPC.User) arrayList9.get(i8)).id) {
                                        i8++;
                                    }
                                } else {
                                    arrayList9.add(0, ztc.h(ztc.w0).f());
                                }
                            }
                        }
                        arrayList8.clear();
                        arrayList8.addAll(arrayList6);
                        i62Var.a0(arrayList9, arrayList8, TextUtils.isEmpty(i62Var.O));
                    }
                    int i9 = -1;
                    int i10 = 0;
                    js4 js4Var = null;
                    while (true) {
                        x52 x52Var3 = x52Var2;
                        if (i10 < size) {
                            View childAt = x52Var3.getChildAt(i10);
                            if (childAt instanceof js4) {
                                i9 = RecyclerView.U(childAt);
                                js4Var = childAt;
                            }
                            i10++;
                            x52Var2 = x52Var3;
                        } else {
                            if (js4Var != null) {
                                x52Var3.removeView(js4Var);
                            }
                            if ((j62Var.b0.getVisibility() == 0 && x52Var3.getChildCount() <= 1) || js4Var != null) {
                                j62Var.getViewTreeObserver().addOnPreDrawListener(new g62(i62Var, js4Var, i9, (byte) 0));
                            }
                            i62Var.f();
                            return;
                        }
                    }
                } else {
                    return;
                }
                break;
        }
    }

    public ki1(i62 i62Var, int i, TLRPC.TL_error tL_error, TLObject tLObject, k5 k5Var, boolean z, String str, ArrayList arrayList, long j, long j2, ArrayList arrayList2, ArrayList arrayList3) {
        this.n = i62Var;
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
