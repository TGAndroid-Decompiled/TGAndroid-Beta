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
public final class gj1 implements Runnable {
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

    public gj1(d81 d81Var, TLObject tLObject, int i, long j, h01 h01Var, TL_payments.starRefProgram starrefprogram, long j2, boolean z, Context context, z6c z6cVar, TLRPC.User user, TLRPC.TL_error tL_error) {
        this.n = d81Var;
        this.d = tLObject;
        this.b = i;
        this.f = j;
        this.r = h01Var;
        this.s = starrefprogram;
        this.h = j2;
        this.e = z;
        this.w = context;
        this.x = z6cVar;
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
                h01 h01Var = (h01) obj5;
                TL_payments.starRefProgram starrefprogram = (TL_payments.starRefProgram) obj4;
                Context context = (Context) obj3;
                z6c z6cVar = (z6c) obj2;
                TLRPC.User user = (TLRPC.User) obj;
                ((d81) obj6).setLoading(false);
                if (tLObject instanceof TL_payments.connectedStarRefBots) {
                    TL_payments.connectedStarRefBots connectedstarrefbots = (TL_payments.connectedStarRefBots) tLObject;
                    int i = this.b;
                    fw0 g = fw0.g(i);
                    long j2 = this.f;
                    cw0 d = g.d(j2);
                    int i2 = d.a;
                    cq7.w1(i2).p4(connectedstarrefbots.users, false);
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
                    v28.f(i2).k(244, Long.valueOf(d.b));
                    d.a();
                    h01Var.dismiss();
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
                    if ((j != j2 || z3) && (T = LaunchActivity.T()) != null && (!(T instanceof pj1) || ((pj1) T).V != j2)) {
                        T.presentFragment(new pj1(j2));
                    }
                    if (connectedbotstarref != null) {
                        dw0 e = fw0.g(i).e(j2);
                        long j3 = connectedbotstarref.bot_id;
                        ArrayList arrayList3 = e.e;
                        int i4 = 0;
                        while (true) {
                            if (i4 < arrayList3.size()) {
                                if (((TL_payments.starRefProgram) arrayList3.get(i4)).bot_id == j3) {
                                    arrayList3.remove(i4);
                                    e.c--;
                                    v28.f(e.a).k(243, Long.valueOf(e.b));
                                } else {
                                    i4++;
                                }
                            }
                        }
                        new b61(pj1.S0(context, i, connectedbotstarref, j2, z6cVar).H, z6cVar).V(Arrays.asList(user), uo6.M0(2131754320, null), uo6.M0(2131754321, null), null).j();
                        return;
                    }
                    return;
                } else if (tL_error != null) {
                    k09.v(h01Var.H, z6cVar, tL_error, false);
                    return;
                } else {
                    return;
                }
            default:
                d72 d72Var = (d72) obj6;
                k5 k5Var = (k5) obj5;
                String str = (String) obj4;
                ArrayList arrayList4 = (ArrayList) obj3;
                ArrayList arrayList5 = (ArrayList) obj2;
                ArrayList arrayList6 = (ArrayList) obj;
                ArrayList arrayList7 = d72Var.T;
                SparseArray sparseArray = d72Var.S;
                ArrayList arrayList8 = d72Var.Q;
                HashMap hashMap = d72Var.U;
                ArrayList arrayList9 = d72Var.P;
                ArrayList arrayList10 = d72Var.R;
                e72 e72Var = d72Var.b0;
                if (this.b == d72Var.X) {
                    d72Var.W = false;
                    r62 r62Var = e72Var.d0;
                    if (tL_error != null) {
                        r62Var.d.setText(uo6.M0(2131745362, null));
                        r62Var.e.setVisibility(0);
                        r62Var.e.setText(uo6.M0(2131745369, null));
                        r62Var.e(false, true);
                        return;
                    }
                    s62 s62Var = e72Var.N;
                    r62Var.e(false, true);
                    TLRPC.messages_Messages messages_messages = (TLRPC.messages_Messages) tLObject;
                    d72Var.K = messages_messages.next_rate;
                    int i5 = k5Var.a;
                    s62 s62Var2 = s62Var;
                    qs7.a0(i5).q1(messages_messages.users, messages_messages.chats, true, true);
                    cq7.w1(i5).p4(messages_messages.users, false);
                    cq7.w1(i5).i4(messages_messages.chats, false);
                    if (!z3) {
                        arrayList10.clear();
                        sparseArray.clear();
                        arrayList7.clear();
                        hashMap.clear();
                    }
                    int i6 = messages_messages.count;
                    d72Var.O = str;
                    int size = arrayList4.size();
                    int i7 = 0;
                    while (i7 < size) {
                        qh7 qh7Var = (qh7) arrayList4.get(i7);
                        String str2 = qh7Var.Y;
                        ArrayList arrayList11 = (ArrayList) hashMap.get(str2);
                        ArrayList arrayList12 = arrayList4;
                        if (arrayList11 == null) {
                            arrayList = new ArrayList();
                            hashMap.put(str2, arrayList);
                            arrayList7.add(str2);
                        } else {
                            arrayList = arrayList11;
                        }
                        arrayList.add(qh7Var);
                        arrayList10.add(qh7Var);
                        sparseArray.put(qh7Var.i1(), qh7Var);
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
                    d72Var.Z = z2;
                    if (arrayList10.isEmpty()) {
                        if (TextUtils.isEmpty(d72Var.O) && this.f == 0 && j == 0) {
                            f8b f8bVar = r62Var.d;
                            tj6 tj6Var = r62Var.e;
                            f8bVar.setText(uo6.M0(2131745363, null));
                            tj6Var.setVisibility(0);
                            tj6Var.setText(uo6.M0(2131745368, null));
                        } else {
                            f8b f8bVar2 = r62Var.d;
                            tj6 tj6Var2 = r62Var.e;
                            f8bVar2.setText(uo6.M0(2131745362, null));
                            tj6Var2.setVisibility(0);
                            tj6Var2.setText(uo6.M0(2131745369, null));
                        }
                    }
                    if (!z3) {
                        arrayList9.clear();
                        if (arrayList5 != null) {
                            arrayList9.addAll(arrayList5);
                        }
                        if (str.length() >= 3 && (uo6.M0(2131745463, null).toLowerCase().startsWith(str) || "saved messages".startsWith(str))) {
                            int i8 = 0;
                            while (true) {
                                if (i8 < arrayList9.size()) {
                                    if (!(arrayList9.get(i8) instanceof TLRPC.User) || yuc.h(yuc.w0).f().id != ((TLRPC.User) arrayList9.get(i8)).id) {
                                        i8++;
                                    }
                                } else {
                                    arrayList9.add(0, yuc.h(yuc.w0).f());
                                }
                            }
                        }
                        arrayList8.clear();
                        arrayList8.addAll(arrayList6);
                        d72Var.a0(arrayList9, arrayList8, TextUtils.isEmpty(d72Var.O));
                    }
                    int i9 = -1;
                    int i10 = 0;
                    nt4 nt4Var = null;
                    while (true) {
                        s62 s62Var3 = s62Var2;
                        if (i10 < size) {
                            View childAt = s62Var3.getChildAt(i10);
                            if (childAt instanceof nt4) {
                                i9 = RecyclerView.U(childAt);
                                nt4Var = childAt;
                            }
                            i10++;
                            s62Var2 = s62Var3;
                        } else {
                            if (nt4Var != null) {
                                s62Var3.removeView(nt4Var);
                            }
                            if ((e72Var.b0.getVisibility() == 0 && s62Var3.getChildCount() <= 1) || nt4Var != null) {
                                e72Var.getViewTreeObserver().addOnPreDrawListener(new b72(d72Var, nt4Var, i9, (byte) 0));
                            }
                            d72Var.f();
                            return;
                        }
                    }
                } else {
                    return;
                }
                break;
        }
    }

    public gj1(d72 d72Var, int i, TLRPC.TL_error tL_error, TLObject tLObject, k5 k5Var, boolean z, String str, ArrayList arrayList, long j, long j2, ArrayList arrayList2, ArrayList arrayList3) {
        this.n = d72Var;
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
