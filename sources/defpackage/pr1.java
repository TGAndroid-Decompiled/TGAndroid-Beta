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
public final class pr1 extends d6 {
    public final Context a;
    public final bw1 b;

    public pr1(bw1 bw1Var, Context context) {
        this.b = bw1Var;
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
        stb stbVar;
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
        l6c l6cVar;
        bw1 bw1Var = this.b;
        SparseArray[] sparseArrayArr = bw1Var.q6;
        SparseArray[] sparseArrayArr2 = bw1Var.p6;
        SparseArray[] sparseArrayArr3 = bw1Var.o6;
        if (i != -2 && i != 75 && i != -1 && (l6cVar = bw1Var.n0) != null && l6cVar.y > 0.0f) {
            l6cVar.d();
        }
        boolean z7 = true;
        if (i == -1) {
            if (!bw1Var.wd.f) {
                aVar = ((e) bw1Var).actionBar;
                if (aVar.B()) {
                    bw1Var.L5(false);
                    return;
                } else if (bw1Var.g4 == 5 && (bw1Var.M6.isEmpty() || bw1Var.s4 == 0)) {
                    bw1Var.tc();
                    return;
                } else if (bw1Var.g4 == 6 && bw1Var.a0.A()) {
                    bw1Var.Xb(new Runnable(this) {
                        public final pr1 b;

                        {
                            this.b = this;
                        }

                        @Override
                        public final void run() {
                            byte b = r2;
                            pr1 pr1Var = this.b;
                            switch (b) {
                                case 0:
                                    pr1Var.b.finishFragment();
                                    return;
                                default:
                                    bw1 bw1Var2 = pr1Var.b;
                                    Intent intent = new Intent(bw1Var2.getParentActivity(), LaunchActivity.class);
                                    intent.setAction("android.intent.action.SEND");
                                    intent.setType("text/plain");
                                    intent.putExtra("android.intent.extra.TEXT", bw1Var2.e4.link);
                                    bw1Var2.startActivityForResult(intent, 500);
                                    return;
                            }
                        }
                    });
                    return;
                } else if (!bw1Var.j5(true, true)) {
                    bw1Var.finishFragment();
                    return;
                } else {
                    return;
                }
            }
            bw1Var.Ja();
        } else if (i == 59) {
            if (bw1Var.getUserConfig().e() == bw1Var.l6) {
                bw1Var.getMessagesController().a5(true);
                bw1Var.p1.e(false, true);
                return;
            }
            q4c q4cVar = bw1Var.getMessagesController().h4;
            q4cVar.getClass();
            TLRPC.TL_channels_toggleViewForumAsMessages tL_channels_toggleViewForumAsMessages = new TLRPC.TL_channels_toggleViewForumAsMessages();
            tL_channels_toggleViewForumAsMessages.channel_id = q4cVar.getMessagesController().h1(-bw1Var.l6);
            tL_channels_toggleViewForumAsMessages.enabled = false;
            q4cVar.getConnectionsManager().sendRequest(tL_channels_toggleViewForumAsMessages, new iv9(q4cVar, (byte) 15));
            r5c.M0(bw1Var);
        } else {
            String str = null;
            t87 t87Var = null;
            if (i == 10) {
                SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
                long j3 = 0;
                for (int i9 = 1; i9 >= 0; i9--) {
                    ArrayList arrayList = new ArrayList();
                    for (int i10 = 0; i10 < sparseArrayArr2[i9].size(); i10++) {
                        arrayList.add(Integer.valueOf(sparseArrayArr2[i9].keyAt(i10)));
                    }
                    if (bw1Var.h == null) {
                        Collections.sort(arrayList);
                    } else {
                        Collections.sort(arrayList, Collections.reverseOrder());
                    }
                    for (int i11 = 0; i11 < arrayList.size(); i11++) {
                        t87 t87Var2 = (t87) sparseArrayArr2[i9].get(((Integer) arrayList.get(i11)).intValue());
                        if (spannableStringBuilder.length() != 0) {
                            spannableStringBuilder.append((CharSequence) "\n\n");
                        }
                        if (arrayList.size() != 1 && ((user2 = bw1Var.f) == null || !user2.self)) {
                            z6 = true;
                        } else {
                            z6 = false;
                        }
                        spannableStringBuilder.append((CharSequence) bw1.Y6(j3, t87Var2, z6));
                        j3 = t87Var2.Z0();
                    }
                }
                if (spannableStringBuilder.length() != 0) {
                    ol.g(spannableStringBuilder);
                    bw1Var.i6();
                    bw1Var.N3.j(58, 0L, null);
                }
                bw1Var.L5(false);
            } else if (i == 12) {
                if (bw1Var.getParentActivity() != null) {
                    bw1Var.T5(null, null, false);
                }
            } else if (i == 11) {
                bw1Var.qa(true);
            } else if (i == 69) {
                bw1Var.Rb();
            } else if (i == 70) {
                TLRPC.Chat chat = bw1Var.e;
                if (chat != null) {
                    bw1Var.presentFragment(bw1.ga(-chat.linked_monoforum_id));
                }
            } else if (i == 72) {
                long j4 = bw1Var.l6;
                if (ne2.p0(bw1Var.e)) {
                    i8 = ((e) bw1Var).currentAccount;
                    if (ne2.A(i8, bw1Var.e, 24)) {
                        j4 = bw1Var.s4;
                        j2 = bw1Var.l6;
                        long j5 = j4;
                        i7 = ((e) bw1Var).currentAccount;
                        c3b.v(i7, false).h0(j5, j2, false, false);
                    }
                }
                j2 = 0;
                long j52 = j4;
                i7 = ((e) bw1Var).currentAccount;
                c3b.v(i7, false).h0(j52, j2, false, false);
            } else if (i == 71) {
                long j6 = bw1Var.l6;
                if (ne2.p0(bw1Var.e)) {
                    i6 = ((e) bw1Var).currentAccount;
                    if (ne2.A(i6, bw1Var.e, 24)) {
                        j6 = bw1Var.s4;
                        j = bw1Var.l6;
                        long j7 = j6;
                        i5 = ((e) bw1Var).currentAccount;
                        c3b.v(i5, false).z(j7, j, new tn1(this, j7, j, (byte) 1));
                    }
                }
                j = 0;
                long j72 = j6;
                i5 = ((e) bw1Var).currentAccount;
                c3b.v(i5, false).z(j72, j, new tn1(this, j72, j, (byte) 1));
            } else if (i == 28) {
                if (bw1Var.Qb == null) {
                    bw1Var.xc();
                } else {
                    bw1Var.J7();
                }
            } else if (i == 25) {
                ArrayList arrayList2 = new ArrayList();
                for (int i12 = 1; i12 >= 0; i12--) {
                    for (int i13 = 0; i13 < sparseArrayArr3[i12].size(); i13++) {
                        arrayList2.add((t87) sparseArrayArr3[i12].valueAt(i13));
                    }
                    sparseArrayArr3[i12].clear();
                    sparseArrayArr2[i12].clear();
                    sparseArrayArr[i12].clear();
                }
                if (bw1Var.x6 > 0) {
                    z5 = true;
                } else {
                    z5 = false;
                }
                bw1Var.B7();
                bw1Var.gd(0, true);
                bw1Var.Gd(false);
                MediaController.h0(bw1Var.getParentActivity(), bw1Var.getAccountInstance(), arrayList2, new nr1((byte) 0, this, z5));
            } else if (i == 13) {
                if (bw1Var.getParentActivity() != null) {
                    bw1Var.showDialog(qj.S(bw1Var.getParentActivity(), bw1Var.h, bw1Var.Da).a);
                }
            } else if (i != 15 && i != 16 && i != 26) {
                if (i == 17) {
                    if (bw1Var.f != null && bw1Var.getParentActivity() != null) {
                        TextView textView = bw1Var.a2;
                        if (textView != null && textView.getTag() != null) {
                            bw1Var.Sb(((Integer) bw1Var.a2.getTag()).intValue(), null);
                            return;
                        }
                        Bundle bundle = new Bundle();
                        bundle.putLong("user_id", bw1Var.f.id);
                        bundle.putBoolean("addContact", true);
                        bw1Var.presentFragment(new yv2(bundle));
                    }
                } else if (i == 18) {
                    bw1Var.Hc(false);
                } else if (i == 24) {
                    try {
                        hw6 mediaDataController = bw1Var.getMediaDataController();
                        long j8 = bw1Var.f.id;
                        Pattern pattern = hw6.U1;
                        mediaDataController.z0(j8, 0, null);
                    } catch (Exception e) {
                        ve4.g(e, true);
                    }
                } else if (i == 29) {
                    if (ne2.N(bw1Var.e)) {
                        ip0 ip0Var = new ip0(bw1Var.l6);
                        TL_stories.TL_premium_boostsStatus tL_premium_boostsStatus = bw1Var.S1;
                        ip0Var.U = tL_premium_boostsStatus;
                        if (tL_premium_boostsStatus != null) {
                            ip0Var.getMessagesController().G0().b(ip0Var.S, ip0Var.U, new zo0(ip0Var, (byte) 0));
                        }
                        bw1Var.presentFragment(ip0Var);
                        return;
                    }
                    bw1Var.getNotificationCenter().k(es7.o3, Long.valueOf(bw1Var.l6));
                } else if (i == 21) {
                    int i14 = yg9.r1;
                    int currentAccount = bw1Var.getCurrentAccount();
                    Activity parentActivity = bw1Var.getParentActivity();
                    long a = bw1Var.a();
                    if (parentActivity != null) {
                        yg9.y0(currentAccount, parentActivity, a, false, false, new ArrayList(), null, null, new byte[0], null, null);
                    }
                } else if (i == 22) {
                    for (int i15 = 0; i15 < 2; i15++) {
                        for (int i16 = 0; i16 < sparseArrayArr[i15].size(); i16++) {
                            t87 t87Var3 = (t87) sparseArrayArr[i15].valueAt(i16);
                            bw1Var.getMediaDataController().d(2, t87Var3, t87Var3.F0(), (int) (System.currentTimeMillis() / 1000), !bw1Var.r6);
                        }
                    }
                    bw1Var.L5(false);
                } else if (i == 23) {
                    for (int i17 = 1; i17 >= 0; i17--) {
                        if (t87Var == null && sparseArrayArr3[i17].size() == 1) {
                            ArrayList arrayList3 = new ArrayList();
                            for (int i18 = 0; i18 < sparseArrayArr3[i17].size(); i18++) {
                                arrayList3.add(Integer.valueOf(sparseArrayArr3[i17].keyAt(i18)));
                            }
                            t87Var = (t87) bw1Var.G6[i17].get(((Integer) arrayList3.get(0)).intValue());
                        }
                        sparseArrayArr3[i17].clear();
                        sparseArrayArr2[i17].clear();
                        sparseArrayArr[i17].clear();
                    }
                    if (t87Var != null && t87Var.C4()) {
                        bw1Var.v5 = t87Var;
                        bw1Var.Ta(109);
                    } else {
                        bw1Var.Cc(t87Var, false);
                    }
                    bw1Var.B7();
                    bw1Var.gd(0, true);
                    bw1Var.Gd(false);
                } else if (i == 64) {
                    i3 = ((e) bw1Var).currentAccount;
                    k69 c = l69.f(i3).c(bw1Var.d7());
                    Activity parentActivity2 = bw1Var.getParentActivity();
                    i4 = ((e) bw1Var).currentAccount;
                    h69.h0(parentActivity2, i4, bw1Var.f4, c, bw1Var.getResourceProvider(), new y0(this, c, (byte) 24));
                } else if (i == 14) {
                    a8 a8Var = new a8(0, bw1Var.getResourceProvider(), this.a, true, true);
                    a8Var.j(pf6.M0(2131753938, null), 2131231501, null);
                    a8Var.setOnClickListener(new r91(this, (byte) 8));
                    r7 r7Var = bw1Var.j0;
                    q6 q6Var = bw1Var.g0;
                    q6Var.a();
                    r7Var.U(a8Var, q6Var.m);
                } else if (i == 30) {
                    bw1Var.getSendMessagesHelper().q0(bda.b("/help", bw1Var.l6, null, null, null, false, null, null, null, true, 0, 0, null, false));
                } else if (i == 31) {
                    bw1Var.getSendMessagesHelper().q0(bda.b("/settings", bw1Var.l6, null, null, null, false, null, null, null, true, 0, 0, null, false));
                } else if (i == 40) {
                    if (bw1Var.i8()) {
                        str = "";
                    }
                    bw1Var.Ba(str);
                } else if (i == 62) {
                    bw1Var.getMessagesController().j4.J(bw1Var.a(), false, true);
                    if (!bw1Var.getMessagesController().j4.K(bw1Var.a(), true)) {
                        bw1Var.zd(true);
                    }
                } else if (i != 32 && i != 33) {
                    if (i == 27) {
                        bw1Var.Zb();
                    } else if (i == 60) {
                        if (bw1Var.r4 != null) {
                            q4c q4cVar2 = bw1Var.getMessagesController().h4;
                            long j9 = bw1Var.e.id;
                            TLRPC.TL_forumTopic tL_forumTopic = bw1Var.r4;
                            int i19 = tL_forumTopic.id;
                            tL_forumTopic.closed = true;
                            q4cVar2.z(i19, j9, true);
                            bw1Var.Ad();
                            bw1Var.Pc(false);
                            bw1Var.zd(true);
                        }
                    } else if (i == 61) {
                        r5c.M0(bw1Var);
                    } else if (i == 65) {
                        ol.g(bw1Var.e4.link);
                        b41.b0(LaunchActivity.Q()).k(false).j();
                    } else if (i == 66) {
                        Runnable runnable = new Runnable(this) {
                            public final pr1 b;

                            {
                                this.b = this;
                            }

                            @Override
                            public final void run() {
                                byte b = r2;
                                pr1 pr1Var = this.b;
                                switch (b) {
                                    case 0:
                                        pr1Var.b.finishFragment();
                                        return;
                                    default:
                                        bw1 bw1Var2 = pr1Var.b;
                                        Intent intent = new Intent(bw1Var2.getParentActivity(), LaunchActivity.class);
                                        intent.setAction("android.intent.action.SEND");
                                        intent.setType("text/plain");
                                        intent.putExtra("android.intent.extra.TEXT", bw1Var2.e4.link);
                                        bw1Var2.startActivityForResult(intent, 500);
                                        return;
                                }
                            }
                        };
                        if (bw1Var.a0.A()) {
                            bw1Var.Xb(runnable);
                        } else {
                            runnable.run();
                        }
                    } else if (i == 67) {
                        Activity parentActivity3 = bw1Var.getParentActivity();
                        i2 = ((e) bw1Var).currentAccount;
                        TL_account.TL_businessChatLink tL_businessChatLink = bw1Var.e4;
                        stbVar = ((e) bw1Var).resourceProvider;
                        l51.g0(parentActivity3, i2, tL_businessChatLink, stbVar);
                    } else if (i == 68) {
                        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, bw1Var.getResourceProvider(), bw1Var.getParentActivity());
                        String M0 = pf6.M0(2131752680, null);
                        pd pdVar = alertDialog$Builder.a;
                        pdVar.S = M0;
                        pdVar.U = pf6.M0(2131752681, null);
                        alertDialog$Builder.j(pf6.M0(2131746035, null), new re1(this, (byte) 8));
                        alertDialog$Builder.g(pf6.M0(2131752562, null), null);
                        bw1Var.showDialog(pdVar);
                        TextView textView2 = (TextView) pdVar.c(-1);
                        if (textView2 != null) {
                            vub.X(textView2, xtb.q7, bw1Var.getResourceProvider());
                        }
                    } else if (i == 75) {
                        if (bw1Var.k8() && bw1Var.C6() != null) {
                            ol.u1(bw1Var.m1);
                            bw1Var.n0.requestLayout();
                            l6c l6cVar2 = bw1Var.n0;
                            l6cVar2.n();
                            l6cVar2.a(1.0f, 0.0f);
                        }
                    } else if (i == 73) {
                        w3c f0 = w3c.f0(-bw1Var.l6, 0L);
                        f0.E = bw1Var;
                        bw1Var.presentFragment(f0);
                    } else if (i == 888) {
                        bw1Var.dumpCanvas();
                    } else if (i == 889) {
                        HashSet hashSet = o.d1;
                        b41.b0(bw1Var).t("No rich message copied", null).j();
                    }
                } else if (bw1Var.f != null && bw1Var.getParentActivity() != null) {
                    TLRPC.User user3 = bw1Var.f;
                    if (i == 33) {
                        z3 = true;
                    } else {
                        z3 = false;
                    }
                    TLRPC.UserFull userFull = bw1Var.t8;
                    if (userFull != null && userFull.video_calls_available) {
                        z4 = true;
                    } else {
                        z4 = false;
                    }
                    brc.m(user3, z3, z4, bw1Var.getParentActivity(), bw1Var.getMessagesController().Y1(bw1Var.f.id), bw1Var.getAccountInstance());
                }
            } else if (bw1Var.getParentActivity() != null) {
                if (i == 15 && ne2.p0(bw1Var.e)) {
                    if (bw1Var.s4 != 0 && (X1 = bw1Var.getMessagesController().X1(Long.valueOf(bw1Var.s4))) != null) {
                        qj.q(bw1Var, -1, X1, bw1Var.e, true, new f11(this, X1, (byte) 17), bw1Var.getResourceProvider());
                        return;
                    }
                    return;
                }
                TLRPC.ChatFull chatFull2 = bw1Var.s8;
                if (chatFull2 != null && chatFull2.can_delete_channel) {
                    z = true;
                } else {
                    z = false;
                }
                if (i != 26) {
                    int i20 = 15;
                    if (i == 15) {
                        if (bw1Var.h != null || (((user = bw1Var.f) == null || mhc.D(user) || mhc.z(bw1Var.f)) && ((chatFull = bw1Var.s8) == null || !chatFull.can_delete_channel))) {
                            i20 = 15;
                        }
                    }
                    if (i == i20) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    TLRPC.Chat chat2 = bw1Var.e;
                    boolean z8 = z2;
                    TLRPC.User user4 = bw1Var.f;
                    if (bw1Var.h == null) {
                        z7 = false;
                    }
                    qj.r(bw1Var, z8, chat2, user4, z7, true, false, z, new dh(this, i, z));
                    return;
                }
                boolean z9 = z;
                qj.q(bw1Var, -1, bw1Var.f, bw1Var.e, z9, new or1(this, z9), bw1Var.getResourceProvider());
            }
        }
    }
}
