package defpackage;

import android.text.TextUtils;
import android.view.View;
import android.widget.TextView;
import java.util.concurrent.atomic.AtomicBoolean;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_account;
import org.telegram.tgnet.tl.TL_keyboard;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.a;
import org.telegram.ui.Components.ChatActivityEnterView;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.m;
public final class k1 implements View.OnClickListener {
    public final byte a;
    public final Object b;

    public k1(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override
    public final void onClick(View view) {
        int i;
        int i2;
        un unVar;
        String str;
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                ((t1) obj).h();
                return;
            case 1:
                ((qj7) obj).run();
                return;
            case 2:
                ((p5) obj).dismiss();
                return;
            case 3:
                r6 r6Var = (r6) obj;
                a aVar = r6Var.b;
                s7 s7Var = (s7) view;
                if (s7Var.t()) {
                    if (aVar.v0.a()) {
                        s7Var.U(null, null);
                        return;
                    }
                    return;
                } else if (s7Var.v()) {
                    aVar.F(s7Var.T(true));
                    return;
                } else {
                    r6Var.o(((Integer) view.getTag()).intValue());
                    return;
                }
            case 4:
                m9 m9Var = (m9) obj;
                if (m9Var.e.size() == 1) {
                    new tz(m9Var.getContext(), null, null, (cz4) m9Var.e.get(0)).show();
                    return;
                } else {
                    new k9(m9Var.getContext()).show();
                    return;
                }
            case 5:
                fb fbVar = (fb) obj;
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(fbVar.getContext());
                String M0 = ag6.M0(2131742413, null);
                qd qdVar = alertDialog$Builder.a;
                qdVar.S = M0;
                qdVar.U = ag6.M0(2131742414, null);
                alertDialog$Builder.j(ag6.M0(2131747505, null), new ua(fbVar));
                alertDialog$Builder.g(ag6.M0(2131752562, null), null);
                alertDialog$Builder.o();
                return;
            case 6:
                jb jbVar = (jb) obj;
                TLRPC.TL_channelAdminLogEventsFilter tL_channelAdminLogEventsFilter = jbVar.P1;
                if (tL_channelAdminLogEventsFilter.join && tL_channelAdminLogEventsFilter.leave && tL_channelAdminLogEventsFilter.edit_rank && tL_channelAdminLogEventsFilter.invite && tL_channelAdminLogEventsFilter.ban && tL_channelAdminLogEventsFilter.unban && tL_channelAdminLogEventsFilter.kick && tL_channelAdminLogEventsFilter.unkick && tL_channelAdminLogEventsFilter.promote && tL_channelAdminLogEventsFilter.demote && tL_channelAdminLogEventsFilter.info && tL_channelAdminLogEventsFilter.settings && tL_channelAdminLogEventsFilter.pinned && tL_channelAdminLogEventsFilter.edit && tL_channelAdminLogEventsFilter.delete && tL_channelAdminLogEventsFilter.group_call && tL_channelAdminLogEventsFilter.invites) {
                    jbVar.P1 = null;
                }
                lm6 lm6Var = jbVar.R1;
                if (lm6Var != null && jbVar.Q1 != null && lm6Var.m() >= jbVar.Q1.size()) {
                    jbVar.R1 = null;
                }
                cg1 cg1Var = jbVar.X1;
                TLRPC.TL_channelAdminLogEventsFilter tL_channelAdminLogEventsFilter2 = jbVar.P1;
                lm6 lm6Var2 = jbVar.R1;
                xg1 xg1Var = cg1Var.a;
                xg1Var.w0 = tL_channelAdminLogEventsFilter2;
                xg1Var.y0 = lm6Var2;
                if (tL_channelAdminLogEventsFilter2 == null && lm6Var2 == null) {
                    xg1Var.J.setSubtitle(ag6.M0(2131751031, null));
                } else {
                    xg1Var.J.setSubtitle(ag6.M0(2131750869, null));
                }
                xg1Var.X0(true);
                jbVar.dismiss();
                return;
            case 7:
                ((wd) obj).dismiss();
                return;
            case 8:
                AtomicBoolean atomicBoolean = (AtomicBoolean) obj;
                atomicBoolean.set(!atomicBoolean.get());
                ((ii2) view).c(atomicBoolean.get(), true);
                return;
            case 9:
                ((bf3) obj).run();
                return;
            case 10:
                ((rs) obj).toggle();
                return;
            case 11:
                lw0 webView = ((m) obj).f.getWebView();
                if (webView != null) {
                    webView.reload();
                    return;
                }
                return;
            case 12:
                ((m00) obj).dismiss();
                return;
            case 13:
                u70 u70Var = (u70) obj;
                if (view == u70Var.e) {
                    rj.k(u70Var.getParentActivity(), null, new qt9(u70Var, (byte) 8));
                    return;
                }
                int i3 = ((t70) view).e;
                if (u70Var.Z() == 0 && i3 > 0) {
                    AlertDialog$Builder alertDialog$Builder2 = new AlertDialog$Builder(u70Var.getParentActivity());
                    String M02 = ag6.M0(2131748330, null);
                    qd qdVar2 = alertDialog$Builder2.a;
                    qdVar2.S = M02;
                    qdVar2.U = ag6.a0("AutoDeleteConfirmMessage", null, 2131753850, ag6.c0(i3 * 60));
                    alertDialog$Builder2.g(ag6.M0(2131752562, null), new w00((byte) 7));
                    alertDialog$Builder2.j(ag6.M0(2131751117, null), new o(u70Var, view, (byte) 16));
                    alertDialog$Builder2.o();
                    return;
                }
                u70Var.b0(view, true);
                return;
            case 14:
                ((mc0) obj).k0();
                return;
            case 15:
                ((bd0) obj).b(false);
                return;
            case 16:
                ((mz) obj).run();
                return;
            case 17:
                ((mz) obj).run();
                return;
            case 18:
                ChatActivityEnterView chatActivityEnterView = ((gx1) ((mr0) obj).d).a;
                int i4 = ChatActivityEnterView.Y7;
                chatActivityEnterView.b1((TL_keyboard.KeyboardButton) view.getTag());
                return;
            case 19:
                ((f00) obj).run();
                return;
            case 20:
                ((mic) obj).run();
                return;
            case 21:
                ((os0) obj).w.g0(1);
                return;
            case 22:
                ms0 ms0Var = ((qs0) obj).d;
                ps0 ps0Var = ms0Var.a;
                ps0 ps0Var2 = ms0Var.a;
                TLRPC.Dialog S0 = ps0Var.getMessagesController().S0(ps0Var.a);
                if (S0 != null && S0.top_message != 0 && !ps0Var2.e0()) {
                    TLRPC.User X1 = ps0Var2.getMessagesController().X1(Long.valueOf(ps0Var2.a));
                    if (X1 != null && X1.bot_has_main_app) {
                        ps0Var2.getMessagesController().H3(ps0Var2, ps0Var2.getMessagesController().X1(Long.valueOf(ps0Var2.a)), null, ps0Var2.getClassGuid(), null, false, false);
                        return;
                    } else {
                        ps0Var2.h0(false);
                        return;
                    }
                }
                js0 js0Var = new js0(ps0Var2, (byte) 1);
                if (ps0Var2.e0()) {
                    ps0Var2.getMessagesController().u5(js0Var, ps0Var2.a);
                    return;
                } else {
                    js0Var.run();
                    return;
                }
            case 23:
                ((f31) ((c31) obj).o1).j();
                u31.e();
                return;
            case 24:
                ((s31) obj).f();
                return;
            case 25:
                w41 w41Var = (w41) obj;
                vn vnVar = w41Var.f;
                int i5 = w41Var.a;
                boolean z = w41Var.r;
                w41Var.r = !z;
                tk2 tk2Var = w41Var.h;
                if (!z) {
                    i = 2131753686;
                } else {
                    i = 2131753683;
                }
                tk2Var.c(ag6.M0(i, null), true, true);
                vnVar.a();
                if (w41Var.r) {
                    i2 = 2131753684;
                } else {
                    i2 = 2131753685;
                }
                vnVar.c(ag6.M0(i2, null), true, true);
                boolean z2 = w41Var.r;
                int i6 = w41Var.x;
                if (z2) {
                    w41Var.x = i6 | 1;
                } else {
                    w41Var.x = i6 & (-2);
                }
                kh7.s1(i5).Z3.edit().putInt("dialog_botflags" + w41Var.s, w41Var.x).apply();
                TL_account.toggleConnectedBotPaused toggleconnectedbotpaused = new TL_account.toggleConnectedBotPaused();
                toggleconnectedbotpaused.peer = kh7.s1(i5).j1(w41Var.s);
                toggleconnectedbotpaused.paused = w41Var.r;
                ConnectionsManager.getInstance(i5).sendRequest(toggleconnectedbotpaused, null);
                return;
            case 26:
                TL_account.TL_businessChatLink tL_businessChatLink = ((k51) obj).f;
                if (tL_businessChatLink != null) {
                    pl.g(tL_businessChatLink.link);
                    c41.b0(LaunchActivity.Q()).k(false).j();
                    return;
                }
                return;
            case 27:
                q71 q71Var = (q71) obj;
                AlertDialog$Builder alertDialog$Builder3 = new AlertDialog$Builder(q71Var.getContext());
                String M03 = ag6.M0(2131752055, null);
                if (TextUtils.isEmpty(q71Var.c.i)) {
                    str = "";
                } else {
                    str = " (" + ((Object) unVar.i) + ")";
                }
                String concat = M03.concat(str);
                qd qdVar3 = alertDialog$Builder3.a;
                qdVar3.S = concat;
                qdVar3.U = ag6.M0(2131744412, null);
                alertDialog$Builder3.j(q71Var.b.i, new bh0(q71Var, (byte) 23));
                alertDialog$Builder3.g(ag6.M0(2131752562, null), null);
                q71Var.d.showDialog(qdVar3);
                View c = qdVar3.c(-1);
                if (c instanceof TextView) {
                    int i7 = lvb.p7;
                    jwb.X((TextView) c, i7, null);
                    c.setBackground(lvb.H0(pl.M(6.0f), lvb.p1(0.12f, lvb.w0(null, i7, false))));
                    return;
                }
                return;
            case 28:
                y71 y71Var = (y71) ((w71) obj).f;
                y71Var.M = !y71Var.M;
                y71Var.A0(true);
                y71Var.y0();
                return;
            default:
                m81 m81Var = (m81) obj;
                switch (m81Var.f) {
                    case 0:
                        ((n81) m81Var.h).r.G.i(null, (b81) m81Var.getTag(), true);
                        return;
                    default:
                        ((s81) m81Var.h).n.G.i(null, (b81) m81Var.getTag(), true);
                        return;
                }
        }
    }
}
