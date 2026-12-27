package defpackage;

import android.content.DialogInterface;
import android.text.TextUtils;
import android.view.View;
import android.widget.TextView;
import java.util.concurrent.atomic.AtomicBoolean;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_account;
import org.telegram.tgnet.tl.TL_keyboard;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.a;
import org.telegram.ui.ActionBar.e;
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
        hp hpVar;
        String str;
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                ((s1) obj).h();
                return;
            case 1:
                ((ps7) obj).run();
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
                    aVar.G(t7Var.T(true));
                    return;
                } else {
                    s6Var.n(((Integer) view.getTag()).intValue());
                    return;
                }
            case 4:
                o9 o9Var = (o9) obj;
                if (o9Var.e.size() == 1) {
                    new i10(o9Var.getContext(), null, null, (d55) o9Var.e.get(0)).show();
                    return;
                } else {
                    new m9(o9Var.getContext()).show();
                    return;
                }
            case 5:
                ib ibVar = (ib) obj;
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(ibVar.getContext());
                String M0 = qo6.M0(2131742260, null);
                df dfVar = alertDialog$Builder.a;
                dfVar.V = M0;
                dfVar.X = qo6.M0(2131742261, null);
                alertDialog$Builder.j(qo6.M0(2131747396, null), new xa(ibVar));
                alertDialog$Builder.g(qo6.M0(2131752532, null), null);
                alertDialog$Builder.o();
                return;
            case 6:
                mb mbVar = (mb) obj;
                z1c z1cVar = mbVar.S1;
                if (z1cVar.join && z1cVar.leave && z1cVar.edit_rank && z1cVar.invite && z1cVar.ban && z1cVar.unban && z1cVar.kick && z1cVar.unkick && z1cVar.promote && z1cVar.demote && z1cVar.info && z1cVar.settings && z1cVar.pinned && z1cVar.edit && z1cVar.delete && z1cVar.group_call && z1cVar.invites) {
                    mbVar.S1 = null;
                }
                fv6 fv6Var = mbVar.U1;
                if (fv6Var != null && mbVar.T1 != null && fv6Var.m() >= mbVar.T1.size()) {
                    mbVar.U1 = null;
                }
                ai1 ai1Var = mbVar.a2;
                z1c z1cVar2 = mbVar.S1;
                fv6 fv6Var2 = mbVar.U1;
                ui1 ui1Var = ai1Var.a;
                ui1Var.z0 = z1cVar2;
                ui1Var.B0 = fv6Var2;
                if (z1cVar2 == null && fv6Var2 == null) {
                    ui1Var.M.setSubtitle(qo6.M0(2131750997, null));
                } else {
                    ui1Var.M.setSubtitle(qo6.M0(2131750835, null));
                }
                ui1Var.f1(true);
                mbVar.dismiss();
                return;
            case 7:
                yc ycVar = (yc) obj;
                e eVar = ycVar.b;
                if (eVar instanceof rx1) {
                    ((rx1) eVar).ic(ycVar.d);
                    return;
                }
                return;
            case 8:
                df dfVar2 = (df) obj;
                DialogInterface.OnClickListener onClickListener = dfVar2.Q;
                if (onClickListener != null) {
                    onClickListener.onClick(dfVar2, ((Integer) view.getTag()).intValue());
                }
                dfVar2.dismiss();
                return;
            case 9:
                ((kf) obj).dismiss();
                return;
            case 10:
                AtomicBoolean atomicBoolean = (AtomicBoolean) obj;
                atomicBoolean.set(!atomicBoolean.get());
                ((al2) view).c(atomicBoolean.get(), true);
                return;
            case 11:
                ((bg3) obj).run();
                return;
            case 12:
                ((du) obj).toggle();
                return;
            case 13:
                cy0 webView = ((m) obj).f.getWebView();
                if (webView != null) {
                    webView.reload();
                    return;
                }
                return;
            case 14:
                ((a20) obj).dismiss();
                return;
            case 15:
                o90 o90Var = (o90) obj;
                if (view == o90Var.e) {
                    dl.k(o90Var.getParentActivity(), null, new g4a(o90Var, (byte) 8));
                    return;
                }
                int i3 = ((n90) view).e;
                if (o90Var.h0() == 0 && i3 > 0) {
                    AlertDialog$Builder alertDialog$Builder2 = new AlertDialog$Builder(o90Var.getParentActivity());
                    String M02 = qo6.M0(2131748226, null);
                    df dfVar3 = alertDialog$Builder2.a;
                    dfVar3.V = M02;
                    dfVar3.X = qo6.a0("AutoDeleteConfirmMessage", null, 2131753819, qo6.c0(i3 * 60));
                    alertDialog$Builder2.g(qo6.M0(2131752532, null), new yz((byte) 9));
                    alertDialog$Builder2.j(qo6.M0(2131751083, null), new n(o90Var, view, (byte) 16));
                    alertDialog$Builder2.o();
                    return;
                }
                o90Var.j0(view, true);
                return;
            case 16:
                ((ge0) obj).u0();
                return;
            case 17:
                ((ve0) obj).b(false);
                return;
            case 18:
                ((b10) obj).run();
                return;
            case 19:
                ((ro1) obj).run();
                return;
            case 20:
                ChatActivityEnterView chatActivityEnterView = ((cz1) ((it0) obj).d).a;
                float f = ChatActivityEnterView.s9;
                chatActivityEnterView.i1((TL_keyboard.KeyboardButton) view.getTag());
                return;
            case 21:
                ((f00) obj).run();
                return;
            case 22:
                ((lfe) obj).run();
                return;
            case 23:
                ((hu0) obj).w.o0(1);
                return;
            case 24:
                fu0 fu0Var = ((ju0) obj).d;
                iu0 iu0Var = fu0Var.a;
                iu0 iu0Var2 = fu0Var.a;
                TLRPC.Dialog U0 = iu0Var.getMessagesController().U0(iu0Var.a);
                if (U0 != null && U0.top_message != 0 && !iu0Var2.m0()) {
                    TLRPC.User b2 = iu0Var2.getMessagesController().b2(Long.valueOf(iu0Var2.a));
                    if (b2 != null && b2.bot_has_main_app) {
                        iu0Var2.getMessagesController().N3(iu0Var2, iu0Var2.getMessagesController().b2(Long.valueOf(iu0Var2.a)), null, iu0Var2.getClassGuid(), null, false, false);
                        return;
                    } else {
                        iu0Var2.p0(false);
                        return;
                    }
                }
                du0 du0Var = new du0(iu0Var2, (byte) 1);
                if (iu0Var2.m0()) {
                    iu0Var2.getMessagesController().A5(du0Var, iu0Var2.a);
                    return;
                } else {
                    du0Var.run();
                    return;
                }
            case 25:
                ((b51) ((y41) obj).r1).j();
                q51.e();
                return;
            case 26:
                ((o51) obj).f();
                return;
            case 27:
                r61 r61Var = (r61) obj;
                ip ipVar = r61Var.f;
                int i4 = r61Var.a;
                boolean z = r61Var.r;
                r61Var.r = !z;
                mn2 mn2Var = r61Var.h;
                if (!z) {
                    i = 2131753655;
                } else {
                    i = 2131753652;
                }
                mn2Var.c(qo6.M0(i, null), true, true);
                ipVar.a();
                if (r61Var.r) {
                    i2 = 2131753653;
                } else {
                    i2 = 2131753654;
                }
                ipVar.c(qo6.M0(i2, null), true, true);
                boolean z2 = r61Var.r;
                int i5 = r61Var.x;
                if (z2) {
                    r61Var.x = i5 | 1;
                } else {
                    r61Var.x = i5 & (-2);
                }
                kq7.w1(i4).c4.edit().putInt("dialog_botflags" + r61Var.s, r61Var.x).apply();
                ?? tLMethod = new TLMethod();
                tLMethod.peer = kq7.w1(i4).n1(r61Var.s);
                tLMethod.paused = r61Var.r;
                ConnectionsManager.getInstance(i4).sendRequest(tLMethod, null);
                return;
            case 28:
                TL_account.TL_businessChatLink tL_businessChatLink = ((f71) obj).f;
                if (tL_businessChatLink != null) {
                    an.g(tL_businessChatLink.link);
                    x51.b0(LaunchActivity.R()).k(false).j();
                    return;
                }
                return;
            default:
                o91 o91Var = (o91) obj;
                AlertDialog$Builder alertDialog$Builder3 = new AlertDialog$Builder(o91Var.getContext());
                String M03 = qo6.M0(2131752021, null);
                if (TextUtils.isEmpty(o91Var.c.i)) {
                    str = "";
                } else {
                    str = " (" + ((Object) hpVar.i) + ")";
                }
                String concat = M03.concat(str);
                df dfVar4 = alertDialog$Builder3.a;
                dfVar4.V = concat;
                dfVar4.X = qo6.M0(2131744267, null);
                alertDialog$Builder3.j(o91Var.b.i, new tg0(o91Var, (byte) 25));
                alertDialog$Builder3.g(qo6.M0(2131752532, null), null);
                o91Var.d.showDialog(dfVar4);
                View d = dfVar4.d(-1);
                if (d instanceof TextView) {
                    int i6 = ord.j7;
                    qsd.X((TextView) d, i6, null);
                    d.setBackground(ord.H0(an.M(6.0f), ord.q1(0.12f, ord.v0(null, i6, false))));
                    return;
                }
                return;
        }
    }
}
