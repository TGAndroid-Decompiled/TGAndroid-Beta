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

    public ph1(l61 l61Var, TLObject tLObject, int i, long j, vy0 vy0Var, TL_payments.starRefProgram starrefprogram, long j2, boolean z, Context context, iwb iwbVar, TLRPC.User user, TLRPC.TL_error tL_error) {
        this.n = l61Var;
        this.d = tLObject;
        this.b = i;
        this.f = j;
        this.r = vy0Var;
        this.s = starrefprogram;
        this.h = j2;
        this.e = z;
        this.w = context;
        this.x = iwbVar;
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
                vy0 vy0Var = (vy0) obj5;
                TL_payments.starRefProgram starrefprogram = (TL_payments.starRefProgram) obj4;
                Context context = (Context) obj3;
                iwb iwbVar = (iwb) obj2;
                TLRPC.User user = (TLRPC.User) obj;
                ((l61) obj6).setLoading(false);
                if (tLObject instanceof TL_payments.connectedStarRefBots) {
                    TL_payments.connectedStarRefBots connectedstarrefbots = (TL_payments.connectedStarRefBots) tLObject;
                    int i = this.b;
                    tu0 g = tu0.g(i);
                    long j2 = this.f;
                    qu0 d = g.d(j2);
                    int i2 = d.a;
                    xi7.s1(i2).k4(connectedstarrefbots.users, false);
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
                    dv7.f(i2).k(241, Long.valueOf(d.b));
                    d.a();
                    vy0Var.dismiss();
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
                    if ((j != j2 || z3) && (S = LaunchActivity.S()) != null && (!(S instanceof yh1) || ((yh1) S).S != j2)) {
                        S.presentFragment(new yh1(j2));
                    }
                    if (connectedbotstarref != null) {
                        ru0 e = tu0.g(i).e(j2);
                        long j3 = connectedbotstarref.bot_id;
                        ArrayList arrayList3 = e.e;
                        int i4 = 0;
                        while (true) {
                            if (i4 < arrayList3.size()) {
                                if (((TL_payments.starRefProgram) arrayList3.get(i4)).bot_id == j3) {
                                    arrayList3.remove(i4);
                                    e.c--;
                                    dv7.f(e.a).k(240, Long.valueOf(e.b));
                                } else {
                                    i4++;
                                }
                            }
                        }
                        new m41(yh1.K0(context, i, connectedbotstarref, j2, iwbVar).E, iwbVar).V(Arrays.asList(user), kh6.M0(2131754320, null), kh6.M0(2131754321, null), null).j();
                        return;
                    }
                    return;
                } else if (tL_error != null) {
                    js8.u(vy0Var.E, iwbVar, tL_error, false);
                    return;
                } else {
                    return;
                }
            default:
                k52 k52Var = (k52) obj6;
                k5 k5Var = (k5) obj5;
                String str = (String) obj4;
                ArrayList arrayList4 = (ArrayList) obj3;
                ArrayList arrayList5 = (ArrayList) obj2;
                ArrayList arrayList6 = (ArrayList) obj;
                ArrayList arrayList7 = k52Var.Q;
                SparseArray sparseArray = k52Var.P;
                ArrayList arrayList8 = k52Var.N;
                HashMap hashMap = k52Var.R;
                ArrayList arrayList9 = k52Var.M;
                ArrayList arrayList10 = k52Var.O;
                l52 l52Var = k52Var.Y;
                if (this.b == k52Var.U) {
                    k52Var.T = false;
                    y42 y42Var = l52Var.a0;
                    if (tL_error != null) {
                        y42Var.d.setText(kh6.M0(2131745464, null));
                        y42Var.e.setVisibility(0);
                        y42Var.e.setText(kh6.M0(2131745471, null));
                        y42Var.e(false, true);
                        return;
                    }
                    z42 z42Var = l52Var.K;
                    y42Var.e(false, true);
                    TLRPC.messages_Messages messages_messages = (TLRPC.messages_Messages) tLObject;
                    k52Var.H = messages_messages.next_rate;
                    int i5 = k5Var.a;
                    z42 z42Var2 = z42Var;
                    ml7.a0(i5).o1(messages_messages.users, messages_messages.chats, true, true);
                    xi7.s1(i5).k4(messages_messages.users, false);
                    xi7.s1(i5).d4(messages_messages.chats, false);
                    if (!z3) {
                        arrayList10.clear();
                        sparseArray.clear();
                        arrayList7.clear();
                        hashMap.clear();
                    }
                    int i6 = messages_messages.count;
                    k52Var.L = str;
                    int size = arrayList4.size();
                    int i7 = 0;
                    while (i7 < size) {
                        pa7 pa7Var = (pa7) arrayList4.get(i7);
                        String str2 = pa7Var.Y;
                        ArrayList arrayList11 = (ArrayList) hashMap.get(str2);
                        ArrayList arrayList12 = arrayList4;
                        if (arrayList11 == null) {
                            arrayList = new ArrayList();
                            hashMap.put(str2, arrayList);
                            arrayList7.add(str2);
                        } else {
                            arrayList = arrayList11;
                        }
                        arrayList.add(pa7Var);
                        arrayList10.add(pa7Var);
                        sparseArray.put(pa7Var.f1(), pa7Var);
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
                    k52Var.W = z2;
                    if (arrayList10.isEmpty()) {
                        if (TextUtils.isEmpty(k52Var.L) && this.f == 0 && j == 0) {
                            dya dyaVar = y42Var.d;
                            ic6 ic6Var = y42Var.e;
                            dyaVar.setText(kh6.M0(2131745465, null));
                            ic6Var.setVisibility(0);
                            ic6Var.setText(kh6.M0(2131745470, null));
                        } else {
                            dya dyaVar2 = y42Var.d;
                            ic6 ic6Var2 = y42Var.e;
                            dyaVar2.setText(kh6.M0(2131745464, null));
                            ic6Var2.setVisibility(0);
                            ic6Var2.setText(kh6.M0(2131745471, null));
                        }
                    }
                    if (!z3) {
                        arrayList9.clear();
                        if (arrayList5 != null) {
                            arrayList9.addAll(arrayList5);
                        }
                        if (str.length() >= 3 && (kh6.M0(2131745565, null).toLowerCase().startsWith(str) || "saved messages".startsWith(str))) {
                            int i8 = 0;
                            while (true) {
                                if (i8 < arrayList9.size()) {
                                    if (!(arrayList9.get(i8) instanceof TLRPC.User) || njc.h(njc.t0).f().id != ((TLRPC.User) arrayList9.get(i8)).id) {
                                        i8++;
                                    }
                                } else {
                                    arrayList9.add(0, njc.h(njc.t0).f());
                                }
                            }
                        }
                        arrayList8.clear();
                        arrayList8.addAll(arrayList6);
                        k52Var.a0(arrayList9, arrayList8, TextUtils.isEmpty(k52Var.L));
                    }
                    int i9 = -1;
                    int i10 = 0;
                    bo4 bo4Var = null;
                    while (true) {
                        z42 z42Var3 = z42Var2;
                        if (i10 < size) {
                            View childAt = z42Var3.getChildAt(i10);
                            if (childAt instanceof bo4) {
                                i9 = RecyclerView.S(childAt);
                                bo4Var = childAt;
                            }
                            i10++;
                            z42Var2 = z42Var3;
                        } else {
                            if (bo4Var != null) {
                                z42Var3.removeView(bo4Var);
                            }
                            if ((l52Var.V.getVisibility() == 0 && z42Var3.getChildCount() <= 1) || bo4Var != null) {
                                l52Var.getViewTreeObserver().addOnPreDrawListener(new i52(k52Var, bo4Var, i9, (byte) 0));
                            }
                            k52Var.f();
                            return;
                        }
                    }
                } else {
                    return;
                }
                break;
        }
    }

    public ph1(k52 k52Var, int i, TLRPC.TL_error tL_error, TLObject tLObject, k5 k5Var, boolean z, String str, ArrayList arrayList, long j, long j2, ArrayList arrayList2, ArrayList arrayList3) {
        this.n = k52Var;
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
