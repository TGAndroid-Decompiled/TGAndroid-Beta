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
public final class fh1 implements Runnable {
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

    public fh1(b61 b61Var, TLObject tLObject, int i, long j, ly0 ly0Var, TL_payments.starRefProgram starrefprogram, long j2, boolean z, Context context, hvb hvbVar, TLRPC.User user, TLRPC.TL_error tL_error) {
        this.n = b61Var;
        this.d = tLObject;
        this.b = i;
        this.f = j;
        this.r = ly0Var;
        this.s = starrefprogram;
        this.h = j2;
        this.e = z;
        this.w = context;
        this.x = hvbVar;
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
                hvb hvbVar = (hvb) obj2;
                TLRPC.User user = (TLRPC.User) obj;
                ((b61) obj6).setLoading(false);
                if (tLObject instanceof TL_payments.connectedStarRefBots) {
                    TL_payments.connectedStarRefBots connectedstarrefbots = (TL_payments.connectedStarRefBots) tLObject;
                    int i = this.b;
                    ju0 g = ju0.g(i);
                    long j2 = this.f;
                    gu0 d = g.d(j2);
                    int i2 = d.a;
                    kh7.s1(i2).k4(connectedstarrefbots.users, false);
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
                    rt7.f(i2).k(241, Long.valueOf(d.b));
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
                    if ((j != j2 || z3) && (S = LaunchActivity.S()) != null && (!(S instanceof oh1) || ((oh1) S).S != j2)) {
                        S.presentFragment(new oh1(j2));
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
                                    rt7.f(e.a).k(240, Long.valueOf(e.b));
                                } else {
                                    i4++;
                                }
                            }
                        }
                        new c41(oh1.K0(context, i, connectedbotstarref, j2, hvbVar).E, hvbVar).V(Arrays.asList(user), ag6.M0(2131754320, null), ag6.M0(2131754321, null), null).j();
                        return;
                    }
                    return;
                } else if (tL_error != null) {
                    xq8.u(ly0Var.E, hvbVar, tL_error, false);
                    return;
                } else {
                    return;
                }
            default:
                b52 b52Var = (b52) obj6;
                k5 k5Var = (k5) obj5;
                String str = (String) obj4;
                ArrayList arrayList4 = (ArrayList) obj3;
                ArrayList arrayList5 = (ArrayList) obj2;
                ArrayList arrayList6 = (ArrayList) obj;
                ArrayList arrayList7 = b52Var.Q;
                SparseArray sparseArray = b52Var.P;
                ArrayList arrayList8 = b52Var.N;
                HashMap hashMap = b52Var.R;
                ArrayList arrayList9 = b52Var.M;
                ArrayList arrayList10 = b52Var.O;
                c52 c52Var = b52Var.Y;
                if (this.b == b52Var.U) {
                    b52Var.T = false;
                    p42 p42Var = c52Var.a0;
                    if (tL_error != null) {
                        p42Var.d.setText(ag6.M0(2131745472, null));
                        p42Var.e.setVisibility(0);
                        p42Var.e.setText(ag6.M0(2131745479, null));
                        p42Var.e(false, true);
                        return;
                    }
                    q42 q42Var = c52Var.K;
                    p42Var.e(false, true);
                    TLRPC.messages_Messages messages_messages = (TLRPC.messages_Messages) tLObject;
                    b52Var.H = messages_messages.next_rate;
                    int i5 = k5Var.a;
                    q42 q42Var2 = q42Var;
                    ak7.a0(i5).o1(messages_messages.users, messages_messages.chats, true, true);
                    kh7.s1(i5).k4(messages_messages.users, false);
                    kh7.s1(i5).d4(messages_messages.chats, false);
                    if (!z3) {
                        arrayList10.clear();
                        sparseArray.clear();
                        arrayList7.clear();
                        hashMap.clear();
                    }
                    int i6 = messages_messages.count;
                    b52Var.L = str;
                    int size = arrayList4.size();
                    int i7 = 0;
                    while (i7 < size) {
                        e97 e97Var = (e97) arrayList4.get(i7);
                        String str2 = e97Var.Y;
                        ArrayList arrayList11 = (ArrayList) hashMap.get(str2);
                        ArrayList arrayList12 = arrayList4;
                        if (arrayList11 == null) {
                            arrayList = new ArrayList();
                            hashMap.put(str2, arrayList);
                            arrayList7.add(str2);
                        } else {
                            arrayList = arrayList11;
                        }
                        arrayList.add(e97Var);
                        arrayList10.add(e97Var);
                        sparseArray.put(e97Var.f1(), e97Var);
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
                    b52Var.W = z2;
                    if (arrayList10.isEmpty()) {
                        if (TextUtils.isEmpty(b52Var.L) && this.f == 0 && j == 0) {
                            ywa ywaVar = p42Var.d;
                            ya6 ya6Var = p42Var.e;
                            ywaVar.setText(ag6.M0(2131745473, null));
                            ya6Var.setVisibility(0);
                            ya6Var.setText(ag6.M0(2131745478, null));
                        } else {
                            ywa ywaVar2 = p42Var.d;
                            ya6 ya6Var2 = p42Var.e;
                            ywaVar2.setText(ag6.M0(2131745472, null));
                            ya6Var2.setVisibility(0);
                            ya6Var2.setText(ag6.M0(2131745479, null));
                        }
                    }
                    if (!z3) {
                        arrayList9.clear();
                        if (arrayList5 != null) {
                            arrayList9.addAll(arrayList5);
                        }
                        if (str.length() >= 3 && (ag6.M0(2131745573, null).toLowerCase().startsWith(str) || "saved messages".startsWith(str))) {
                            int i8 = 0;
                            while (true) {
                                if (i8 < arrayList9.size()) {
                                    if (!(arrayList9.get(i8) instanceof TLRPC.User) || nic.h(nic.t0).f().id != ((TLRPC.User) arrayList9.get(i8)).id) {
                                        i8++;
                                    }
                                } else {
                                    arrayList9.add(0, nic.h(nic.t0).f());
                                }
                            }
                        }
                        arrayList8.clear();
                        arrayList8.addAll(arrayList6);
                        b52Var.a0(arrayList9, arrayList8, TextUtils.isEmpty(b52Var.L));
                    }
                    int i9 = -1;
                    int i10 = 0;
                    vn4 vn4Var = null;
                    while (true) {
                        q42 q42Var3 = q42Var2;
                        if (i10 < size) {
                            View childAt = q42Var3.getChildAt(i10);
                            if (childAt instanceof vn4) {
                                i9 = RecyclerView.S(childAt);
                                vn4Var = childAt;
                            }
                            i10++;
                            q42Var2 = q42Var3;
                        } else {
                            if (vn4Var != null) {
                                q42Var3.removeView(vn4Var);
                            }
                            if ((c52Var.V.getVisibility() == 0 && q42Var3.getChildCount() <= 1) || vn4Var != null) {
                                c52Var.getViewTreeObserver().addOnPreDrawListener(new z42(b52Var, vn4Var, i9, (byte) 0));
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

    public fh1(b52 b52Var, int i, TLRPC.TL_error tL_error, TLObject tLObject, k5 k5Var, boolean z, String str, ArrayList arrayList, long j, long j2, ArrayList arrayList2, ArrayList arrayList3) {
        this.n = b52Var;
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
