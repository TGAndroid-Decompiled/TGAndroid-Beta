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
import org.telegram.tlgen.TLMethod_channels_toggleViewForumAsMessages;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.a;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.o;
public final class qr1 extends d6 {
    public final Context a;
    public final zv1 b;

    public qr1(zv1 zv1Var, Context context) {
        this.b = zv1Var;
        this.a = context;
    }

    @Override
    public final void b(int i) {
        boolean z;
        boolean z2;
        TLRPC.User user;
        TLRPC.ChatFull chatFull;
        TLRPC.User Z1;
        boolean z3;
        boolean z4;
        int i2;
        k0c k0cVar;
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
        ldc ldcVar;
        zv1 zv1Var = this.b;
        SparseArray[] sparseArrayArr = zv1Var.r6;
        SparseArray[] sparseArrayArr2 = zv1Var.q6;
        SparseArray[] sparseArrayArr3 = zv1Var.p6;
        if (i != -2 && i != 75 && i != -1 && (ldcVar = zv1Var.o0) != null && ldcVar.y > 0.0f) {
            ldcVar.d();
        }
        boolean z7 = true;
        if (i == -1) {
            if (!zv1Var.Hd.f) {
                aVar = ((e) zv1Var).actionBar;
                if (aVar.C()) {
                    zv1Var.K5(false);
                    return;
                } else if (zv1Var.h4 == 5 && (zv1Var.N6.isEmpty() || zv1Var.t4 == 0)) {
                    zv1Var.vc();
                    return;
                } else if (zv1Var.h4 == 6 && zv1Var.b0.C()) {
                    zv1Var.Zb(new Runnable(this) {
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
                                    zv1 zv1Var2 = qr1Var.b;
                                    Intent intent = new Intent(zv1Var2.getParentActivity(), LaunchActivity.class);
                                    intent.setAction("android.intent.action.SEND");
                                    intent.setType("text/plain");
                                    intent.putExtra("android.intent.extra.TEXT", zv1Var2.f4.link);
                                    zv1Var2.startActivityForResult(intent, 500);
                                    return;
                            }
                        }
                    });
                    return;
                } else if (!zv1Var.i5(true, true)) {
                    zv1Var.finishFragment();
                    return;
                } else {
                    return;
                }
            }
            zv1Var.Ia();
        } else if (i == 59) {
            if (zv1Var.getUserConfig().e() == zv1Var.m6) {
                zv1Var.getMessagesController().e5(true);
                zv1Var.q1.e(false, true);
                return;
            }
            sbc sbcVar = zv1Var.getMessagesController().j4;
            sbcVar.getClass();
            TLMethod_channels_toggleViewForumAsMessages tLMethod_channels_toggleViewForumAsMessages = new TLMethod_channels_toggleViewForumAsMessages();
            tLMethod_channels_toggleViewForumAsMessages.channel = sbcVar.getMessagesController().h1(-zv1Var.m6);
            tLMethod_channels_toggleViewForumAsMessages.enabled = false;
            sbcVar.getConnectionsManager().sendRequest(tLMethod_channels_toggleViewForumAsMessages, new mca(sbcVar, (byte) 14));
            scc.N0(zv1Var);
        } else {
            String str = null;
            fc7 fc7Var = null;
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
                        fc7 fc7Var2 = (fc7) sparseArrayArr2[i9].get(((Integer) arrayList.get(i11)).intValue());
                        if (spannableStringBuilder.length() != 0) {
                            spannableStringBuilder.append((CharSequence) "\n\n");
                        }
                        if (arrayList.size() != 1 && ((user2 = zv1Var.f) == null || !user2.self)) {
                            z6 = true;
                        } else {
                            z6 = false;
                        }
                        spannableStringBuilder.append((CharSequence) zv1.X6(j3, fc7Var2, z6));
                        j3 = fc7Var2.d1();
                    }
                }
                if (spannableStringBuilder.length() != 0) {
                    bm.g(spannableStringBuilder);
                    zv1Var.h6();
                    zv1Var.O3.j(58, 0L, null);
                }
                zv1Var.K5(false);
            } else if (i == 12) {
                if (zv1Var.getParentActivity() != null) {
                    zv1Var.S5(null, null, false);
                }
            } else if (i == 11) {
                zv1Var.pa(true);
            } else if (i == 69) {
                zv1Var.Tb();
            } else if (i == 70) {
                TLRPC.Chat chat = zv1Var.e;
                if (chat != null) {
                    zv1Var.presentFragment(zv1.fa(-chat.linked_monoforum_id));
                }
            } else if (i == 72) {
                long j4 = zv1Var.m6;
                if (bf2.p0(zv1Var.e)) {
                    i8 = ((e) zv1Var).currentAccount;
                    if (bf2.A(i8, zv1Var.e, 24)) {
                        j4 = zv1Var.t4;
                        j2 = zv1Var.m6;
                        long j5 = j4;
                        i7 = ((e) zv1Var).currentAccount;
                        a9b.v(i7, false).h0(j5, j2, false, false);
                    }
                }
                j2 = 0;
                long j52 = j4;
                i7 = ((e) zv1Var).currentAccount;
                a9b.v(i7, false).h0(j52, j2, false, false);
            } else if (i == 71) {
                long j6 = zv1Var.m6;
                if (bf2.p0(zv1Var.e)) {
                    i6 = ((e) zv1Var).currentAccount;
                    if (bf2.A(i6, zv1Var.e, 24)) {
                        j6 = zv1Var.t4;
                        j = zv1Var.m6;
                        long j7 = j6;
                        i5 = ((e) zv1Var).currentAccount;
                        a9b.v(i5, false).z(j7, j, new jo1(this, j7, j, (byte) 1));
                    }
                }
                j = 0;
                long j72 = j6;
                i5 = ((e) zv1Var).currentAccount;
                a9b.v(i5, false).z(j72, j, new jo1(this, j72, j, (byte) 1));
            } else if (i == 28) {
                if (zv1Var.bc == null) {
                    zv1Var.zc();
                } else {
                    zv1Var.H7();
                }
            } else if (i == 25) {
                ArrayList arrayList2 = new ArrayList();
                for (int i12 = 1; i12 >= 0; i12--) {
                    for (int i13 = 0; i13 < sparseArrayArr3[i12].size(); i13++) {
                        arrayList2.add((fc7) sparseArrayArr3[i12].valueAt(i13));
                    }
                    sparseArrayArr3[i12].clear();
                    sparseArrayArr2[i12].clear();
                    sparseArrayArr[i12].clear();
                }
                if (zv1Var.y6 > 0) {
                    z5 = true;
                } else {
                    z5 = false;
                }
                zv1Var.z7();
                zv1Var.ld(0, true);
                zv1Var.Ld(false);
                MediaController.d0(zv1Var.getParentActivity(), zv1Var.getAccountInstance(), arrayList2, new or1((byte) 0, this, z5));
            } else if (i == 13) {
                if (zv1Var.getParentActivity() != null) {
                    zv1Var.showDialog(dk.S(zv1Var.getParentActivity(), zv1Var.h, zv1Var.Ia).a);
                }
            } else if (i != 15 && i != 16 && i != 26) {
                if (i == 17) {
                    if (zv1Var.f != null && zv1Var.getParentActivity() != null) {
                        TextView textView = zv1Var.b2;
                        if (textView != null && textView.getTag() != null) {
                            zv1Var.Ub(((Integer) zv1Var.b2.getTag()).intValue(), null);
                            return;
                        }
                        Bundle bundle = new Bundle();
                        bundle.putLong("user_id", zv1Var.f.id);
                        bundle.putBoolean("addContact", true);
                        zv1Var.presentFragment(new qw2(bundle));
                    }
                } else if (i == 18) {
                    zv1Var.Kc(false);
                } else if (i == 24) {
                    try {
                        uz6 mediaDataController = zv1Var.getMediaDataController();
                        long j8 = zv1Var.f.id;
                        Pattern pattern = uz6.U1;
                        mediaDataController.A0(j8, 0, null);
                    } catch (Exception e) {
                        zf4.g(e, true);
                    }
                } else if (i == 29) {
                    if (bf2.N(zv1Var.e)) {
                        sp0 sp0Var = new sp0(zv1Var.m6);
                        TL_stories.TL_premium_boostsStatus tL_premium_boostsStatus = zv1Var.T1;
                        sp0Var.U = tL_premium_boostsStatus;
                        if (tL_premium_boostsStatus != null) {
                            sp0Var.getMessagesController().G0().b(sp0Var.S, sp0Var.U, new jp0(sp0Var, (byte) 0));
                        }
                        zv1Var.presentFragment(sp0Var);
                        return;
                    }
                    zv1Var.getNotificationCenter().k(xw7.t3, Long.valueOf(zv1Var.m6));
                } else if (i == 21) {
                    int i14 = mm9.r1;
                    int currentAccount = zv1Var.getCurrentAccount();
                    Activity parentActivity = zv1Var.getParentActivity();
                    long a = zv1Var.a();
                    if (parentActivity != null) {
                        mm9.z0(currentAccount, parentActivity, a, false, false, new ArrayList(), null, null, new byte[0], null, null);
                    }
                } else if (i == 22) {
                    for (int i15 = 0; i15 < 2; i15++) {
                        for (int i16 = 0; i16 < sparseArrayArr[i15].size(); i16++) {
                            fc7 fc7Var3 = (fc7) sparseArrayArr[i15].valueAt(i16);
                            zv1Var.getMediaDataController().d(2, fc7Var3, fc7Var3.I0(), (int) (System.currentTimeMillis() / 1000), !zv1Var.s6);
                        }
                    }
                    zv1Var.K5(false);
                } else if (i == 23) {
                    for (int i17 = 1; i17 >= 0; i17--) {
                        if (fc7Var == null && sparseArrayArr3[i17].size() == 1) {
                            ArrayList arrayList3 = new ArrayList();
                            for (int i18 = 0; i18 < sparseArrayArr3[i17].size(); i18++) {
                                arrayList3.add(Integer.valueOf(sparseArrayArr3[i17].keyAt(i18)));
                            }
                            fc7Var = (fc7) zv1Var.H6[i17].get(((Integer) arrayList3.get(0)).intValue());
                        }
                        sparseArrayArr3[i17].clear();
                        sparseArrayArr2[i17].clear();
                        sparseArrayArr[i17].clear();
                    }
                    if (fc7Var != null && fc7Var.M4()) {
                        zv1Var.w5 = fc7Var;
                        zv1Var.Sa(109);
                    } else {
                        zv1Var.Fc(fc7Var, false);
                    }
                    zv1Var.z7();
                    zv1Var.ld(0, true);
                    zv1Var.Ld(false);
                } else if (i == 64) {
                    i3 = ((e) zv1Var).currentAccount;
                    ac9 c = bc9.f(i3).c(zv1Var.c7());
                    Activity parentActivity2 = zv1Var.getParentActivity();
                    i4 = ((e) zv1Var).currentAccount;
                    xb9.h0(parentActivity2, i4, zv1Var.g4, c, zv1Var.getResourceProvider(), new y0(this, c, (byte) 25));
                } else if (i == 14) {
                    c8 c8Var = new c8(0, zv1Var.getResourceProvider(), this.a, true, true);
                    c8Var.k(wi6.M0(2131753938, null), 2131231503, null);
                    c8Var.setOnClickListener(new u81(this, (byte) 9));
                    t7 t7Var = zv1Var.k0;
                    r6 r6Var = zv1Var.h0;
                    r6Var.a();
                    t7Var.U(c8Var, r6Var.m);
                } else if (i == 30) {
                    zv1Var.getSendMessagesHelper().q0(nia.b("/help", zv1Var.m6, null, null, null, false, null, null, null, true, 0, 0, null, false));
                } else if (i == 31) {
                    zv1Var.getSendMessagesHelper().q0(nia.b("/settings", zv1Var.m6, null, null, null, false, null, null, null, true, 0, 0, null, false));
                } else if (i == 40) {
                    if (zv1Var.h8()) {
                        str = "";
                    }
                    zv1Var.Aa(str);
                } else if (i == 62) {
                    zv1Var.getMessagesController().l4.K(zv1Var.a(), false, true);
                    if (!zv1Var.getMessagesController().l4.L(zv1Var.a(), true)) {
                        zv1Var.Ed(true);
                    }
                } else if (i != 32 && i != 33) {
                    if (i == 27) {
                        zv1Var.bc();
                    } else if (i == 60) {
                        if (zv1Var.s4 != null) {
                            sbc sbcVar2 = zv1Var.getMessagesController().j4;
                            long j9 = zv1Var.e.id;
                            TLRPC.TL_forumTopic tL_forumTopic = zv1Var.s4;
                            int i19 = tL_forumTopic.id;
                            tL_forumTopic.closed = true;
                            sbcVar2.A(i19, j9, true);
                            zv1Var.Fd();
                            zv1Var.Sc(false);
                            zv1Var.Ed(true);
                        }
                    } else if (i == 61) {
                        scc.N0(zv1Var);
                    } else if (i == 65) {
                        bm.g(zv1Var.f4.link);
                        j41.b0(LaunchActivity.R()).k(false).j();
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
                                        zv1 zv1Var2 = qr1Var.b;
                                        Intent intent = new Intent(zv1Var2.getParentActivity(), LaunchActivity.class);
                                        intent.setAction("android.intent.action.SEND");
                                        intent.setType("text/plain");
                                        intent.putExtra("android.intent.extra.TEXT", zv1Var2.f4.link);
                                        zv1Var2.startActivityForResult(intent, 500);
                                        return;
                                }
                            }
                        };
                        if (zv1Var.b0.C()) {
                            zv1Var.Zb(runnable);
                        } else {
                            runnable.run();
                        }
                    } else if (i == 67) {
                        Activity parentActivity3 = zv1Var.getParentActivity();
                        i2 = ((e) zv1Var).currentAccount;
                        TL_account.TL_businessChatLink tL_businessChatLink = zv1Var.f4;
                        k0cVar = ((e) zv1Var).resourceProvider;
                        t51.g0(parentActivity3, i2, tL_businessChatLink, k0cVar);
                    } else if (i == 68) {
                        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, zv1Var.getResourceProvider(), zv1Var.getParentActivity());
                        String M0 = wi6.M0(2131752682, null);
                        de deVar = alertDialog$Builder.a;
                        deVar.S = M0;
                        deVar.U = wi6.M0(2131752683, null);
                        alertDialog$Builder.j(wi6.M0(2131745913, null), new bf1(this, (byte) 7));
                        alertDialog$Builder.g(wi6.M0(2131752564, null), null);
                        zv1Var.showDialog(deVar);
                        TextView textView2 = (TextView) deVar.d(-1);
                        if (textView2 != null) {
                            r1c.X(textView2, p0c.k7, zv1Var.getResourceProvider());
                        }
                    } else if (i == 75) {
                        if (zv1Var.j8() && zv1Var.B6() != null) {
                            bm.x1(zv1Var.n1);
                            zv1Var.o0.requestLayout();
                            ldc ldcVar2 = zv1Var.o0;
                            ldcVar2.n();
                            ldcVar2.a(1.0f, 0.0f);
                        }
                    } else if (i == 73) {
                        yac f0 = yac.f0(-zv1Var.m6, 0L);
                        f0.E = zv1Var;
                        zv1Var.presentFragment(f0);
                    } else if (i == 888) {
                        zv1Var.dumpCanvas();
                    } else if (i == 889) {
                        HashSet hashSet = o.d1;
                        j41.b0(zv1Var).t("No rich message copied", null).j();
                    }
                } else if (zv1Var.f != null && zv1Var.getParentActivity() != null) {
                    TLRPC.User user3 = zv1Var.f;
                    if (i == 33) {
                        z3 = true;
                    } else {
                        z3 = false;
                    }
                    TLRPC.UserFull userFull = zv1Var.v8;
                    if (userFull != null && userFull.video_calls_available) {
                        z4 = true;
                    } else {
                        z4 = false;
                    }
                    syc.m(user3, z3, z4, zv1Var.getParentActivity(), zv1Var.getMessagesController().a2(zv1Var.f.id), zv1Var.getAccountInstance());
                }
            } else if (zv1Var.getParentActivity() != null) {
                if (i == 15 && bf2.p0(zv1Var.e)) {
                    if (zv1Var.t4 != 0 && (Z1 = zv1Var.getMessagesController().Z1(Long.valueOf(zv1Var.t4))) != null) {
                        dk.q(zv1Var, -1, Z1, zv1Var.e, true, new n11(this, Z1, (byte) 17), zv1Var.getResourceProvider());
                        return;
                    }
                    return;
                }
                TLRPC.ChatFull chatFull2 = zv1Var.u8;
                if (chatFull2 != null && chatFull2.can_delete_channel) {
                    z = true;
                } else {
                    z = false;
                }
                if (i != 26) {
                    int i20 = 15;
                    if (i == 15) {
                        if (zv1Var.h != null || (((user = zv1Var.f) == null || moc.D(user) || moc.z(zv1Var.f)) && ((chatFull = zv1Var.u8) == null || !chatFull.can_delete_channel))) {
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
                    dk.r(zv1Var, z8, chat2, user4, z7, true, false, z, new qh(this, i, z));
                    return;
                }
                boolean z9 = z;
                dk.q(zv1Var, -1, zv1Var.f, zv1Var.e, z9, new pr1(this, z9), zv1Var.getResourceProvider());
            }
        }
    }
}
