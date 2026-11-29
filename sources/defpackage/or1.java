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
public final class or1 extends d6 {
    public final Context a;
    public final zv1 b;

    public or1(zv1 zv1Var, Context context) {
        this.b = zv1Var;
        this.a = context;
    }

    @Override
    public final void b(int i) {
        boolean z;
        boolean z2;
        TLRPC.User user;
        TLRPC.ChatFull chatFull;
        TLRPC.User Y1;
        boolean z3;
        boolean z4;
        int i2;
        wqb wqbVar;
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
        o3c o3cVar;
        zv1 zv1Var = this.b;
        SparseArray[] sparseArrayArr = zv1Var.q6;
        SparseArray[] sparseArrayArr2 = zv1Var.p6;
        SparseArray[] sparseArrayArr3 = zv1Var.o6;
        if (i != -2 && i != 75 && i != -1 && (o3cVar = zv1Var.n0) != null && o3cVar.y > 0.0f) {
            o3cVar.d();
        }
        boolean z7 = true;
        if (i == -1) {
            if (!zv1Var.vd.f) {
                aVar = ((e) zv1Var).actionBar;
                if (aVar.z()) {
                    zv1Var.L5(false);
                    return;
                } else if (zv1Var.g4 == 5 && (zv1Var.M6.isEmpty() || zv1Var.s4 == 0)) {
                    zv1Var.uc();
                    return;
                } else if (zv1Var.g4 == 6 && zv1Var.a0.A()) {
                    zv1Var.Yb(new Runnable(this) {
                        public final or1 b;

                        {
                            this.b = this;
                        }

                        @Override
                        public final void run() {
                            byte b = r2;
                            or1 or1Var = this.b;
                            switch (b) {
                                case 0:
                                    or1Var.b.finishFragment();
                                    return;
                                default:
                                    zv1 zv1Var2 = or1Var.b;
                                    Intent intent = new Intent(zv1Var2.getParentActivity(), LaunchActivity.class);
                                    intent.setAction("android.intent.action.SEND");
                                    intent.setType("text/plain");
                                    intent.putExtra("android.intent.extra.TEXT", zv1Var2.e4.link);
                                    zv1Var2.startActivityForResult(intent, 500);
                                    return;
                            }
                        }
                    });
                    return;
                } else if (!zv1Var.j5(true, true)) {
                    zv1Var.finishFragment();
                    return;
                } else {
                    return;
                }
            }
            zv1Var.Ka();
        } else if (i == 59) {
            if (zv1Var.getUserConfig().e() == zv1Var.l6) {
                zv1Var.getMessagesController().c5(true);
                zv1Var.p1.e(false, true);
                return;
            }
            s1c s1cVar = zv1Var.getMessagesController().h4;
            s1cVar.getClass();
            TLRPC.TL_channels_toggleViewForumAsMessages tL_channels_toggleViewForumAsMessages = new TLRPC.TL_channels_toggleViewForumAsMessages();
            tL_channels_toggleViewForumAsMessages.channel_id = s1cVar.getMessagesController().i1(-zv1Var.l6);
            tL_channels_toggleViewForumAsMessages.enabled = false;
            s1cVar.getConnectionsManager().sendRequest(tL_channels_toggleViewForumAsMessages, new qs9(s1cVar, (byte) 15));
            u2c.M0(zv1Var);
        } else {
            String str = null;
            s67 s67Var = null;
            if (i == 10) {
                SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
                long j3 = 0;
                for (int i9 = 1; i9 >= 0; i9--) {
                    ArrayList arrayList = new ArrayList();
                    for (int i10 = 0; i10 < sparseArrayArr2[i9].size(); i10++) {
                        arrayList.add(Integer.valueOf(sparseArrayArr2[i9].keyAt(i10)));
                    }
                    if (zv1Var.h == null) {
                        Collections.sort(arrayList);
                    } else {
                        Collections.sort(arrayList, Collections.reverseOrder());
                    }
                    for (int i11 = 0; i11 < arrayList.size(); i11++) {
                        s67 s67Var2 = (s67) sparseArrayArr2[i9].get(((Integer) arrayList.get(i11)).intValue());
                        if (spannableStringBuilder.length() != 0) {
                            spannableStringBuilder.append((CharSequence) "\n\n");
                        }
                        if (arrayList.size() != 1 && ((user2 = zv1Var.f) == null || !user2.self)) {
                            z6 = true;
                        } else {
                            z6 = false;
                        }
                        spannableStringBuilder.append((CharSequence) zv1.Y6(j3, s67Var2, z6));
                        j3 = s67Var2.Z0();
                    }
                }
                if (spannableStringBuilder.length() != 0) {
                    hm.g(spannableStringBuilder);
                    zv1Var.i6();
                    zv1Var.N3.j(58, 0L, null);
                }
                zv1Var.L5(false);
            } else if (i == 12) {
                if (zv1Var.getParentActivity() != null) {
                    zv1Var.T5(null, null, false);
                }
            } else if (i == 11) {
                zv1Var.ra(true);
            } else if (i == 69) {
                zv1Var.Rb();
            } else if (i == 70) {
                TLRPC.Chat chat = zv1Var.e;
                if (chat != null) {
                    zv1Var.presentFragment(zv1.ha(-chat.linked_monoforum_id));
                }
            } else if (i == 72) {
                long j4 = zv1Var.l6;
                if (de2.p0(zv1Var.e)) {
                    i8 = ((e) zv1Var).currentAccount;
                    if (de2.A(i8, zv1Var.e, 24)) {
                        j4 = zv1Var.s4;
                        j2 = zv1Var.l6;
                        long j5 = j4;
                        i7 = ((e) zv1Var).currentAccount;
                        e0b.v(i7, false).h0(j5, j2, false, false);
                    }
                }
                j2 = 0;
                long j52 = j4;
                i7 = ((e) zv1Var).currentAccount;
                e0b.v(i7, false).h0(j52, j2, false, false);
            } else if (i == 71) {
                long j6 = zv1Var.l6;
                if (de2.p0(zv1Var.e)) {
                    i6 = ((e) zv1Var).currentAccount;
                    if (de2.A(i6, zv1Var.e, 24)) {
                        j6 = zv1Var.s4;
                        j = zv1Var.l6;
                        long j7 = j6;
                        i5 = ((e) zv1Var).currentAccount;
                        e0b.v(i5, false).z(j7, j, new sn1(this, j7, j, (byte) 1));
                    }
                }
                j = 0;
                long j72 = j6;
                i5 = ((e) zv1Var).currentAccount;
                e0b.v(i5, false).z(j72, j, new sn1(this, j72, j, (byte) 1));
            } else if (i == 28) {
                if (zv1Var.Nb == null) {
                    zv1Var.yc();
                } else {
                    zv1Var.K7();
                }
            } else if (i == 25) {
                ArrayList arrayList2 = new ArrayList();
                for (int i12 = 1; i12 >= 0; i12--) {
                    for (int i13 = 0; i13 < sparseArrayArr3[i12].size(); i13++) {
                        arrayList2.add((s67) sparseArrayArr3[i12].valueAt(i13));
                    }
                    sparseArrayArr3[i12].clear();
                    sparseArrayArr2[i12].clear();
                    sparseArrayArr[i12].clear();
                }
                if (zv1Var.x6 > 0) {
                    z5 = true;
                } else {
                    z5 = false;
                }
                zv1Var.C7();
                zv1Var.hd(0, true);
                zv1Var.Hd(false);
                MediaController.i0(zv1Var.getParentActivity(), zv1Var.getAccountInstance(), arrayList2, new mr1((byte) 0, this, z5));
            } else if (i == 13) {
                if (zv1Var.getParentActivity() != null) {
                    zv1Var.showDialog(jk.S(zv1Var.getParentActivity(), zv1Var.h, zv1Var.Ca).a);
                }
            } else if (i != 15 && i != 16 && i != 26) {
                if (i == 17) {
                    if (zv1Var.f != null && zv1Var.getParentActivity() != null) {
                        TextView textView = zv1Var.a2;
                        if (textView != null && textView.getTag() != null) {
                            zv1Var.Sb(((Integer) zv1Var.a2.getTag()).intValue(), null);
                            return;
                        }
                        Bundle bundle = new Bundle();
                        bundle.putLong("user_id", zv1Var.f.id);
                        bundle.putBoolean("addContact", true);
                        zv1Var.presentFragment(new hv2(bundle));
                    }
                } else if (i == 18) {
                    zv1Var.Ic(false);
                } else if (i == 24) {
                    try {
                        iu6 mediaDataController = zv1Var.getMediaDataController();
                        long j8 = zv1Var.f.id;
                        Pattern pattern = iu6.U1;
                        mediaDataController.z0(j8, 0, null);
                    } catch (Exception e) {
                        fd4.g(e, true);
                    }
                } else if (i == 29) {
                    if (de2.N(zv1Var.e)) {
                        lp0 lp0Var = new lp0(zv1Var.l6);
                        TL_stories.TL_premium_boostsStatus tL_premium_boostsStatus = zv1Var.S1;
                        lp0Var.U = tL_premium_boostsStatus;
                        if (tL_premium_boostsStatus != null) {
                            lp0Var.getMessagesController().H0().b(lp0Var.S, lp0Var.U, new cp0(lp0Var, (byte) 0));
                        }
                        zv1Var.presentFragment(lp0Var);
                        return;
                    }
                    zv1Var.getNotificationCenter().k(op7.o3, Long.valueOf(zv1Var.l6));
                } else if (i == 21) {
                    int i14 = he9.v1;
                    int currentAccount = zv1Var.getCurrentAccount();
                    Activity parentActivity = zv1Var.getParentActivity();
                    long a = zv1Var.a();
                    if (parentActivity != null) {
                        he9.E0(currentAccount, parentActivity, a, false, false, new ArrayList(), null, null, new byte[0], null, null);
                    }
                } else if (i == 22) {
                    for (int i15 = 0; i15 < 2; i15++) {
                        for (int i16 = 0; i16 < sparseArrayArr[i15].size(); i16++) {
                            s67 s67Var3 = (s67) sparseArrayArr[i15].valueAt(i16);
                            zv1Var.getMediaDataController().d(2, s67Var3, s67Var3.F0(), (int) (System.currentTimeMillis() / 1000), !zv1Var.r6);
                        }
                    }
                    zv1Var.L5(false);
                } else if (i == 23) {
                    for (int i17 = 1; i17 >= 0; i17--) {
                        if (s67Var == null && sparseArrayArr3[i17].size() == 1) {
                            ArrayList arrayList3 = new ArrayList();
                            for (int i18 = 0; i18 < sparseArrayArr3[i17].size(); i18++) {
                                arrayList3.add(Integer.valueOf(sparseArrayArr3[i17].keyAt(i18)));
                            }
                            s67Var = (s67) zv1Var.G6[i17].get(((Integer) arrayList3.get(0)).intValue());
                        }
                        sparseArrayArr3[i17].clear();
                        sparseArrayArr2[i17].clear();
                        sparseArrayArr[i17].clear();
                    }
                    if (s67Var != null && s67Var.C4()) {
                        zv1Var.v5 = s67Var;
                        zv1Var.Ua(109);
                    } else {
                        zv1Var.Dc(s67Var, false);
                    }
                    zv1Var.C7();
                    zv1Var.hd(0, true);
                    zv1Var.Hd(false);
                } else if (i == 64) {
                    i3 = ((e) zv1Var).currentAccount;
                    p39 c = q39.f(i3).c(zv1Var.e7());
                    Activity parentActivity2 = zv1Var.getParentActivity();
                    i4 = ((e) zv1Var).currentAccount;
                    m39.h0(parentActivity2, i4, zv1Var.f4, c, zv1Var.getResourceProvider(), new y0(this, c, (byte) 25));
                } else if (i == 14) {
                    a8 a8Var = new a8(0, zv1Var.getResourceProvider(), this.a, true, true);
                    a8Var.j(nd6.M0(2131753914, null), 2131231499, null);
                    a8Var.setOnClickListener(new l81(this, (byte) 9));
                    r7 r7Var = zv1Var.j0;
                    q6 q6Var = zv1Var.g0;
                    q6Var.a();
                    r7Var.U(a8Var, q6Var.m);
                } else if (i == 30) {
                    zv1Var.getSendMessagesHelper().q0(haa.b("/help", zv1Var.l6, null, null, null, false, null, null, null, true, 0, 0, null, false));
                } else if (i == 31) {
                    zv1Var.getSendMessagesHelper().q0(haa.b("/settings", zv1Var.l6, null, null, null, false, null, null, null, true, 0, 0, null, false));
                } else if (i == 40) {
                    if (zv1Var.j8()) {
                        str = "";
                    }
                    zv1Var.Ca(str);
                } else if (i == 62) {
                    zv1Var.getMessagesController().j4.J(zv1Var.a(), false, true);
                    if (!zv1Var.getMessagesController().j4.K(zv1Var.a(), true)) {
                        zv1Var.Ad(true);
                    }
                } else if (i != 32 && i != 33) {
                    if (i == 27) {
                        zv1Var.ac();
                    } else if (i == 60) {
                        if (zv1Var.r4 != null) {
                            s1c s1cVar2 = zv1Var.getMessagesController().h4;
                            long j9 = zv1Var.e.id;
                            TLRPC.TL_forumTopic tL_forumTopic = zv1Var.r4;
                            int i19 = tL_forumTopic.id;
                            tL_forumTopic.closed = true;
                            s1cVar2.z(i19, j9, true);
                            zv1Var.Bd();
                            zv1Var.Qc(false);
                            zv1Var.Ad(true);
                        }
                    } else if (i == 61) {
                        u2c.M0(zv1Var);
                    } else if (i == 65) {
                        hm.g(zv1Var.e4.link);
                        d41.b0(LaunchActivity.Q()).k(false).j();
                    } else if (i == 66) {
                        Runnable runnable = new Runnable(this) {
                            public final or1 b;

                            {
                                this.b = this;
                            }

                            @Override
                            public final void run() {
                                byte b = r2;
                                or1 or1Var = this.b;
                                switch (b) {
                                    case 0:
                                        or1Var.b.finishFragment();
                                        return;
                                    default:
                                        zv1 zv1Var2 = or1Var.b;
                                        Intent intent = new Intent(zv1Var2.getParentActivity(), LaunchActivity.class);
                                        intent.setAction("android.intent.action.SEND");
                                        intent.setType("text/plain");
                                        intent.putExtra("android.intent.extra.TEXT", zv1Var2.e4.link);
                                        zv1Var2.startActivityForResult(intent, 500);
                                        return;
                                }
                            }
                        };
                        if (zv1Var.a0.A()) {
                            zv1Var.Yb(runnable);
                        } else {
                            runnable.run();
                        }
                    } else if (i == 67) {
                        Activity parentActivity3 = zv1Var.getParentActivity();
                        i2 = ((e) zv1Var).currentAccount;
                        TL_account.TL_businessChatLink tL_businessChatLink = zv1Var.e4;
                        wqbVar = ((e) zv1Var).resourceProvider;
                        n51.g0(parentActivity3, i2, tL_businessChatLink, wqbVar);
                    } else if (i == 68) {
                        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, zv1Var.getResourceProvider(), zv1Var.getParentActivity());
                        String M0 = nd6.M0(2131752656, null);
                        ie ieVar = alertDialog$Builder.a;
                        ieVar.S = M0;
                        ieVar.U = nd6.M0(2131752657, null);
                        alertDialog$Builder.j(nd6.M0(2131746016, null), new yc1(this, (byte) 10));
                        alertDialog$Builder.g(nd6.M0(2131752538, null), null);
                        zv1Var.showDialog(ieVar);
                        TextView textView2 = (TextView) ieVar.c(-1);
                        if (textView2 != null) {
                            asb.X(textView2, brb.q7, zv1Var.getResourceProvider());
                        }
                    } else if (i == 75) {
                        if (zv1Var.l8() && zv1Var.C6() != null) {
                            hm.t1(zv1Var.m1);
                            zv1Var.n0.requestLayout();
                            o3c o3cVar2 = zv1Var.n0;
                            o3cVar2.n();
                            o3cVar2.a(1.0f, 0.0f);
                        }
                    } else if (i == 73) {
                        y0c f0 = y0c.f0(-zv1Var.l6, 0L);
                        f0.E = zv1Var;
                        zv1Var.presentFragment(f0);
                    } else if (i == 888) {
                        zv1Var.dumpCanvas();
                    } else if (i == 889) {
                        HashSet hashSet = o.d1;
                        d41.b0(zv1Var).t("No rich message copied", null).j();
                    }
                } else if (zv1Var.f != null && zv1Var.getParentActivity() != null) {
                    TLRPC.User user3 = zv1Var.f;
                    if (i == 33) {
                        z3 = true;
                    } else {
                        z3 = false;
                    }
                    TLRPC.UserFull userFull = zv1Var.s8;
                    if (userFull != null && userFull.video_calls_available) {
                        z4 = true;
                    } else {
                        z4 = false;
                    }
                    aoc.m(user3, z3, z4, zv1Var.getParentActivity(), zv1Var.getMessagesController().Z1(zv1Var.f.id), zv1Var.getAccountInstance());
                }
            } else if (zv1Var.getParentActivity() != null) {
                if (i == 15 && de2.p0(zv1Var.e)) {
                    if (zv1Var.s4 != 0 && (Y1 = zv1Var.getMessagesController().Y1(Long.valueOf(zv1Var.s4))) != null) {
                        jk.q(zv1Var, -1, Y1, zv1Var.e, true, new h11(this, Y1, (byte) 17), zv1Var.getResourceProvider());
                        return;
                    }
                    return;
                }
                TLRPC.ChatFull chatFull2 = zv1Var.r8;
                if (chatFull2 != null && chatFull2.can_delete_channel) {
                    z = true;
                } else {
                    z = false;
                }
                if (i != 26) {
                    int i20 = 15;
                    if (i == 15) {
                        if (zv1Var.h != null || (((user = zv1Var.f) == null || nec.D(user) || nec.z(zv1Var.f)) && ((chatFull = zv1Var.r8) == null || !chatFull.can_delete_channel))) {
                            i20 = 15;
                        }
                    }
                    if (i == i20) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    TLRPC.Chat chat2 = zv1Var.e;
                    boolean z8 = z2;
                    TLRPC.User user4 = zv1Var.f;
                    if (zv1Var.h == null) {
                        z7 = false;
                    }
                    jk.r(zv1Var, z8, chat2, user4, z7, true, false, z, new wh(this, i, z));
                    return;
                }
                boolean z9 = z;
                jk.q(zv1Var, -1, zv1Var.f, zv1Var.e, z9, new nr1(this, z9), zv1Var.getResourceProvider());
            }
        }
    }
}
