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
public final class nh1 implements Runnable {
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

    public nh1(l61 l61Var, TLObject tLObject, int i, long j, ry0 ry0Var, TL_payments.starRefProgram starrefprogram, long j2, boolean z, Context context, k0c k0cVar, TLRPC.User user, TLRPC.TL_error tL_error) {
        this.n = l61Var;
        this.d = tLObject;
        this.b = i;
        this.f = j;
        this.r = ry0Var;
        this.s = starrefprogram;
        this.h = j2;
        this.e = z;
        this.w = context;
        this.x = k0cVar;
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
                ry0 ry0Var = (ry0) obj5;
                TL_payments.starRefProgram starrefprogram = (TL_payments.starRefProgram) obj4;
                Context context = (Context) obj3;
                k0c k0cVar = (k0c) obj2;
                TLRPC.User user = (TLRPC.User) obj;
                ((l61) obj6).setLoading(false);
                if (tLObject instanceof TL_payments.connectedStarRefBots) {
                    TL_payments.connectedStarRefBots connectedstarrefbots = (TL_payments.connectedStarRefBots) tLObject;
                    int i = this.b;
                    pu0 g = pu0.g(i);
                    long j2 = this.f;
                    mu0 d = g.d(j2);
                    int i2 = d.a;
                    pk7.u1(i2).m4(connectedstarrefbots.users, false);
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
                    xw7.f(i2).k(244, Long.valueOf(d.b));
                    d.a();
                    ry0Var.dismiss();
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
                    if ((j != j2 || z3) && (T = LaunchActivity.T()) != null && (!(T instanceof wh1) || ((wh1) T).S != j2)) {
                        T.presentFragment(new wh1(j2));
                    }
                    if (connectedbotstarref != null) {
                        nu0 e = pu0.g(i).e(j2);
                        long j3 = connectedbotstarref.bot_id;
                        ArrayList arrayList3 = e.e;
                        int i4 = 0;
                        while (true) {
                            if (i4 < arrayList3.size()) {
                                if (((TL_payments.starRefProgram) arrayList3.get(i4)).bot_id == j3) {
                                    arrayList3.remove(i4);
                                    e.c--;
                                    xw7.f(e.a).k(243, Long.valueOf(e.b));
                                } else {
                                    i4++;
                                }
                            }
                        }
                        new j41(wh1.L0(context, i, connectedbotstarref, j2, k0cVar).E, k0cVar).V(Arrays.asList(user), wi6.M0(2131754320, null), wi6.M0(2131754321, null), null).j();
                        return;
                    }
                    return;
                } else if (tL_error != null) {
                    vu8.v(ry0Var.E, k0cVar, tL_error, false);
                    return;
                } else {
                    return;
                }
            default:
                a52 a52Var = (a52) obj6;
                k5 k5Var = (k5) obj5;
                String str = (String) obj4;
                ArrayList arrayList4 = (ArrayList) obj3;
                ArrayList arrayList5 = (ArrayList) obj2;
                ArrayList arrayList6 = (ArrayList) obj;
                ArrayList arrayList7 = a52Var.Q;
                SparseArray sparseArray = a52Var.P;
                ArrayList arrayList8 = a52Var.N;
                HashMap hashMap = a52Var.R;
                ArrayList arrayList9 = a52Var.M;
                ArrayList arrayList10 = a52Var.O;
                b52 b52Var = a52Var.Y;
                if (this.b == a52Var.U) {
                    a52Var.T = false;
                    o42 o42Var = b52Var.a0;
                    if (tL_error != null) {
                        o42Var.d.setText(wi6.M0(2131745390, null));
                        o42Var.e.setVisibility(0);
                        o42Var.e.setText(wi6.M0(2131745397, null));
                        o42Var.e(false, true);
                        return;
                    }
                    p42 p42Var = b52Var.K;
                    o42Var.e(false, true);
                    TLRPC.messages_Messages messages_messages = (TLRPC.messages_Messages) tLObject;
                    a52Var.H = messages_messages.next_rate;
                    int i5 = k5Var.a;
                    p42 p42Var2 = p42Var;
                    en7.a0(i5).q1(messages_messages.users, messages_messages.chats, true, true);
                    pk7.u1(i5).m4(messages_messages.users, false);
                    pk7.u1(i5).f4(messages_messages.chats, false);
                    if (!z3) {
                        arrayList10.clear();
                        sparseArray.clear();
                        arrayList7.clear();
                        hashMap.clear();
                    }
                    int i6 = messages_messages.count;
                    a52Var.L = str;
                    int size = arrayList4.size();
                    int i7 = 0;
                    while (i7 < size) {
                        fc7 fc7Var = (fc7) arrayList4.get(i7);
                        String str2 = fc7Var.Y;
                        ArrayList arrayList11 = (ArrayList) hashMap.get(str2);
                        ArrayList arrayList12 = arrayList4;
                        if (arrayList11 == null) {
                            arrayList = new ArrayList();
                            hashMap.put(str2, arrayList);
                            arrayList7.add(str2);
                        } else {
                            arrayList = arrayList11;
                        }
                        arrayList.add(fc7Var);
                        arrayList10.add(fc7Var);
                        sparseArray.put(fc7Var.i1(), fc7Var);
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
                    a52Var.W = z2;
                    if (arrayList10.isEmpty()) {
                        if (TextUtils.isEmpty(a52Var.L) && this.f == 0 && j == 0) {
                            j1b j1bVar = o42Var.d;
                            ud6 ud6Var = o42Var.e;
                            j1bVar.setText(wi6.M0(2131745391, null));
                            ud6Var.setVisibility(0);
                            ud6Var.setText(wi6.M0(2131745396, null));
                        } else {
                            j1b j1bVar2 = o42Var.d;
                            ud6 ud6Var2 = o42Var.e;
                            j1bVar2.setText(wi6.M0(2131745390, null));
                            ud6Var2.setVisibility(0);
                            ud6Var2.setText(wi6.M0(2131745397, null));
                        }
                    }
                    if (!z3) {
                        arrayList9.clear();
                        if (arrayList5 != null) {
                            arrayList9.addAll(arrayList5);
                        }
                        if (str.length() >= 3 && (wi6.M0(2131745491, null).toLowerCase().startsWith(str) || "saved messages".startsWith(str))) {
                            int i8 = 0;
                            while (true) {
                                if (i8 < arrayList9.size()) {
                                    if (!(arrayList9.get(i8) instanceof TLRPC.User) || znc.h(znc.t0).f().id != ((TLRPC.User) arrayList9.get(i8)).id) {
                                        i8++;
                                    }
                                } else {
                                    arrayList9.add(0, znc.h(znc.t0).f());
                                }
                            }
                        }
                        arrayList8.clear();
                        arrayList8.addAll(arrayList6);
                        a52Var.a0(arrayList9, arrayList8, TextUtils.isEmpty(a52Var.L));
                    }
                    int i9 = -1;
                    int i10 = 0;
                    po4 po4Var = null;
                    while (true) {
                        p42 p42Var3 = p42Var2;
                        if (i10 < size) {
                            View childAt = p42Var3.getChildAt(i10);
                            if (childAt instanceof po4) {
                                i9 = RecyclerView.U(childAt);
                                po4Var = childAt;
                            }
                            i10++;
                            p42Var2 = p42Var3;
                        } else {
                            if (po4Var != null) {
                                p42Var3.removeView(po4Var);
                            }
                            if ((b52Var.V.getVisibility() == 0 && p42Var3.getChildCount() <= 1) || po4Var != null) {
                                b52Var.getViewTreeObserver().addOnPreDrawListener(new y42(a52Var, po4Var, i9, (byte) 0));
                            }
                            a52Var.f();
                            return;
                        }
                    }
                } else {
                    return;
                }
                break;
        }
    }

    public nh1(a52 a52Var, int i, TLRPC.TL_error tL_error, TLObject tLObject, k5 k5Var, boolean z, String str, ArrayList arrayList, long j, long j2, ArrayList arrayList2, ArrayList arrayList3) {
        this.n = a52Var;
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
