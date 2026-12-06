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
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_account;
import org.telegram.tgnet.tl.TL_stories;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.a;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.o;
public final class vr1 extends d6 {
    public final Context a;
    public final gw1 b;

    public vr1(gw1 gw1Var, Context context) {
        this.b = gw1Var;
        this.a = context;
    }

    @Override
    public final void b(int i) {
        boolean z;
        boolean z2;
        TLRPC.User user;
        TLRPC.ChatFull chatFull;
        TLRPC.User X1;
        boolean z3;
        boolean z4;
        int i2;
        nvb nvbVar;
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
        f8c f8cVar;
        gw1 gw1Var = this.b;
        SparseArray[] sparseArrayArr = gw1Var.q6;
        SparseArray[] sparseArrayArr2 = gw1Var.p6;
        SparseArray[] sparseArrayArr3 = gw1Var.o6;
        if (i != -2 && i != 75 && i != -1 && (f8cVar = gw1Var.n0) != null && f8cVar.y > 0.0f) {
            f8cVar.d();
        }
        boolean z7 = true;
        if (i == -1) {
            if (!gw1Var.Bd.f) {
                aVar = ((e) gw1Var).actionBar;
                if (aVar.C()) {
                    gw1Var.L5(false);
                    return;
                } else if (gw1Var.g4 == 5 && (gw1Var.M6.isEmpty() || gw1Var.s4 == 0)) {
                    gw1Var.uc();
                    return;
                } else if (gw1Var.g4 == 6 && gw1Var.a0.B()) {
                    gw1Var.Yb(new Runnable(this) {
                        public final vr1 b;

                        {
                            this.b = this;
                        }

                        @Override
                        public final void run() {
                            byte b = r2;
                            vr1 vr1Var = this.b;
                            switch (b) {
                                case 0:
                                    vr1Var.b.finishFragment();
                                    return;
                                default:
                                    gw1 gw1Var2 = vr1Var.b;
                                    Intent intent = new Intent(gw1Var2.getParentActivity(), LaunchActivity.class);
                                    intent.setAction("android.intent.action.SEND");
                                    intent.setType("text/plain");
                                    intent.putExtra("android.intent.extra.TEXT", gw1Var2.e4.link);
                                    gw1Var2.startActivityForResult(intent, 500);
                                    return;
                            }
                        }
                    });
                    return;
                } else if (!gw1Var.j5(true, true)) {
                    gw1Var.finishFragment();
                    return;
                } else {
                    return;
                }
            }
            gw1Var.Ja();
        } else if (i == 59) {
            if (gw1Var.getUserConfig().e() == gw1Var.l6) {
                gw1Var.getMessagesController().c5(true);
                gw1Var.p1.e(false, true);
                return;
            }
            l6c l6cVar = gw1Var.getMessagesController().j4;
            l6cVar.getClass();
            TLRPC.TL_channels_toggleViewForumAsMessages tL_channels_toggleViewForumAsMessages = new TLRPC.TL_channels_toggleViewForumAsMessages();
            tL_channels_toggleViewForumAsMessages.channel_id = l6cVar.getMessagesController().h1(-gw1Var.l6);
            tL_channels_toggleViewForumAsMessages.enabled = false;
            l6cVar.getConnectionsManager().sendRequest(tL_channels_toggleViewForumAsMessages, new yt9(l6cVar, (byte) 16));
            l7c.M0(gw1Var);
        } else {
            String str = null;
            k97 k97Var = null;
            if (i == 10) {
                SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
                long j3 = 0;
                for (int i9 = 1; i9 >= 0; i9--) {
                    ArrayList arrayList = new ArrayList();
                    for (int i10 = 0; i10 < sparseArrayArr2[i9].size(); i10++) {
                        arrayList.add(Integer.valueOf(sparseArrayArr2[i9].keyAt(i10)));
                    }
                    if (gw1Var.h == null) {
                        Collections.sort(arrayList);
                    } else {
                        Collections.sort(arrayList, Collections.reverseOrder());
                    }
                    for (int i11 = 0; i11 < arrayList.size(); i11++) {
                        k97 k97Var2 = (k97) sparseArrayArr2[i9].get(((Integer) arrayList.get(i11)).intValue());
                        if (spannableStringBuilder.length() != 0) {
                            spannableStringBuilder.append((CharSequence) "\n\n");
                        }
                        if (arrayList.size() != 1 && ((user2 = gw1Var.f) == null || !user2.self)) {
                            z6 = true;
                        } else {
                            z6 = false;
                        }
                        spannableStringBuilder.append((CharSequence) gw1.Y6(j3, k97Var2, z6));
                        j3 = k97Var2.a1();
                    }
                }
                if (spannableStringBuilder.length() != 0) {
                    ul.g(spannableStringBuilder);
                    gw1Var.i6();
                    gw1Var.N3.j(58, 0L, null);
                }
                gw1Var.L5(false);
            } else if (i == 12) {
                if (gw1Var.getParentActivity() != null) {
                    gw1Var.T5(null, null, false);
                }
            } else if (i == 11) {
                gw1Var.qa(true);
            } else if (i == 69) {
                gw1Var.Sb();
            } else if (i == 70) {
                TLRPC.Chat chat = gw1Var.e;
                if (chat != null) {
                    gw1Var.presentFragment(gw1.ga(-chat.linked_monoforum_id));
                }
            } else if (i == 72) {
                long j4 = gw1Var.l6;
                if (se2.p0(gw1Var.e)) {
                    i8 = ((e) gw1Var).currentAccount;
                    if (se2.A(i8, gw1Var.e, 24)) {
                        j4 = gw1Var.s4;
                        j2 = gw1Var.l6;
                        long j5 = j4;
                        i7 = ((e) gw1Var).currentAccount;
                        x4b.v(i7, false).h0(j5, j2, false, false);
                    }
                }
                j2 = 0;
                long j52 = j4;
                i7 = ((e) gw1Var).currentAccount;
                x4b.v(i7, false).h0(j52, j2, false, false);
            } else if (i == 71) {
                long j6 = gw1Var.l6;
                if (se2.p0(gw1Var.e)) {
                    i6 = ((e) gw1Var).currentAccount;
                    if (se2.A(i6, gw1Var.e, 24)) {
                        j6 = gw1Var.s4;
                        j = gw1Var.l6;
                        long j7 = j6;
                        i5 = ((e) gw1Var).currentAccount;
                        x4b.v(i5, false).z(j7, j, new mo1(this, j7, j, (byte) 1));
                    }
                }
                j = 0;
                long j72 = j6;
                i5 = ((e) gw1Var).currentAccount;
                x4b.v(i5, false).z(j72, j, new mo1(this, j72, j, (byte) 1));
            } else if (i == 28) {
                if (gw1Var.Vb == null) {
                    gw1Var.yc();
                } else {
                    gw1Var.J7();
                }
            } else if (i == 25) {
                ArrayList arrayList2 = new ArrayList();
                for (int i12 = 1; i12 >= 0; i12--) {
                    for (int i13 = 0; i13 < sparseArrayArr3[i12].size(); i13++) {
                        arrayList2.add((k97) sparseArrayArr3[i12].valueAt(i13));
                    }
                    sparseArrayArr3[i12].clear();
                    sparseArrayArr2[i12].clear();
                    sparseArrayArr[i12].clear();
                }
                if (gw1Var.x6 > 0) {
                    z5 = true;
                } else {
                    z5 = false;
                }
                gw1Var.B7();
                gw1Var.id(0, true);
                gw1Var.Id(false);
                MediaController.i0(gw1Var.getParentActivity(), gw1Var.getAccountInstance(), arrayList2, new tr1((byte) 0, this, z5));
            } else if (i == 13) {
                if (gw1Var.getParentActivity() != null) {
                    gw1Var.showDialog(xj.S(gw1Var.getParentActivity(), gw1Var.h, gw1Var.Da).a);
                }
            } else if (i != 15 && i != 16 && i != 26) {
                if (i == 17) {
                    if (gw1Var.f != null && gw1Var.getParentActivity() != null) {
                        TextView textView = gw1Var.a2;
                        if (textView != null && textView.getTag() != null) {
                            gw1Var.Tb(((Integer) gw1Var.a2.getTag()).intValue(), null);
                            return;
                        }
                        Bundle bundle = new Bundle();
                        bundle.putLong("user_id", gw1Var.f.id);
                        bundle.putBoolean("addContact", true);
                        gw1Var.presentFragment(new dw2(bundle));
                    }
                } else if (i == 18) {
                    gw1Var.Ic(false);
                } else if (i == 24) {
                    try {
                        yw6 mediaDataController = gw1Var.getMediaDataController();
                        long j8 = gw1Var.f.id;
                        Pattern pattern = yw6.U1;
                        mediaDataController.z0(j8, 0, null);
                    } catch (Exception e) {
                        if4.g(e, true);
                    }
                } else if (i == 29) {
                    if (se2.N(gw1Var.e)) {
                        op0 op0Var = new op0(gw1Var.l6);
                        TL_stories.TL_premium_boostsStatus tL_premium_boostsStatus = gw1Var.S1;
                        op0Var.U = tL_premium_boostsStatus;
                        if (tL_premium_boostsStatus != null) {
                            op0Var.getMessagesController().G0().b(op0Var.S, op0Var.U, new fp0(op0Var, (byte) 0));
                        }
                        gw1Var.presentFragment(op0Var);
                        return;
                    }
                    gw1Var.getNotificationCenter().k(yt7.q3, Long.valueOf(gw1Var.l6));
                } else if (i == 21) {
                    int i14 = oi9.r1;
                    int currentAccount = gw1Var.getCurrentAccount();
                    Activity parentActivity = gw1Var.getParentActivity();
                    long a = gw1Var.a();
                    if (parentActivity != null) {
                        oi9.y0(currentAccount, parentActivity, a, false, false, new ArrayList(), null, null, new byte[0], null, null);
                    }
                } else if (i == 22) {
                    for (int i15 = 0; i15 < 2; i15++) {
                        for (int i16 = 0; i16 < sparseArrayArr[i15].size(); i16++) {
                            k97 k97Var3 = (k97) sparseArrayArr[i15].valueAt(i16);
                            gw1Var.getMediaDataController().d(2, k97Var3, k97Var3.F0(), (int) (System.currentTimeMillis() / 1000), !gw1Var.r6);
                        }
                    }
                    gw1Var.L5(false);
                } else if (i == 23) {
                    for (int i17 = 1; i17 >= 0; i17--) {
                        if (k97Var == null && sparseArrayArr3[i17].size() == 1) {
                            ArrayList arrayList3 = new ArrayList();
                            for (int i18 = 0; i18 < sparseArrayArr3[i17].size(); i18++) {
                                arrayList3.add(Integer.valueOf(sparseArrayArr3[i17].keyAt(i18)));
                            }
                            k97Var = (k97) gw1Var.G6[i17].get(((Integer) arrayList3.get(0)).intValue());
                        }
                        sparseArrayArr3[i17].clear();
                        sparseArrayArr2[i17].clear();
                        sparseArrayArr[i17].clear();
                    }
                    if (k97Var != null && k97Var.D4()) {
                        gw1Var.v5 = k97Var;
                        gw1Var.Ta(109);
                    } else {
                        gw1Var.Dc(k97Var, false);
                    }
                    gw1Var.B7();
                    gw1Var.id(0, true);
                    gw1Var.Id(false);
                } else if (i == 64) {
                    i3 = ((e) gw1Var).currentAccount;
                    c89 c = d89.f(i3).c(gw1Var.d7());
                    Activity parentActivity2 = gw1Var.getParentActivity();
                    i4 = ((e) gw1Var).currentAccount;
                    z79.h0(parentActivity2, i4, gw1Var.f4, c, gw1Var.getResourceProvider(), new y0(this, c, (byte) 24));
                } else if (i == 14) {
                    c8 c8Var = new c8(0, gw1Var.getResourceProvider(), this.a, true, true);
                    c8Var.k(fg6.M0(2131753938, null), 2131231501, null);
                    c8Var.setOnClickListener(new x91(this, (byte) 8));
                    t7 t7Var = gw1Var.j0;
                    r6 r6Var = gw1Var.g0;
                    r6Var.a();
                    t7Var.U(c8Var, r6Var.m);
                } else if (i == 30) {
                    gw1Var.getSendMessagesHelper().q0(tea.b("/help", gw1Var.l6, null, null, null, false, null, null, null, true, 0, 0, null, false));
                } else if (i == 31) {
                    gw1Var.getSendMessagesHelper().q0(tea.b("/settings", gw1Var.l6, null, null, null, false, null, null, null, true, 0, 0, null, false));
                } else if (i == 40) {
                    if (gw1Var.i8()) {
                        str = "";
                    }
                    gw1Var.Ba(str);
                } else if (i == 62) {
                    gw1Var.getMessagesController().l4.K(gw1Var.a(), false, true);
                    if (!gw1Var.getMessagesController().l4.L(gw1Var.a(), true)) {
                        gw1Var.Bd(true);
                    }
                } else if (i != 32 && i != 33) {
                    if (i == 27) {
                        gw1Var.ac();
                    } else if (i == 60) {
                        if (gw1Var.r4 != null) {
                            l6c l6cVar2 = gw1Var.getMessagesController().j4;
                            long j9 = gw1Var.e.id;
                            TLRPC.TL_forumTopic tL_forumTopic = gw1Var.r4;
                            int i19 = tL_forumTopic.id;
                            tL_forumTopic.closed = true;
                            l6cVar2.z(i19, j9, true);
                            gw1Var.Cd();
                            gw1Var.Qc(false);
                            gw1Var.Bd(true);
                        }
                    } else if (i == 61) {
                        l7c.M0(gw1Var);
                    } else if (i == 65) {
                        ul.g(gw1Var.e4.link);
                        h41.b0(LaunchActivity.Q()).k(false).j();
                    } else if (i == 66) {
                        Runnable runnable = new Runnable(this) {
                            public final vr1 b;

                            {
                                this.b = this;
                            }

                            @Override
                            public final void run() {
                                byte b = r2;
                                vr1 vr1Var = this.b;
                                switch (b) {
                                    case 0:
                                        vr1Var.b.finishFragment();
                                        return;
                                    default:
                                        gw1 gw1Var2 = vr1Var.b;
                                        Intent intent = new Intent(gw1Var2.getParentActivity(), LaunchActivity.class);
                                        intent.setAction("android.intent.action.SEND");
                                        intent.setType("text/plain");
                                        intent.putExtra("android.intent.extra.TEXT", gw1Var2.e4.link);
                                        gw1Var2.startActivityForResult(intent, 500);
                                        return;
                                }
                            }
                        };
                        if (gw1Var.a0.B()) {
                            gw1Var.Yb(runnable);
                        } else {
                            runnable.run();
                        }
                    } else if (i == 67) {
                        Activity parentActivity3 = gw1Var.getParentActivity();
                        i2 = ((e) gw1Var).currentAccount;
                        TL_account.TL_businessChatLink tL_businessChatLink = gw1Var.e4;
                        nvbVar = ((e) gw1Var).resourceProvider;
                        r51.g0(parentActivity3, i2, tL_businessChatLink, nvbVar);
                    } else if (i == 68) {
                        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, gw1Var.getResourceProvider(), gw1Var.getParentActivity());
                        String M0 = fg6.M0(2131752681, null);
                        wd wdVar = alertDialog$Builder.a;
                        wdVar.S = M0;
                        wdVar.U = fg6.M0(2131752682, null);
                        alertDialog$Builder.j(fg6.M0(2131745996, null), new gf1(this, (byte) 7));
                        alertDialog$Builder.g(fg6.M0(2131752563, null), null);
                        gw1Var.showDialog(wdVar);
                        TextView textView2 = (TextView) wdVar.f(-1);
                        if (textView2 != null) {
                            qwb.X(textView2, svb.q7, gw1Var.getResourceProvider());
                        }
                    } else if (i == 75) {
                        if (gw1Var.k8() && gw1Var.C6() != null) {
                            ul.v1(gw1Var.m1);
                            gw1Var.n0.requestLayout();
                            f8c f8cVar2 = gw1Var.n0;
                            f8cVar2.n();
                            f8cVar2.a(1.0f, 0.0f);
                        }
                    } else if (i == 73) {
                        r5c f0 = r5c.f0(-gw1Var.l6, 0L);
                        f0.E = gw1Var;
                        gw1Var.presentFragment(f0);
                    } else if (i == 888) {
                        gw1Var.dumpCanvas();
                    } else if (i == 889) {
                        HashSet hashSet = o.d1;
                        h41.b0(gw1Var).t("No rich message copied", null).j();
                    }
                } else if (gw1Var.f != null && gw1Var.getParentActivity() != null) {
                    TLRPC.User user3 = gw1Var.f;
                    if (i == 33) {
                        z3 = true;
                    } else {
                        z3 = false;
                    }
                    TLRPC.UserFull userFull = gw1Var.t8;
                    if (userFull != null && userFull.video_calls_available) {
                        z4 = true;
                    } else {
                        z4 = false;
                    }
                    xsc.m(user3, z3, z4, gw1Var.getParentActivity(), gw1Var.getMessagesController().Y1(gw1Var.f.id), gw1Var.getAccountInstance());
                }
            } else if (gw1Var.getParentActivity() != null) {
                if (i == 15 && se2.p0(gw1Var.e)) {
                    if (gw1Var.s4 != 0 && (X1 = gw1Var.getMessagesController().X1(Long.valueOf(gw1Var.s4))) != null) {
                        xj.q(gw1Var, -1, X1, gw1Var.e, true, new l11(this, X1, (byte) 17), gw1Var.getResourceProvider());
                        return;
                    }
                    return;
                }
                TLRPC.ChatFull chatFull2 = gw1Var.s8;
                if (chatFull2 != null && chatFull2.can_delete_channel) {
                    z = true;
                } else {
                    z = false;
                }
                if (i != 26 && (i != 15 || gw1Var.h != null || (((user = gw1Var.f) == null || ijc.D(user) || ijc.z(gw1Var.f)) && ((chatFull = gw1Var.s8) == null || !chatFull.can_delete_channel)))) {
                    if (i == 15) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    TLRPC.Chat chat2 = gw1Var.e;
                    boolean z8 = z2;
                    TLRPC.User user4 = gw1Var.f;
                    if (gw1Var.h == null) {
                        z7 = false;
                    }
                    xj.r(gw1Var, z8, chat2, user4, z7, true, false, z, new kh(this, i, z));
                    return;
                }
                boolean z9 = z;
                xj.q(gw1Var, -1, gw1Var.f, gw1Var.e, z9, new ur1(this, z9), gw1Var.getResourceProvider());
            }
        }
    }
}
