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
        tn tnVar;
        String str;
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                ((t1) obj).h();
                return;
            case 1:
                ((fj7) obj).run();
                return;
            case 2:
                ((p5) obj).dismiss();
                return;
            case 3:
                r6 r6Var = (r6) obj;
                a aVar = r6Var.b;
                r7 r7Var = (r7) view;
                if (r7Var.t()) {
                    if (aVar.v0.a()) {
                        r7Var.U(null, null);
                        return;
                    }
                    return;
                } else if (r7Var.v()) {
                    aVar.F(r7Var.T(true));
                    return;
                } else {
                    r6Var.o(((Integer) view.getTag()).intValue());
                    return;
                }
            case 4:
                l9 l9Var = (l9) obj;
                if (l9Var.e.size() == 1) {
                    new sz(l9Var.getContext(), null, null, (ty4) l9Var.e.get(0)).show();
                    return;
                } else {
                    new j9(l9Var.getContext()).show();
                    return;
                }
            case 5:
                fb fbVar = (fb) obj;
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(fbVar.getContext());
                String M0 = pf6.M0(2131742458, null);
                pd pdVar = alertDialog$Builder.a;
                pdVar.S = M0;
                pdVar.U = pf6.M0(2131742459, null);
                alertDialog$Builder.j(pf6.M0(2131747545, null), new ua(fbVar));
                alertDialog$Builder.g(pf6.M0(2131752562, null), null);
                alertDialog$Builder.o();
                return;
            case 6:
                jb jbVar = (jb) obj;
                TLRPC.TL_channelAdminLogEventsFilter tL_channelAdminLogEventsFilter = jbVar.P1;
                if (tL_channelAdminLogEventsFilter.join && tL_channelAdminLogEventsFilter.leave && tL_channelAdminLogEventsFilter.edit_rank && tL_channelAdminLogEventsFilter.invite && tL_channelAdminLogEventsFilter.ban && tL_channelAdminLogEventsFilter.unban && tL_channelAdminLogEventsFilter.kick && tL_channelAdminLogEventsFilter.unkick && tL_channelAdminLogEventsFilter.promote && tL_channelAdminLogEventsFilter.demote && tL_channelAdminLogEventsFilter.info && tL_channelAdminLogEventsFilter.settings && tL_channelAdminLogEventsFilter.pinned && tL_channelAdminLogEventsFilter.edit && tL_channelAdminLogEventsFilter.delete && tL_channelAdminLogEventsFilter.group_call && tL_channelAdminLogEventsFilter.invites) {
                    jbVar.P1 = null;
                }
                am6 am6Var = jbVar.R1;
                if (am6Var != null && jbVar.Q1 != null && am6Var.m() >= jbVar.Q1.size()) {
                    jbVar.R1 = null;
                }
                cg1 cg1Var = jbVar.X1;
                TLRPC.TL_channelAdminLogEventsFilter tL_channelAdminLogEventsFilter2 = jbVar.P1;
                am6 am6Var2 = jbVar.R1;
                xg1 xg1Var = cg1Var.a;
                xg1Var.w0 = tL_channelAdminLogEventsFilter2;
                xg1Var.y0 = am6Var2;
                if (tL_channelAdminLogEventsFilter2 == null && am6Var2 == null) {
                    xg1Var.J.setSubtitle(pf6.M0(2131751031, null));
                } else {
                    xg1Var.J.setSubtitle(pf6.M0(2131750869, null));
                }
                xg1Var.X0(true);
                jbVar.dismiss();
                return;
            case 7:
                ((vd) obj).dismiss();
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
                ((qs) obj).toggle();
                return;
            case 11:
                kw0 webView = ((m) obj).f.getWebView();
                if (webView != null) {
                    webView.reload();
                    return;
                }
                return;
            case 12:
                ((l00) obj).dismiss();
                return;
            case 13:
                t70 t70Var = (t70) obj;
                if (view == t70Var.e) {
                    qj.k(t70Var.getParentActivity(), null, new ls9(t70Var, (byte) 8));
                    return;
                }
                int i3 = ((s70) view).e;
                if (t70Var.Z() == 0 && i3 > 0) {
                    AlertDialog$Builder alertDialog$Builder2 = new AlertDialog$Builder(t70Var.getParentActivity());
                    String M02 = pf6.M0(2131748330, null);
                    pd pdVar2 = alertDialog$Builder2.a;
                    pdVar2.S = M02;
                    pdVar2.U = pf6.a0("AutoDeleteConfirmMessage", null, 2131753850, pf6.c0(i3 * 60));
                    alertDialog$Builder2.g(pf6.M0(2131752562, null), new v00((byte) 7));
                    alertDialog$Builder2.j(pf6.M0(2131751117, null), new o(t70Var, view, (byte) 16));
                    alertDialog$Builder2.o();
                    return;
                }
                t70Var.b0(view, true);
                return;
            case 14:
                ((lc0) obj).k0();
                return;
            case 15:
                ((ad0) obj).b(false);
                return;
            case 16:
                ((lz) obj).run();
                return;
            case 17:
                ((lz) obj).run();
                return;
            case 18:
                ChatActivityEnterView chatActivityEnterView = ((gx1) ((lr0) obj).d).a;
                int i4 = ChatActivityEnterView.Y7;
                chatActivityEnterView.c1((TL_keyboard.KeyboardButton) view.getTag());
                return;
            case 19:
                ((e00) obj).run();
                return;
            case 20:
                ((xgc) obj).run();
                return;
            case 21:
                ((ns0) obj).w.g0(1);
                return;
            case 22:
                ls0 ls0Var = ((ps0) obj).d;
                os0 os0Var = ls0Var.a;
                os0 os0Var2 = ls0Var.a;
                TLRPC.Dialog S0 = os0Var.getMessagesController().S0(os0Var.a);
                if (S0 != null && S0.top_message != 0 && !os0Var2.e0()) {
                    TLRPC.User X1 = os0Var2.getMessagesController().X1(Long.valueOf(os0Var2.a));
                    if (X1 != null && X1.bot_has_main_app) {
                        os0Var2.getMessagesController().F3(os0Var2, os0Var2.getMessagesController().X1(Long.valueOf(os0Var2.a)), null, os0Var2.getClassGuid(), null, false, false);
                        return;
                    } else {
                        os0Var2.h0(false);
                        return;
                    }
                }
                is0 is0Var = new is0(os0Var2, (byte) 1);
                if (os0Var2.e0()) {
                    os0Var2.getMessagesController().s5(is0Var, os0Var2.a);
                    return;
                } else {
                    is0Var.run();
                    return;
                }
            case 23:
                ((e31) ((b31) obj).o1).j();
                t31.e();
                return;
            case 24:
                ((r31) obj).f();
                return;
            case 25:
                v41 v41Var = (v41) obj;
                un unVar = v41Var.f;
                int i5 = v41Var.a;
                boolean z = v41Var.r;
                v41Var.r = !z;
                tk2 tk2Var = v41Var.h;
                if (!z) {
                    i = 2131753686;
                } else {
                    i = 2131753683;
                }
                tk2Var.c(pf6.M0(i, null), true, true);
                unVar.a();
                if (v41Var.r) {
                    i2 = 2131753684;
                } else {
                    i2 = 2131753685;
                }
                unVar.c(pf6.M0(i2, null), true, true);
                boolean z2 = v41Var.r;
                int i6 = v41Var.x;
                if (z2) {
                    v41Var.x = i6 | 1;
                } else {
                    v41Var.x = i6 & (-2);
                }
                zg7.s1(i5).X3.edit().putInt("dialog_botflags" + v41Var.s, v41Var.x).apply();
                TL_account.toggleConnectedBotPaused toggleconnectedbotpaused = new TL_account.toggleConnectedBotPaused();
                toggleconnectedbotpaused.peer = zg7.s1(i5).j1(v41Var.s);
                toggleconnectedbotpaused.paused = v41Var.r;
                ConnectionsManager.getInstance(i5).sendRequest(toggleconnectedbotpaused, null);
                return;
            case 26:
                TL_account.TL_businessChatLink tL_businessChatLink = ((j51) obj).f;
                if (tL_businessChatLink != null) {
                    ol.g(tL_businessChatLink.link);
                    b41.b0(LaunchActivity.Q()).k(false).j();
                    return;
                }
                return;
            case 27:
                p71 p71Var = (p71) obj;
                AlertDialog$Builder alertDialog$Builder3 = new AlertDialog$Builder(p71Var.getContext());
                String M03 = pf6.M0(2131752055, null);
                if (TextUtils.isEmpty(p71Var.c.i)) {
                    str = "";
                } else {
                    str = " (" + ((Object) tnVar.i) + ")";
                }
                String concat = M03.concat(str);
                pd pdVar3 = alertDialog$Builder3.a;
                pdVar3.S = concat;
                pdVar3.U = pf6.M0(2131744457, null);
                alertDialog$Builder3.j(p71Var.b.i, new ah0(p71Var, (byte) 23));
                alertDialog$Builder3.g(pf6.M0(2131752562, null), null);
                p71Var.d.showDialog(pdVar3);
                View c = pdVar3.c(-1);
                if (c instanceof TextView) {
                    int i7 = xtb.p7;
                    vub.X((TextView) c, i7, null);
                    c.setBackground(xtb.H0(ol.M(6.0f), xtb.p1(0.12f, xtb.w0(null, i7, false))));
                    return;
                }
                return;
            default:
                x71 x71Var = (x71) ((v71) obj).f;
                x71Var.M = !x71Var.M;
                x71Var.A0(true);
                x71Var.y0();
                return;
        }
    }
}
