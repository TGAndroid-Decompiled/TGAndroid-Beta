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
public final class mt1 extends d6 {
    public final Context a;
    public final wx1 b;

    public mt1(wx1 wx1Var, Context context) {
        this.b = wx1Var;
        this.a = context;
    }

    @Override
    public final void b(int i) {
        boolean z;
        boolean z2;
        TLRPC.User user;
        TLRPC.ChatFull chatFull;
        TLRPC.User b2;
        boolean z3;
        boolean z4;
        int i2;
        z6c z6cVar;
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
        zjc zjcVar;
        wx1 wx1Var = this.b;
        SparseArray[] sparseArrayArr = wx1Var.u6;
        SparseArray[] sparseArrayArr2 = wx1Var.t6;
        SparseArray[] sparseArrayArr3 = wx1Var.s6;
        if (i != -2 && i != 75 && i != -1 && (zjcVar = wx1Var.r0) != null && zjcVar.y > 0.0f) {
            zjcVar.d();
        }
        boolean z7 = true;
        if (i == -1) {
            if (!wx1Var.Md.f) {
                aVar = ((e) wx1Var).actionBar;
                if (aVar.E()) {
                    wx1Var.R5(false);
                    return;
                } else if (wx1Var.k4 == 5 && (wx1Var.Q6.isEmpty() || wx1Var.w4 == 0)) {
                    wx1Var.Fc();
                    return;
                } else if (wx1Var.k4 == 6 && wx1Var.e0.D()) {
                    wx1Var.jc(new Runnable(this) {
                        public final mt1 b;

                        {
                            this.b = this;
                        }

                        @Override
                        public final void run() {
                            byte b = r2;
                            mt1 mt1Var = this.b;
                            switch (b) {
                                case 0:
                                    mt1Var.b.finishFragment();
                                    return;
                                default:
                                    wx1 wx1Var2 = mt1Var.b;
                                    Intent intent = new Intent(wx1Var2.getParentActivity(), LaunchActivity.class);
                                    intent.setAction("android.intent.action.SEND");
                                    intent.setType("text/plain");
                                    intent.putExtra("android.intent.extra.TEXT", wx1Var2.i4.link);
                                    wx1Var2.startActivityForResult(intent, 500);
                                    return;
                            }
                        }
                    });
                    return;
                } else if (!wx1Var.p5(true, true)) {
                    wx1Var.finishFragment();
                    return;
                } else {
                    return;
                }
            }
            wx1Var.Ra();
        } else if (i == 59) {
            if (wx1Var.getUserConfig().e() == wx1Var.p6) {
                wx1Var.getMessagesController().h5(true);
                wx1Var.t1.e(false, true);
                return;
            }
            gic gicVar = wx1Var.getMessagesController().m4;
            gicVar.getClass();
            TLMethod_channels_toggleViewForumAsMessages tLMethod_channels_toggleViewForumAsMessages = new TLMethod_channels_toggleViewForumAsMessages();
            tLMethod_channels_toggleViewForumAsMessages.channel = gicVar.getMessagesController().j1(-wx1Var.p6);
            tLMethod_channels_toggleViewForumAsMessages.enabled = false;
            gicVar.getConnectionsManager().sendRequest(tLMethod_channels_toggleViewForumAsMessages, new aja(gicVar, (byte) 14));
            gjc.U0(wx1Var);
        } else {
            String str = null;
            qh7 qh7Var = null;
            if (i == 10) {
                SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
                long j3 = 0;
                for (int i9 = 1; i9 >= 0; i9--) {
                    ArrayList arrayList = new ArrayList();
                    for (int i10 = 0; i10 < sparseArrayArr2[i9].size(); i10++) {
                        arrayList.add(Integer.valueOf(sparseArrayArr2[i9].keyAt(i10)));
                    }
                    if (wx1Var.h == null) {
                        Collections.sort(arrayList);
                    } else {
                        Collections.sort(arrayList, Collections.reverseOrder());
                    }
                    for (int i11 = 0; i11 < arrayList.size(); i11++) {
                        qh7 qh7Var2 = (qh7) sparseArrayArr2[i9].get(((Integer) arrayList.get(i11)).intValue());
                        if (spannableStringBuilder.length() != 0) {
                            spannableStringBuilder.append((CharSequence) "\n\n");
                        }
                        if (arrayList.size() != 1 && ((user2 = wx1Var.f) == null || !user2.self)) {
                            z6 = true;
                        } else {
                            z6 = false;
                        }
                        spannableStringBuilder.append((CharSequence) wx1.f7(j3, qh7Var2, z6));
                        j3 = qh7Var2.d1();
                    }
                }
                if (spannableStringBuilder.length() != 0) {
                    cn.g(spannableStringBuilder);
                    wx1Var.o6();
                    wx1Var.R3.j(58, 0L, null);
                }
                wx1Var.R5(false);
            } else if (i == 12) {
                if (wx1Var.getParentActivity() != null) {
                    wx1Var.Z5(null, null, false);
                }
            } else if (i == 11) {
                wx1Var.ya(true);
            } else if (i == 69) {
                wx1Var.cc();
            } else if (i == 70) {
                TLRPC.Chat chat = wx1Var.e;
                if (chat != null) {
                    wx1Var.presentFragment(wx1.oa(-chat.linked_monoforum_id));
                }
            } else if (i == 72) {
                long j4 = wx1Var.p6;
                if (fh2.p0(wx1Var.e)) {
                    i8 = ((e) wx1Var).currentAccount;
                    if (fh2.A(i8, wx1Var.e, 24)) {
                        j4 = wx1Var.w4;
                        j2 = wx1Var.p6;
                        long j5 = j4;
                        i7 = ((e) wx1Var).currentAccount;
                        zfb.v(i7, false).h0(j5, j2, false, false);
                    }
                }
                j2 = 0;
                long j52 = j4;
                i7 = ((e) wx1Var).currentAccount;
                zfb.v(i7, false).h0(j52, j2, false, false);
            } else if (i == 71) {
                long j6 = wx1Var.p6;
                if (fh2.p0(wx1Var.e)) {
                    i6 = ((e) wx1Var).currentAccount;
                    if (fh2.A(i6, wx1Var.e, 24)) {
                        j6 = wx1Var.w4;
                        j = wx1Var.p6;
                        long j7 = j6;
                        i5 = ((e) wx1Var).currentAccount;
                        zfb.v(i5, false).z(j7, j, new eq1(this, j7, j, (byte) 1));
                    }
                }
                j = 0;
                long j72 = j6;
                i5 = ((e) wx1Var).currentAccount;
                zfb.v(i5, false).z(j72, j, new eq1(this, j72, j, (byte) 1));
            } else if (i == 28) {
                if (wx1Var.ec == null) {
                    wx1Var.Jc();
                } else {
                    wx1Var.P7();
                }
            } else if (i == 25) {
                ArrayList arrayList2 = new ArrayList();
                for (int i12 = 1; i12 >= 0; i12--) {
                    for (int i13 = 0; i13 < sparseArrayArr3[i12].size(); i13++) {
                        arrayList2.add((qh7) sparseArrayArr3[i12].valueAt(i13));
                    }
                    sparseArrayArr3[i12].clear();
                    sparseArrayArr2[i12].clear();
                    sparseArrayArr[i12].clear();
                }
                if (wx1Var.B6 > 0) {
                    z5 = true;
                } else {
                    z5 = false;
                }
                wx1Var.H7();
                wx1Var.vd(0, true);
                wx1Var.Vd(false);
                MediaController.d0(wx1Var.getParentActivity(), wx1Var.getAccountInstance(), arrayList2, new kt1((byte) 0, this, z5));
            } else if (i == 13) {
                if (wx1Var.getParentActivity() != null) {
                    wx1Var.showDialog(el.S(wx1Var.getParentActivity(), wx1Var.h, wx1Var.Ma).a);
                }
            } else if (i != 15 && i != 16 && i != 26) {
                if (i == 17) {
                    if (wx1Var.f != null && wx1Var.getParentActivity() != null) {
                        TextView textView = wx1Var.e2;
                        if (textView != null && textView.getTag() != null) {
                            wx1Var.dc(((Integer) wx1Var.e2.getTag()).intValue(), null);
                            return;
                        }
                        Bundle bundle = new Bundle();
                        bundle.putLong("user_id", wx1Var.f.id);
                        bundle.putBoolean("addContact", true);
                        wx1Var.presentFragment(new zy2(bundle));
                    }
                } else if (i == 18) {
                    wx1Var.Uc(false);
                } else if (i == 24) {
                    try {
                        i57 mediaDataController = wx1Var.getMediaDataController();
                        long j8 = wx1Var.f.id;
                        Pattern pattern = i57.X1;
                        mediaDataController.A0(j8, 0, null);
                    } catch (Exception e) {
                        rk4.g(e, true);
                    }
                } else if (i == 29) {
                    if (fh2.N(wx1Var.e)) {
                        jr0 jr0Var = new jr0(wx1Var.p6);
                        TL_stories.TL_premium_boostsStatus tL_premium_boostsStatus = wx1Var.W1;
                        jr0Var.X = tL_premium_boostsStatus;
                        if (tL_premium_boostsStatus != null) {
                            jr0Var.getMessagesController().I0().b(jr0Var.V, jr0Var.X, new ar0(jr0Var, (byte) 0));
                        }
                        wx1Var.presentFragment(jr0Var);
                        return;
                    }
                    wx1Var.getNotificationCenter().k(v28.t3, Long.valueOf(wx1Var.p6));
                } else if (i == 21) {
                    int i14 = gs9.u1;
                    int currentAccount = wx1Var.getCurrentAccount();
                    Activity parentActivity = wx1Var.getParentActivity();
                    long a = wx1Var.a();
                    if (parentActivity != null) {
                        gs9.z0(currentAccount, parentActivity, a, false, false, new ArrayList(), null, null, new byte[0], null, null);
                    }
                } else if (i == 22) {
                    for (int i15 = 0; i15 < 2; i15++) {
                        for (int i16 = 0; i16 < sparseArrayArr[i15].size(); i16++) {
                            qh7 qh7Var3 = (qh7) sparseArrayArr[i15].valueAt(i16);
                            wx1Var.getMediaDataController().d(2, qh7Var3, qh7Var3.I0(), (int) (System.currentTimeMillis() / 1000), !wx1Var.v6);
                        }
                    }
                    wx1Var.R5(false);
                } else if (i == 23) {
                    for (int i17 = 1; i17 >= 0; i17--) {
                        if (qh7Var == null && sparseArrayArr3[i17].size() == 1) {
                            ArrayList arrayList3 = new ArrayList();
                            for (int i18 = 0; i18 < sparseArrayArr3[i17].size(); i18++) {
                                arrayList3.add(Integer.valueOf(sparseArrayArr3[i17].keyAt(i18)));
                            }
                            qh7Var = (qh7) wx1Var.K6[i17].get(((Integer) arrayList3.get(0)).intValue());
                        }
                        sparseArrayArr3[i17].clear();
                        sparseArrayArr2[i17].clear();
                        sparseArrayArr[i17].clear();
                    }
                    if (qh7Var != null && qh7Var.O4()) {
                        wx1Var.z5 = qh7Var;
                        wx1Var.bb(109);
                    } else {
                        wx1Var.Pc(qh7Var, false);
                    }
                    wx1Var.H7();
                    wx1Var.vd(0, true);
                    wx1Var.Vd(false);
                } else if (i == 64) {
                    i3 = ((e) wx1Var).currentAccount;
                    uh9 c = vh9.f(i3).c(wx1Var.k7());
                    Activity parentActivity2 = wx1Var.getParentActivity();
                    i4 = ((e) wx1Var).currentAccount;
                    rh9.o0(parentActivity2, i4, wx1Var.j4, c, wx1Var.getResourceProvider(), new x0(this, c, (byte) 26));
                } else if (i == 14) {
                    c8 c8Var = new c8(0, wx1Var.getResourceProvider(), this.a, true, true);
                    c8Var.k(uo6.M0(2131753906, null), 2131231504, null);
                    c8Var.setOnClickListener(new x91(this, (byte) 10));
                    t7 t7Var = wx1Var.n0;
                    r6 r6Var = wx1Var.k0;
                    r6Var.a();
                    t7Var.U(c8Var, r6Var.m);
                } else if (i == 30) {
                    wx1Var.getSendMessagesHelper().q0(cpa.b("/help", wx1Var.p6, null, null, null, false, null, null, null, true, 0, 0, null, false));
                } else if (i == 31) {
                    wx1Var.getSendMessagesHelper().q0(cpa.b("/settings", wx1Var.p6, null, null, null, false, null, null, null, true, 0, 0, null, false));
                } else if (i == 40) {
                    if (wx1Var.q8()) {
                        str = "";
                    }
                    wx1Var.Ja(str);
                } else if (i == 62) {
                    wx1Var.getMessagesController().o4.K(wx1Var.a(), false, true);
                    if (!wx1Var.getMessagesController().o4.L(wx1Var.a(), true)) {
                        wx1Var.Od(true);
                    }
                } else if (i != 32 && i != 33) {
                    if (i == 27) {
                        wx1Var.lc();
                    } else if (i == 60) {
                        if (wx1Var.v4 != null) {
                            gic gicVar2 = wx1Var.getMessagesController().m4;
                            long j9 = wx1Var.e.id;
                            TLRPC.TL_forumTopic tL_forumTopic = wx1Var.v4;
                            int i19 = tL_forumTopic.id;
                            tL_forumTopic.closed = true;
                            gicVar2.A(i19, j9, true);
                            wx1Var.Pd();
                            wx1Var.cd(false);
                            wx1Var.Od(true);
                        }
                    } else if (i == 61) {
                        gjc.U0(wx1Var);
                    } else if (i == 65) {
                        cn.g(wx1Var.i4.link);
                        b61.b0(LaunchActivity.R()).k(false).j();
                    } else if (i == 66) {
                        Runnable runnable = new Runnable(this) {
                            public final mt1 b;

                            {
                                this.b = this;
                            }

                            @Override
                            public final void run() {
                                byte b = r2;
                                mt1 mt1Var = this.b;
                                switch (b) {
                                    case 0:
                                        mt1Var.b.finishFragment();
                                        return;
                                    default:
                                        wx1 wx1Var2 = mt1Var.b;
                                        Intent intent = new Intent(wx1Var2.getParentActivity(), LaunchActivity.class);
                                        intent.setAction("android.intent.action.SEND");
                                        intent.setType("text/plain");
                                        intent.putExtra("android.intent.extra.TEXT", wx1Var2.i4.link);
                                        wx1Var2.startActivityForResult(intent, 500);
                                        return;
                                }
                            }
                        };
                        if (wx1Var.e0.D()) {
                            wx1Var.jc(runnable);
                        } else {
                            runnable.run();
                        }
                    } else if (i == 67) {
                        Activity parentActivity3 = wx1Var.getParentActivity();
                        i2 = ((e) wx1Var).currentAccount;
                        TL_account.TL_businessChatLink tL_businessChatLink = wx1Var.i4;
                        z6cVar = ((e) wx1Var).resourceProvider;
                        l71.n0(parentActivity3, i2, tL_businessChatLink, z6cVar);
                    } else if (i == 68) {
                        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, wx1Var.getResourceProvider(), wx1Var.getParentActivity());
                        String M0 = uo6.M0(2131752650, null);
                        ef efVar = alertDialog$Builder.a;
                        efVar.V = M0;
                        efVar.X = uo6.M0(2131752651, null);
                        alertDialog$Builder.j(uo6.M0(2131745885, null), new ye1(this, (byte) 9));
                        alertDialog$Builder.g(uo6.M0(2131752532, null), null);
                        wx1Var.showDialog(efVar);
                        TextView textView2 = (TextView) efVar.d(-1);
                        if (textView2 != null) {
                            f8c.X(textView2, d7c.k7, wx1Var.getResourceProvider());
                        }
                    } else if (i == 75) {
                        if (wx1Var.s8() && wx1Var.J6() != null) {
                            cn.x1(wx1Var.q1);
                            wx1Var.r0.requestLayout();
                            zjc zjcVar2 = wx1Var.r0;
                            zjcVar2.n();
                            zjcVar2.a(1.0f, 0.0f);
                        }
                    } else if (i == 73) {
                        mhc m0 = mhc.m0(-wx1Var.p6, 0L);
                        m0.H = wx1Var;
                        wx1Var.presentFragment(m0);
                    } else if (i == 888) {
                        wx1Var.dumpCanvas();
                    } else if (i == 889) {
                        HashSet hashSet = o.g1;
                        b61.b0(wx1Var).t("No rich message copied", null).j();
                    }
                } else if (wx1Var.f != null && wx1Var.getParentActivity() != null) {
                    TLRPC.User user3 = wx1Var.f;
                    if (i == 33) {
                        z3 = true;
                    } else {
                        z3 = false;
                    }
                    TLRPC.UserFull userFull = wx1Var.y8;
                    if (userFull != null && userFull.video_calls_available) {
                        z4 = true;
                    } else {
                        z4 = false;
                    }
                    t6d.m(user3, z3, z4, wx1Var.getParentActivity(), wx1Var.getMessagesController().c2(wx1Var.f.id), wx1Var.getAccountInstance());
                }
            } else if (wx1Var.getParentActivity() != null) {
                if (i == 15 && fh2.p0(wx1Var.e)) {
                    if (wx1Var.w4 != 0 && (b2 = wx1Var.getMessagesController().b2(Long.valueOf(wx1Var.w4))) != null) {
                        el.q(wx1Var, -1, b2, wx1Var.e, true, new e31(this, b2, (byte) 17), wx1Var.getResourceProvider());
                        return;
                    }
                    return;
                }
                TLRPC.ChatFull chatFull2 = wx1Var.x8;
                if (chatFull2 != null && chatFull2.can_delete_channel) {
                    z = true;
                } else {
                    z = false;
                }
                if (i != 26) {
                    int i20 = 15;
                    if (i == 15) {
                        if (wx1Var.h != null || (((user = wx1Var.f) == null || lvc.D(user) || lvc.z(wx1Var.f)) && ((chatFull = wx1Var.x8) == null || !chatFull.can_delete_channel))) {
                            i20 = 15;
                        }
                    }
                    if (i == i20) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    TLRPC.Chat chat2 = wx1Var.e;
                    boolean z8 = z2;
                    TLRPC.User user4 = wx1Var.f;
                    if (wx1Var.h == null) {
                        z7 = false;
                    }
                    el.r(wx1Var, z8, chat2, user4, z7, true, false, z, new ri(this, i, z));
                    return;
                }
                boolean z9 = z;
                el.q(wx1Var, -1, wx1Var.f, wx1Var.e, z9, new lt1(this, z9), wx1Var.getResourceProvider());
            }
        }
    }
}
