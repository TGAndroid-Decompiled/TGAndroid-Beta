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
public final class gg1 implements Runnable {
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

    public gg1(d51 d51Var, TLObject tLObject, int i, long j, nx0 nx0Var, TL_payments.starRefProgram starrefprogram, long j2, boolean z, Context context, trb trbVar, TLRPC.User user, TLRPC.TL_error tL_error) {
        this.n = d51Var;
        this.d = tLObject;
        this.b = i;
        this.f = j;
        this.r = nx0Var;
        this.s = starrefprogram;
        this.h = j2;
        this.e = z;
        this.w = context;
        this.x = trbVar;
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
                nx0 nx0Var = (nx0) obj5;
                TL_payments.starRefProgram starrefprogram = (TL_payments.starRefProgram) obj4;
                Context context = (Context) obj3;
                trb trbVar = (trb) obj2;
                TLRPC.User user = (TLRPC.User) obj;
                ((d51) obj6).setLoading(false);
                if (tLObject instanceof TL_payments.connectedStarRefBots) {
                    TL_payments.connectedStarRefBots connectedstarrefbots = (TL_payments.connectedStarRefBots) tLObject;
                    int i = this.b;
                    kt0 g = kt0.g(i);
                    long j2 = this.f;
                    ht0 d = g.d(j2);
                    int i2 = d.a;
                    ef7.s1(i2).j4(connectedstarrefbots.users, false);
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
                    lq7.f(i2).k(239, Long.valueOf(d.b));
                    d.a();
                    nx0Var.dismiss();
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
                    if ((j != j2 || z3) && (S = LaunchActivity.S()) != null && (!(S instanceof pg1) || ((pg1) S).S != j2)) {
                        S.presentFragment(new pg1(j2));
                    }
                    if (connectedbotstarref != null) {
                        it0 e = kt0.g(i).e(j2);
                        long j3 = connectedbotstarref.bot_id;
                        ArrayList arrayList3 = e.e;
                        int i4 = 0;
                        while (true) {
                            if (i4 < arrayList3.size()) {
                                if (((TL_payments.starRefProgram) arrayList3.get(i4)).bot_id == j3) {
                                    arrayList3.remove(i4);
                                    e.c--;
                                    lq7.f(e.a).k(238, Long.valueOf(e.b));
                                } else {
                                    i4++;
                                }
                            }
                        }
                        new e31(pg1.J0(context, i, connectedbotstarref, j2, trbVar).F, trbVar).V(Arrays.asList(user), xd6.M0(2131754320, null), xd6.M0(2131754321, null), null).j();
                        return;
                    }
                    return;
                } else if (tL_error != null) {
                    tn8.u(nx0Var.F, trbVar, tL_error, false);
                    return;
                } else {
                    return;
                }
            default:
                y32 y32Var = (y32) obj6;
                k5 k5Var = (k5) obj5;
                String str = (String) obj4;
                ArrayList arrayList4 = (ArrayList) obj3;
                ArrayList arrayList5 = (ArrayList) obj2;
                ArrayList arrayList6 = (ArrayList) obj;
                ArrayList arrayList7 = y32Var.Q;
                SparseArray sparseArray = y32Var.P;
                ArrayList arrayList8 = y32Var.N;
                HashMap hashMap = y32Var.R;
                ArrayList arrayList9 = y32Var.M;
                ArrayList arrayList10 = y32Var.O;
                z32 z32Var = y32Var.Y;
                if (this.b == y32Var.U) {
                    y32Var.T = false;
                    m32 m32Var = z32Var.M;
                    if (tL_error != null) {
                        m32Var.d.setText(xd6.M0(2131745520, null));
                        m32Var.e.setVisibility(0);
                        m32Var.e.setText(xd6.M0(2131745527, null));
                        m32Var.e(false, true);
                        return;
                    }
                    n32 n32Var = z32Var.r;
                    m32Var.e(false, true);
                    TLRPC.messages_Messages messages_messages = (TLRPC.messages_Messages) tLObject;
                    y32Var.H = messages_messages.next_rate;
                    int i5 = k5Var.a;
                    n32 n32Var2 = n32Var;
                    uh7.a0(i5).n1(messages_messages.users, messages_messages.chats, true, true);
                    ef7.s1(i5).j4(messages_messages.users, false);
                    ef7.s1(i5).c4(messages_messages.chats, false);
                    if (!z3) {
                        arrayList10.clear();
                        sparseArray.clear();
                        arrayList7.clear();
                        hashMap.clear();
                    }
                    int i6 = messages_messages.count;
                    y32Var.L = str;
                    int size = arrayList4.size();
                    int i7 = 0;
                    while (i7 < size) {
                        a77 a77Var = (a77) arrayList4.get(i7);
                        String str2 = a77Var.Y;
                        ArrayList arrayList11 = (ArrayList) hashMap.get(str2);
                        ArrayList arrayList12 = arrayList4;
                        if (arrayList11 == null) {
                            arrayList = new ArrayList();
                            hashMap.put(str2, arrayList);
                            arrayList7.add(str2);
                        } else {
                            arrayList = arrayList11;
                        }
                        arrayList.add(a77Var);
                        arrayList10.add(a77Var);
                        sparseArray.put(a77Var.e1(), a77Var);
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
                    y32Var.W = z2;
                    if (arrayList10.isEmpty()) {
                        if (TextUtils.isEmpty(y32Var.L) && this.f == 0 && j == 0) {
                            nta ntaVar = m32Var.d;
                            v86 v86Var = m32Var.e;
                            ntaVar.setText(xd6.M0(2131745521, null));
                            v86Var.setVisibility(0);
                            v86Var.setText(xd6.M0(2131745526, null));
                        } else {
                            nta ntaVar2 = m32Var.d;
                            v86 v86Var2 = m32Var.e;
                            ntaVar2.setText(xd6.M0(2131745520, null));
                            v86Var2.setVisibility(0);
                            v86Var2.setText(xd6.M0(2131745527, null));
                        }
                    }
                    if (!z3) {
                        arrayList9.clear();
                        if (arrayList5 != null) {
                            arrayList9.addAll(arrayList5);
                        }
                        if (str.length() >= 3 && (xd6.M0(2131745621, null).toLowerCase().startsWith(str) || "saved messages".startsWith(str))) {
                            int i8 = 0;
                            while (true) {
                                if (i8 < arrayList9.size()) {
                                    if (!(arrayList9.get(i8) instanceof TLRPC.User) || wec.h(wec.t0).f().id != ((TLRPC.User) arrayList9.get(i8)).id) {
                                        i8++;
                                    }
                                } else {
                                    arrayList9.add(0, wec.h(wec.t0).f());
                                }
                            }
                        }
                        arrayList8.clear();
                        arrayList8.addAll(arrayList6);
                        y32Var.a0(arrayList9, arrayList8, TextUtils.isEmpty(y32Var.L));
                    }
                    int i9 = -1;
                    int i10 = 0;
                    ul4 ul4Var = null;
                    while (true) {
                        n32 n32Var3 = n32Var2;
                        if (i10 < size) {
                            View childAt = n32Var3.getChildAt(i10);
                            if (childAt instanceof ul4) {
                                i9 = RecyclerView.S(childAt);
                                ul4Var = childAt;
                            }
                            i10++;
                            n32Var2 = n32Var3;
                        } else {
                            if (ul4Var != null) {
                                n32Var3.removeView(ul4Var);
                            }
                            if ((z32Var.K.getVisibility() == 0 && n32Var3.getChildCount() <= 1) || ul4Var != null) {
                                z32Var.getViewTreeObserver().addOnPreDrawListener(new w32(y32Var, ul4Var, i9, (byte) 0));
                            }
                            y32Var.f();
                            return;
                        }
                    }
                } else {
                    return;
                }
                break;
        }
    }

    public gg1(y32 y32Var, int i, TLRPC.TL_error tL_error, TLObject tLObject, k5 k5Var, boolean z, String str, ArrayList arrayList, long j, long j2, ArrayList arrayList2, ArrayList arrayList3) {
        this.n = y32Var;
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
