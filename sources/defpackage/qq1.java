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
public final class qq1 extends d6 {
    public final Context a;
    public final cv1 b;

    public qq1(cv1 cv1Var, Context context) {
        this.b = cv1Var;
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
        kqb kqbVar;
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
        e3c e3cVar;
        cv1 cv1Var = this.b;
        SparseArray[] sparseArrayArr = cv1Var.q6;
        SparseArray[] sparseArrayArr2 = cv1Var.p6;
        SparseArray[] sparseArrayArr3 = cv1Var.o6;
        if (i != -2 && i != 75 && i != -1 && (e3cVar = cv1Var.n0) != null && e3cVar.y > 0.0f) {
            e3cVar.d();
        }
        boolean z7 = true;
        if (i == -1) {
            if (!cv1Var.td.f) {
                aVar = ((e) cv1Var).actionBar;
                if (aVar.z()) {
                    cv1Var.K5(false);
                    return;
                } else if (cv1Var.g4 == 5 && (cv1Var.M6.isEmpty() || cv1Var.s4 == 0)) {
                    cv1Var.sc();
                    return;
                } else if (cv1Var.g4 == 6 && cv1Var.a0.B()) {
                    cv1Var.Wb(new Runnable(this) {
                        public final qq1 b;

                        {
                            this.b = this;
                        }

                        @Override
                        public final void run() {
                            byte b = r2;
                            qq1 qq1Var = this.b;
                            switch (b) {
                                case 0:
                                    qq1Var.b.finishFragment();
                                    return;
                                default:
                                    cv1 cv1Var2 = qq1Var.b;
                                    Intent intent = new Intent(cv1Var2.getParentActivity(), LaunchActivity.class);
                                    intent.setAction("android.intent.action.SEND");
                                    intent.setType("text/plain");
                                    intent.putExtra("android.intent.extra.TEXT", cv1Var2.e4.link);
                                    cv1Var2.startActivityForResult(intent, 500);
                                    return;
                            }
                        }
                    });
                    return;
                } else if (!cv1Var.i5(true, true)) {
                    cv1Var.finishFragment();
                    return;
                } else {
                    return;
                }
            }
            cv1Var.Ja();
        } else if (i == 59) {
            if (cv1Var.getUserConfig().e() == cv1Var.l6) {
                cv1Var.getMessagesController().b5(true);
                cv1Var.p1.e(false, true);
                return;
            }
            h1c h1cVar = cv1Var.getMessagesController().h4;
            h1cVar.getClass();
            TLRPC.TL_channels_toggleViewForumAsMessages tL_channels_toggleViewForumAsMessages = new TLRPC.TL_channels_toggleViewForumAsMessages();
            tL_channels_toggleViewForumAsMessages.channel_id = h1cVar.getMessagesController().h1(-cv1Var.l6);
            tL_channels_toggleViewForumAsMessages.enabled = false;
            h1cVar.getConnectionsManager().sendRequest(tL_channels_toggleViewForumAsMessages, new is9(h1cVar, (byte) 15));
            k2c.L0(cv1Var);
        } else {
            String str = null;
            y57 y57Var = null;
            if (i == 10) {
                SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
                long j3 = 0;
                for (int i9 = 1; i9 >= 0; i9--) {
                    ArrayList arrayList = new ArrayList();
                    for (int i10 = 0; i10 < sparseArrayArr2[i9].size(); i10++) {
                        arrayList.add(Integer.valueOf(sparseArrayArr2[i9].keyAt(i10)));
                    }
                    if (cv1Var.h == null) {
                        Collections.sort(arrayList);
                    } else {
                        Collections.sort(arrayList, Collections.reverseOrder());
                    }
                    for (int i11 = 0; i11 < arrayList.size(); i11++) {
                        y57 y57Var2 = (y57) sparseArrayArr2[i9].get(((Integer) arrayList.get(i11)).intValue());
                        if (spannableStringBuilder.length() != 0) {
                            spannableStringBuilder.append((CharSequence) "\n\n");
                        }
                        if (arrayList.size() != 1 && ((user2 = cv1Var.f) == null || !user2.self)) {
                            z6 = true;
                        } else {
                            z6 = false;
                        }
                        spannableStringBuilder.append((CharSequence) cv1.X6(j3, y57Var2, z6));
                        j3 = y57Var2.Z0();
                    }
                }
                if (spannableStringBuilder.length() != 0) {
                    gl.g(spannableStringBuilder);
                    cv1Var.h6();
                    cv1Var.N3.j(58, 0L, null);
                }
                cv1Var.K5(false);
            } else if (i == 12) {
                if (cv1Var.getParentActivity() != null) {
                    cv1Var.S5(null, null, false);
                }
            } else if (i == 11) {
                cv1Var.qa(true);
            } else if (i == 69) {
                cv1Var.Qb();
            } else if (i == 70) {
                TLRPC.Chat chat = cv1Var.e;
                if (chat != null) {
                    cv1Var.presentFragment(cv1.ga(-chat.linked_monoforum_id));
                }
            } else if (i == 72) {
                long j4 = cv1Var.l6;
                if (fd2.p0(cv1Var.e)) {
                    i8 = ((e) cv1Var).currentAccount;
                    if (fd2.A(i8, cv1Var.e, 24)) {
                        j4 = cv1Var.s4;
                        j2 = cv1Var.l6;
                        long j5 = j4;
                        i7 = ((e) cv1Var).currentAccount;
                        wza.v(i7, false).h0(j5, j2, false, false);
                    }
                }
                j2 = 0;
                long j52 = j4;
                i7 = ((e) cv1Var).currentAccount;
                wza.v(i7, false).h0(j52, j2, false, false);
            } else if (i == 71) {
                long j6 = cv1Var.l6;
                if (fd2.p0(cv1Var.e)) {
                    i6 = ((e) cv1Var).currentAccount;
                    if (fd2.A(i6, cv1Var.e, 24)) {
                        j6 = cv1Var.s4;
                        j = cv1Var.l6;
                        long j7 = j6;
                        i5 = ((e) cv1Var).currentAccount;
                        wza.v(i5, false).z(j7, j, new um1(this, j7, j, (byte) 1));
                    }
                }
                j = 0;
                long j72 = j6;
                i5 = ((e) cv1Var).currentAccount;
                wza.v(i5, false).z(j72, j, new um1(this, j72, j, (byte) 1));
            } else if (i == 28) {
                if (cv1Var.Nb == null) {
                    cv1Var.wc();
                } else {
                    cv1Var.J7();
                }
            } else if (i == 25) {
                ArrayList arrayList2 = new ArrayList();
                for (int i12 = 1; i12 >= 0; i12--) {
                    for (int i13 = 0; i13 < sparseArrayArr3[i12].size(); i13++) {
                        arrayList2.add((y57) sparseArrayArr3[i12].valueAt(i13));
                    }
                    sparseArrayArr3[i12].clear();
                    sparseArrayArr2[i12].clear();
                    sparseArrayArr[i12].clear();
                }
                if (cv1Var.x6 > 0) {
                    z5 = true;
                } else {
                    z5 = false;
                }
                cv1Var.B7();
                cv1Var.fd(0, true);
                cv1Var.Fd(false);
                MediaController.j0(cv1Var.getParentActivity(), cv1Var.getAccountInstance(), arrayList2, new oq1((byte) 0, this, z5));
            } else if (i == 13) {
                if (cv1Var.getParentActivity() != null) {
                    cv1Var.showDialog(ij.S(cv1Var.getParentActivity(), cv1Var.h, cv1Var.Ca).a);
                }
            } else if (i != 15 && i != 16 && i != 26) {
                if (i == 17) {
                    if (cv1Var.f != null && cv1Var.getParentActivity() != null) {
                        TextView textView = cv1Var.a2;
                        if (textView != null && textView.getTag() != null) {
                            cv1Var.Rb(((Integer) cv1Var.a2.getTag()).intValue(), null);
                            return;
                        }
                        Bundle bundle = new Bundle();
                        bundle.putLong("user_id", cv1Var.f.id);
                        bundle.putBoolean("addContact", true);
                        cv1Var.presentFragment(new lu2(bundle));
                    }
                } else if (i == 18) {
                    cv1Var.Gc(false);
                } else if (i == 24) {
                    try {
                        ot6 mediaDataController = cv1Var.getMediaDataController();
                        long j8 = cv1Var.f.id;
                        Pattern pattern = ot6.U1;
                        mediaDataController.z0(j8, 0, null);
                    } catch (Exception e) {
                        yc4.g(e, true);
                    }
                } else if (i == 29) {
                    if (fd2.N(cv1Var.e)) {
                        lo0 lo0Var = new lo0(cv1Var.l6);
                        TL_stories.TL_premium_boostsStatus tL_premium_boostsStatus = cv1Var.S1;
                        lo0Var.U = tL_premium_boostsStatus;
                        if (tL_premium_boostsStatus != null) {
                            lo0Var.getMessagesController().G0().b(lo0Var.S, lo0Var.U, new co0(lo0Var, (byte) 0));
                        }
                        cv1Var.presentFragment(lo0Var);
                        return;
                    }
                    cv1Var.getNotificationCenter().k(ep7.p3, Long.valueOf(cv1Var.l6));
                } else if (i == 21) {
                    int i14 = xd9.v1;
                    int currentAccount = cv1Var.getCurrentAccount();
                    Activity parentActivity = cv1Var.getParentActivity();
                    long a = cv1Var.a();
                    if (parentActivity != null) {
                        xd9.E0(currentAccount, parentActivity, a, false, false, new ArrayList(), null, null, new byte[0], null, null);
                    }
                } else if (i == 22) {
                    for (int i15 = 0; i15 < 2; i15++) {
                        for (int i16 = 0; i16 < sparseArrayArr[i15].size(); i16++) {
                            y57 y57Var3 = (y57) sparseArrayArr[i15].valueAt(i16);
                            cv1Var.getMediaDataController().d(2, y57Var3, y57Var3.F0(), (int) (System.currentTimeMillis() / 1000), !cv1Var.r6);
                        }
                    }
                    cv1Var.K5(false);
                } else if (i == 23) {
                    for (int i17 = 1; i17 >= 0; i17--) {
                        if (y57Var == null && sparseArrayArr3[i17].size() == 1) {
                            ArrayList arrayList3 = new ArrayList();
                            for (int i18 = 0; i18 < sparseArrayArr3[i17].size(); i18++) {
                                arrayList3.add(Integer.valueOf(sparseArrayArr3[i17].keyAt(i18)));
                            }
                            y57Var = (y57) cv1Var.G6[i17].get(((Integer) arrayList3.get(0)).intValue());
                        }
                        sparseArrayArr3[i17].clear();
                        sparseArrayArr2[i17].clear();
                        sparseArrayArr[i17].clear();
                    }
                    if (y57Var != null && y57Var.C4()) {
                        cv1Var.v5 = y57Var;
                        cv1Var.Ta(109);
                    } else {
                        cv1Var.Bc(y57Var, false);
                    }
                    cv1Var.B7();
                    cv1Var.fd(0, true);
                    cv1Var.Fd(false);
                } else if (i == 64) {
                    i3 = ((e) cv1Var).currentAccount;
                    i39 c = j39.f(i3).c(cv1Var.d7());
                    Activity parentActivity2 = cv1Var.getParentActivity();
                    i4 = ((e) cv1Var).currentAccount;
                    f39.f0(parentActivity2, i4, cv1Var.f4, c, cv1Var.getResourceProvider(), new y0(this, c, (byte) 24));
                } else if (i == 14) {
                    a8 a8Var = new a8(0, cv1Var.getResourceProvider(), this.a, true, true);
                    a8Var.j(sc6.M0(2131753938, null), 2131231501, null);
                    a8Var.setOnClickListener(new t81(this, (byte) 8));
                    r7 r7Var = cv1Var.j0;
                    q6 q6Var = cv1Var.g0;
                    q6Var.a();
                    r7Var.U(a8Var, q6Var.m);
                } else if (i == 30) {
                    cv1Var.getSendMessagesHelper().q0(caa.b("/help", cv1Var.l6, null, null, null, false, null, null, null, true, 0, 0, null, false));
                } else if (i == 31) {
                    cv1Var.getSendMessagesHelper().q0(caa.b("/settings", cv1Var.l6, null, null, null, false, null, null, null, true, 0, 0, null, false));
                } else if (i == 40) {
                    if (cv1Var.i8()) {
                        str = "";
                    }
                    cv1Var.Ba(str);
                } else if (i == 62) {
                    cv1Var.getMessagesController().j4.J(cv1Var.a(), false, true);
                    if (!cv1Var.getMessagesController().j4.K(cv1Var.a(), true)) {
                        cv1Var.yd(true);
                    }
                } else if (i != 32 && i != 33) {
                    if (i == 27) {
                        cv1Var.Yb();
                    } else if (i == 60) {
                        if (cv1Var.r4 != null) {
                            h1c h1cVar2 = cv1Var.getMessagesController().h4;
                            long j9 = cv1Var.e.id;
                            TLRPC.TL_forumTopic tL_forumTopic = cv1Var.r4;
                            int i19 = tL_forumTopic.id;
                            tL_forumTopic.closed = true;
                            h1cVar2.z(i19, j9, true);
                            cv1Var.zd();
                            cv1Var.Oc(false);
                            cv1Var.yd(true);
                        }
                    } else if (i == 61) {
                        k2c.L0(cv1Var);
                    } else if (i == 65) {
                        gl.g(cv1Var.e4.link);
                        e31.b0(LaunchActivity.Q()).k(false).j();
                    } else if (i == 66) {
                        Runnable runnable = new Runnable(this) {
                            public final qq1 b;

                            {
                                this.b = this;
                            }

                            @Override
                            public final void run() {
                                byte b = r2;
                                qq1 qq1Var = this.b;
                                switch (b) {
                                    case 0:
                                        qq1Var.b.finishFragment();
                                        return;
                                    default:
                                        cv1 cv1Var2 = qq1Var.b;
                                        Intent intent = new Intent(cv1Var2.getParentActivity(), LaunchActivity.class);
                                        intent.setAction("android.intent.action.SEND");
                                        intent.setType("text/plain");
                                        intent.putExtra("android.intent.extra.TEXT", cv1Var2.e4.link);
                                        cv1Var2.startActivityForResult(intent, 500);
                                        return;
                                }
                            }
                        };
                        if (cv1Var.a0.B()) {
                            cv1Var.Wb(runnable);
                        } else {
                            runnable.run();
                        }
                    } else if (i == 67) {
                        Activity parentActivity3 = cv1Var.getParentActivity();
                        i2 = ((e) cv1Var).currentAccount;
                        TL_account.TL_businessChatLink tL_businessChatLink = cv1Var.e4;
                        kqbVar = ((e) cv1Var).resourceProvider;
                        o41.e0(parentActivity3, i2, tL_businessChatLink, kqbVar);
                    } else if (i == 68) {
                        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, cv1Var.getResourceProvider(), cv1Var.getParentActivity());
                        String M0 = sc6.M0(2131752680, null);
                        hd hdVar = alertDialog$Builder.a;
                        hdVar.S = M0;
                        hdVar.U = sc6.M0(2131752681, null);
                        alertDialog$Builder.j(sc6.M0(2131746040, null), new td1(this, (byte) 8));
                        alertDialog$Builder.g(sc6.M0(2131752562, null), null);
                        cv1Var.showDialog(hdVar);
                        TextView textView2 = (TextView) hdVar.c(-1);
                        if (textView2 != null) {
                            nrb.X(textView2, pqb.q7, cv1Var.getResourceProvider());
                        }
                    } else if (i == 75) {
                        if (cv1Var.k8() && cv1Var.B6() != null) {
                            gl.u1(cv1Var.m1);
                            cv1Var.n0.requestLayout();
                            e3c e3cVar2 = cv1Var.n0;
                            e3cVar2.n();
                            e3cVar2.a(1.0f, 0.0f);
                        }
                    } else if (i == 73) {
                        n0c d0 = n0c.d0(-cv1Var.l6, 0L);
                        d0.E = cv1Var;
                        cv1Var.presentFragment(d0);
                    } else if (i == 888) {
                        cv1Var.dumpCanvas();
                    } else if (i == 889) {
                        HashSet hashSet = o.d1;
                        e31.b0(cv1Var).t("No rich message copied", null).j();
                    }
                } else if (cv1Var.f != null && cv1Var.getParentActivity() != null) {
                    TLRPC.User user3 = cv1Var.f;
                    if (i == 33) {
                        z3 = true;
                    } else {
                        z3 = false;
                    }
                    TLRPC.UserFull userFull = cv1Var.s8;
                    if (userFull != null && userFull.video_calls_available) {
                        z4 = true;
                    } else {
                        z4 = false;
                    }
                    pnc.m(user3, z3, z4, cv1Var.getParentActivity(), cv1Var.getMessagesController().Y1(cv1Var.f.id), cv1Var.getAccountInstance());
                }
            } else if (cv1Var.getParentActivity() != null) {
                if (i == 15 && fd2.p0(cv1Var.e)) {
                    if (cv1Var.s4 != 0 && (X1 = cv1Var.getMessagesController().X1(Long.valueOf(cv1Var.s4))) != null) {
                        ij.q(cv1Var, -1, X1, cv1Var.e, true, new i01(this, X1, (byte) 17), cv1Var.getResourceProvider());
                        return;
                    }
                    return;
                }
                TLRPC.ChatFull chatFull2 = cv1Var.r8;
                if (chatFull2 != null && chatFull2.can_delete_channel) {
                    z = true;
                } else {
                    z = false;
                }
                if (i != 26) {
                    int i20 = 15;
                    if (i == 15) {
                        if (cv1Var.h != null || (((user = cv1Var.f) == null || cec.D(user) || cec.z(cv1Var.f)) && ((chatFull = cv1Var.r8) == null || !chatFull.can_delete_channel))) {
                            i20 = 15;
                        }
                    }
                    if (i == i20) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    TLRPC.Chat chat2 = cv1Var.e;
                    boolean z8 = z2;
                    TLRPC.User user4 = cv1Var.f;
                    if (cv1Var.h == null) {
                        z7 = false;
                    }
                    ij.r(cv1Var, z8, chat2, user4, z7, true, false, z, new vg(this, i, z));
                    return;
                }
                boolean z9 = z;
                ij.q(cv1Var, -1, cv1Var.f, cv1Var.e, z9, new pq1(this, z9), cv1Var.getResourceProvider());
            }
        }
    }
}
