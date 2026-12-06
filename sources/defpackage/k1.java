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
        zn znVar;
        String str;
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                ((t1) obj).h();
                return;
            case 1:
                ((wj7) obj).run();
                return;
            case 2:
                ((p5) obj).dismiss();
                return;
            case 3:
                s6 s6Var = (s6) obj;
                a aVar = s6Var.b;
                t7 t7Var = (t7) view;
                if (t7Var.t()) {
                    if (aVar.v0.a()) {
                        t7Var.U(null, null);
                        return;
                    }
                    return;
                } else if (t7Var.v()) {
                    aVar.F(t7Var.T(true));
                    return;
                } else {
                    s6Var.o(((Integer) view.getTag()).intValue());
                    return;
                }
            case 4:
                n9 n9Var = (n9) obj;
                if (n9Var.e.size() == 1) {
                    new yz(n9Var.getContext(), null, null, (iz4) n9Var.e.get(0)).show();
                    return;
                } else {
                    new l9(n9Var.getContext()).show();
                    return;
                }
            case 5:
                hb hbVar = (hb) obj;
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(hbVar.getContext());
                String M0 = fg6.M0(2131742414, null);
                wd wdVar = alertDialog$Builder.a;
                wdVar.S = M0;
                wdVar.U = fg6.M0(2131742415, null);
                alertDialog$Builder.j(fg6.M0(2131747506, null), new wa(hbVar));
                alertDialog$Builder.g(fg6.M0(2131752563, null), null);
                alertDialog$Builder.o();
                return;
            case 6:
                lb lbVar = (lb) obj;
                TLRPC.TL_channelAdminLogEventsFilter tL_channelAdminLogEventsFilter = lbVar.P1;
                if (tL_channelAdminLogEventsFilter.join && tL_channelAdminLogEventsFilter.leave && tL_channelAdminLogEventsFilter.edit_rank && tL_channelAdminLogEventsFilter.invite && tL_channelAdminLogEventsFilter.ban && tL_channelAdminLogEventsFilter.unban && tL_channelAdminLogEventsFilter.kick && tL_channelAdminLogEventsFilter.unkick && tL_channelAdminLogEventsFilter.promote && tL_channelAdminLogEventsFilter.demote && tL_channelAdminLogEventsFilter.info && tL_channelAdminLogEventsFilter.settings && tL_channelAdminLogEventsFilter.pinned && tL_channelAdminLogEventsFilter.edit && tL_channelAdminLogEventsFilter.delete && tL_channelAdminLogEventsFilter.group_call && tL_channelAdminLogEventsFilter.invites) {
                    lbVar.P1 = null;
                }
                qm6 qm6Var = lbVar.R1;
                if (qm6Var != null && lbVar.Q1 != null && qm6Var.m() >= lbVar.Q1.size()) {
                    lbVar.R1 = null;
                }
                ig1 ig1Var = lbVar.X1;
                TLRPC.TL_channelAdminLogEventsFilter tL_channelAdminLogEventsFilter2 = lbVar.P1;
                qm6 qm6Var2 = lbVar.R1;
                dh1 dh1Var = ig1Var.a;
                dh1Var.w0 = tL_channelAdminLogEventsFilter2;
                dh1Var.y0 = qm6Var2;
                if (tL_channelAdminLogEventsFilter2 == null && qm6Var2 == null) {
                    dh1Var.J.setSubtitle(fg6.M0(2131751032, null));
                } else {
                    dh1Var.J.setSubtitle(fg6.M0(2131750870, null));
                }
                dh1Var.X0(true);
                lbVar.dismiss();
                return;
            case 7:
                ((ce) obj).dismiss();
                return;
            case 8:
                AtomicBoolean atomicBoolean = (AtomicBoolean) obj;
                atomicBoolean.set(!atomicBoolean.get());
                ((ni2) view).c(atomicBoolean.get(), true);
                return;
            case 9:
                ((hf3) obj).run();
                return;
            case 10:
                ((ws) obj).toggle();
                return;
            case 11:
                qw0 webView = ((m) obj).f.getWebView();
                if (webView != null) {
                    webView.reload();
                    return;
                }
                return;
            case 12:
                ((r00) obj).dismiss();
                return;
            case 13:
                z70 z70Var = (z70) obj;
                if (view == z70Var.e) {
                    xj.k(z70Var.getParentActivity(), null, new bu9(z70Var, (byte) 8));
                    return;
                }
                int i3 = ((y70) view).e;
                if (z70Var.Z() == 0 && i3 > 0) {
                    AlertDialog$Builder alertDialog$Builder2 = new AlertDialog$Builder(z70Var.getParentActivity());
                    String M02 = fg6.M0(2131748331, null);
                    wd wdVar2 = alertDialog$Builder2.a;
                    wdVar2.S = M02;
                    wdVar2.U = fg6.a0("AutoDeleteConfirmMessage", null, 2131753850, fg6.c0(i3 * 60));
                    alertDialog$Builder2.g(fg6.M0(2131752563, null), new b10((byte) 7));
                    alertDialog$Builder2.j(fg6.M0(2131751118, null), new o(z70Var, view, (byte) 16));
                    alertDialog$Builder2.o();
                    return;
                }
                z70Var.b0(view, true);
                return;
            case 14:
                ((rc0) obj).k0();
                return;
            case 15:
                ((gd0) obj).b(false);
                return;
            case 16:
                ((rz) obj).run();
                return;
            case 17:
                ((rz) obj).run();
                return;
            case 18:
                ChatActivityEnterView chatActivityEnterView = ((lx1) ((rr0) obj).d).a;
                int i4 = ChatActivityEnterView.W7;
                chatActivityEnterView.b1((TL_keyboard.KeyboardButton) view.getTag());
                return;
            case 19:
                ((k00) obj).run();
                return;
            case 20:
                ((tic) obj).run();
                return;
            case 21:
                ((ts0) obj).w.g0(1);
                return;
            case 22:
                rs0 rs0Var = ((vs0) obj).d;
                us0 us0Var = rs0Var.a;
                us0 us0Var2 = rs0Var.a;
                TLRPC.Dialog S0 = us0Var.getMessagesController().S0(us0Var.a);
                if (S0 != null && S0.top_message != 0 && !us0Var2.e0()) {
                    TLRPC.User X1 = us0Var2.getMessagesController().X1(Long.valueOf(us0Var2.a));
                    if (X1 != null && X1.bot_has_main_app) {
                        us0Var2.getMessagesController().H3(us0Var2, us0Var2.getMessagesController().X1(Long.valueOf(us0Var2.a)), null, us0Var2.getClassGuid(), null, false, false);
                        return;
                    } else {
                        us0Var2.h0(false);
                        return;
                    }
                }
                os0 os0Var = new os0(us0Var2, (byte) 1);
                if (us0Var2.e0()) {
                    us0Var2.getMessagesController().u5(os0Var, us0Var2.a);
                    return;
                } else {
                    os0Var.run();
                    return;
                }
            case 23:
                ((k31) ((h31) obj).o1).j();
                z31.e();
                return;
            case 24:
                ((x31) obj).f();
                return;
            case 25:
                b51 b51Var = (b51) obj;
                ao aoVar = b51Var.f;
                int i5 = b51Var.a;
                boolean z = b51Var.r;
                b51Var.r = !z;
                yk2 yk2Var = b51Var.h;
                if (!z) {
                    i = 2131753686;
                } else {
                    i = 2131753683;
                }
                yk2Var.c(fg6.M0(i, null), true, true);
                aoVar.a();
                if (b51Var.r) {
                    i2 = 2131753684;
                } else {
                    i2 = 2131753685;
                }
                aoVar.c(fg6.M0(i2, null), true, true);
                boolean z2 = b51Var.r;
                int i6 = b51Var.x;
                if (z2) {
                    b51Var.x = i6 | 1;
                } else {
                    b51Var.x = i6 & (-2);
                }
                qh7.s1(i5).Z3.edit().putInt("dialog_botflags" + b51Var.s, b51Var.x).apply();
                TL_account.toggleConnectedBotPaused toggleconnectedbotpaused = new TL_account.toggleConnectedBotPaused();
                toggleconnectedbotpaused.peer = qh7.s1(i5).j1(b51Var.s);
                toggleconnectedbotpaused.paused = b51Var.r;
                ConnectionsManager.getInstance(i5).sendRequest(toggleconnectedbotpaused, null);
                return;
            case 26:
                TL_account.TL_businessChatLink tL_businessChatLink = ((p51) obj).f;
                if (tL_businessChatLink != null) {
                    ul.g(tL_businessChatLink.link);
                    h41.b0(LaunchActivity.Q()).k(false).j();
                    return;
                }
                return;
            case 27:
                v71 v71Var = (v71) obj;
                AlertDialog$Builder alertDialog$Builder3 = new AlertDialog$Builder(v71Var.getContext());
                String M03 = fg6.M0(2131752056, null);
                if (TextUtils.isEmpty(v71Var.c.i)) {
                    str = "";
                } else {
                    str = " (" + ((Object) znVar.i) + ")";
                }
                String concat = M03.concat(str);
                wd wdVar3 = alertDialog$Builder3.a;
                wdVar3.S = concat;
                wdVar3.U = fg6.M0(2131744413, null);
                alertDialog$Builder3.j(v71Var.b.i, new wh0(v71Var, (byte) 22));
                alertDialog$Builder3.g(fg6.M0(2131752563, null), null);
                v71Var.d.showDialog(wdVar3);
                View f = wdVar3.f(-1);
                if (f instanceof TextView) {
                    int i7 = svb.p7;
                    qwb.X((TextView) f, i7, null);
                    f.setBackground(svb.I0(ul.M(6.0f), svb.r1(0.12f, svb.x0(null, i7, false))));
                    return;
                }
                return;
            case 28:
                d81 d81Var = (d81) ((b81) obj).f;
                d81Var.M = !d81Var.M;
                d81Var.A0(true);
                d81Var.y0();
                return;
            default:
                r81 r81Var = (r81) obj;
                switch (r81Var.f) {
                    case 0:
                        ((s81) r81Var.h).r.G.g(null, (g81) r81Var.getTag(), true);
                        return;
                    default:
                        ((x81) r81Var.h).n.G.g(null, (g81) r81Var.getTag(), true);
                        return;
                }
        }
    }
}
