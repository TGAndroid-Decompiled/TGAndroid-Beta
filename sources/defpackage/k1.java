package defpackage;

import android.content.DialogInterface;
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
        ho hoVar;
        String str;
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                ((t1) obj).h();
                return;
            case 1:
                ((cl7) obj).run();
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
                    aVar.G(t7Var.T(true));
                    return;
                } else {
                    s6Var.o(((Integer) view.getTag()).intValue());
                    return;
                }
            case 4:
                n9 n9Var = (n9) obj;
                if (n9Var.e.size() == 1) {
                    new e00(n9Var.getContext(), null, null, (mz4) n9Var.e.get(0)).show();
                    return;
                } else {
                    new l9(n9Var.getContext()).show();
                    return;
                }
            case 5:
                ib ibVar = (ib) obj;
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(ibVar.getContext());
                String M0 = kh6.M0(2131742405, null);
                de deVar = alertDialog$Builder.a;
                deVar.S = M0;
                deVar.U = kh6.M0(2131742406, null);
                alertDialog$Builder.j(kh6.M0(2131747497, null), new xa(ibVar));
                alertDialog$Builder.g(kh6.M0(2131752563, null), null);
                alertDialog$Builder.o();
                return;
            case 6:
                mb mbVar = (mb) obj;
                TLRPC.TL_channelAdminLogEventsFilter tL_channelAdminLogEventsFilter = mbVar.P1;
                if (tL_channelAdminLogEventsFilter.join && tL_channelAdminLogEventsFilter.leave && tL_channelAdminLogEventsFilter.edit_rank && tL_channelAdminLogEventsFilter.invite && tL_channelAdminLogEventsFilter.ban && tL_channelAdminLogEventsFilter.unban && tL_channelAdminLogEventsFilter.kick && tL_channelAdminLogEventsFilter.unkick && tL_channelAdminLogEventsFilter.promote && tL_channelAdminLogEventsFilter.demote && tL_channelAdminLogEventsFilter.info && tL_channelAdminLogEventsFilter.settings && tL_channelAdminLogEventsFilter.pinned && tL_channelAdminLogEventsFilter.edit && tL_channelAdminLogEventsFilter.delete && tL_channelAdminLogEventsFilter.group_call && tL_channelAdminLogEventsFilter.invites) {
                    mbVar.P1 = null;
                }
                wn6 wn6Var = mbVar.R1;
                if (wn6Var != null && mbVar.Q1 != null && wn6Var.m() >= mbVar.Q1.size()) {
                    mbVar.R1 = null;
                }
                mg1 mg1Var = mbVar.X1;
                TLRPC.TL_channelAdminLogEventsFilter tL_channelAdminLogEventsFilter2 = mbVar.P1;
                wn6 wn6Var2 = mbVar.R1;
                hh1 hh1Var = mg1Var.a;
                hh1Var.w0 = tL_channelAdminLogEventsFilter2;
                hh1Var.y0 = wn6Var2;
                if (tL_channelAdminLogEventsFilter2 == null && wn6Var2 == null) {
                    hh1Var.J.setSubtitle(kh6.M0(2131751032, null));
                } else {
                    hh1Var.J.setSubtitle(kh6.M0(2131750870, null));
                }
                hh1Var.X0(true);
                mbVar.dismiss();
                return;
            case 7:
                de deVar2 = (de) obj;
                DialogInterface.OnClickListener onClickListener = deVar2.N;
                if (onClickListener != null) {
                    onClickListener.onClick(deVar2, ((Integer) view.getTag()).intValue());
                }
                deVar2.dismiss();
                return;
            case 8:
                ((je) obj).dismiss();
                return;
            case 9:
                AtomicBoolean atomicBoolean = (AtomicBoolean) obj;
                atomicBoolean.set(!atomicBoolean.get());
                ((ri2) view).c(atomicBoolean.get(), true);
                return;
            case 10:
                ((ed3) obj).run();
                return;
            case 11:
                ((ct) obj).toggle();
                return;
            case 12:
                vw0 webView = ((m) obj).f.getWebView();
                if (webView != null) {
                    webView.reload();
                    return;
                }
                return;
            case 13:
                ((w00) obj).dismiss();
                return;
            case 14:
                e80 e80Var = (e80) obj;
                if (view == e80Var.e) {
                    dk.k(e80Var.getParentActivity(), null, new xu9(e80Var, (byte) 8));
                    return;
                }
                int i3 = ((d80) view).e;
                if (e80Var.Z() == 0 && i3 > 0) {
                    AlertDialog$Builder alertDialog$Builder2 = new AlertDialog$Builder(e80Var.getParentActivity());
                    String M02 = kh6.M0(2131748322, null);
                    de deVar3 = alertDialog$Builder2.a;
                    deVar3.S = M02;
                    deVar3.U = kh6.a0("AutoDeleteConfirmMessage", null, 2131753850, kh6.c0(i3 * 60));
                    alertDialog$Builder2.g(kh6.M0(2131752563, null), new g10((byte) 7));
                    alertDialog$Builder2.j(kh6.M0(2131751118, null), new o(e80Var, view, (byte) 16));
                    alertDialog$Builder2.o();
                    return;
                }
                e80Var.b0(view, true);
                return;
            case 15:
                ((wc0) obj).k0();
                return;
            case 16:
                ((ld0) obj).b(false);
                return;
            case 17:
                ((xz) obj).run();
                return;
            case 18:
                ((xz) obj).run();
                return;
            case 19:
                ChatActivityEnterView chatActivityEnterView = ((px1) ((wr0) obj).d).a;
                int i4 = ChatActivityEnterView.W7;
                chatActivityEnterView.b1((TL_keyboard.KeyboardButton) view.getTag());
                return;
            case 20:
                ((bz) obj).run();
                return;
            case 21:
                ((mjc) obj).run();
                return;
            case 22:
                ((ys0) obj).w.g0(1);
                return;
            case 23:
                ws0 ws0Var = ((at0) obj).d;
                zs0 zs0Var = ws0Var.a;
                zs0 zs0Var2 = ws0Var.a;
                TLRPC.Dialog S0 = zs0Var.getMessagesController().S0(zs0Var.a);
                if (S0 != null && S0.top_message != 0 && !zs0Var2.e0()) {
                    TLRPC.User X1 = zs0Var2.getMessagesController().X1(Long.valueOf(zs0Var2.a));
                    if (X1 != null && X1.bot_has_main_app) {
                        zs0Var2.getMessagesController().H3(zs0Var2, zs0Var2.getMessagesController().X1(Long.valueOf(zs0Var2.a)), null, zs0Var2.getClassGuid(), null, false, false);
                        return;
                    } else {
                        zs0Var2.h0(false);
                        return;
                    }
                }
                ts0 ts0Var = new ts0(zs0Var2, (byte) 1);
                if (zs0Var2.e0()) {
                    zs0Var2.getMessagesController().u5(ts0Var, zs0Var2.a);
                    return;
                } else {
                    ts0Var.run();
                    return;
                }
            case 24:
                ((p31) ((m31) obj).o1).j();
                e41.e();
                return;
            case 25:
                ((c41) obj).f();
                return;
            case 26:
                g51 g51Var = (g51) obj;
                io ioVar = g51Var.f;
                int i5 = g51Var.a;
                boolean z = g51Var.r;
                g51Var.r = !z;
                cl2 cl2Var = g51Var.h;
                if (!z) {
                    i = 2131753686;
                } else {
                    i = 2131753683;
                }
                cl2Var.c(kh6.M0(i, null), true, true);
                ioVar.a();
                if (g51Var.r) {
                    i2 = 2131753684;
                } else {
                    i2 = 2131753685;
                }
                ioVar.c(kh6.M0(i2, null), true, true);
                boolean z2 = g51Var.r;
                int i6 = g51Var.x;
                if (z2) {
                    g51Var.x = i6 | 1;
                } else {
                    g51Var.x = i6 & (-2);
                }
                xi7.s1(i5).Z3.edit().putInt("dialog_botflags" + g51Var.s, g51Var.x).apply();
                TL_account.toggleConnectedBotPaused toggleconnectedbotpaused = new TL_account.toggleConnectedBotPaused();
                toggleconnectedbotpaused.peer = xi7.s1(i5).j1(g51Var.s);
                toggleconnectedbotpaused.paused = g51Var.r;
                ConnectionsManager.getInstance(i5).sendRequest(toggleconnectedbotpaused, null);
                return;
            case 27:
                TL_account.TL_businessChatLink tL_businessChatLink = ((u51) obj).f;
                if (tL_businessChatLink != null) {
                    bm.g(tL_businessChatLink.link);
                    m41.b0(LaunchActivity.Q()).k(false).j();
                    return;
                }
                return;
            case 28:
                a81 a81Var = (a81) obj;
                AlertDialog$Builder alertDialog$Builder3 = new AlertDialog$Builder(a81Var.getContext());
                String M03 = kh6.M0(2131752056, null);
                if (TextUtils.isEmpty(a81Var.c.i)) {
                    str = "";
                } else {
                    str = " (" + ((Object) hoVar.i) + ")";
                }
                String concat = M03.concat(str);
                de deVar4 = alertDialog$Builder3.a;
                deVar4.S = concat;
                deVar4.U = kh6.M0(2131744404, null);
                alertDialog$Builder3.j(a81Var.b.i, new lh0(a81Var, (byte) 23));
                alertDialog$Builder3.g(kh6.M0(2131752563, null), null);
                a81Var.d.showDialog(deVar4);
                View d = deVar4.d(-1);
                if (d instanceof TextView) {
                    int i7 = nwb.p7;
                    lxb.X((TextView) d, i7, null);
                    d.setBackground(nwb.I0(bm.M(6.0f), nwb.r1(0.12f, nwb.x0(null, i7, false))));
                    return;
                }
                return;
            default:
                i81 i81Var = (i81) ((g81) obj).f;
                i81Var.M = !i81Var.M;
                i81Var.A0(true);
                i81Var.y0();
                return;
        }
    }
}
