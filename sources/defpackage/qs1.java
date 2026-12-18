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
public final class qs1 extends d6 {
    public final Context a;
    public final zw1 b;

    public qs1(zw1 zw1Var, Context context) {
        this.b = zw1Var;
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
        f6c f6cVar;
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
        fjc fjcVar;
        zw1 zw1Var = this.b;
        SparseArray[] sparseArrayArr = zw1Var.t6;
        SparseArray[] sparseArrayArr2 = zw1Var.s6;
        SparseArray[] sparseArrayArr3 = zw1Var.r6;
        if (i != -2 && i != 75 && i != -1 && (fjcVar = zw1Var.q0) != null && fjcVar.y > 0.0f) {
            fjcVar.d();
        }
        boolean z7 = true;
        if (i == -1) {
            if (!zw1Var.Id.f) {
                aVar = ((e) zw1Var).actionBar;
                if (aVar.B()) {
                    zw1Var.R5(false);
                    return;
                } else if (zw1Var.j4 == 5 && (zw1Var.P6.isEmpty() || zw1Var.v4 == 0)) {
                    zw1Var.zc();
                    return;
                } else if (zw1Var.j4 == 6 && zw1Var.d0.B()) {
                    zw1Var.ec(new Runnable(this) {
                        public final qs1 b;

                        {
                            this.b = this;
                        }

                        @Override
                        public final void run() {
                            byte b = r2;
                            qs1 qs1Var = this.b;
                            switch (b) {
                                case 0:
                                    qs1Var.b.finishFragment();
                                    return;
                                default:
                                    zw1 zw1Var2 = qs1Var.b;
                                    Intent intent = new Intent(zw1Var2.getParentActivity(), LaunchActivity.class);
                                    intent.setAction("android.intent.action.SEND");
                                    intent.setType("text/plain");
                                    intent.putExtra("android.intent.extra.TEXT", zw1Var2.h4.link);
                                    zw1Var2.startActivityForResult(intent, 500);
                                    return;
                            }
                        }
                    });
                    return;
                } else if (!zw1Var.p5(true, true)) {
                    zw1Var.finishFragment();
                    return;
                } else {
                    return;
                }
            }
            zw1Var.Na();
        } else if (i == 59) {
            if (zw1Var.getUserConfig().e() == zw1Var.o6) {
                zw1Var.getMessagesController().c5(true);
                zw1Var.s1.e(false, true);
                return;
            }
            khc khcVar = zw1Var.getMessagesController().m4;
            khcVar.getClass();
            TLRPC.TL_channels_toggleViewForumAsMessages tL_channels_toggleViewForumAsMessages = new TLRPC.TL_channels_toggleViewForumAsMessages();
            tL_channels_toggleViewForumAsMessages.channel_id = khcVar.getMessagesController().h1(-zw1Var.o6);
            tL_channels_toggleViewForumAsMessages.enabled = false;
            khcVar.getConnectionsManager().sendRequest(tL_channels_toggleViewForumAsMessages, new u2a(khcVar, (byte) 16));
            lic.U0(zw1Var);
        } else {
            String str = null;
            ug7 ug7Var = null;
            if (i == 10) {
                SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
                long j3 = 0;
                for (int i9 = 1; i9 >= 0; i9--) {
                    ArrayList arrayList = new ArrayList();
                    for (int i10 = 0; i10 < sparseArrayArr2[i9].size(); i10++) {
                        arrayList.add(Integer.valueOf(sparseArrayArr2[i9].keyAt(i10)));
                    }
                    if (zw1Var.h == null) {
                        Collections.sort(arrayList);
                    } else {
                        Collections.sort(arrayList, Collections.reverseOrder());
                    }
                    for (int i11 = 0; i11 < arrayList.size(); i11++) {
                        ug7 ug7Var2 = (ug7) sparseArrayArr2[i9].get(((Integer) arrayList.get(i11)).intValue());
                        if (spannableStringBuilder.length() != 0) {
                            spannableStringBuilder.append((CharSequence) "\n\n");
                        }
                        if (arrayList.size() != 1 && ((user2 = zw1Var.f) == null || !user2.self)) {
                            z6 = true;
                        } else {
                            z6 = false;
                        }
                        spannableStringBuilder.append((CharSequence) zw1.e7(j3, ug7Var2, z6));
                        j3 = ug7Var2.a1();
                    }
                }
                if (spannableStringBuilder.length() != 0) {
                    cm.g(spannableStringBuilder);
                    zw1Var.o6();
                    zw1Var.Q3.j(58, 0L, null);
                }
                zw1Var.R5(false);
            } else if (i == 12) {
                if (zw1Var.getParentActivity() != null) {
                    zw1Var.Z5(null, null, false);
                }
            } else if (i == 11) {
                zw1Var.ua(true);
            } else if (i == 69) {
                zw1Var.Yb();
            } else if (i == 70) {
                TLRPC.Chat chat = zw1Var.e;
                if (chat != null) {
                    zw1Var.presentFragment(zw1.ka(-chat.linked_monoforum_id));
                }
            } else if (i == 72) {
                long j4 = zw1Var.o6;
                if (dg2.p0(zw1Var.e)) {
                    i8 = ((e) zw1Var).currentAccount;
                    if (dg2.A(i8, zw1Var.e, 24)) {
                        j4 = zw1Var.v4;
                        j2 = zw1Var.o6;
                        long j5 = j4;
                        i7 = ((e) zw1Var).currentAccount;
                        afb.v(i7, false).h0(j5, j2, false, false);
                    }
                }
                j2 = 0;
                long j52 = j4;
                i7 = ((e) zw1Var).currentAccount;
                afb.v(i7, false).h0(j52, j2, false, false);
            } else if (i == 71) {
                long j6 = zw1Var.o6;
                if (dg2.p0(zw1Var.e)) {
                    i6 = ((e) zw1Var).currentAccount;
                    if (dg2.A(i6, zw1Var.e, 24)) {
                        j6 = zw1Var.v4;
                        j = zw1Var.o6;
                        long j7 = j6;
                        i5 = ((e) zw1Var).currentAccount;
                        afb.v(i5, false).z(j7, j, new ip1(this, j7, j, (byte) 1));
                    }
                }
                j = 0;
                long j72 = j6;
                i5 = ((e) zw1Var).currentAccount;
                afb.v(i5, false).z(j72, j, new ip1(this, j72, j, (byte) 1));
            } else if (i == 28) {
                if (zw1Var.cc == null) {
                    zw1Var.Dc();
                } else {
                    zw1Var.N7();
                }
            } else if (i == 25) {
                ArrayList arrayList2 = new ArrayList();
                for (int i12 = 1; i12 >= 0; i12--) {
                    for (int i13 = 0; i13 < sparseArrayArr3[i12].size(); i13++) {
                        arrayList2.add((ug7) sparseArrayArr3[i12].valueAt(i13));
                    }
                    sparseArrayArr3[i12].clear();
                    sparseArrayArr2[i12].clear();
                    sparseArrayArr[i12].clear();
                }
                if (zw1Var.A6 > 0) {
                    z5 = true;
                } else {
                    z5 = false;
                }
                zw1Var.F7();
                zw1Var.od(0, true);
                zw1Var.Od(false);
                MediaController.d0(zw1Var.getParentActivity(), zw1Var.getAccountInstance(), arrayList2, new os1((byte) 0, this, z5));
            } else if (i == 13) {
                if (zw1Var.getParentActivity() != null) {
                    zw1Var.showDialog(ek.S(zw1Var.getParentActivity(), zw1Var.h, zw1Var.Ka).a);
                }
            } else if (i != 15 && i != 16 && i != 26) {
                if (i == 17) {
                    if (zw1Var.f != null && zw1Var.getParentActivity() != null) {
                        TextView textView = zw1Var.d2;
                        if (textView != null && textView.getTag() != null) {
                            zw1Var.Zb(((Integer) zw1Var.d2.getTag()).intValue(), null);
                            return;
                        }
                        Bundle bundle = new Bundle();
                        bundle.putLong("user_id", zw1Var.f.id);
                        bundle.putBoolean("addContact", true);
                        zw1Var.presentFragment(new yx2(bundle));
                    }
                } else if (i == 18) {
                    zw1Var.Nc(false);
                } else if (i == 24) {
                    try {
                        l47 mediaDataController = zw1Var.getMediaDataController();
                        long j8 = zw1Var.f.id;
                        Pattern pattern = l47.X1;
                        mediaDataController.z0(j8, 0, null);
                    } catch (Exception e) {
                        pj4.g(e, true);
                    }
                } else if (i == 29) {
                    if (dg2.N(zw1Var.e)) {
                        kq0 kq0Var = new kq0(zw1Var.o6);
                        TL_stories.TL_premium_boostsStatus tL_premium_boostsStatus = zw1Var.V1;
                        kq0Var.X = tL_premium_boostsStatus;
                        if (tL_premium_boostsStatus != null) {
                            kq0Var.getMessagesController().G0().b(kq0Var.V, kq0Var.X, new bq0(kq0Var, (byte) 0));
                        }
                        zw1Var.presentFragment(kq0Var);
                        return;
                    }
                    zw1Var.getNotificationCenter().k(v18.q3, Long.valueOf(zw1Var.o6));
                } else if (i == 21) {
                    int i14 = or9.u1;
                    int currentAccount = zw1Var.getCurrentAccount();
                    Activity parentActivity = zw1Var.getParentActivity();
                    long a = zw1Var.a();
                    if (parentActivity != null) {
                        or9.x0(currentAccount, parentActivity, a, false, false, new ArrayList(), null, null, new byte[0], null, null);
                    }
                } else if (i == 22) {
                    for (int i15 = 0; i15 < 2; i15++) {
                        for (int i16 = 0; i16 < sparseArrayArr[i15].size(); i16++) {
                            ug7 ug7Var3 = (ug7) sparseArrayArr[i15].valueAt(i16);
                            zw1Var.getMediaDataController().d(2, ug7Var3, ug7Var3.F0(), (int) (System.currentTimeMillis() / 1000), !zw1Var.u6);
                        }
                    }
                    zw1Var.R5(false);
                } else if (i == 23) {
                    for (int i17 = 1; i17 >= 0; i17--) {
                        if (ug7Var == null && sparseArrayArr3[i17].size() == 1) {
                            ArrayList arrayList3 = new ArrayList();
                            for (int i18 = 0; i18 < sparseArrayArr3[i17].size(); i18++) {
                                arrayList3.add(Integer.valueOf(sparseArrayArr3[i17].keyAt(i18)));
                            }
                            ug7Var = (ug7) zw1Var.J6[i17].get(((Integer) arrayList3.get(0)).intValue());
                        }
                        sparseArrayArr3[i17].clear();
                        sparseArrayArr2[i17].clear();
                        sparseArrayArr[i17].clear();
                    }
                    if (ug7Var != null && ug7Var.H4()) {
                        zw1Var.y5 = ug7Var;
                        zw1Var.Xa(109);
                    } else {
                        zw1Var.Ic(ug7Var, false);
                    }
                    zw1Var.F7();
                    zw1Var.od(0, true);
                    zw1Var.Od(false);
                } else if (i == 64) {
                    i3 = ((e) zw1Var).currentAccount;
                    ah9 c = bh9.f(i3).c(zw1Var.j7());
                    Activity parentActivity2 = zw1Var.getParentActivity();
                    i4 = ((e) zw1Var).currentAccount;
                    xg9.o0(parentActivity2, i4, zw1Var.i4, c, zw1Var.getResourceProvider(), new x0(this, c, (byte) 25));
                } else if (i == 14) {
                    c8 c8Var = new c8(0, zw1Var.getResourceProvider(), this.a, true, true);
                    c8Var.k(on6.M0(2131753938, null), 2131231503, null);
                    c8Var.setOnClickListener(new o91(this, (byte) 9));
                    t7 t7Var = zw1Var.m0;
                    r6 r6Var = zw1Var.j0;
                    r6Var.a();
                    t7Var.U(c8Var, r6Var.m);
                } else if (i == 30) {
                    zw1Var.getSendMessagesHelper().q0(loa.b("/help", zw1Var.o6, null, null, null, false, null, null, null, true, 0, 0, null, false));
                } else if (i == 31) {
                    zw1Var.getSendMessagesHelper().q0(loa.b("/settings", zw1Var.o6, null, null, null, false, null, null, null, true, 0, 0, null, false));
                } else if (i == 40) {
                    if (zw1Var.m8()) {
                        str = "";
                    }
                    zw1Var.Fa(str);
                } else if (i == 62) {
                    zw1Var.getMessagesController().o4.K(zw1Var.a(), false, true);
                    if (!zw1Var.getMessagesController().o4.L(zw1Var.a(), true)) {
                        zw1Var.Hd(true);
                    }
                } else if (i != 32 && i != 33) {
                    if (i == 27) {
                        zw1Var.gc();
                    } else if (i == 60) {
                        if (zw1Var.u4 != null) {
                            khc khcVar2 = zw1Var.getMessagesController().m4;
                            long j9 = zw1Var.e.id;
                            TLRPC.TL_forumTopic tL_forumTopic = zw1Var.u4;
                            int i19 = tL_forumTopic.id;
                            tL_forumTopic.closed = true;
                            khcVar2.z(i19, j9, true);
                            zw1Var.Id();
                            zw1Var.Vc(false);
                            zw1Var.Hd(true);
                        }
                    } else if (i == 61) {
                        lic.U0(zw1Var);
                    } else if (i == 65) {
                        cm.g(zw1Var.h4.link);
                        d51.b0(LaunchActivity.Q()).k(false).j();
                    } else if (i == 66) {
                        Runnable runnable = new Runnable(this) {
                            public final qs1 b;

                            {
                                this.b = this;
                            }

                            @Override
                            public final void run() {
                                byte b = r2;
                                qs1 qs1Var = this.b;
                                switch (b) {
                                    case 0:
                                        qs1Var.b.finishFragment();
                                        return;
                                    default:
                                        zw1 zw1Var2 = qs1Var.b;
                                        Intent intent = new Intent(zw1Var2.getParentActivity(), LaunchActivity.class);
                                        intent.setAction("android.intent.action.SEND");
                                        intent.setType("text/plain");
                                        intent.putExtra("android.intent.extra.TEXT", zw1Var2.h4.link);
                                        zw1Var2.startActivityForResult(intent, 500);
                                        return;
                                }
                            }
                        };
                        if (zw1Var.d0.B()) {
                            zw1Var.ec(runnable);
                        } else {
                            runnable.run();
                        }
                    } else if (i == 67) {
                        Activity parentActivity3 = zw1Var.getParentActivity();
                        i2 = ((e) zw1Var).currentAccount;
                        TL_account.TL_businessChatLink tL_businessChatLink = zw1Var.h4;
                        f6cVar = ((e) zw1Var).resourceProvider;
                        n61.n0(parentActivity3, i2, tL_businessChatLink, f6cVar);
                    } else if (i == 68) {
                        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, zw1Var.getResourceProvider(), zw1Var.getParentActivity());
                        String M0 = on6.M0(2131752682, null);
                        ee eeVar = alertDialog$Builder.a;
                        eeVar.V = M0;
                        eeVar.X = on6.M0(2131752683, null);
                        alertDialog$Builder.j(on6.M0(2131745927, null), new wf1(this, (byte) 7));
                        alertDialog$Builder.g(on6.M0(2131752564, null), null);
                        zw1Var.showDialog(eeVar);
                        TextView textView2 = (TextView) eeVar.d(-1);
                        if (textView2 != null) {
                            m7c.X(textView2, j6c.k7, zw1Var.getResourceProvider());
                        }
                    } else if (i == 75) {
                        if (zw1Var.o8() && zw1Var.I6() != null) {
                            cm.w1(zw1Var.p1);
                            zw1Var.q0.requestLayout();
                            fjc fjcVar2 = zw1Var.q0;
                            fjcVar2.n();
                            fjcVar2.a(1.0f, 0.0f);
                        }
                    } else if (i == 73) {
                        qgc m0 = qgc.m0(-zw1Var.o6, 0L);
                        m0.H = zw1Var;
                        zw1Var.presentFragment(m0);
                    } else if (i == 888) {
                        zw1Var.dumpCanvas();
                    } else if (i == 889) {
                        HashSet hashSet = o.g1;
                        d51.b0(zw1Var).t("No rich message copied", null).j();
                    }
                } else if (zw1Var.f != null && zw1Var.getParentActivity() != null) {
                    TLRPC.User user3 = zw1Var.f;
                    if (i == 33) {
                        z3 = true;
                    } else {
                        z3 = false;
                    }
                    TLRPC.UserFull userFull = zw1Var.w8;
                    if (userFull != null && userFull.video_calls_available) {
                        z4 = true;
                    } else {
                        z4 = false;
                    }
                    u5d.m(user3, z3, z4, zw1Var.getParentActivity(), zw1Var.getMessagesController().Y1(zw1Var.f.id), zw1Var.getAccountInstance());
                }
            } else if (zw1Var.getParentActivity() != null) {
                if (i == 15 && dg2.p0(zw1Var.e)) {
                    if (zw1Var.v4 != 0 && (X1 = zw1Var.getMessagesController().X1(Long.valueOf(zw1Var.v4))) != null) {
                        ek.q(zw1Var, -1, X1, zw1Var.e, true, new g21(this, X1, (byte) 17), zw1Var.getResourceProvider());
                        return;
                    }
                    return;
                }
                TLRPC.ChatFull chatFull2 = zw1Var.v8;
                if (chatFull2 != null && chatFull2.can_delete_channel) {
                    z = true;
                } else {
                    z = false;
                }
                if (i != 26 && (i != 15 || zw1Var.h != null || (((user = zw1Var.f) == null || muc.D(user) || muc.z(zw1Var.f)) && ((chatFull = zw1Var.v8) == null || !chatFull.can_delete_channel)))) {
                    if (i == 15) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    TLRPC.Chat chat2 = zw1Var.e;
                    boolean z8 = z2;
                    TLRPC.User user4 = zw1Var.f;
                    if (zw1Var.h == null) {
                        z7 = false;
                    }
                    ek.r(zw1Var, z8, chat2, user4, z7, true, false, z, new rh(this, i, z));
                    return;
                }
                boolean z9 = z;
                ek.q(zw1Var, -1, zw1Var.f, zw1Var.e, z9, new ps1(this, z9), zw1Var.getResourceProvider());
            }
        }
    }
}
