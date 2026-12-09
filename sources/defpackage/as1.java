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
public final class as1 extends d6 {
    public final Context a;
    public final kw1 b;

    public as1(kw1 kw1Var, Context context) {
        this.b = kw1Var;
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
        iwb iwbVar;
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
        z8c z8cVar;
        kw1 kw1Var = this.b;
        SparseArray[] sparseArrayArr = kw1Var.q6;
        SparseArray[] sparseArrayArr2 = kw1Var.p6;
        SparseArray[] sparseArrayArr3 = kw1Var.o6;
        if (i != -2 && i != 75 && i != -1 && (z8cVar = kw1Var.n0) != null && z8cVar.y > 0.0f) {
            z8cVar.d();
        }
        boolean z7 = true;
        if (i == -1) {
            if (!kw1Var.Bd.f) {
                aVar = ((e) kw1Var).actionBar;
                if (aVar.C()) {
                    kw1Var.L5(false);
                    return;
                } else if (kw1Var.g4 == 5 && (kw1Var.M6.isEmpty() || kw1Var.s4 == 0)) {
                    kw1Var.uc();
                    return;
                } else if (kw1Var.g4 == 6 && kw1Var.a0.B()) {
                    kw1Var.Yb(new Runnable(this) {
                        public final as1 b;

                        {
                            this.b = this;
                        }

                        @Override
                        public final void run() {
                            byte b = r2;
                            as1 as1Var = this.b;
                            switch (b) {
                                case 0:
                                    as1Var.b.finishFragment();
                                    return;
                                default:
                                    kw1 kw1Var2 = as1Var.b;
                                    Intent intent = new Intent(kw1Var2.getParentActivity(), LaunchActivity.class);
                                    intent.setAction("android.intent.action.SEND");
                                    intent.setType("text/plain");
                                    intent.putExtra("android.intent.extra.TEXT", kw1Var2.e4.link);
                                    kw1Var2.startActivityForResult(intent, 500);
                                    return;
                            }
                        }
                    });
                    return;
                } else if (!kw1Var.j5(true, true)) {
                    kw1Var.finishFragment();
                    return;
                } else {
                    return;
                }
            }
            kw1Var.Ja();
        } else if (i == 59) {
            if (kw1Var.getUserConfig().e() == kw1Var.l6) {
                kw1Var.getMessagesController().c5(true);
                kw1Var.p1.e(false, true);
                return;
            }
            f7c f7cVar = kw1Var.getMessagesController().j4;
            f7cVar.getClass();
            TLRPC.TL_channels_toggleViewForumAsMessages tL_channels_toggleViewForumAsMessages = new TLRPC.TL_channels_toggleViewForumAsMessages();
            tL_channels_toggleViewForumAsMessages.channel_id = f7cVar.getMessagesController().h1(-kw1Var.l6);
            tL_channels_toggleViewForumAsMessages.enabled = false;
            f7cVar.getConnectionsManager().sendRequest(tL_channels_toggleViewForumAsMessages, new uu9(f7cVar, (byte) 16));
            f8c.M0(kw1Var);
        } else {
            String str = null;
            pa7 pa7Var = null;
            if (i == 10) {
                SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
                long j3 = 0;
                for (int i9 = 1; i9 >= 0; i9--) {
                    ArrayList arrayList = new ArrayList();
                    for (int i10 = 0; i10 < sparseArrayArr2[i9].size(); i10++) {
                        arrayList.add(Integer.valueOf(sparseArrayArr2[i9].keyAt(i10)));
                    }
                    if (kw1Var.h == null) {
                        Collections.sort(arrayList);
                    } else {
                        Collections.sort(arrayList, Collections.reverseOrder());
                    }
                    for (int i11 = 0; i11 < arrayList.size(); i11++) {
                        pa7 pa7Var2 = (pa7) sparseArrayArr2[i9].get(((Integer) arrayList.get(i11)).intValue());
                        if (spannableStringBuilder.length() != 0) {
                            spannableStringBuilder.append((CharSequence) "\n\n");
                        }
                        if (arrayList.size() != 1 && ((user2 = kw1Var.f) == null || !user2.self)) {
                            z6 = true;
                        } else {
                            z6 = false;
                        }
                        spannableStringBuilder.append((CharSequence) kw1.Y6(j3, pa7Var2, z6));
                        j3 = pa7Var2.a1();
                    }
                }
                if (spannableStringBuilder.length() != 0) {
                    bm.g(spannableStringBuilder);
                    kw1Var.i6();
                    kw1Var.N3.j(58, 0L, null);
                }
                kw1Var.L5(false);
            } else if (i == 12) {
                if (kw1Var.getParentActivity() != null) {
                    kw1Var.T5(null, null, false);
                }
            } else if (i == 11) {
                kw1Var.qa(true);
            } else if (i == 69) {
                kw1Var.Sb();
            } else if (i == 70) {
                TLRPC.Chat chat = kw1Var.e;
                if (chat != null) {
                    kw1Var.presentFragment(kw1.ga(-chat.linked_monoforum_id));
                }
            } else if (i == 72) {
                long j4 = kw1Var.l6;
                if (we2.p0(kw1Var.e)) {
                    i8 = ((e) kw1Var).currentAccount;
                    if (we2.A(i8, kw1Var.e, 24)) {
                        j4 = kw1Var.s4;
                        j2 = kw1Var.l6;
                        long j5 = j4;
                        i7 = ((e) kw1Var).currentAccount;
                        s5b.v(i7, false).h0(j5, j2, false, false);
                    }
                }
                j2 = 0;
                long j52 = j4;
                i7 = ((e) kw1Var).currentAccount;
                s5b.v(i7, false).h0(j52, j2, false, false);
            } else if (i == 71) {
                long j6 = kw1Var.l6;
                if (we2.p0(kw1Var.e)) {
                    i6 = ((e) kw1Var).currentAccount;
                    if (we2.A(i6, kw1Var.e, 24)) {
                        j6 = kw1Var.s4;
                        j = kw1Var.l6;
                        long j7 = j6;
                        i5 = ((e) kw1Var).currentAccount;
                        s5b.v(i5, false).z(j7, j, new ro1(this, j7, j, (byte) 1));
                    }
                }
                j = 0;
                long j72 = j6;
                i5 = ((e) kw1Var).currentAccount;
                s5b.v(i5, false).z(j72, j, new ro1(this, j72, j, (byte) 1));
            } else if (i == 28) {
                if (kw1Var.Vb == null) {
                    kw1Var.yc();
                } else {
                    kw1Var.J7();
                }
            } else if (i == 25) {
                ArrayList arrayList2 = new ArrayList();
                for (int i12 = 1; i12 >= 0; i12--) {
                    for (int i13 = 0; i13 < sparseArrayArr3[i12].size(); i13++) {
                        arrayList2.add((pa7) sparseArrayArr3[i12].valueAt(i13));
                    }
                    sparseArrayArr3[i12].clear();
                    sparseArrayArr2[i12].clear();
                    sparseArrayArr[i12].clear();
                }
                if (kw1Var.x6 > 0) {
                    z5 = true;
                } else {
                    z5 = false;
                }
                kw1Var.B7();
                kw1Var.id(0, true);
                kw1Var.Id(false);
                MediaController.i0(kw1Var.getParentActivity(), kw1Var.getAccountInstance(), arrayList2, new yr1((byte) 0, this, z5));
            } else if (i == 13) {
                if (kw1Var.getParentActivity() != null) {
                    kw1Var.showDialog(dk.S(kw1Var.getParentActivity(), kw1Var.h, kw1Var.Da).a);
                }
            } else if (i != 15 && i != 16 && i != 26) {
                if (i == 17) {
                    if (kw1Var.f != null && kw1Var.getParentActivity() != null) {
                        TextView textView = kw1Var.a2;
                        if (textView != null && textView.getTag() != null) {
                            kw1Var.Tb(((Integer) kw1Var.a2.getTag()).intValue(), null);
                            return;
                        }
                        Bundle bundle = new Bundle();
                        bundle.putLong("user_id", kw1Var.f.id);
                        bundle.putBoolean("addContact", true);
                        kw1Var.presentFragment(new iw2(bundle));
                    }
                } else if (i == 18) {
                    kw1Var.Ic(false);
                } else if (i == 24) {
                    try {
                        dy6 mediaDataController = kw1Var.getMediaDataController();
                        long j8 = kw1Var.f.id;
                        Pattern pattern = dy6.U1;
                        mediaDataController.z0(j8, 0, null);
                    } catch (Exception e) {
                        mf4.g(e, true);
                    }
                } else if (i == 29) {
                    if (we2.N(kw1Var.e)) {
                        tp0 tp0Var = new tp0(kw1Var.l6);
                        TL_stories.TL_premium_boostsStatus tL_premium_boostsStatus = kw1Var.S1;
                        tp0Var.U = tL_premium_boostsStatus;
                        if (tL_premium_boostsStatus != null) {
                            tp0Var.getMessagesController().G0().b(tp0Var.S, tp0Var.U, new kp0(tp0Var, (byte) 0));
                        }
                        kw1Var.presentFragment(tp0Var);
                        return;
                    }
                    kw1Var.getNotificationCenter().k(dv7.q3, Long.valueOf(kw1Var.l6));
                } else if (i == 21) {
                    int i14 = tj9.r1;
                    int currentAccount = kw1Var.getCurrentAccount();
                    Activity parentActivity = kw1Var.getParentActivity();
                    long a = kw1Var.a();
                    if (parentActivity != null) {
                        tj9.y0(currentAccount, parentActivity, a, false, false, new ArrayList(), null, null, new byte[0], null, null);
                    }
                } else if (i == 22) {
                    for (int i15 = 0; i15 < 2; i15++) {
                        for (int i16 = 0; i16 < sparseArrayArr[i15].size(); i16++) {
                            pa7 pa7Var3 = (pa7) sparseArrayArr[i15].valueAt(i16);
                            kw1Var.getMediaDataController().d(2, pa7Var3, pa7Var3.F0(), (int) (System.currentTimeMillis() / 1000), !kw1Var.r6);
                        }
                    }
                    kw1Var.L5(false);
                } else if (i == 23) {
                    for (int i17 = 1; i17 >= 0; i17--) {
                        if (pa7Var == null && sparseArrayArr3[i17].size() == 1) {
                            ArrayList arrayList3 = new ArrayList();
                            for (int i18 = 0; i18 < sparseArrayArr3[i17].size(); i18++) {
                                arrayList3.add(Integer.valueOf(sparseArrayArr3[i17].keyAt(i18)));
                            }
                            pa7Var = (pa7) kw1Var.G6[i17].get(((Integer) arrayList3.get(0)).intValue());
                        }
                        sparseArrayArr3[i17].clear();
                        sparseArrayArr2[i17].clear();
                        sparseArrayArr[i17].clear();
                    }
                    if (pa7Var != null && pa7Var.D4()) {
                        kw1Var.v5 = pa7Var;
                        kw1Var.Ta(109);
                    } else {
                        kw1Var.Dc(pa7Var, false);
                    }
                    kw1Var.B7();
                    kw1Var.id(0, true);
                    kw1Var.Id(false);
                } else if (i == 64) {
                    i3 = ((e) kw1Var).currentAccount;
                    h99 c = i99.f(i3).c(kw1Var.d7());
                    Activity parentActivity2 = kw1Var.getParentActivity();
                    i4 = ((e) kw1Var).currentAccount;
                    e99.h0(parentActivity2, i4, kw1Var.f4, c, kw1Var.getResourceProvider(), new y0(this, c, (byte) 25));
                } else if (i == 14) {
                    c8 c8Var = new c8(0, kw1Var.getResourceProvider(), this.a, true, true);
                    c8Var.k(kh6.M0(2131753938, null), 2131231501, null);
                    c8Var.setOnClickListener(new u81(this, (byte) 9));
                    t7 t7Var = kw1Var.j0;
                    r6 r6Var = kw1Var.g0;
                    r6Var.a();
                    t7Var.U(c8Var, r6Var.m);
                } else if (i == 30) {
                    kw1Var.getSendMessagesHelper().q0(ofa.b("/help", kw1Var.l6, null, null, null, false, null, null, null, true, 0, 0, null, false));
                } else if (i == 31) {
                    kw1Var.getSendMessagesHelper().q0(ofa.b("/settings", kw1Var.l6, null, null, null, false, null, null, null, true, 0, 0, null, false));
                } else if (i == 40) {
                    if (kw1Var.i8()) {
                        str = "";
                    }
                    kw1Var.Ba(str);
                } else if (i == 62) {
                    kw1Var.getMessagesController().l4.K(kw1Var.a(), false, true);
                    if (!kw1Var.getMessagesController().l4.L(kw1Var.a(), true)) {
                        kw1Var.Bd(true);
                    }
                } else if (i != 32 && i != 33) {
                    if (i == 27) {
                        kw1Var.ac();
                    } else if (i == 60) {
                        if (kw1Var.r4 != null) {
                            f7c f7cVar2 = kw1Var.getMessagesController().j4;
                            long j9 = kw1Var.e.id;
                            TLRPC.TL_forumTopic tL_forumTopic = kw1Var.r4;
                            int i19 = tL_forumTopic.id;
                            tL_forumTopic.closed = true;
                            f7cVar2.z(i19, j9, true);
                            kw1Var.Cd();
                            kw1Var.Qc(false);
                            kw1Var.Bd(true);
                        }
                    } else if (i == 61) {
                        f8c.M0(kw1Var);
                    } else if (i == 65) {
                        bm.g(kw1Var.e4.link);
                        m41.b0(LaunchActivity.Q()).k(false).j();
                    } else if (i == 66) {
                        Runnable runnable = new Runnable(this) {
                            public final as1 b;

                            {
                                this.b = this;
                            }

                            @Override
                            public final void run() {
                                byte b = r2;
                                as1 as1Var = this.b;
                                switch (b) {
                                    case 0:
                                        as1Var.b.finishFragment();
                                        return;
                                    default:
                                        kw1 kw1Var2 = as1Var.b;
                                        Intent intent = new Intent(kw1Var2.getParentActivity(), LaunchActivity.class);
                                        intent.setAction("android.intent.action.SEND");
                                        intent.setType("text/plain");
                                        intent.putExtra("android.intent.extra.TEXT", kw1Var2.e4.link);
                                        kw1Var2.startActivityForResult(intent, 500);
                                        return;
                                }
                            }
                        };
                        if (kw1Var.a0.B()) {
                            kw1Var.Yb(runnable);
                        } else {
                            runnable.run();
                        }
                    } else if (i == 67) {
                        Activity parentActivity3 = kw1Var.getParentActivity();
                        i2 = ((e) kw1Var).currentAccount;
                        TL_account.TL_businessChatLink tL_businessChatLink = kw1Var.e4;
                        iwbVar = ((e) kw1Var).resourceProvider;
                        w51.g0(parentActivity3, i2, tL_businessChatLink, iwbVar);
                    } else if (i == 68) {
                        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, kw1Var.getResourceProvider(), kw1Var.getParentActivity());
                        String M0 = kh6.M0(2131752681, null);
                        de deVar = alertDialog$Builder.a;
                        deVar.S = M0;
                        deVar.U = kh6.M0(2131752682, null);
                        alertDialog$Builder.j(kh6.M0(2131745987, null), new cf1(this, (byte) 8));
                        alertDialog$Builder.g(kh6.M0(2131752563, null), null);
                        kw1Var.showDialog(deVar);
                        TextView textView2 = (TextView) deVar.d(-1);
                        if (textView2 != null) {
                            lxb.X(textView2, nwb.q7, kw1Var.getResourceProvider());
                        }
                    } else if (i == 75) {
                        if (kw1Var.k8() && kw1Var.C6() != null) {
                            bm.w1(kw1Var.m1);
                            kw1Var.n0.requestLayout();
                            z8c z8cVar2 = kw1Var.n0;
                            z8cVar2.n();
                            z8cVar2.a(1.0f, 0.0f);
                        }
                    } else if (i == 73) {
                        l6c f0 = l6c.f0(-kw1Var.l6, 0L);
                        f0.E = kw1Var;
                        kw1Var.presentFragment(f0);
                    } else if (i == 888) {
                        kw1Var.dumpCanvas();
                    } else if (i == 889) {
                        HashSet hashSet = o.d1;
                        m41.b0(kw1Var).t("No rich message copied", null).j();
                    }
                } else if (kw1Var.f != null && kw1Var.getParentActivity() != null) {
                    TLRPC.User user3 = kw1Var.f;
                    if (i == 33) {
                        z3 = true;
                    } else {
                        z3 = false;
                    }
                    TLRPC.UserFull userFull = kw1Var.t8;
                    if (userFull != null && userFull.video_calls_available) {
                        z4 = true;
                    } else {
                        z4 = false;
                    }
                    ptc.m(user3, z3, z4, kw1Var.getParentActivity(), kw1Var.getMessagesController().Y1(kw1Var.f.id), kw1Var.getAccountInstance());
                }
            } else if (kw1Var.getParentActivity() != null) {
                if (i == 15 && we2.p0(kw1Var.e)) {
                    if (kw1Var.s4 != 0 && (X1 = kw1Var.getMessagesController().X1(Long.valueOf(kw1Var.s4))) != null) {
                        dk.q(kw1Var, -1, X1, kw1Var.e, true, new q11(this, X1, (byte) 17), kw1Var.getResourceProvider());
                        return;
                    }
                    return;
                }
                TLRPC.ChatFull chatFull2 = kw1Var.s8;
                if (chatFull2 != null && chatFull2.can_delete_channel) {
                    z = true;
                } else {
                    z = false;
                }
                if (i != 26 && (i != 15 || kw1Var.h != null || (((user = kw1Var.f) == null || bkc.D(user) || bkc.z(kw1Var.f)) && ((chatFull = kw1Var.s8) == null || !chatFull.can_delete_channel)))) {
                    if (i == 15) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    TLRPC.Chat chat2 = kw1Var.e;
                    boolean z8 = z2;
                    TLRPC.User user4 = kw1Var.f;
                    if (kw1Var.h == null) {
                        z7 = false;
                    }
                    dk.r(kw1Var, z8, chat2, user4, z7, true, false, z, new qh(this, i, z));
                    return;
                }
                boolean z9 = z;
                dk.q(kw1Var, -1, kw1Var.f, kw1Var.e, z9, new zr1(this, z9), kw1Var.getResourceProvider());
            }
        }
    }
}
