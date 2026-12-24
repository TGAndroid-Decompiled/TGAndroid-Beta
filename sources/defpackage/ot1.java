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
public final class ot1 extends d6 {
    public final Context a;
    public final yx1 b;

    public ot1(yx1 yx1Var, Context context) {
        this.b = yx1Var;
        this.a = context;
    }

    @Override
    public final void b(int i) {
        boolean z;
        boolean z2;
        TLRPC.User user;
        TLRPC.ChatFull chatFull;
        TLRPC.User a2;
        boolean z3;
        boolean z4;
        int i2;
        h8c h8cVar;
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
        jlc jlcVar;
        yx1 yx1Var = this.b;
        SparseArray[] sparseArrayArr = yx1Var.u6;
        SparseArray[] sparseArrayArr2 = yx1Var.t6;
        SparseArray[] sparseArrayArr3 = yx1Var.s6;
        if (i != -2 && i != 75 && i != -1 && (jlcVar = yx1Var.r0) != null && jlcVar.y > 0.0f) {
            jlcVar.d();
        }
        boolean z7 = true;
        if (i == -1) {
            if (!yx1Var.Md.f) {
                aVar = ((e) yx1Var).actionBar;
                if (aVar.D()) {
                    yx1Var.R5(false);
                    return;
                } else if (yx1Var.k4 == 5 && (yx1Var.Q6.isEmpty() || yx1Var.w4 == 0)) {
                    yx1Var.Ec();
                    return;
                } else if (yx1Var.k4 == 6 && yx1Var.e0.D()) {
                    yx1Var.ic(new Runnable(this) {
                        public final ot1 b;

                        {
                            this.b = this;
                        }

                        @Override
                        public final void run() {
                            byte b = r2;
                            ot1 ot1Var = this.b;
                            switch (b) {
                                case 0:
                                    ot1Var.b.finishFragment();
                                    return;
                                default:
                                    yx1 yx1Var2 = ot1Var.b;
                                    Intent intent = new Intent(yx1Var2.getParentActivity(), LaunchActivity.class);
                                    intent.setAction("android.intent.action.SEND");
                                    intent.setType("text/plain");
                                    intent.putExtra("android.intent.extra.TEXT", yx1Var2.i4.link);
                                    yx1Var2.startActivityForResult(intent, 500);
                                    return;
                            }
                        }
                    });
                    return;
                } else if (!yx1Var.p5(true, true)) {
                    yx1Var.finishFragment();
                    return;
                } else {
                    return;
                }
            }
            yx1Var.Qa();
        } else if (i == 59) {
            if (yx1Var.getUserConfig().e() == yx1Var.p6) {
                yx1Var.getMessagesController().g5(true);
                yx1Var.t1.e(false, true);
                return;
            }
            qjc qjcVar = yx1Var.getMessagesController().m4;
            qjcVar.getClass();
            TLMethod_channels_toggleViewForumAsMessages tLMethod_channels_toggleViewForumAsMessages = new TLMethod_channels_toggleViewForumAsMessages();
            tLMethod_channels_toggleViewForumAsMessages.channel = qjcVar.getMessagesController().i1(-yx1Var.p6);
            tLMethod_channels_toggleViewForumAsMessages.enabled = false;
            qjcVar.getConnectionsManager().sendRequest(tLMethod_channels_toggleViewForumAsMessages, new aka(qjcVar, (byte) 14));
            qkc.U0(yx1Var);
        } else {
            String str = null;
            fi7 fi7Var = null;
            if (i == 10) {
                SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
                long j3 = 0;
                for (int i9 = 1; i9 >= 0; i9--) {
                    ArrayList arrayList = new ArrayList();
                    for (int i10 = 0; i10 < sparseArrayArr2[i9].size(); i10++) {
                        arrayList.add(Integer.valueOf(sparseArrayArr2[i9].keyAt(i10)));
                    }
                    if (yx1Var.h == null) {
                        Collections.sort(arrayList);
                    } else {
                        Collections.sort(arrayList, Collections.reverseOrder());
                    }
                    for (int i11 = 0; i11 < arrayList.size(); i11++) {
                        fi7 fi7Var2 = (fi7) sparseArrayArr2[i9].get(((Integer) arrayList.get(i11)).intValue());
                        if (spannableStringBuilder.length() != 0) {
                            spannableStringBuilder.append((CharSequence) "\n\n");
                        }
                        if (arrayList.size() != 1 && ((user2 = yx1Var.f) == null || !user2.self)) {
                            z6 = true;
                        } else {
                            z6 = false;
                        }
                        spannableStringBuilder.append((CharSequence) yx1.f7(j3, fi7Var2, z6));
                        j3 = fi7Var2.d1();
                    }
                }
                if (spannableStringBuilder.length() != 0) {
                    cn.g(spannableStringBuilder);
                    yx1Var.o6();
                    yx1Var.R3.j(58, 0L, null);
                }
                yx1Var.R5(false);
            } else if (i == 12) {
                if (yx1Var.getParentActivity() != null) {
                    yx1Var.Z5(null, null, false);
                }
            } else if (i == 11) {
                yx1Var.xa(true);
            } else if (i == 69) {
                yx1Var.bc();
            } else if (i == 70) {
                TLRPC.Chat chat = yx1Var.e;
                if (chat != null) {
                    yx1Var.presentFragment(yx1.na(-chat.linked_monoforum_id));
                }
            } else if (i == 72) {
                long j4 = yx1Var.p6;
                if (hh2.p0(yx1Var.e)) {
                    i8 = ((e) yx1Var).currentAccount;
                    if (hh2.A(i8, yx1Var.e, 24)) {
                        j4 = yx1Var.w4;
                        j2 = yx1Var.p6;
                        long j5 = j4;
                        i7 = ((e) yx1Var).currentAccount;
                        ygb.v(i7, false).h0(j5, j2, false, false);
                    }
                }
                j2 = 0;
                long j52 = j4;
                i7 = ((e) yx1Var).currentAccount;
                ygb.v(i7, false).h0(j52, j2, false, false);
            } else if (i == 71) {
                long j6 = yx1Var.p6;
                if (hh2.p0(yx1Var.e)) {
                    i6 = ((e) yx1Var).currentAccount;
                    if (hh2.A(i6, yx1Var.e, 24)) {
                        j6 = yx1Var.w4;
                        j = yx1Var.p6;
                        long j7 = j6;
                        i5 = ((e) yx1Var).currentAccount;
                        ygb.v(i5, false).z(j7, j, new gq1(this, j7, j, (byte) 1));
                    }
                }
                j = 0;
                long j72 = j6;
                i5 = ((e) yx1Var).currentAccount;
                ygb.v(i5, false).z(j72, j, new gq1(this, j72, j, (byte) 1));
            } else if (i == 28) {
                if (yx1Var.ec == null) {
                    yx1Var.Ic();
                } else {
                    yx1Var.P7();
                }
            } else if (i == 25) {
                ArrayList arrayList2 = new ArrayList();
                for (int i12 = 1; i12 >= 0; i12--) {
                    for (int i13 = 0; i13 < sparseArrayArr3[i12].size(); i13++) {
                        arrayList2.add((fi7) sparseArrayArr3[i12].valueAt(i13));
                    }
                    sparseArrayArr3[i12].clear();
                    sparseArrayArr2[i12].clear();
                    sparseArrayArr[i12].clear();
                }
                if (yx1Var.B6 > 0) {
                    z5 = true;
                } else {
                    z5 = false;
                }
                yx1Var.H7();
                yx1Var.ud(0, true);
                yx1Var.Ud(false);
                MediaController.d0(yx1Var.getParentActivity(), yx1Var.getAccountInstance(), arrayList2, new mt1((byte) 0, this, z5));
            } else if (i == 13) {
                if (yx1Var.getParentActivity() != null) {
                    yx1Var.showDialog(el.S(yx1Var.getParentActivity(), yx1Var.h, yx1Var.Ma).a);
                }
            } else if (i != 15 && i != 16 && i != 26) {
                if (i == 17) {
                    if (yx1Var.f != null && yx1Var.getParentActivity() != null) {
                        TextView textView = yx1Var.e2;
                        if (textView != null && textView.getTag() != null) {
                            yx1Var.cc(((Integer) yx1Var.e2.getTag()).intValue(), null);
                            return;
                        }
                        Bundle bundle = new Bundle();
                        bundle.putLong("user_id", yx1Var.f.id);
                        bundle.putBoolean("addContact", true);
                        yx1Var.presentFragment(new bz2(bundle));
                    }
                } else if (i == 18) {
                    yx1Var.Tc(false);
                } else if (i == 24) {
                    try {
                        x57 mediaDataController = yx1Var.getMediaDataController();
                        long j8 = yx1Var.f.id;
                        Pattern pattern = x57.X1;
                        mediaDataController.A0(j8, 0, null);
                    } catch (Exception e) {
                        tk4.g(e, true);
                    }
                } else if (i == 29) {
                    if (hh2.N(yx1Var.e)) {
                        kr0 kr0Var = new kr0(yx1Var.p6);
                        TL_stories.TL_premium_boostsStatus tL_premium_boostsStatus = yx1Var.W1;
                        kr0Var.X = tL_premium_boostsStatus;
                        if (tL_premium_boostsStatus != null) {
                            kr0Var.getMessagesController().H0().b(kr0Var.V, kr0Var.X, new br0(kr0Var, (byte) 0));
                        }
                        yx1Var.presentFragment(kr0Var);
                        return;
                    }
                    yx1Var.getNotificationCenter().k(j38.t3, Long.valueOf(yx1Var.p6));
                } else if (i == 21) {
                    int i14 = gt9.u1;
                    int currentAccount = yx1Var.getCurrentAccount();
                    Activity parentActivity = yx1Var.getParentActivity();
                    long a = yx1Var.a();
                    if (parentActivity != null) {
                        gt9.z0(currentAccount, parentActivity, a, false, false, new ArrayList(), null, null, new byte[0], null, null);
                    }
                } else if (i == 22) {
                    for (int i15 = 0; i15 < 2; i15++) {
                        for (int i16 = 0; i16 < sparseArrayArr[i15].size(); i16++) {
                            fi7 fi7Var3 = (fi7) sparseArrayArr[i15].valueAt(i16);
                            yx1Var.getMediaDataController().d(2, fi7Var3, fi7Var3.I0(), (int) (System.currentTimeMillis() / 1000), !yx1Var.v6);
                        }
                    }
                    yx1Var.R5(false);
                } else if (i == 23) {
                    for (int i17 = 1; i17 >= 0; i17--) {
                        if (fi7Var == null && sparseArrayArr3[i17].size() == 1) {
                            ArrayList arrayList3 = new ArrayList();
                            for (int i18 = 0; i18 < sparseArrayArr3[i17].size(); i18++) {
                                arrayList3.add(Integer.valueOf(sparseArrayArr3[i17].keyAt(i18)));
                            }
                            fi7Var = (fi7) yx1Var.K6[i17].get(((Integer) arrayList3.get(0)).intValue());
                        }
                        sparseArrayArr3[i17].clear();
                        sparseArrayArr2[i17].clear();
                        sparseArrayArr[i17].clear();
                    }
                    if (fi7Var != null && fi7Var.O4()) {
                        yx1Var.z5 = fi7Var;
                        yx1Var.ab(109);
                    } else {
                        yx1Var.Oc(fi7Var, false);
                    }
                    yx1Var.H7();
                    yx1Var.ud(0, true);
                    yx1Var.Ud(false);
                } else if (i == 64) {
                    i3 = ((e) yx1Var).currentAccount;
                    ui9 c = vi9.f(i3).c(yx1Var.k7());
                    Activity parentActivity2 = yx1Var.getParentActivity();
                    i4 = ((e) yx1Var).currentAccount;
                    ri9.o0(parentActivity2, i4, yx1Var.j4, c, yx1Var.getResourceProvider(), new x0(this, c, (byte) 26));
                } else if (i == 14) {
                    c8 c8Var = new c8(0, yx1Var.getResourceProvider(), this.a, true, true);
                    c8Var.k(xo6.M0(2131753906, null), 2131231504, null);
                    c8Var.setOnClickListener(new z91(this, (byte) 10));
                    t7 t7Var = yx1Var.n0;
                    r6 r6Var = yx1Var.k0;
                    r6Var.a();
                    t7Var.U(c8Var, r6Var.m);
                } else if (i == 30) {
                    yx1Var.getSendMessagesHelper().q0(cqa.b("/help", yx1Var.p6, null, null, null, false, null, null, null, true, 0, 0, null, false));
                } else if (i == 31) {
                    yx1Var.getSendMessagesHelper().q0(cqa.b("/settings", yx1Var.p6, null, null, null, false, null, null, null, true, 0, 0, null, false));
                } else if (i == 40) {
                    if (yx1Var.p8()) {
                        str = "";
                    }
                    yx1Var.Ia(str);
                } else if (i == 62) {
                    yx1Var.getMessagesController().o4.K(yx1Var.a(), false, true);
                    if (!yx1Var.getMessagesController().o4.L(yx1Var.a(), true)) {
                        yx1Var.Nd(true);
                    }
                } else if (i != 32 && i != 33) {
                    if (i == 27) {
                        yx1Var.kc();
                    } else if (i == 60) {
                        if (yx1Var.v4 != null) {
                            qjc qjcVar2 = yx1Var.getMessagesController().m4;
                            long j9 = yx1Var.e.id;
                            TLRPC.TL_forumTopic tL_forumTopic = yx1Var.v4;
                            int i19 = tL_forumTopic.id;
                            tL_forumTopic.closed = true;
                            qjcVar2.A(i19, j9, true);
                            yx1Var.Od();
                            yx1Var.bd(false);
                            yx1Var.Nd(true);
                        }
                    } else if (i == 61) {
                        qkc.U0(yx1Var);
                    } else if (i == 65) {
                        cn.g(yx1Var.i4.link);
                        d61.b0(LaunchActivity.R()).k(false).j();
                    } else if (i == 66) {
                        Runnable runnable = new Runnable(this) {
                            public final ot1 b;

                            {
                                this.b = this;
                            }

                            @Override
                            public final void run() {
                                byte b = r2;
                                ot1 ot1Var = this.b;
                                switch (b) {
                                    case 0:
                                        ot1Var.b.finishFragment();
                                        return;
                                    default:
                                        yx1 yx1Var2 = ot1Var.b;
                                        Intent intent = new Intent(yx1Var2.getParentActivity(), LaunchActivity.class);
                                        intent.setAction("android.intent.action.SEND");
                                        intent.setType("text/plain");
                                        intent.putExtra("android.intent.extra.TEXT", yx1Var2.i4.link);
                                        yx1Var2.startActivityForResult(intent, 500);
                                        return;
                                }
                            }
                        };
                        if (yx1Var.e0.D()) {
                            yx1Var.ic(runnable);
                        } else {
                            runnable.run();
                        }
                    } else if (i == 67) {
                        Activity parentActivity3 = yx1Var.getParentActivity();
                        i2 = ((e) yx1Var).currentAccount;
                        TL_account.TL_businessChatLink tL_businessChatLink = yx1Var.i4;
                        h8cVar = ((e) yx1Var).resourceProvider;
                        n71.n0(parentActivity3, i2, tL_businessChatLink, h8cVar);
                    } else if (i == 68) {
                        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, yx1Var.getResourceProvider(), yx1Var.getParentActivity());
                        String M0 = xo6.M0(2131752650, null);
                        ef efVar = alertDialog$Builder.a;
                        efVar.V = M0;
                        efVar.X = xo6.M0(2131752651, null);
                        alertDialog$Builder.j(xo6.M0(2131745882, null), new af1(this, (byte) 9));
                        alertDialog$Builder.g(xo6.M0(2131752532, null), null);
                        yx1Var.showDialog(efVar);
                        TextView textView2 = (TextView) efVar.d(-1);
                        if (textView2 != null) {
                            n9c.X(textView2, l8c.k7, yx1Var.getResourceProvider());
                        }
                    } else if (i == 75) {
                        if (yx1Var.r8() && yx1Var.J6() != null) {
                            cn.x1(yx1Var.q1);
                            yx1Var.r0.requestLayout();
                            jlc jlcVar2 = yx1Var.r0;
                            jlcVar2.n();
                            jlcVar2.a(1.0f, 0.0f);
                        }
                    } else if (i == 73) {
                        wic m0 = wic.m0(-yx1Var.p6, 0L);
                        m0.H = yx1Var;
                        yx1Var.presentFragment(m0);
                    } else if (i == 888) {
                        yx1Var.dumpCanvas();
                    } else if (i == 889) {
                        HashSet hashSet = o.g1;
                        d61.b0(yx1Var).t("No rich message copied", null).j();
                    }
                } else if (yx1Var.f != null && yx1Var.getParentActivity() != null) {
                    TLRPC.User user3 = yx1Var.f;
                    if (i == 33) {
                        z3 = true;
                    } else {
                        z3 = false;
                    }
                    TLRPC.UserFull userFull = yx1Var.y8;
                    if (userFull != null && userFull.video_calls_available) {
                        z4 = true;
                    } else {
                        z4 = false;
                    }
                    d8d.m(user3, z3, z4, yx1Var.getParentActivity(), yx1Var.getMessagesController().b2(yx1Var.f.id), yx1Var.getAccountInstance());
                }
            } else if (yx1Var.getParentActivity() != null) {
                if (i == 15 && hh2.p0(yx1Var.e)) {
                    if (yx1Var.w4 != 0 && (a2 = yx1Var.getMessagesController().a2(Long.valueOf(yx1Var.w4))) != null) {
                        el.q(yx1Var, -1, a2, yx1Var.e, true, new g31(this, a2, (byte) 17), yx1Var.getResourceProvider());
                        return;
                    }
                    return;
                }
                TLRPC.ChatFull chatFull2 = yx1Var.x8;
                if (chatFull2 != null && chatFull2.can_delete_channel) {
                    z = true;
                } else {
                    z = false;
                }
                if (i != 26) {
                    int i20 = 15;
                    if (i == 15) {
                        if (yx1Var.h != null || (((user = yx1Var.f) == null || uwc.D(user) || uwc.z(yx1Var.f)) && ((chatFull = yx1Var.x8) == null || !chatFull.can_delete_channel))) {
                            i20 = 15;
                        }
                    }
                    if (i == i20) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    TLRPC.Chat chat2 = yx1Var.e;
                    boolean z8 = z2;
                    TLRPC.User user4 = yx1Var.f;
                    if (yx1Var.h == null) {
                        z7 = false;
                    }
                    el.r(yx1Var, z8, chat2, user4, z7, true, false, z, new ri(this, i, z));
                    return;
                }
                boolean z9 = z;
                el.q(yx1Var, -1, yx1Var.f, yx1Var.e, z9, new nt1(this, z9), yx1Var.getResourceProvider());
            }
        }
    }
}
