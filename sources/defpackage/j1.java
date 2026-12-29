package defpackage;

import android.content.DialogInterface;
import android.text.TextUtils;
import android.view.View;
import android.widget.TextView;
import java.util.concurrent.atomic.AtomicBoolean;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.tl.TL_keyboard;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.a;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.ChatActivityEnterView;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.k;
public final class j1 implements View.OnClickListener {
    public final byte a;
    public final Object b;

    public j1(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override
    public final void onClick(View view) {
        boolean z;
        int i;
        int i2;
        uo uoVar;
        String str;
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                ((s1) obj).h();
                return;
            case 1:
                ((qm7) obj).run();
                return;
            case 2:
                ((o5) obj).dismiss();
                return;
            case 3:
                r6 r6Var = (r6) obj;
                a aVar = r6Var.b;
                r7 r7Var = (r7) view;
                if (r7Var.t()) {
                    if (aVar.y0.a()) {
                        r7Var.V(null, null);
                        return;
                    }
                    return;
                } else if (r7Var.v()) {
                    aVar.H(r7Var.U(true));
                    return;
                } else {
                    r6Var.n(((Integer) view.getTag()).intValue());
                    return;
                }
            case 4:
                m9 m9Var = (m9) obj;
                if (m9Var.e.size() == 1) {
                    new t00(m9Var.getContext(), null, null, (d15) m9Var.e.get(0)).show();
                    return;
                } else {
                    new k9(m9Var.getContext()).show();
                    return;
                }
            case 5:
                gb gbVar = (gb) obj;
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(gbVar.getContext());
                String M0 = fj6.M0(2131742225, null);
                ze zeVar = alertDialog$Builder.a;
                zeVar.V = M0;
                zeVar.X = fj6.M0(2131742226, null);
                alertDialog$Builder.j(fj6.M0(2131747363, null), new va(gbVar));
                alertDialog$Builder.g(fj6.M0(2131752532, null), null);
                alertDialog$Builder.o();
                return;
            case 6:
                kb kbVar = (kb) obj;
                pwb pwbVar = kbVar.S1;
                if (pwbVar.join && pwbVar.leave && pwbVar.edit_rank && pwbVar.invite && pwbVar.ban && pwbVar.unban && pwbVar.kick && pwbVar.unkick && pwbVar.promote && pwbVar.demote && pwbVar.info && pwbVar.settings && pwbVar.pinned && pwbVar.edit && pwbVar.delete && pwbVar.group_call && pwbVar.invites) {
                    kbVar.S1 = null;
                }
                sp6 sp6Var = kbVar.U1;
                if (sp6Var != null && kbVar.T1 != null && sp6Var.m() >= kbVar.T1.size()) {
                    kbVar.U1 = null;
                }
                tg1 tg1Var = kbVar.a2;
                pwb pwbVar2 = kbVar.S1;
                sp6 sp6Var2 = kbVar.U1;
                kh1 kh1Var = tg1Var.a;
                kh1Var.z0 = pwbVar2;
                kh1Var.B0 = sp6Var2;
                if (pwbVar2 == null && sp6Var2 == null) {
                    kh1Var.M.setSubtitle(fj6.M0(2131750997, null));
                } else {
                    kh1Var.M.setSubtitle(fj6.M0(2131750835, null));
                }
                kh1Var.f1(true);
                kbVar.dismiss();
                return;
            case 7:
                uc ucVar = (uc) obj;
                e eVar = ucVar.b;
                if (eVar instanceof yv1) {
                    ((yv1) eVar).kc(ucVar.d);
                    return;
                }
                return;
            case 8:
                ze zeVar2 = (ze) obj;
                DialogInterface.OnClickListener onClickListener = zeVar2.Q;
                if (onClickListener != null) {
                    onClickListener.onClick(zeVar2, ((Integer) view.getTag()).intValue());
                }
                zeVar2.dismiss();
                return;
            case 9:
                ((ff) obj).dismiss();
                return;
            case 10:
                AtomicBoolean atomicBoolean = (AtomicBoolean) obj;
                atomicBoolean.set(!atomicBoolean.get());
                ((oi2) view).c(atomicBoolean.get(), true);
                return;
            case 11:
                ((fd3) obj).run();
                return;
            case 12:
                ((pt) obj).toggle();
                return;
            case 13:
                dx0 webView = ((k) obj).f.getWebView();
                if (webView != null) {
                    webView.reload();
                    return;
                }
                return;
            case 14:
                ((l10) obj).dismiss();
                return;
            case 15:
                y80 y80Var = (y80) obj;
                if (view == y80Var.e) {
                    qk.k(y80Var.getParentActivity(), null, new j75(y80Var, (byte) 9));
                    return;
                }
                int i3 = ((x80) view).e;
                if (y80Var.h0() == 0 && i3 > 0) {
                    AlertDialog$Builder alertDialog$Builder2 = new AlertDialog$Builder(y80Var.getParentActivity());
                    String M02 = fj6.M0(2131748193, null);
                    ze zeVar3 = alertDialog$Builder2.a;
                    zeVar3.V = M02;
                    zeVar3.X = fj6.a0("AutoDeleteConfirmMessage", null, 2131753819, fj6.c0(i3 * 60));
                    alertDialog$Builder2.g(fj6.M0(2131752532, null), new jz((byte) 9));
                    alertDialog$Builder2.j(fj6.M0(2131751083, null), new n(y80Var, view, (byte) 16));
                    alertDialog$Builder2.o();
                    return;
                }
                y80Var.j0(view, true);
                return;
            case 16:
                ((qd0) obj).u0();
                return;
            case 17:
                ((de0) obj).b(false);
                return;
            case 18:
                ((m00) obj).run();
                return;
            case 19:
                ((hn1) obj).run();
                return;
            case 20:
                ChatActivityEnterView chatActivityEnterView = ((ix1) ((ks0) obj).d).a;
                float f = ChatActivityEnterView.s9;
                chatActivityEnterView.i1((TL_keyboard.KeyboardButton) view.getTag());
                return;
            case 21:
                ((qz) obj).run();
                return;
            case 22:
                ((s9f) obj).run();
                return;
            case 23:
                ((jt0) obj).w.o0(1);
                return;
            case 24:
                kq6 kq6Var = ((lt0) obj).d;
                kt0 kt0Var = (kt0) kq6Var.b;
                kt0 kt0Var2 = (kt0) kq6Var.b;
                g0c U0 = kt0Var.getMessagesController().U0(kt0Var.a);
                if (U0 != null && U0.top_message != 0) {
                    z = true;
                } else {
                    z = false;
                }
                long j = kt0Var2.a;
                if (z && !kt0Var2.m0()) {
                    k2d b2 = kt0Var2.getMessagesController().b2(Long.valueOf(kt0Var2.a));
                    if (b2 != null && b2.bot_has_main_app) {
                        kt0Var2.getMessagesController().L3(kt0Var2, kt0Var2.getMessagesController().b2(Long.valueOf(j)), null, kt0Var2.getClassGuid(), null, false, false);
                        return;
                    } else {
                        kt0Var2.p0(false);
                        return;
                    }
                }
                gt0 gt0Var = new gt0(kt0Var2, (byte) 1);
                if (kt0Var2.m0()) {
                    kt0Var2.getMessagesController().y5(gt0Var, j);
                    return;
                } else {
                    gt0Var.run();
                    return;
                }
            case 25:
                ((z31) ((w31) obj).r1).j();
                o41.e();
                return;
            case 26:
                ((m41) obj).f();
                return;
            case 27:
                p51 p51Var = (p51) obj;
                vo voVar = p51Var.f;
                int i4 = p51Var.a;
                boolean z2 = p51Var.r;
                p51Var.r = !z2;
                xk2 xk2Var = p51Var.h;
                if (!z2) {
                    i = 2131753655;
                } else {
                    i = 2131753652;
                }
                xk2Var.c(fj6.M0(i, null), true, true);
                voVar.a();
                if (p51Var.r) {
                    i2 = 2131753653;
                } else {
                    i2 = 2131753654;
                }
                voVar.c(fj6.M0(i2, null), true, true);
                boolean z3 = p51Var.r;
                int i5 = p51Var.x;
                if (z3) {
                    p51Var.x = i5 | 1;
                } else {
                    p51Var.x = i5 & (-2);
                }
                mk7.w1(i4).c4.edit().putInt("dialog_botflags" + p51Var.s, p51Var.x).apply();
                ?? tLMethod = new TLMethod();
                tLMethod.peer = mk7.w1(i4).n1(p51Var.s);
                tLMethod.paused = p51Var.r;
                ConnectionsManager.getInstance(i4).sendRequest(tLMethod, null);
                return;
            case 28:
                eub eubVar = ((d61) obj).f;
                if (eubVar != null) {
                    nm.g(eubVar.link);
                    v41.b0(LaunchActivity.R()).k(false).j();
                    return;
                }
                return;
            default:
                k81 k81Var = (k81) obj;
                AlertDialog$Builder alertDialog$Builder3 = new AlertDialog$Builder(k81Var.getContext());
                String M03 = fj6.M0(2131752021, null);
                if (TextUtils.isEmpty(k81Var.c.i)) {
                    str = "";
                } else {
                    str = " (" + ((Object) uoVar.i) + ")";
                }
                String concat = M03.concat(str);
                ze zeVar4 = alertDialog$Builder3.a;
                zeVar4.V = concat;
                zeVar4.X = fj6.M0(2131744234, null);
                alertDialog$Builder3.j(k81Var.b.i, new ag0(k81Var, (byte) 25));
                alertDialog$Builder3.g(fj6.M0(2131752532, null), null);
                k81Var.d.showDialog(zeVar4);
                View d = zeVar4.d(-1);
                if (d instanceof TextView) {
                    int i6 = yle.j7;
                    ane.X((TextView) d, i6, null);
                    d.setBackground(yle.H0(nm.M(6.0f), yle.q1(0.12f, yle.v0(null, i6, false))));
                    return;
                }
                return;
        }
    }
}
