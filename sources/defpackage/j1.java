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
public final class j1 implements View.OnClickListener {
    public final byte a;
    public final Object b;

    public j1(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override
    public final void onClick(View view) {
        int i;
        int i2;
        jo joVar;
        String str;
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                ((s1) obj).h();
                return;
            case 1:
                ((ir7) obj).run();
                return;
            case 2:
                ((p5) obj).dismiss();
                return;
            case 3:
                s6 s6Var = (s6) obj;
                a aVar = s6Var.b;
                t7 t7Var = (t7) view;
                if (t7Var.t()) {
                    if (aVar.y0.a()) {
                        t7Var.U(null, null);
                        return;
                    }
                    return;
                } else if (t7Var.v()) {
                    aVar.E(t7Var.T(true));
                    return;
                } else {
                    s6Var.n(((Integer) view.getTag()).intValue());
                    return;
                }
            case 4:
                o9 o9Var = (o9) obj;
                if (o9Var.e.size() == 1) {
                    new k00(o9Var.getContext(), null, null, (e45) o9Var.e.get(0)).show();
                    return;
                } else {
                    new m9(o9Var.getContext()).show();
                    return;
                }
            case 5:
                ib ibVar = (ib) obj;
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(ibVar.getContext());
                String M0 = on6.M0(2131742333, null);
                ee eeVar = alertDialog$Builder.a;
                eeVar.V = M0;
                eeVar.X = on6.M0(2131742334, null);
                alertDialog$Builder.j(on6.M0(2131747437, null), new xa(ibVar));
                alertDialog$Builder.g(on6.M0(2131752564, null), null);
                alertDialog$Builder.o();
                return;
            case 6:
                mb mbVar = (mb) obj;
                TLRPC.TL_channelAdminLogEventsFilter tL_channelAdminLogEventsFilter = mbVar.S1;
                if (tL_channelAdminLogEventsFilter.join && tL_channelAdminLogEventsFilter.leave && tL_channelAdminLogEventsFilter.edit_rank && tL_channelAdminLogEventsFilter.invite && tL_channelAdminLogEventsFilter.ban && tL_channelAdminLogEventsFilter.unban && tL_channelAdminLogEventsFilter.kick && tL_channelAdminLogEventsFilter.unkick && tL_channelAdminLogEventsFilter.promote && tL_channelAdminLogEventsFilter.demote && tL_channelAdminLogEventsFilter.info && tL_channelAdminLogEventsFilter.settings && tL_channelAdminLogEventsFilter.pinned && tL_channelAdminLogEventsFilter.edit && tL_channelAdminLogEventsFilter.delete && tL_channelAdminLogEventsFilter.group_call && tL_channelAdminLogEventsFilter.invites) {
                    mbVar.S1 = null;
                }
                cu6 cu6Var = mbVar.U1;
                if (cu6Var != null && mbVar.T1 != null && cu6Var.m() >= mbVar.T1.size()) {
                    mbVar.U1 = null;
                }
                ih1 ih1Var = mbVar.a2;
                TLRPC.TL_channelAdminLogEventsFilter tL_channelAdminLogEventsFilter2 = mbVar.S1;
                cu6 cu6Var2 = mbVar.U1;
                ci1 ci1Var = ih1Var.a;
                ci1Var.z0 = tL_channelAdminLogEventsFilter2;
                ci1Var.B0 = cu6Var2;
                if (tL_channelAdminLogEventsFilter2 == null && cu6Var2 == null) {
                    ci1Var.M.setSubtitle(on6.M0(2131751033, null));
                } else {
                    ci1Var.M.setSubtitle(on6.M0(2131750871, null));
                }
                ci1Var.f1(true);
                mbVar.dismiss();
                return;
            case 7:
                ee eeVar2 = (ee) obj;
                DialogInterface.OnClickListener onClickListener = eeVar2.Q;
                if (onClickListener != null) {
                    onClickListener.onClick(eeVar2, ((Integer) view.getTag()).intValue());
                }
                eeVar2.dismiss();
                return;
            case 8:
                ((ke) obj).dismiss();
                return;
            case 9:
                AtomicBoolean atomicBoolean = (AtomicBoolean) obj;
                atomicBoolean.set(!atomicBoolean.get());
                ((gk2) view).c(atomicBoolean.get(), true);
                return;
            case 10:
                ((pi3) obj).run();
                return;
            case 11:
                ((et) obj).toggle();
                return;
            case 12:
                ix0 webView = ((m) obj).f.getWebView();
                if (webView != null) {
                    webView.reload();
                    return;
                }
                return;
            case 13:
                ((c10) obj).dismiss();
                return;
            case 14:
                q80 q80Var = (q80) obj;
                if (view == q80Var.e) {
                    ek.k(q80Var.getParentActivity(), null, new y2a(q80Var, (byte) 8));
                    return;
                }
                int i3 = ((p80) view).e;
                if (q80Var.g0() == 0 && i3 > 0) {
                    AlertDialog$Builder alertDialog$Builder2 = new AlertDialog$Builder(q80Var.getParentActivity());
                    String M02 = on6.M0(2131748269, null);
                    ee eeVar3 = alertDialog$Builder2.a;
                    eeVar3.V = M02;
                    eeVar3.X = on6.a0("AutoDeleteConfirmMessage", null, 2131753851, on6.c0(i3 * 60));
                    alertDialog$Builder2.g(on6.M0(2131752564, null), new xz((byte) 8));
                    alertDialog$Builder2.j(on6.M0(2131751119, null), new n(q80Var, view, (byte) 16));
                    alertDialog$Builder2.o();
                    return;
                }
                q80Var.i0(view, true);
                return;
            case 15:
                ((id0) obj).t0();
                return;
            case 16:
                ((xd0) obj).b(false);
                return;
            case 17:
                ((d00) obj).run();
                return;
            case 18:
                ((d00) obj).run();
                return;
            case 19:
                ChatActivityEnterView chatActivityEnterView = ((hy1) ((ns0) obj).d).a;
                float f = ChatActivityEnterView.j9;
                chatActivityEnterView.e1((TL_keyboard.KeyboardButton) view.getTag());
                return;
            case 20:
                ((a00) obj).run();
                return;
            case 21:
                ((ytc) obj).run();
                return;
            case 22:
                ((mt0) obj).w.n0(1);
                return;
            case 23:
                kt0 kt0Var = ((ot0) obj).d;
                nt0 nt0Var = kt0Var.a;
                nt0 nt0Var2 = kt0Var.a;
                TLRPC.Dialog S0 = nt0Var.getMessagesController().S0(nt0Var.a);
                if (S0 != null && S0.top_message != 0 && !nt0Var2.l0()) {
                    TLRPC.User X1 = nt0Var2.getMessagesController().X1(Long.valueOf(nt0Var2.a));
                    if (X1 != null && X1.bot_has_main_app) {
                        nt0Var2.getMessagesController().H3(nt0Var2, nt0Var2.getMessagesController().X1(Long.valueOf(nt0Var2.a)), null, nt0Var2.getClassGuid(), null, false, false);
                        return;
                    } else {
                        nt0Var2.o0(false);
                        return;
                    }
                }
                it0 it0Var = new it0(nt0Var2, (byte) 1);
                if (nt0Var2.l0()) {
                    nt0Var2.getMessagesController().u5(it0Var, nt0Var2.a);
                    return;
                } else {
                    it0Var.run();
                    return;
                }
            case 24:
                ((h41) ((e41) obj).r1).j();
                w41.e();
                return;
            case 25:
                ((u41) obj).f();
                return;
            case 26:
                x51 x51Var = (x51) obj;
                ko koVar = x51Var.f;
                int i4 = x51Var.a;
                boolean z = x51Var.r;
                x51Var.r = !z;
                rm2 rm2Var = x51Var.h;
                if (!z) {
                    i = 2131753687;
                } else {
                    i = 2131753684;
                }
                rm2Var.c(on6.M0(i, null), true, true);
                koVar.a();
                if (x51Var.r) {
                    i2 = 2131753685;
                } else {
                    i2 = 2131753686;
                }
                koVar.c(on6.M0(i2, null), true, true);
                boolean z2 = x51Var.r;
                int i5 = x51Var.x;
                if (z2) {
                    x51Var.x = i5 | 1;
                } else {
                    x51Var.x = i5 & (-2);
                }
                ep7.s1(i4).c4.edit().putInt("dialog_botflags" + x51Var.s, x51Var.x).apply();
                TL_account.toggleConnectedBotPaused toggleconnectedbotpaused = new TL_account.toggleConnectedBotPaused();
                toggleconnectedbotpaused.peer = ep7.s1(i4).j1(x51Var.s);
                toggleconnectedbotpaused.paused = x51Var.r;
                ConnectionsManager.getInstance(i4).sendRequest(toggleconnectedbotpaused, null);
                return;
            case 27:
                TL_account.TL_businessChatLink tL_businessChatLink = ((l61) obj).f;
                if (tL_businessChatLink != null) {
                    cm.g(tL_businessChatLink.link);
                    d51.b0(LaunchActivity.Q()).k(false).j();
                    return;
                }
                return;
            case 28:
                u81 u81Var = (u81) obj;
                AlertDialog$Builder alertDialog$Builder3 = new AlertDialog$Builder(u81Var.getContext());
                String M03 = on6.M0(2131752057, null);
                if (TextUtils.isEmpty(u81Var.c.i)) {
                    str = "";
                } else {
                    str = " (" + ((Object) joVar.i) + ")";
                }
                String concat = M03.concat(str);
                ee eeVar4 = alertDialog$Builder3.a;
                eeVar4.V = concat;
                eeVar4.X = on6.M0(2131744338, null);
                alertDialog$Builder3.j(u81Var.b.i, new xh0(u81Var, (byte) 23));
                alertDialog$Builder3.g(on6.M0(2131752564, null), null);
                u81Var.d.showDialog(eeVar4);
                View d = eeVar4.d(-1);
                if (d instanceof TextView) {
                    int i6 = j6c.j7;
                    m7c.X((TextView) d, i6, null);
                    d.setBackground(j6c.G0(cm.M(6.0f), j6c.p1(0.12f, j6c.v0(null, i6, false))));
                    return;
                }
                return;
            default:
                c91 c91Var = (c91) ((a91) obj).f;
                c91Var.P = !c91Var.P;
                c91Var.I0(true);
                c91Var.G0();
                return;
        }
    }
}
