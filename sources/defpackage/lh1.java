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
public final class lh1 implements Runnable {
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

    public lh1(g61 g61Var, TLObject tLObject, int i, long j, qy0 qy0Var, TL_payments.starRefProgram starrefprogram, long j2, boolean z, Context context, nvb nvbVar, TLRPC.User user, TLRPC.TL_error tL_error) {
        this.n = g61Var;
        this.d = tLObject;
        this.b = i;
        this.f = j;
        this.r = qy0Var;
        this.s = starrefprogram;
        this.h = j2;
        this.e = z;
        this.w = context;
        this.x = nvbVar;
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
                qy0 qy0Var = (qy0) obj5;
                TL_payments.starRefProgram starrefprogram = (TL_payments.starRefProgram) obj4;
                Context context = (Context) obj3;
                nvb nvbVar = (nvb) obj2;
                TLRPC.User user = (TLRPC.User) obj;
                ((g61) obj6).setLoading(false);
                if (tLObject instanceof TL_payments.connectedStarRefBots) {
                    TL_payments.connectedStarRefBots connectedstarrefbots = (TL_payments.connectedStarRefBots) tLObject;
                    int i = this.b;
                    ou0 g = ou0.g(i);
                    long j2 = this.f;
                    lu0 d = g.d(j2);
                    int i2 = d.a;
                    qh7.s1(i2).k4(connectedstarrefbots.users, false);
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
                    yt7.f(i2).k(241, Long.valueOf(d.b));
                    d.a();
                    qy0Var.dismiss();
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
                    if ((j != j2 || z3) && (S = LaunchActivity.S()) != null && (!(S instanceof uh1) || ((uh1) S).S != j2)) {
                        S.presentFragment(new uh1(j2));
                    }
                    if (connectedbotstarref != null) {
                        mu0 e = ou0.g(i).e(j2);
                        long j3 = connectedbotstarref.bot_id;
                        ArrayList arrayList3 = e.e;
                        int i4 = 0;
                        while (true) {
                            if (i4 < arrayList3.size()) {
                                if (((TL_payments.starRefProgram) arrayList3.get(i4)).bot_id == j3) {
                                    arrayList3.remove(i4);
                                    e.c--;
                                    yt7.f(e.a).k(240, Long.valueOf(e.b));
                                } else {
                                    i4++;
                                }
                            }
                        }
                        new h41(uh1.K0(context, i, connectedbotstarref, j2, nvbVar).E, nvbVar).V(Arrays.asList(user), fg6.M0(2131754320, null), fg6.M0(2131754321, null), null).j();
                        return;
                    }
                    return;
                } else if (tL_error != null) {
                    er8.u(qy0Var.E, nvbVar, tL_error, false);
                    return;
                } else {
                    return;
                }
            default:
                g52 g52Var = (g52) obj6;
                k5 k5Var = (k5) obj5;
                String str = (String) obj4;
                ArrayList arrayList4 = (ArrayList) obj3;
                ArrayList arrayList5 = (ArrayList) obj2;
                ArrayList arrayList6 = (ArrayList) obj;
                ArrayList arrayList7 = g52Var.Q;
                SparseArray sparseArray = g52Var.P;
                ArrayList arrayList8 = g52Var.N;
                HashMap hashMap = g52Var.R;
                ArrayList arrayList9 = g52Var.M;
                ArrayList arrayList10 = g52Var.O;
                h52 h52Var = g52Var.Y;
                if (this.b == g52Var.U) {
                    g52Var.T = false;
                    u42 u42Var = h52Var.a0;
                    if (tL_error != null) {
                        u42Var.d.setText(fg6.M0(2131745473, null));
                        u42Var.e.setVisibility(0);
                        u42Var.e.setText(fg6.M0(2131745480, null));
                        u42Var.e(false, true);
                        return;
                    }
                    v42 v42Var = h52Var.K;
                    u42Var.e(false, true);
                    TLRPC.messages_Messages messages_messages = (TLRPC.messages_Messages) tLObject;
                    g52Var.H = messages_messages.next_rate;
                    int i5 = k5Var.a;
                    v42 v42Var2 = v42Var;
                    gk7.a0(i5).o1(messages_messages.users, messages_messages.chats, true, true);
                    qh7.s1(i5).k4(messages_messages.users, false);
                    qh7.s1(i5).d4(messages_messages.chats, false);
                    if (!z3) {
                        arrayList10.clear();
                        sparseArray.clear();
                        arrayList7.clear();
                        hashMap.clear();
                    }
                    int i6 = messages_messages.count;
                    g52Var.L = str;
                    int size = arrayList4.size();
                    int i7 = 0;
                    while (i7 < size) {
                        k97 k97Var = (k97) arrayList4.get(i7);
                        String str2 = k97Var.Y;
                        ArrayList arrayList11 = (ArrayList) hashMap.get(str2);
                        ArrayList arrayList12 = arrayList4;
                        if (arrayList11 == null) {
                            arrayList = new ArrayList();
                            hashMap.put(str2, arrayList);
                            arrayList7.add(str2);
                        } else {
                            arrayList = arrayList11;
                        }
                        arrayList.add(k97Var);
                        arrayList10.add(k97Var);
                        sparseArray.put(k97Var.f1(), k97Var);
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
                    g52Var.W = z2;
                    if (arrayList10.isEmpty()) {
                        if (TextUtils.isEmpty(g52Var.L) && this.f == 0 && j == 0) {
                            hxa hxaVar = u42Var.d;
                            db6 db6Var = u42Var.e;
                            hxaVar.setText(fg6.M0(2131745474, null));
                            db6Var.setVisibility(0);
                            db6Var.setText(fg6.M0(2131745479, null));
                        } else {
                            hxa hxaVar2 = u42Var.d;
                            db6 db6Var2 = u42Var.e;
                            hxaVar2.setText(fg6.M0(2131745473, null));
                            db6Var2.setVisibility(0);
                            db6Var2.setText(fg6.M0(2131745480, null));
                        }
                    }
                    if (!z3) {
                        arrayList9.clear();
                        if (arrayList5 != null) {
                            arrayList9.addAll(arrayList5);
                        }
                        if (str.length() >= 3 && (fg6.M0(2131745574, null).toLowerCase().startsWith(str) || "saved messages".startsWith(str))) {
                            int i8 = 0;
                            while (true) {
                                if (i8 < arrayList9.size()) {
                                    if (!(arrayList9.get(i8) instanceof TLRPC.User) || uic.h(uic.t0).f().id != ((TLRPC.User) arrayList9.get(i8)).id) {
                                        i8++;
                                    }
                                } else {
                                    arrayList9.add(0, uic.h(uic.t0).f());
                                }
                            }
                        }
                        arrayList8.clear();
                        arrayList8.addAll(arrayList6);
                        g52Var.a0(arrayList9, arrayList8, TextUtils.isEmpty(g52Var.L));
                    }
                    int i9 = -1;
                    int i10 = 0;
                    wn4 wn4Var = null;
                    while (true) {
                        v42 v42Var3 = v42Var2;
                        if (i10 < size) {
                            View childAt = v42Var3.getChildAt(i10);
                            if (childAt instanceof wn4) {
                                i9 = RecyclerView.S(childAt);
                                wn4Var = childAt;
                            }
                            i10++;
                            v42Var2 = v42Var3;
                        } else {
                            if (wn4Var != null) {
                                v42Var3.removeView(wn4Var);
                            }
                            if ((h52Var.V.getVisibility() == 0 && v42Var3.getChildCount() <= 1) || wn4Var != null) {
                                h52Var.getViewTreeObserver().addOnPreDrawListener(new e52(g52Var, wn4Var, i9, (byte) 0));
                            }
                            g52Var.f();
                            return;
                        }
                    }
                } else {
                    return;
                }
                break;
        }
    }

    public lh1(g52 g52Var, int i, TLRPC.TL_error tL_error, TLObject tLObject, k5 k5Var, boolean z, String str, ArrayList arrayList, long j, long j2, ArrayList arrayList2, ArrayList arrayList3) {
        this.n = g52Var;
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
