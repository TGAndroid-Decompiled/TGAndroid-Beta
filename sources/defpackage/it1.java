package defpackage;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.text.SpannableStringBuilder;
import android.util.SparseArray;
import android.widget.TextView;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashSet;
import java.util.regex.Pattern;
import org.telegram.messenger.MediaController;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_account;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.a;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.o;
public final class it1 extends d6 {
    public final Context a;
    public final rx1 b;

    public it1(rx1 rx1Var, Context context) {
        this.b = rx1Var;
        this.a = context;
    }

    @Override
    public final void b(int i) {
        boolean z;
        boolean z2;
        TLRPC.User user;
        TLRPC.ChatFull chatFull;
        TLRPC.User b2;
        boolean z3;
        boolean z4;
        int i2;
        krd krdVar;
        int i3;
        int i4;
        boolean z5;
        long j;
        int i5;
        int i6;
        long j2;
        int i7;
        int i8;
        boolean z6;
        TLRPC.User user2;
        a aVar;
        n4e n4eVar;
        rx1 rx1Var = this.b;
        SparseArray[] sparseArrayArr = rx1Var.v6;
        SparseArray[] sparseArrayArr2 = rx1Var.u6;
        SparseArray[] sparseArrayArr3 = rx1Var.t6;
        if (i != -2 && i != 75 && i != -1 && (n4eVar = rx1Var.r0) != null && n4eVar.y > 0.0f) {
            n4eVar.d();
        }
        boolean z7 = true;
        if (i == -1) {
            if (!rx1Var.Nd.f) {
                aVar = ((e) rx1Var).actionBar;
                if (aVar.D()) {
                    rx1Var.S5(false);
                    return;
                } else if (rx1Var.k4 == 5 && (rx1Var.R6.isEmpty() || rx1Var.w4 == 0)) {
                    rx1Var.Ic();
                    return;
                } else if (rx1Var.k4 == 6 && rx1Var.e0.C()) {
                    rx1Var.mc(new Runnable(this) {
                        public final it1 b;

                        {
                            this.b = this;
                        }

                        @Override
                        public final void run() {
                            byte b = r2;
                            it1 it1Var = this.b;
                            switch (b) {
                                case 0:
                                    it1Var.b.finishFragment();
                                    return;
                                default:
                                    rx1 rx1Var2 = it1Var.b;
                                    Intent intent = new Intent(rx1Var2.getParentActivity(), LaunchActivity.class);
                                    intent.setAction("android.intent.action.SEND");
                                    intent.setType("text/plain");
                                    intent.putExtra("android.intent.extra.TEXT", rx1Var2.i4.link);
                                    rx1Var2.startActivityForResult(intent, 500);
                                    return;
                            }
                        }
                    });
                    return;
                } else if (!rx1Var.q5(true, true)) {
                    rx1Var.finishFragment();
                    return;
                } else {
                    return;
                }
            }
            rx1Var.Ua();
        } else if (i == 59) {
            if (rx1Var.getUserConfig().e() == rx1Var.q6) {
                rx1Var.getMessagesController().i5(true);
                rx1Var.t1.e(false, true);
                return;
            }
            u2e u2eVar = rx1Var.getMessagesController().m4;
            u2eVar.getClass();
            ?? tLMethod = new TLMethod();
            tLMethod.channel = u2eVar.getMessagesController().j1(-rx1Var.q6);
            tLMethod.enabled = false;
            u2eVar.getConnectionsManager().sendRequest(tLMethod, new sja(u2eVar, (byte) 14));
            u3e.U0(rx1Var);
        } else {
            String str = null;
            vh7 vh7Var = null;
            if (i == 10) {
                SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
                long j3 = 0;
                for (int i9 = 1; i9 >= 0; i9--) {
                    ArrayList arrayList = new ArrayList();
                    for (int i10 = 0; i10 < sparseArrayArr2[i9].size(); i10++) {
                        arrayList.add(Integer.valueOf(sparseArrayArr2[i9].keyAt(i10)));
                    }
                    if (rx1Var.h == null) {
                        Collections.sort(arrayList);
                    } else {
                        Collections.sort(arrayList, Collections.reverseOrder());
                    }
                    for (int i11 = 0; i11 < arrayList.size(); i11++) {
                        vh7 vh7Var2 = (vh7) sparseArrayArr2[i9].get(((Integer) arrayList.get(i11)).intValue());
                        if (spannableStringBuilder.length() != 0) {
                            spannableStringBuilder.append((CharSequence) "\n\n");
                        }
                        if (arrayList.size() != 1 && ((user2 = rx1Var.f) == null || !user2.self)) {
                            z6 = true;
                        } else {
                            z6 = false;
                        }
                        spannableStringBuilder.append((CharSequence) rx1.i7(j3, vh7Var2, z6));
                        j3 = vh7Var2.d1();
                    }
                }
                if (spannableStringBuilder.length() != 0) {
                    an.g(spannableStringBuilder);
                    rx1Var.o6();
                    rx1Var.R3.j(58, 0L, null);
                }
                rx1Var.S5(false);
            } else if (i == 12) {
                if (rx1Var.getParentActivity() != null) {
                    rx1Var.a6(null, null, false);
                }
            } else if (i == 11) {
                rx1Var.Ba(true);
            } else if (i == 69) {
                rx1Var.fc();
            } else if (i == 70) {
                TLRPC.Chat chat = rx1Var.e;
                if (chat != null) {
                    rx1Var.presentFragment(rx1.ra(-chat.linked_monoforum_id));
                }
            } else if (i == 72) {
                long j4 = rx1Var.q6;
                if (yg2.p0(rx1Var.e)) {
                    i8 = ((e) rx1Var).currentAccount;
                    if (yg2.A(i8, rx1Var.e, 24)) {
                        j4 = rx1Var.w4;
                        j2 = rx1Var.q6;
                        long j5 = j4;
                        i7 = ((e) rx1Var).currentAccount;
                        sgb.v(i7, false).h0(j5, j2, false, false);
                    }
                }
                j2 = 0;
                long j52 = j4;
                i7 = ((e) rx1Var).currentAccount;
                sgb.v(i7, false).h0(j52, j2, false, false);
            } else if (i == 71) {
                long j6 = rx1Var.q6;
                if (yg2.p0(rx1Var.e)) {
                    i6 = ((e) rx1Var).currentAccount;
                    if (yg2.A(i6, rx1Var.e, 24)) {
                        j6 = rx1Var.w4;
                        j = rx1Var.q6;
                        long j7 = j6;
                        i5 = ((e) rx1Var).currentAccount;
                        sgb.v(i5, false).z(j7, j, new aq1(this, j7, j, (byte) 1));
                    }
                }
                j = 0;
                long j72 = j6;
                i5 = ((e) rx1Var).currentAccount;
                sgb.v(i5, false).z(j72, j, new aq1(this, j72, j, (byte) 1));
            } else if (i == 28) {
                if (rx1Var.fc == null) {
                    rx1Var.Mc();
                } else {
                    rx1Var.S7();
                }
            } else if (i == 25) {
                ArrayList arrayList2 = new ArrayList();
                for (int i12 = 1; i12 >= 0; i12--) {
                    for (int i13 = 0; i13 < sparseArrayArr3[i12].size(); i13++) {
                        arrayList2.add((vh7) sparseArrayArr3[i12].valueAt(i13));
                    }
                    sparseArrayArr3[i12].clear();
                    sparseArrayArr2[i12].clear();
                    sparseArrayArr[i12].clear();
                }
                if (rx1Var.C6 > 0) {
                    z5 = true;
                } else {
                    z5 = false;
                }
                rx1Var.K7();
                rx1Var.zd(0, true);
                rx1Var.Zd(false);
                MediaController.d0(rx1Var.getParentActivity(), rx1Var.getAccountInstance(), arrayList2, new gt1((byte) 0, this, z5));
            } else if (i == 13) {
                if (rx1Var.getParentActivity() != null) {
                    rx1Var.showDialog(dl.S(rx1Var.getParentActivity(), rx1Var.h, rx1Var.Na).a);
                }
            } else if (i != 15 && i != 16 && i != 26) {
                if (i == 17) {
                    if (rx1Var.f != null && rx1Var.getParentActivity() != null) {
                        TextView textView = rx1Var.e2;
                        if (textView != null && textView.getTag() != null) {
                            rx1Var.gc(((Integer) rx1Var.e2.getTag()).intValue(), null);
                            return;
                        }
                        Bundle bundle = new Bundle();
                        bundle.putLong("user_id", rx1Var.f.id);
                        bundle.putBoolean("addContact", true);
                        rx1Var.presentFragment(new ty2(bundle));
                    }
                } else if (i == 18) {
                    rx1Var.Xc(false);
                } else if (i == 24) {
                    try {
                        q57 mediaDataController = rx1Var.getMediaDataController();
                        long j8 = rx1Var.f.id;
                        Pattern pattern = q57.X1;
                        mediaDataController.A0(j8, 0, null);
                    } catch (Exception e) {
                        mk4.g(e, true);
                    }
                } else if (i == 29) {
                    if (yg2.N(rx1Var.e)) {
                        fr0 fr0Var = new fr0(rx1Var.q6);
                        opc opcVar = rx1Var.W1;
                        fr0Var.X = opcVar;
                        if (opcVar != null) {
                            fr0Var.getMessagesController().I0().b(fr0Var.V, fr0Var.X, new xq0(fr0Var, (byte) 0));
                        }
                        rx1Var.presentFragment(fr0Var);
                        return;
                    }
                    rx1Var.getNotificationCenter().k(e38.t3, Long.valueOf(rx1Var.q6));
                } else if (i == 21) {
                    int i14 = zs9.u1;
                    int currentAccount = rx1Var.getCurrentAccount();
                    Activity parentActivity = rx1Var.getParentActivity();
                    long a = rx1Var.a();
                    if (parentActivity != null) {
                        zs9.z0(currentAccount, parentActivity, a, false, false, new ArrayList(), null, null, new byte[0], null, null);
                    }
                } else if (i == 22) {
                    for (int i15 = 0; i15 < 2; i15++) {
                        for (int i16 = 0; i16 < sparseArrayArr[i15].size(); i16++) {
                            vh7 vh7Var3 = (vh7) sparseArrayArr[i15].valueAt(i16);
                            rx1Var.getMediaDataController().d(2, vh7Var3, vh7Var3.I0(), (int) (System.currentTimeMillis() / 1000), !rx1Var.w6);
                        }
                    }
                    rx1Var.S5(false);
                } else if (i == 23) {
                    for (int i17 = 1; i17 >= 0; i17--) {
                        if (vh7Var == null && sparseArrayArr3[i17].size() == 1) {
                            ArrayList arrayList3 = new ArrayList();
                            for (int i18 = 0; i18 < sparseArrayArr3[i17].size(); i18++) {
                                arrayList3.add(Integer.valueOf(sparseArrayArr3[i17].keyAt(i18)));
                            }
                            vh7Var = (vh7) rx1Var.L6[i17].get(((Integer) arrayList3.get(0)).intValue());
                        }
                        sparseArrayArr3[i17].clear();
                        sparseArrayArr2[i17].clear();
                        sparseArrayArr[i17].clear();
                    }
                    if (vh7Var != null && vh7Var.O4()) {
                        rx1Var.A5 = vh7Var;
                        rx1Var.eb(109);
                    } else {
                        rx1Var.Sc(vh7Var, false);
                    }
                    rx1Var.K7();
                    rx1Var.zd(0, true);
                    rx1Var.Zd(false);
                } else if (i == 64) {
                    i3 = ((e) rx1Var).currentAccount;
                    oi9 c = pi9.f(i3).c(rx1Var.n7());
                    Activity parentActivity2 = rx1Var.getParentActivity();
                    i4 = ((e) rx1Var).currentAccount;
                    li9.p0(parentActivity2, i4, rx1Var.j4, c, rx1Var.getResourceProvider(), new x0(this, c, (byte) 26));
                } else if (i == 14) {
                    c8 c8Var = new c8(0, rx1Var.getResourceProvider(), this.a, true, true);
                    c8Var.k(qo6.M0(2131753906, null), 2131231504, null);
                    c8Var.setOnClickListener(new t91(this, (byte) 10));
                    t7 t7Var = rx1Var.n0;
                    r6 r6Var = rx1Var.k0;
                    r6Var.a();
                    t7Var.U(c8Var, r6Var.m);
                } else if (i == 30) {
                    rx1Var.getSendMessagesHelper().q0(upa.b("/help", rx1Var.q6, null, null, null, false, null, null, null, true, 0, 0, null, false));
                } else if (i == 31) {
                    rx1Var.getSendMessagesHelper().q0(upa.b("/settings", rx1Var.q6, null, null, null, false, null, null, null, true, 0, 0, null, false));
                } else if (i == 40) {
                    if (rx1Var.t8()) {
                        str = "";
                    }
                    rx1Var.Ma(str);
                } else if (i == 62) {
                    rx1Var.getMessagesController().o4.L(rx1Var.a(), false, true);
                    if (!rx1Var.getMessagesController().o4.M(rx1Var.a(), true)) {
                        rx1Var.Sd(true);
                    }
                } else if (i != 32 && i != 33) {
                    if (i == 27) {
                        rx1Var.oc();
                    } else if (i == 60) {
                        if (rx1Var.v4 != null) {
                            u2e u2eVar2 = rx1Var.getMessagesController().m4;
                            long j9 = rx1Var.e.id;
                            TLRPC.TL_forumTopic tL_forumTopic = rx1Var.v4;
                            int i19 = tL_forumTopic.id;
                            tL_forumTopic.closed = true;
                            u2eVar2.A(i19, j9, true);
                            rx1Var.Td();
                            rx1Var.fd(false);
                            rx1Var.Sd(true);
                        }
                    } else if (i == 61) {
                        u3e.U0(rx1Var);
                    } else if (i == 65) {
                        an.g(rx1Var.i4.link);
                        x51.b0(LaunchActivity.R()).k(false).j();
                    } else if (i == 66) {
                        Runnable runnable = new Runnable(this) {
                            public final it1 b;

                            {
                                this.b = this;
                            }

                            @Override
                            public final void run() {
                                byte b = r2;
                                it1 it1Var = this.b;
                                switch (b) {
                                    case 0:
                                        it1Var.b.finishFragment();
                                        return;
                                    default:
                                        rx1 rx1Var2 = it1Var.b;
                                        Intent intent = new Intent(rx1Var2.getParentActivity(), LaunchActivity.class);
                                        intent.setAction("android.intent.action.SEND");
                                        intent.setType("text/plain");
                                        intent.putExtra("android.intent.extra.TEXT", rx1Var2.i4.link);
                                        rx1Var2.startActivityForResult(intent, 500);
                                        return;
                                }
                            }
                        };
                        if (rx1Var.e0.C()) {
                            rx1Var.mc(runnable);
                        } else {
                            runnable.run();
                        }
                    } else if (i == 67) {
                        Activity parentActivity3 = rx1Var.getParentActivity();
                        i2 = ((e) rx1Var).currentAccount;
                        TL_account.TL_businessChatLink tL_businessChatLink = rx1Var.i4;
                        krdVar = ((e) rx1Var).resourceProvider;
                        h71.o0(parentActivity3, i2, tL_businessChatLink, krdVar);
                    } else if (i == 68) {
                        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, rx1Var.getResourceProvider(), rx1Var.getParentActivity());
                        String M0 = qo6.M0(2131752650, null);
                        df dfVar = alertDialog$Builder.a;
                        dfVar.V = M0;
                        dfVar.X = qo6.M0(2131752651, null);
                        alertDialog$Builder.j(qo6.M0(2131745885, null), new ue1(this, (byte) 9));
                        alertDialog$Builder.g(qo6.M0(2131752532, null), null);
                        rx1Var.showDialog(dfVar);
                        TextView textView2 = (TextView) dfVar.d(-1);
                        if (textView2 != null) {
                            qsd.X(textView2, ord.k7, rx1Var.getResourceProvider());
                        }
                    } else if (i == 75) {
                        if (rx1Var.v8() && rx1Var.K6() != null) {
                            an.x1(rx1Var.q1);
                            rx1Var.r0.requestLayout();
                            n4e n4eVar2 = rx1Var.r0;
                            n4eVar2.n();
                            n4eVar2.a(1.0f, 0.0f);
                        }
                    } else if (i == 73) {
                        a2e n0 = a2e.n0(-rx1Var.q6, 0L);
                        n0.H = rx1Var;
                        rx1Var.presentFragment(n0);
                    } else if (i == 888) {
                        rx1Var.dumpCanvas();
                    } else if (i == 889) {
                        HashSet hashSet = o.g1;
                        x51.b0(rx1Var).t("No rich message copied", null).j();
                    }
                } else if (rx1Var.f != null && rx1Var.getParentActivity() != null) {
                    TLRPC.User user3 = rx1Var.f;
                    if (i == 33) {
                        z3 = true;
                    } else {
                        z3 = false;
                    }
                    TLRPC.UserFull userFull = rx1Var.z8;
                    if (userFull != null && userFull.video_calls_available) {
                        z4 = true;
                    } else {
                        z4 = false;
                    }
                    lre.m(user3, z3, z4, rx1Var.getParentActivity(), rx1Var.getMessagesController().c2(rx1Var.f.id), rx1Var.getAccountInstance());
                }
            } else if (rx1Var.getParentActivity() != null) {
                if (i == 15 && yg2.p0(rx1Var.e)) {
                    if (rx1Var.w4 != 0 && (b2 = rx1Var.getMessagesController().b2(Long.valueOf(rx1Var.w4))) != null) {
                        dl.q(rx1Var, -1, b2, rx1Var.e, true, new a31(this, b2, (byte) 17), rx1Var.getResourceProvider());
                        return;
                    }
                    return;
                }
                TLRPC.ChatFull chatFull2 = rx1Var.y8;
                if (chatFull2 != null && chatFull2.can_delete_channel) {
                    z = true;
                } else {
                    z = false;
                }
                if (i != 26) {
                    int i20 = 15;
                    if (i == 15) {
                        if (rx1Var.h != null || (((user = rx1Var.f) == null || zfe.D(user) || zfe.z(rx1Var.f)) && ((chatFull = rx1Var.y8) == null || !chatFull.can_delete_channel))) {
                            i20 = 15;
                        }
                    }
                    if (i == i20) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    TLRPC.Chat chat2 = rx1Var.e;
                    boolean z8 = z2;
                    TLRPC.User user4 = rx1Var.f;
                    if (rx1Var.h == null) {
                        z7 = false;
                    }
                    dl.r(rx1Var, z8, chat2, user4, z7, true, false, z, new qi(this, i, z));
                    return;
                }
                boolean z9 = z;
                dl.q(rx1Var, -1, rx1Var.f, rx1Var.e, z9, new ht1(this, z9), rx1Var.getResourceProvider());
            }
        }
    }
}
