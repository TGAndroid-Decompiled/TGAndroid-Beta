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
import org.telegram.tgnet.tl.TL_stars;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
public final class nh1 implements Runnable {
    public final byte a = 2;
    public final int b;
    public final Object c;
    public final Object d;
    public final boolean e;
    public final long f;
    public final long h;
    public final Object n;
    public final Object r;
    public final Object s;
    public final Object w;
    public final Object x;
    public final Object y;

    public nh1(l61 l61Var, TLObject tLObject, int i, long j, vy0 vy0Var, TL_payments.starRefProgram starrefprogram, long j2, boolean z, Context context, ewb ewbVar, TLRPC.User user, TLRPC.TL_error tL_error) {
        this.n = l61Var;
        this.d = tLObject;
        this.b = i;
        this.f = j;
        this.r = vy0Var;
        this.s = starrefprogram;
        this.h = j2;
        this.e = z;
        this.w = context;
        this.x = ewbVar;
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
        long j = this.h;
        boolean z3 = this.e;
        Object obj = this.c;
        Object obj2 = this.y;
        Object obj3 = this.s;
        Object obj4 = this.r;
        Object obj5 = this.d;
        Object obj6 = this.x;
        Object obj7 = this.n;
        Object obj8 = this.w;
        switch (b) {
            case 0:
                TLObject tLObject = (TLObject) obj5;
                vy0 vy0Var = (vy0) obj4;
                TL_payments.starRefProgram starrefprogram = (TL_payments.starRefProgram) obj3;
                Context context = (Context) obj8;
                ewb ewbVar = (ewb) obj6;
                TLRPC.User user = (TLRPC.User) obj2;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) obj;
                ((l61) obj7).setLoading(false);
                if (tLObject instanceof TL_payments.connectedStarRefBots) {
                    TL_payments.connectedStarRefBots connectedstarrefbots = (TL_payments.connectedStarRefBots) tLObject;
                    int i = this.b;
                    tu0 g = tu0.g(i);
                    long j2 = this.f;
                    qu0 d = g.d(j2);
                    int i2 = d.a;
                    li7.s1(i2).k4(connectedstarrefbots.users, false);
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
                    ru7.f(i2).k(241, Long.valueOf(d.b));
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
                    if ((j != j2 || z3) && (S = LaunchActivity.S()) != null && (!(S instanceof wh1) || ((wh1) S).S != j2)) {
                        S.presentFragment(new wh1(j2));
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
                                    ru7.f(e.a).k(240, Long.valueOf(e.b));
                                } else {
                                    i4++;
                                }
                            }
                        }
                        new m41(wh1.L0(context, i, connectedbotstarref, j2, ewbVar).E, ewbVar).V(Arrays.asList(user), jh6.M0(2131754320, null), jh6.M0(2131754321, null), null).j();
                        return;
                    }
                    return;
                } else if (tL_error != null) {
                    zr8.u(vy0Var.E, ewbVar, tL_error, false);
                    return;
                } else {
                    return;
                }
            case 1:
                g52 g52Var = (g52) obj7;
                TLRPC.TL_error tL_error2 = (TLRPC.TL_error) obj;
                TLObject tLObject2 = (TLObject) obj5;
                k5 k5Var = (k5) obj4;
                String str = (String) obj3;
                ArrayList arrayList4 = (ArrayList) obj8;
                ArrayList arrayList5 = (ArrayList) obj6;
                ArrayList arrayList6 = (ArrayList) obj2;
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
                    if (tL_error2 != null) {
                        u42Var.d.setText(jh6.M0(2131745456, null));
                        u42Var.e.setVisibility(0);
                        u42Var.e.setText(jh6.M0(2131745463, null));
                        u42Var.e(false, true);
                        return;
                    }
                    v42 v42Var = h52Var.K;
                    u42Var.e(false, true);
                    TLRPC.messages_Messages messages_messages = (TLRPC.messages_Messages) tLObject2;
                    g52Var.H = messages_messages.next_rate;
                    int i5 = k5Var.a;
                    v42 v42Var2 = v42Var;
                    zk7.a0(i5).o1(messages_messages.users, messages_messages.chats, true, true);
                    li7.s1(i5).k4(messages_messages.users, false);
                    li7.s1(i5).d4(messages_messages.chats, false);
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
                        ca7 ca7Var = (ca7) arrayList4.get(i7);
                        String str2 = ca7Var.Y;
                        ArrayList arrayList11 = (ArrayList) hashMap.get(str2);
                        int i8 = i7;
                        if (arrayList11 == null) {
                            arrayList = new ArrayList();
                            hashMap.put(str2, arrayList);
                            arrayList7.add(str2);
                        } else {
                            arrayList = arrayList11;
                        }
                        arrayList.add(ca7Var);
                        arrayList10.add(ca7Var);
                        sparseArray.put(ca7Var.f1(), ca7Var);
                        i7 = i8 + 1;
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
                            xxa xxaVar = u42Var.d;
                            hc6 hc6Var = u42Var.e;
                            xxaVar.setText(jh6.M0(2131745457, null));
                            hc6Var.setVisibility(0);
                            hc6Var.setText(jh6.M0(2131745462, null));
                        } else {
                            xxa xxaVar2 = u42Var.d;
                            hc6 hc6Var2 = u42Var.e;
                            xxaVar2.setText(jh6.M0(2131745456, null));
                            hc6Var2.setVisibility(0);
                            hc6Var2.setText(jh6.M0(2131745463, null));
                        }
                    }
                    if (!z3) {
                        arrayList9.clear();
                        if (arrayList5 != null) {
                            arrayList9.addAll(arrayList5);
                        }
                        if (str.length() >= 3 && (jh6.M0(2131745557, null).toLowerCase().startsWith(str) || "saved messages".startsWith(str))) {
                            int i9 = 0;
                            while (true) {
                                if (i9 < arrayList9.size()) {
                                    if (!(arrayList9.get(i9) instanceof TLRPC.User) || djc.h(djc.t0).f().id != ((TLRPC.User) arrayList9.get(i9)).id) {
                                        i9++;
                                    }
                                } else {
                                    arrayList9.add(0, djc.h(djc.t0).f());
                                }
                            }
                        }
                        arrayList8.clear();
                        arrayList8.addAll(arrayList6);
                        g52Var.a0(arrayList9, arrayList8, TextUtils.isEmpty(g52Var.L));
                    }
                    int i10 = -1;
                    int i11 = 0;
                    ao4 ao4Var = null;
                    while (true) {
                        v42 v42Var3 = v42Var2;
                        if (i11 < size) {
                            View childAt = v42Var3.getChildAt(i11);
                            if (childAt instanceof ao4) {
                                i10 = RecyclerView.S(childAt);
                                ao4Var = childAt;
                            }
                            i11++;
                            v42Var2 = v42Var3;
                        } else {
                            if (ao4Var != null) {
                                v42Var3.removeView(ao4Var);
                            }
                            if ((h52Var.V.getVisibility() == 0 && v42Var3.getChildCount() <= 1) || ao4Var != null) {
                                h52Var.getViewTreeObserver().addOnPreDrawListener(new e52(g52Var, ao4Var, i10, (byte) 0));
                            }
                            g52Var.f();
                            return;
                        }
                    }
                } else {
                    return;
                }
                break;
            default:
                Context context2 = (Context) obj8;
                TL_stars.TL_starGiftUnique tL_starGiftUnique = (TL_stars.TL_starGiftUnique) obj7;
                ewb ewbVar2 = (ewb) obj6;
                zza zzaVar = (zza) obj5;
                m41 m41Var = (m41) obj4;
                int i12 = this.b;
                e08 e08Var = new e08(context2, i12, this.h, (TLRPC.TL_textWithEntities) obj3, this.e, ewbVar2, zzaVar, m41Var, (a0b) obj2, (b0b) obj);
                Boolean valueOf = Boolean.valueOf(tL_starGiftUnique.fixed_sale);
                zzaVar.a(Boolean.TRUE);
                TL_stars.getUniqueStarGift getuniquestargift = new TL_stars.getUniqueStarGift();
                getuniquestargift.slug = tL_starGiftUnique.slug;
                ConnectionsManager.getInstance(i12).sendRequest(getuniquestargift, new t65(zzaVar, i12, context2, ewbVar2, m41Var, valueOf, this.f, e08Var));
                return;
        }
    }

    public nh1(g52 g52Var, int i, TLRPC.TL_error tL_error, TLObject tLObject, k5 k5Var, boolean z, String str, ArrayList arrayList, long j, long j2, ArrayList arrayList2, ArrayList arrayList3) {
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

    public nh1(Context context, int i, TL_stars.TL_starGiftUnique tL_starGiftUnique, long j, ewb ewbVar, zza zzaVar, m41 m41Var, long j2, TLRPC.TL_textWithEntities tL_textWithEntities, boolean z, a0b a0bVar, b0b b0bVar) {
        this.w = context;
        this.b = i;
        this.n = tL_starGiftUnique;
        this.f = j;
        this.x = ewbVar;
        this.d = zzaVar;
        this.r = m41Var;
        this.h = j2;
        this.s = tL_textWithEntities;
        this.e = z;
        this.y = a0bVar;
        this.c = b0bVar;
    }
}
