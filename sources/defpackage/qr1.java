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
public final class qr1 extends d6 {
    public final Context a;
    public final cw1 b;

    public qr1(cw1 cw1Var, Context context) {
        this.b = cw1Var;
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
        cw1 cw1Var = this.b;
        SparseArray[] sparseArrayArr = cw1Var.q6;
        SparseArray[] sparseArrayArr2 = cw1Var.p6;
        SparseArray[] sparseArrayArr3 = cw1Var.o6;
        if (i != -2 && i != 75 && i != -1 && (l6cVar = cw1Var.n0) != null && l6cVar.y > 0.0f) {
            l6cVar.d();
        }
        boolean z7 = true;
        if (i == -1) {
            if (!cw1Var.wd.f) {
                aVar = ((e) cw1Var).actionBar;
                if (aVar.B()) {
                    cw1Var.L5(false);
                    return;
                } else if (cw1Var.g4 == 5 && (cw1Var.M6.isEmpty() || cw1Var.s4 == 0)) {
                    cw1Var.sc();
                    return;
                } else if (cw1Var.g4 == 6 && cw1Var.a0.A()) {
                    cw1Var.Xb(new Runnable(this) {
                        public final qr1 b;

                        {
                            this.b = this;
                        }

                        @Override
                        public final void run() {
                            byte b = r2;
                            qr1 qr1Var = this.b;
                            switch (b) {
                                case 0:
                                    qr1Var.b.finishFragment();
                                    return;
                                default:
                                    cw1 cw1Var2 = qr1Var.b;
                                    Intent intent = new Intent(cw1Var2.getParentActivity(), LaunchActivity.class);
                                    intent.setAction("android.intent.action.SEND");
                                    intent.setType("text/plain");
                                    intent.putExtra("android.intent.extra.TEXT", cw1Var2.e4.link);
                                    cw1Var2.startActivityForResult(intent, 500);
                                    return;
                            }
                        }
                    });
                    return;
                } else if (!cw1Var.j5(true, true)) {
                    cw1Var.finishFragment();
                    return;
                } else {
                    return;
                }
            }
            cw1Var.Ja();
        } else if (i == 59) {
            if (cw1Var.getUserConfig().e() == cw1Var.l6) {
                cw1Var.getMessagesController().c5(true);
                cw1Var.p1.e(false, true);
                return;
            }
            q4c q4cVar = cw1Var.getMessagesController().j4;
            q4cVar.getClass();
            TLRPC.TL_channels_toggleViewForumAsMessages tL_channels_toggleViewForumAsMessages = new TLRPC.TL_channels_toggleViewForumAsMessages();
            tL_channels_toggleViewForumAsMessages.channel_id = q4cVar.getMessagesController().h1(-cw1Var.l6);
            tL_channels_toggleViewForumAsMessages.enabled = false;
            q4cVar.getConnectionsManager().sendRequest(tL_channels_toggleViewForumAsMessages, new iv9(q4cVar, (byte) 15));
            r5c.M0(cw1Var);
        } else {
            String str = null;
            u87 u87Var = null;
            if (i == 10) {
                SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
                long j3 = 0;
                for (int i9 = 1; i9 >= 0; i9--) {
                    ArrayList arrayList = new ArrayList();
                    for (int i10 = 0; i10 < sparseArrayArr2[i9].size(); i10++) {
                        arrayList.add(Integer.valueOf(sparseArrayArr2[i9].keyAt(i10)));
                    }
                    if (cw1Var.h == null) {
                        Collections.sort(arrayList);
                    } else {
                        Collections.sort(arrayList, Collections.reverseOrder());
                    }
                    for (int i11 = 0; i11 < arrayList.size(); i11++) {
                        u87 u87Var2 = (u87) sparseArrayArr2[i9].get(((Integer) arrayList.get(i11)).intValue());
                        if (spannableStringBuilder.length() != 0) {
                            spannableStringBuilder.append((CharSequence) "\n\n");
                        }
                        if (arrayList.size() != 1 && ((user2 = cw1Var.f) == null || !user2.self)) {
                            z6 = true;
                        } else {
                            z6 = false;
                        }
                        spannableStringBuilder.append((CharSequence) cw1.Y6(j3, u87Var2, z6));
                        j3 = u87Var2.a1();
                    }
                }
                if (spannableStringBuilder.length() != 0) {
                    pl.g(spannableStringBuilder);
                    cw1Var.i6();
                    cw1Var.N3.j(58, 0L, null);
                }
                cw1Var.L5(false);
            } else if (i == 12) {
                if (cw1Var.getParentActivity() != null) {
                    cw1Var.T5(null, null, false);
                }
            } else if (i == 11) {
                cw1Var.qa(true);
            } else if (i == 69) {
                cw1Var.Rb();
            } else if (i == 70) {
                TLRPC.Chat chat = cw1Var.e;
                if (chat != null) {
                    cw1Var.presentFragment(cw1.ga(-chat.linked_monoforum_id));
                }
            } else if (i == 72) {
                long j4 = cw1Var.l6;
                if (oe2.p0(cw1Var.e)) {
                    i8 = ((e) cw1Var).currentAccount;
                    if (oe2.A(i8, cw1Var.e, 24)) {
                        j4 = cw1Var.s4;
                        j2 = cw1Var.l6;
                        long j5 = j4;
                        i7 = ((e) cw1Var).currentAccount;
                        c3b.v(i7, false).h0(j5, j2, false, false);
                    }
                }
                j2 = 0;
                long j52 = j4;
                i7 = ((e) cw1Var).currentAccount;
                c3b.v(i7, false).h0(j52, j2, false, false);
            } else if (i == 71) {
                long j6 = cw1Var.l6;
                if (oe2.p0(cw1Var.e)) {
                    i6 = ((e) cw1Var).currentAccount;
                    if (oe2.A(i6, cw1Var.e, 24)) {
                        j6 = cw1Var.s4;
                        j = cw1Var.l6;
                        long j7 = j6;
                        i5 = ((e) cw1Var).currentAccount;
                        c3b.v(i5, false).z(j7, j, new un1(this, j7, j, (byte) 1));
                    }
                }
                j = 0;
                long j72 = j6;
                i5 = ((e) cw1Var).currentAccount;
                c3b.v(i5, false).z(j72, j, new un1(this, j72, j, (byte) 1));
            } else if (i == 28) {
                if (cw1Var.Qb == null) {
                    cw1Var.wc();
                } else {
                    cw1Var.J7();
                }
            } else if (i == 25) {
                ArrayList arrayList2 = new ArrayList();
                for (int i12 = 1; i12 >= 0; i12--) {
                    for (int i13 = 0; i13 < sparseArrayArr3[i12].size(); i13++) {
                        arrayList2.add((u87) sparseArrayArr3[i12].valueAt(i13));
                    }
                    sparseArrayArr3[i12].clear();
                    sparseArrayArr2[i12].clear();
                    sparseArrayArr[i12].clear();
                }
                if (cw1Var.x6 > 0) {
                    z5 = true;
                } else {
                    z5 = false;
                }
                cw1Var.B7();
                cw1Var.gd(0, true);
                cw1Var.Gd(false);
                MediaController.i0(cw1Var.getParentActivity(), cw1Var.getAccountInstance(), arrayList2, new or1((byte) 0, this, z5));
            } else if (i == 13) {
                if (cw1Var.getParentActivity() != null) {
                    cw1Var.showDialog(rj.S(cw1Var.getParentActivity(), cw1Var.h, cw1Var.Da).a);
                }
            } else if (i != 15 && i != 16 && i != 26) {
                if (i == 17) {
                    if (cw1Var.f != null && cw1Var.getParentActivity() != null) {
                        TextView textView = cw1Var.a2;
                        if (textView != null && textView.getTag() != null) {
                            cw1Var.Sb(((Integer) cw1Var.a2.getTag()).intValue(), null);
                            return;
                        }
                        Bundle bundle = new Bundle();
                        bundle.putLong("user_id", cw1Var.f.id);
                        bundle.putBoolean("addContact", true);
                        cw1Var.presentFragment(new zv2(bundle));
                    }
                } else if (i == 18) {
                    cw1Var.Gc(false);
                } else if (i == 24) {
                    try {
                        iw6 mediaDataController = cw1Var.getMediaDataController();
                        long j8 = cw1Var.f.id;
                        Pattern pattern = iw6.U1;
                        mediaDataController.z0(j8, 0, null);
                    } catch (Exception e) {
                        ve4.g(e, true);
                    }
                } else if (i == 29) {
                    if (oe2.N(cw1Var.e)) {
                        jp0 jp0Var = new jp0(cw1Var.l6);
                        TL_stories.TL_premium_boostsStatus tL_premium_boostsStatus = cw1Var.S1;
                        jp0Var.U = tL_premium_boostsStatus;
                        if (tL_premium_boostsStatus != null) {
                            jp0Var.getMessagesController().G0().b(jp0Var.S, jp0Var.U, new ap0(jp0Var, (byte) 0));
                        }
                        cw1Var.presentFragment(jp0Var);
                        return;
                    }
                    cw1Var.getNotificationCenter().k(es7.o3, Long.valueOf(cw1Var.l6));
                } else if (i == 21) {
                    int i14 = yg9.r1;
                    int currentAccount = cw1Var.getCurrentAccount();
                    Activity parentActivity = cw1Var.getParentActivity();
                    long a = cw1Var.a();
                    if (parentActivity != null) {
                        yg9.y0(currentAccount, parentActivity, a, false, false, new ArrayList(), null, null, new byte[0], null, null);
                    }
                } else if (i == 22) {
                    for (int i15 = 0; i15 < 2; i15++) {
                        for (int i16 = 0; i16 < sparseArrayArr[i15].size(); i16++) {
                            u87 u87Var3 = (u87) sparseArrayArr[i15].valueAt(i16);
                            cw1Var.getMediaDataController().d(2, u87Var3, u87Var3.F0(), (int) (System.currentTimeMillis() / 1000), !cw1Var.r6);
                        }
                    }
                    cw1Var.L5(false);
                } else if (i == 23) {
                    for (int i17 = 1; i17 >= 0; i17--) {
                        if (u87Var == null && sparseArrayArr3[i17].size() == 1) {
                            ArrayList arrayList3 = new ArrayList();
                            for (int i18 = 0; i18 < sparseArrayArr3[i17].size(); i18++) {
                                arrayList3.add(Integer.valueOf(sparseArrayArr3[i17].keyAt(i18)));
                            }
                            u87Var = (u87) cw1Var.G6[i17].get(((Integer) arrayList3.get(0)).intValue());
                        }
                        sparseArrayArr3[i17].clear();
                        sparseArrayArr2[i17].clear();
                        sparseArrayArr[i17].clear();
                    }
                    if (u87Var != null && u87Var.D4()) {
                        cw1Var.v5 = u87Var;
                        cw1Var.Ta(109);
                    } else {
                        cw1Var.Bc(u87Var, false);
                    }
                    cw1Var.B7();
                    cw1Var.gd(0, true);
                    cw1Var.Gd(false);
                } else if (i == 64) {
                    i3 = ((e) cw1Var).currentAccount;
                    k69 c = l69.f(i3).c(cw1Var.d7());
                    Activity parentActivity2 = cw1Var.getParentActivity();
                    i4 = ((e) cw1Var).currentAccount;
                    h69.h0(parentActivity2, i4, cw1Var.f4, c, cw1Var.getResourceProvider(), new y0(this, c, (byte) 24));
                } else if (i == 14) {
                    a8 a8Var = new a8(0, cw1Var.getResourceProvider(), this.a, true, true);
                    a8Var.j(qf6.M0(2131753938, null), 2131231501, null);
                    a8Var.setOnClickListener(new s91(this, (byte) 8));
                    r7 r7Var = cw1Var.j0;
                    q6 q6Var = cw1Var.g0;
                    q6Var.a();
                    r7Var.U(a8Var, q6Var.m);
                } else if (i == 30) {
                    cw1Var.getSendMessagesHelper().q0(bda.b("/help", cw1Var.l6, null, null, null, false, null, null, null, true, 0, 0, null, false));
                } else if (i == 31) {
                    cw1Var.getSendMessagesHelper().q0(bda.b("/settings", cw1Var.l6, null, null, null, false, null, null, null, true, 0, 0, null, false));
                } else if (i == 40) {
                    if (cw1Var.i8()) {
                        str = "";
                    }
                    cw1Var.Ba(str);
                } else if (i == 62) {
                    cw1Var.getMessagesController().l4.J(cw1Var.a(), false, true);
                    if (!cw1Var.getMessagesController().l4.K(cw1Var.a(), true)) {
                        cw1Var.zd(true);
                    }
                } else if (i != 32 && i != 33) {
                    if (i == 27) {
                        cw1Var.Zb();
                    } else if (i == 60) {
                        if (cw1Var.r4 != null) {
                            q4c q4cVar2 = cw1Var.getMessagesController().j4;
                            long j9 = cw1Var.e.id;
                            TLRPC.TL_forumTopic tL_forumTopic = cw1Var.r4;
                            int i19 = tL_forumTopic.id;
                            tL_forumTopic.closed = true;
                            q4cVar2.z(i19, j9, true);
                            cw1Var.Ad();
                            cw1Var.Oc(false);
                            cw1Var.zd(true);
                        }
                    } else if (i == 61) {
                        r5c.M0(cw1Var);
                    } else if (i == 65) {
                        pl.g(cw1Var.e4.link);
                        c41.b0(LaunchActivity.Q()).k(false).j();
                    } else if (i == 66) {
                        Runnable runnable = new Runnable(this) {
                            public final qr1 b;

                            {
                                this.b = this;
                            }

                            @Override
                            public final void run() {
                                byte b = r2;
                                qr1 qr1Var = this.b;
                                switch (b) {
                                    case 0:
                                        qr1Var.b.finishFragment();
                                        return;
                                    default:
                                        cw1 cw1Var2 = qr1Var.b;
                                        Intent intent = new Intent(cw1Var2.getParentActivity(), LaunchActivity.class);
                                        intent.setAction("android.intent.action.SEND");
                                        intent.setType("text/plain");
                                        intent.putExtra("android.intent.extra.TEXT", cw1Var2.e4.link);
                                        cw1Var2.startActivityForResult(intent, 500);
                                        return;
                                }
                            }
                        };
                        if (cw1Var.a0.A()) {
                            cw1Var.Xb(runnable);
                        } else {
                            runnable.run();
                        }
                    } else if (i == 67) {
                        Activity parentActivity3 = cw1Var.getParentActivity();
                        i2 = ((e) cw1Var).currentAccount;
                        TL_account.TL_businessChatLink tL_businessChatLink = cw1Var.e4;
                        stbVar = ((e) cw1Var).resourceProvider;
                        m51.g0(parentActivity3, i2, tL_businessChatLink, stbVar);
                    } else if (i == 68) {
                        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, cw1Var.getResourceProvider(), cw1Var.getParentActivity());
                        String M0 = qf6.M0(2131752680, null);
                        qd qdVar = alertDialog$Builder.a;
                        qdVar.S = M0;
                        qdVar.U = qf6.M0(2131752681, null);
                        alertDialog$Builder.j(qf6.M0(2131746035, null), new se1(this, (byte) 8));
                        alertDialog$Builder.g(qf6.M0(2131752562, null), null);
                        cw1Var.showDialog(qdVar);
                        TextView textView2 = (TextView) qdVar.c(-1);
                        if (textView2 != null) {
                            uub.X(textView2, wtb.q7, cw1Var.getResourceProvider());
                        }
                    } else if (i == 75) {
                        if (cw1Var.k8() && cw1Var.C6() != null) {
                            pl.v1(cw1Var.m1);
                            cw1Var.n0.requestLayout();
                            l6c l6cVar2 = cw1Var.n0;
                            l6cVar2.n();
                            l6cVar2.a(1.0f, 0.0f);
                        }
                    } else if (i == 73) {
                        w3c f0 = w3c.f0(-cw1Var.l6, 0L);
                        f0.E = cw1Var;
                        cw1Var.presentFragment(f0);
                    } else if (i == 888) {
                        cw1Var.dumpCanvas();
                    } else if (i == 889) {
                        HashSet hashSet = o.d1;
                        c41.b0(cw1Var).t("No rich message copied", null).j();
                    }
                } else if (cw1Var.f != null && cw1Var.getParentActivity() != null) {
                    TLRPC.User user3 = cw1Var.f;
                    if (i == 33) {
                        z3 = true;
                    } else {
                        z3 = false;
                    }
                    TLRPC.UserFull userFull = cw1Var.t8;
                    if (userFull != null && userFull.video_calls_available) {
                        z4 = true;
                    } else {
                        z4 = false;
                    }
                    brc.m(user3, z3, z4, cw1Var.getParentActivity(), cw1Var.getMessagesController().Y1(cw1Var.f.id), cw1Var.getAccountInstance());
                }
            } else if (cw1Var.getParentActivity() != null) {
                if (i == 15 && oe2.p0(cw1Var.e)) {
                    if (cw1Var.s4 != 0 && (X1 = cw1Var.getMessagesController().X1(Long.valueOf(cw1Var.s4))) != null) {
                        rj.q(cw1Var, -1, X1, cw1Var.e, true, new g11(this, X1, (byte) 17), cw1Var.getResourceProvider());
                        return;
                    }
                    return;
                }
                TLRPC.ChatFull chatFull2 = cw1Var.s8;
                if (chatFull2 != null && chatFull2.can_delete_channel) {
                    z = true;
                } else {
                    z = false;
                }
                if (i != 26) {
                    int i20 = 15;
                    if (i == 15) {
                        if (cw1Var.h != null || (((user = cw1Var.f) == null || mhc.D(user) || mhc.z(cw1Var.f)) && ((chatFull = cw1Var.s8) == null || !chatFull.can_delete_channel))) {
                            i20 = 15;
                        }
                    }
                    if (i == i20) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    TLRPC.Chat chat2 = cw1Var.e;
                    boolean z8 = z2;
                    TLRPC.User user4 = cw1Var.f;
                    if (cw1Var.h == null) {
                        z7 = false;
                    }
                    rj.r(cw1Var, z8, chat2, user4, z7, true, false, z, new eh(this, i, z));
                    return;
                }
                boolean z9 = z;
                rj.q(cw1Var, -1, cw1Var.f, cw1Var.e, z9, new pr1(this, z9), cw1Var.getResourceProvider());
            }
        }
    }
}
