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
public final class gh1 implements Runnable {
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

    public gh1(b61 b61Var, TLObject tLObject, int i, long j, ly0 ly0Var, TL_payments.starRefProgram starrefprogram, long j2, boolean z, Context context, stb stbVar, TLRPC.User user, TLRPC.TL_error tL_error) {
        this.n = b61Var;
        this.d = tLObject;
        this.b = i;
        this.f = j;
        this.r = ly0Var;
        this.s = starrefprogram;
        this.h = j2;
        this.e = z;
        this.w = context;
        this.x = stbVar;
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
                ly0 ly0Var = (ly0) obj5;
                TL_payments.starRefProgram starrefprogram = (TL_payments.starRefProgram) obj4;
                Context context = (Context) obj3;
                stb stbVar = (stb) obj2;
                TLRPC.User user = (TLRPC.User) obj;
                ((b61) obj6).setLoading(false);
                if (tLObject instanceof TL_payments.connectedStarRefBots) {
                    TL_payments.connectedStarRefBots connectedstarrefbots = (TL_payments.connectedStarRefBots) tLObject;
                    int i = this.b;
                    ju0 g = ju0.g(i);
                    long j2 = this.f;
                    gu0 d = g.d(j2);
                    int i2 = d.a;
                    ah7.s1(i2).k4(connectedstarrefbots.users, false);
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
                    es7.f(i2).k(239, Long.valueOf(d.b));
                    d.a();
                    ly0Var.dismiss();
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
                    if ((j != j2 || z3) && (S = LaunchActivity.S()) != null && (!(S instanceof ph1) || ((ph1) S).S != j2)) {
                        S.presentFragment(new ph1(j2));
                    }
                    if (connectedbotstarref != null) {
                        hu0 e = ju0.g(i).e(j2);
                        long j3 = connectedbotstarref.bot_id;
                        ArrayList arrayList3 = e.e;
                        int i4 = 0;
                        while (true) {
                            if (i4 < arrayList3.size()) {
                                if (((TL_payments.starRefProgram) arrayList3.get(i4)).bot_id == j3) {
                                    arrayList3.remove(i4);
                                    e.c--;
                                    es7.f(e.a).k(238, Long.valueOf(e.b));
                                } else {
                                    i4++;
                                }
                            }
                        }
                        new c41(ph1.K0(context, i, connectedbotstarref, j2, stbVar).E, stbVar).V(Arrays.asList(user), qf6.M0(2131754320, null), qf6.M0(2131754321, null), null).j();
                        return;
                    }
                    return;
                } else if (tL_error != null) {
                    op8.u(ly0Var.E, stbVar, tL_error, false);
                    return;
                } else {
                    return;
                }
            default:
                c52 c52Var = (c52) obj6;
                k5 k5Var = (k5) obj5;
                String str = (String) obj4;
                ArrayList arrayList4 = (ArrayList) obj3;
                ArrayList arrayList5 = (ArrayList) obj2;
                ArrayList arrayList6 = (ArrayList) obj;
                ArrayList arrayList7 = c52Var.Q;
                SparseArray sparseArray = c52Var.P;
                ArrayList arrayList8 = c52Var.N;
                HashMap hashMap = c52Var.R;
                ArrayList arrayList9 = c52Var.M;
                ArrayList arrayList10 = c52Var.O;
                d52 d52Var = c52Var.Y;
                if (this.b == c52Var.U) {
                    c52Var.T = false;
                    q42 q42Var = d52Var.a0;
                    if (tL_error != null) {
                        q42Var.d.setText(qf6.M0(2131745512, null));
                        q42Var.e.setVisibility(0);
                        q42Var.e.setText(qf6.M0(2131745519, null));
                        q42Var.e(false, true);
                        return;
                    }
                    r42 r42Var = d52Var.K;
                    q42Var.e(false, true);
                    TLRPC.messages_Messages messages_messages = (TLRPC.messages_Messages) tLObject;
                    c52Var.H = messages_messages.next_rate;
                    int i5 = k5Var.a;
                    r42 r42Var2 = r42Var;
                    pj7.a0(i5).o1(messages_messages.users, messages_messages.chats, true, true);
                    ah7.s1(i5).k4(messages_messages.users, false);
                    ah7.s1(i5).d4(messages_messages.chats, false);
                    if (!z3) {
                        arrayList10.clear();
                        sparseArray.clear();
                        arrayList7.clear();
                        hashMap.clear();
                    }
                    int i6 = messages_messages.count;
                    c52Var.L = str;
                    int size = arrayList4.size();
                    int i7 = 0;
                    while (i7 < size) {
                        u87 u87Var = (u87) arrayList4.get(i7);
                        String str2 = u87Var.Y;
                        ArrayList arrayList11 = (ArrayList) hashMap.get(str2);
                        ArrayList arrayList12 = arrayList4;
                        if (arrayList11 == null) {
                            arrayList = new ArrayList();
                            hashMap.put(str2, arrayList);
                            arrayList7.add(str2);
                        } else {
                            arrayList = arrayList11;
                        }
                        arrayList.add(u87Var);
                        arrayList10.add(u87Var);
                        sparseArray.put(u87Var.f1(), u87Var);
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
                    c52Var.W = z2;
                    if (arrayList10.isEmpty()) {
                        if (TextUtils.isEmpty(c52Var.L) && this.f == 0 && j == 0) {
                            lva lvaVar = q42Var.d;
                            oa6 oa6Var = q42Var.e;
                            lvaVar.setText(qf6.M0(2131745513, null));
                            oa6Var.setVisibility(0);
                            oa6Var.setText(qf6.M0(2131745518, null));
                        } else {
                            lva lvaVar2 = q42Var.d;
                            oa6 oa6Var2 = q42Var.e;
                            lvaVar2.setText(qf6.M0(2131745512, null));
                            oa6Var2.setVisibility(0);
                            oa6Var2.setText(qf6.M0(2131745519, null));
                        }
                    }
                    if (!z3) {
                        arrayList9.clear();
                        if (arrayList5 != null) {
                            arrayList9.addAll(arrayList5);
                        }
                        if (str.length() >= 3 && (qf6.M0(2131745613, null).toLowerCase().startsWith(str) || "saved messages".startsWith(str))) {
                            int i8 = 0;
                            while (true) {
                                if (i8 < arrayList9.size()) {
                                    if (!(arrayList9.get(i8) instanceof TLRPC.User) || ygc.h(ygc.t0).f().id != ((TLRPC.User) arrayList9.get(i8)).id) {
                                        i8++;
                                    }
                                } else {
                                    arrayList9.add(0, ygc.h(ygc.t0).f());
                                }
                            }
                        }
                        arrayList8.clear();
                        arrayList8.addAll(arrayList6);
                        c52Var.a0(arrayList9, arrayList8, TextUtils.isEmpty(c52Var.L));
                    }
                    int i9 = -1;
                    int i10 = 0;
                    mn4 mn4Var = null;
                    while (true) {
                        r42 r42Var3 = r42Var2;
                        if (i10 < size) {
                            View childAt = r42Var3.getChildAt(i10);
                            if (childAt instanceof mn4) {
                                i9 = RecyclerView.S(childAt);
                                mn4Var = childAt;
                            }
                            i10++;
                            r42Var2 = r42Var3;
                        } else {
                            if (mn4Var != null) {
                                r42Var3.removeView(mn4Var);
                            }
                            if ((d52Var.V.getVisibility() == 0 && r42Var3.getChildCount() <= 1) || mn4Var != null) {
                                d52Var.getViewTreeObserver().addOnPreDrawListener(new a52(c52Var, mn4Var, i9, (byte) 0));
                            }
                            c52Var.f();
                            return;
                        }
                    }
                } else {
                    return;
                }
                break;
        }
    }

    public gh1(c52 c52Var, int i, TLRPC.TL_error tL_error, TLObject tLObject, k5 k5Var, boolean z, String str, ArrayList arrayList, long j, long j2, ArrayList arrayList2, ArrayList arrayList3) {
        this.n = c52Var;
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
