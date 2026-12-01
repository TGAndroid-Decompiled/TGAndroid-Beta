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
public final class cr1 extends d6 {
    public final Context a;
    public final ov1 b;

    public cr1(ov1 ov1Var, Context context) {
        this.b = ov1Var;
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
        atb atbVar;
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
        s5c s5cVar;
        ov1 ov1Var = this.b;
        SparseArray[] sparseArrayArr = ov1Var.q6;
        SparseArray[] sparseArrayArr2 = ov1Var.p6;
        SparseArray[] sparseArrayArr3 = ov1Var.o6;
        if (i != -2 && i != 75 && i != -1 && (s5cVar = ov1Var.n0) != null && s5cVar.y > 0.0f) {
            s5cVar.d();
        }
        boolean z7 = true;
        if (i == -1) {
            if (!ov1Var.wd.f) {
                aVar = ((e) ov1Var).actionBar;
                if (aVar.C()) {
                    ov1Var.L5(false);
                    return;
                } else if (ov1Var.g4 == 5 && (ov1Var.M6.isEmpty() || ov1Var.s4 == 0)) {
                    ov1Var.sc();
                    return;
                } else if (ov1Var.g4 == 6 && ov1Var.a0.B()) {
                    ov1Var.Xb(new Runnable(this) {
                        public final cr1 b;

                        {
                            this.b = this;
                        }

                        @Override
                        public final void run() {
                            byte b = r2;
                            cr1 cr1Var = this.b;
                            switch (b) {
                                case 0:
                                    cr1Var.b.finishFragment();
                                    return;
                                default:
                                    ov1 ov1Var2 = cr1Var.b;
                                    Intent intent = new Intent(ov1Var2.getParentActivity(), LaunchActivity.class);
                                    intent.setAction("android.intent.action.SEND");
                                    intent.setType("text/plain");
                                    intent.putExtra("android.intent.extra.TEXT", ov1Var2.e4.link);
                                    ov1Var2.startActivityForResult(intent, 500);
                                    return;
                            }
                        }
                    });
                    return;
                } else if (!ov1Var.j5(true, true)) {
                    ov1Var.finishFragment();
                    return;
                } else {
                    return;
                }
            }
            ov1Var.Ja();
        } else if (i == 59) {
            if (ov1Var.getUserConfig().e() == ov1Var.l6) {
                ov1Var.getMessagesController().b5(true);
                ov1Var.p1.e(false, true);
                return;
            }
            x3c x3cVar = ov1Var.getMessagesController().h4;
            x3cVar.getClass();
            TLRPC.TL_channels_toggleViewForumAsMessages tL_channels_toggleViewForumAsMessages = new TLRPC.TL_channels_toggleViewForumAsMessages();
            tL_channels_toggleViewForumAsMessages.channel_id = x3cVar.getMessagesController().h1(-ov1Var.l6);
            tL_channels_toggleViewForumAsMessages.enabled = false;
            x3cVar.getConnectionsManager().sendRequest(tL_channels_toggleViewForumAsMessages, new su9(x3cVar, (byte) 15));
            y4c.M0(ov1Var);
        } else {
            String str = null;
            z77 z77Var = null;
            if (i == 10) {
                SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
                long j3 = 0;
                for (int i9 = 1; i9 >= 0; i9--) {
                    ArrayList arrayList = new ArrayList();
                    for (int i10 = 0; i10 < sparseArrayArr2[i9].size(); i10++) {
                        arrayList.add(Integer.valueOf(sparseArrayArr2[i9].keyAt(i10)));
                    }
                    if (ov1Var.h == null) {
                        Collections.sort(arrayList);
                    } else {
                        Collections.sort(arrayList, Collections.reverseOrder());
                    }
                    for (int i11 = 0; i11 < arrayList.size(); i11++) {
                        z77 z77Var2 = (z77) sparseArrayArr2[i9].get(((Integer) arrayList.get(i11)).intValue());
                        if (spannableStringBuilder.length() != 0) {
                            spannableStringBuilder.append((CharSequence) "\n\n");
                        }
                        if (arrayList.size() != 1 && ((user2 = ov1Var.f) == null || !user2.self)) {
                            z6 = true;
                        } else {
                            z6 = false;
                        }
                        spannableStringBuilder.append((CharSequence) ov1.Y6(j3, z77Var2, z6));
                        j3 = z77Var2.Z0();
                    }
                }
                if (spannableStringBuilder.length() != 0) {
                    gl.g(spannableStringBuilder);
                    ov1Var.i6();
                    ov1Var.N3.j(58, 0L, null);
                }
                ov1Var.L5(false);
            } else if (i == 12) {
                if (ov1Var.getParentActivity() != null) {
                    ov1Var.T5(null, null, false);
                }
            } else if (i == 11) {
                ov1Var.qa(true);
            } else if (i == 69) {
                ov1Var.Rb();
            } else if (i == 70) {
                TLRPC.Chat chat = ov1Var.e;
                if (chat != null) {
                    ov1Var.presentFragment(ov1.ga(-chat.linked_monoforum_id));
                }
            } else if (i == 72) {
                long j4 = ov1Var.l6;
                if (ae2.p0(ov1Var.e)) {
                    i8 = ((e) ov1Var).currentAccount;
                    if (ae2.A(i8, ov1Var.e, 24)) {
                        j4 = ov1Var.s4;
                        j2 = ov1Var.l6;
                        long j5 = j4;
                        i7 = ((e) ov1Var).currentAccount;
                        j2b.v(i7, false).h0(j5, j2, false, false);
                    }
                }
                j2 = 0;
                long j52 = j4;
                i7 = ((e) ov1Var).currentAccount;
                j2b.v(i7, false).h0(j52, j2, false, false);
            } else if (i == 71) {
                long j6 = ov1Var.l6;
                if (ae2.p0(ov1Var.e)) {
                    i6 = ((e) ov1Var).currentAccount;
                    if (ae2.A(i6, ov1Var.e, 24)) {
                        j6 = ov1Var.s4;
                        j = ov1Var.l6;
                        long j7 = j6;
                        i5 = ((e) ov1Var).currentAccount;
                        j2b.v(i5, false).z(j7, j, new gn1(this, j7, j, (byte) 1));
                    }
                }
                j = 0;
                long j72 = j6;
                i5 = ((e) ov1Var).currentAccount;
                j2b.v(i5, false).z(j72, j, new gn1(this, j72, j, (byte) 1));
            } else if (i == 28) {
                if (ov1Var.Qb == null) {
                    ov1Var.wc();
                } else {
                    ov1Var.J7();
                }
            } else if (i == 25) {
                ArrayList arrayList2 = new ArrayList();
                for (int i12 = 1; i12 >= 0; i12--) {
                    for (int i13 = 0; i13 < sparseArrayArr3[i12].size(); i13++) {
                        arrayList2.add((z77) sparseArrayArr3[i12].valueAt(i13));
                    }
                    sparseArrayArr3[i12].clear();
                    sparseArrayArr2[i12].clear();
                    sparseArrayArr[i12].clear();
                }
                if (ov1Var.x6 > 0) {
                    z5 = true;
                } else {
                    z5 = false;
                }
                ov1Var.B7();
                ov1Var.fd(0, true);
                ov1Var.Fd(false);
                MediaController.i0(ov1Var.getParentActivity(), ov1Var.getAccountInstance(), arrayList2, new ar1((byte) 0, this, z5));
            } else if (i == 13) {
                if (ov1Var.getParentActivity() != null) {
                    ov1Var.showDialog(ij.S(ov1Var.getParentActivity(), ov1Var.h, ov1Var.Da).a);
                }
            } else if (i != 15 && i != 16 && i != 26) {
                if (i == 17) {
                    if (ov1Var.f != null && ov1Var.getParentActivity() != null) {
                        TextView textView = ov1Var.a2;
                        if (textView != null && textView.getTag() != null) {
                            ov1Var.Sb(((Integer) ov1Var.a2.getTag()).intValue(), null);
                            return;
                        }
                        Bundle bundle = new Bundle();
                        bundle.putLong("user_id", ov1Var.f.id);
                        bundle.putBoolean("addContact", true);
                        ov1Var.presentFragment(new fv2(bundle));
                    }
                } else if (i == 18) {
                    ov1Var.Gc(false);
                } else if (i == 24) {
                    try {
                        nv6 mediaDataController = ov1Var.getMediaDataController();
                        long j8 = ov1Var.f.id;
                        Pattern pattern = nv6.U1;
                        mediaDataController.z0(j8, 0, null);
                    } catch (Exception e) {
                        zd4.g(e, true);
                    }
                } else if (i == 29) {
                    if (ae2.N(ov1Var.e)) {
                        wo0 wo0Var = new wo0(ov1Var.l6);
                        TL_stories.TL_premium_boostsStatus tL_premium_boostsStatus = ov1Var.S1;
                        wo0Var.U = tL_premium_boostsStatus;
                        if (tL_premium_boostsStatus != null) {
                            wo0Var.getMessagesController().G0().b(wo0Var.S, wo0Var.U, new no0(wo0Var, (byte) 0));
                        }
                        ov1Var.presentFragment(wo0Var);
                        return;
                    }
                    ov1Var.getNotificationCenter().k(or7.o3, Long.valueOf(ov1Var.l6));
                } else if (i == 21) {
                    int i14 = ig9.r1;
                    int currentAccount = ov1Var.getCurrentAccount();
                    Activity parentActivity = ov1Var.getParentActivity();
                    long a = ov1Var.a();
                    if (parentActivity != null) {
                        ig9.y0(currentAccount, parentActivity, a, false, false, new ArrayList(), null, null, new byte[0], null, null);
                    }
                } else if (i == 22) {
                    for (int i15 = 0; i15 < 2; i15++) {
                        for (int i16 = 0; i16 < sparseArrayArr[i15].size(); i16++) {
                            z77 z77Var3 = (z77) sparseArrayArr[i15].valueAt(i16);
                            ov1Var.getMediaDataController().d(2, z77Var3, z77Var3.F0(), (int) (System.currentTimeMillis() / 1000), !ov1Var.r6);
                        }
                    }
                    ov1Var.L5(false);
                } else if (i == 23) {
                    for (int i17 = 1; i17 >= 0; i17--) {
                        if (z77Var == null && sparseArrayArr3[i17].size() == 1) {
                            ArrayList arrayList3 = new ArrayList();
                            for (int i18 = 0; i18 < sparseArrayArr3[i17].size(); i18++) {
                                arrayList3.add(Integer.valueOf(sparseArrayArr3[i17].keyAt(i18)));
                            }
                            z77Var = (z77) ov1Var.G6[i17].get(((Integer) arrayList3.get(0)).intValue());
                        }
                        sparseArrayArr3[i17].clear();
                        sparseArrayArr2[i17].clear();
                        sparseArrayArr[i17].clear();
                    }
                    if (z77Var != null && z77Var.C4()) {
                        ov1Var.v5 = z77Var;
                        ov1Var.Ta(109);
                    } else {
                        ov1Var.Bc(z77Var, false);
                    }
                    ov1Var.B7();
                    ov1Var.fd(0, true);
                    ov1Var.Fd(false);
                } else if (i == 64) {
                    i3 = ((e) ov1Var).currentAccount;
                    s59 c = t59.f(i3).c(ov1Var.d7());
                    Activity parentActivity2 = ov1Var.getParentActivity();
                    i4 = ((e) ov1Var).currentAccount;
                    p59.h0(parentActivity2, i4, ov1Var.f4, c, ov1Var.getResourceProvider(), new y0(this, c, (byte) 24));
                } else if (i == 14) {
                    a8 a8Var = new a8(0, ov1Var.getResourceProvider(), this.a, true, true);
                    a8Var.j(ue6.M0(2131753938, null), 2131231501, null);
                    a8Var.setOnClickListener(new f91(this, (byte) 8));
                    r7 r7Var = ov1Var.j0;
                    q6 q6Var = ov1Var.g0;
                    q6Var.a();
                    r7Var.U(a8Var, q6Var.m);
                } else if (i == 30) {
                    ov1Var.getSendMessagesHelper().q0(mca.b("/help", ov1Var.l6, null, null, null, false, null, null, null, true, 0, 0, null, false));
                } else if (i == 31) {
                    ov1Var.getSendMessagesHelper().q0(mca.b("/settings", ov1Var.l6, null, null, null, false, null, null, null, true, 0, 0, null, false));
                } else if (i == 40) {
                    if (ov1Var.i8()) {
                        str = "";
                    }
                    ov1Var.Ba(str);
                } else if (i == 62) {
                    ov1Var.getMessagesController().j4.J(ov1Var.a(), false, true);
                    if (!ov1Var.getMessagesController().j4.K(ov1Var.a(), true)) {
                        ov1Var.yd(true);
                    }
                } else if (i != 32 && i != 33) {
                    if (i == 27) {
                        ov1Var.Zb();
                    } else if (i == 60) {
                        if (ov1Var.r4 != null) {
                            x3c x3cVar2 = ov1Var.getMessagesController().h4;
                            long j9 = ov1Var.e.id;
                            TLRPC.TL_forumTopic tL_forumTopic = ov1Var.r4;
                            int i19 = tL_forumTopic.id;
                            tL_forumTopic.closed = true;
                            x3cVar2.z(i19, j9, true);
                            ov1Var.zd();
                            ov1Var.Oc(false);
                            ov1Var.yd(true);
                        }
                    } else if (i == 61) {
                        y4c.M0(ov1Var);
                    } else if (i == 65) {
                        gl.g(ov1Var.e4.link);
                        p31.b0(LaunchActivity.Q()).k(false).j();
                    } else if (i == 66) {
                        Runnable runnable = new Runnable(this) {
                            public final cr1 b;

                            {
                                this.b = this;
                            }

                            @Override
                            public final void run() {
                                byte b = r2;
                                cr1 cr1Var = this.b;
                                switch (b) {
                                    case 0:
                                        cr1Var.b.finishFragment();
                                        return;
                                    default:
                                        ov1 ov1Var2 = cr1Var.b;
                                        Intent intent = new Intent(ov1Var2.getParentActivity(), LaunchActivity.class);
                                        intent.setAction("android.intent.action.SEND");
                                        intent.setType("text/plain");
                                        intent.putExtra("android.intent.extra.TEXT", ov1Var2.e4.link);
                                        ov1Var2.startActivityForResult(intent, 500);
                                        return;
                                }
                            }
                        };
                        if (ov1Var.a0.B()) {
                            ov1Var.Xb(runnable);
                        } else {
                            runnable.run();
                        }
                    } else if (i == 67) {
                        Activity parentActivity3 = ov1Var.getParentActivity();
                        i2 = ((e) ov1Var).currentAccount;
                        TL_account.TL_businessChatLink tL_businessChatLink = ov1Var.e4;
                        atbVar = ((e) ov1Var).resourceProvider;
                        z41.g0(parentActivity3, i2, tL_businessChatLink, atbVar);
                    } else if (i == 68) {
                        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, ov1Var.getResourceProvider(), ov1Var.getParentActivity());
                        String M0 = ue6.M0(2131752680, null);
                        hd hdVar = alertDialog$Builder.a;
                        hdVar.S = M0;
                        hdVar.U = ue6.M0(2131752681, null);
                        alertDialog$Builder.j(ue6.M0(2131746038, null), new fe1(this, (byte) 8));
                        alertDialog$Builder.g(ue6.M0(2131752562, null), null);
                        ov1Var.showDialog(hdVar);
                        TextView textView2 = (TextView) hdVar.c(-1);
                        if (textView2 != null) {
                            cub.X(textView2, etb.q7, ov1Var.getResourceProvider());
                        }
                    } else if (i == 75) {
                        if (ov1Var.k8() && ov1Var.C6() != null) {
                            gl.u1(ov1Var.m1);
                            ov1Var.n0.requestLayout();
                            s5c s5cVar2 = ov1Var.n0;
                            s5cVar2.n();
                            s5cVar2.a(1.0f, 0.0f);
                        }
                    } else if (i == 73) {
                        d3c f0 = d3c.f0(-ov1Var.l6, 0L);
                        f0.E = ov1Var;
                        ov1Var.presentFragment(f0);
                    } else if (i == 888) {
                        ov1Var.dumpCanvas();
                    } else if (i == 889) {
                        HashSet hashSet = o.d1;
                        p31.b0(ov1Var).t("No rich message copied", null).j();
                    }
                } else if (ov1Var.f != null && ov1Var.getParentActivity() != null) {
                    TLRPC.User user3 = ov1Var.f;
                    if (i == 33) {
                        z3 = true;
                    } else {
                        z3 = false;
                    }
                    TLRPC.UserFull userFull = ov1Var.t8;
                    if (userFull != null && userFull.video_calls_available) {
                        z4 = true;
                    } else {
                        z4 = false;
                    }
                    gqc.m(user3, z3, z4, ov1Var.getParentActivity(), ov1Var.getMessagesController().Y1(ov1Var.f.id), ov1Var.getAccountInstance());
                }
            } else if (ov1Var.getParentActivity() != null) {
                if (i == 15 && ae2.p0(ov1Var.e)) {
                    if (ov1Var.s4 != 0 && (X1 = ov1Var.getMessagesController().X1(Long.valueOf(ov1Var.s4))) != null) {
                        ij.q(ov1Var, -1, X1, ov1Var.e, true, new t01(this, X1, (byte) 17), ov1Var.getResourceProvider());
                        return;
                    }
                    return;
                }
                TLRPC.ChatFull chatFull2 = ov1Var.s8;
                if (chatFull2 != null && chatFull2.can_delete_channel) {
                    z = true;
                } else {
                    z = false;
                }
                if (i != 26) {
                    int i20 = 15;
                    if (i == 15) {
                        if (ov1Var.h != null || (((user = ov1Var.f) == null || rgc.D(user) || rgc.z(ov1Var.f)) && ((chatFull = ov1Var.s8) == null || !chatFull.can_delete_channel))) {
                            i20 = 15;
                        }
                    }
                    if (i == i20) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    TLRPC.Chat chat2 = ov1Var.e;
                    boolean z8 = z2;
                    TLRPC.User user4 = ov1Var.f;
                    if (ov1Var.h == null) {
                        z7 = false;
                    }
                    ij.r(ov1Var, z8, chat2, user4, z7, true, false, z, new vg(this, i, z));
                    return;
                }
                boolean z9 = z;
                ij.q(ov1Var, -1, ov1Var.f, ov1Var.e, z9, new br1(this, z9), ov1Var.getResourceProvider());
            }
        }
    }
}
