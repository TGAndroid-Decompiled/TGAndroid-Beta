package defpackage;

import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.graphics.drawable.ShapeDrawable;
import android.view.View;
import android.widget.ImageView;
import org.telegram.messenger.camera.CameraSessionWrapper;
import org.telegram.messenger.camera.CameraView;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.ActionBarLayout;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.ChatActivityEnterView;
import org.telegram.ui.ContactsActivity;
public final class l81 implements View.OnClickListener {
    public final byte a;
    public final Object b;

    public l81(e33 e33Var, xt9 xt9Var, c61 c61Var) {
        this.a = (byte) 24;
        this.b = xt9Var;
    }

    @Override
    public final void onClick(View view) {
        CameraSessionWrapper cameraSession;
        int i;
        qm5 qm5Var;
        qm5 qm5Var2;
        byte b = this.a;
        int i2 = 0;
        Object obj = this.b;
        switch (b) {
            case 0:
                o81 o81Var = (o81) obj;
                switch (o81Var.f) {
                    case 0:
                        ((p81) o81Var.h).r.G.g(null, (c81) o81Var.getTag(), true);
                        return;
                    default:
                        ((u81) o81Var.h).n.G.g(null, (c81) o81Var.getTag(), true);
                        return;
                }
            case 1:
                ((eh7) obj).run();
                return;
            case 2:
                t49 t49Var = (t49) ((jp0) obj).e;
                if (!t49Var.b()) {
                    t49Var.setProgress(0.0f);
                    t49Var.d();
                    return;
                }
                return;
            case 3:
                nb1 nb1Var = (nb1) obj;
                CameraView cameraView = nb1Var.d;
                if (cameraView != null && (cameraSession = cameraView.getCameraSession()) != null) {
                    ShapeDrawable shapeDrawable = (ShapeDrawable) nb1Var.w.getBackground();
                    AnimatorSet animatorSet = nb1Var.x;
                    if (animatorSet != null) {
                        animatorSet.cancel();
                        nb1Var.x = null;
                    }
                    nb1Var.x = new AnimatorSet();
                    ro roVar = to.e;
                    if (nb1Var.w.getTag() == null) {
                        i = 68;
                    } else {
                        i = 34;
                    }
                    ObjectAnimator ofInt = ObjectAnimator.ofInt(shapeDrawable, roVar, i);
                    ofInt.addUpdateListener(new gb1(nb1Var, (byte) 1));
                    nb1Var.x.playTogether(ofInt);
                    nb1Var.x.setDuration(200L);
                    nb1Var.x.setInterpolator(r53.f);
                    nb1Var.x.addListener(new c91(nb1Var, (byte) 1));
                    nb1Var.x.start();
                    Object tag = nb1Var.w.getTag();
                    ImageView imageView = nb1Var.w;
                    if (tag == null) {
                        imageView.setTag(1);
                        cameraSession.setCurrentFlashMode("torch");
                        return;
                    }
                    imageView.setTag(null);
                    cameraSession.setCurrentFlashMode("off");
                    return;
                }
                return;
            case 4:
                rc1 rc1Var = (rc1) obj;
                lc1 lc1Var = rc1Var.f;
                lc1Var.d();
                lc1Var.k(true);
                jc1 jc1Var = rc1Var.d0;
                hm.r(jc1Var);
                jc1Var.run();
                return;
            case 5:
                vc1 vc1Var = (vc1) obj;
                ye7.f1().edit().putInt("aihintshown", 3).apply();
                b1 b1Var = new b1(vc1Var.getContext(), new f73());
                b1Var.q1(vc1Var.f.getText());
                b1Var.e2 = new zf2(vc1Var, (byte) 12);
                b1Var.o1(0L, true, new d12(vc1Var, (byte) 2));
                b1Var.show();
                return;
            case 6:
                ((ieb) obj).B();
                return;
            case 7:
                ((rb7) obj).run();
                return;
            case 8:
                ((wi1) obj).A0();
                return;
            case 9:
                zv1 zv1Var = ((or1) obj).b;
                zv1Var.j0.p();
                f51 f51Var = zv1Var.Y1;
                if (f51Var != null) {
                    f51Var.s1(0, null);
                }
                zv1Var.na();
                return;
            case 10:
                zv1 zv1Var2 = ((jv1) obj).a;
                qm5Var = ((e) zv1Var2).parentLayout;
                if (qm5Var != null) {
                    qm5Var2 = ((e) zv1Var2).parentLayout;
                    ((ActionBarLayout) qm5Var2).p();
                    return;
                }
                return;
            case 11:
                int i3 = ChatActivityEnterView.f8;
                ((ex1) obj).a(Boolean.TRUE, 0, 0);
                return;
            case 12:
                ((t52) obj).r.U(null, null);
                return;
            case 13:
                y82 y82Var = (y82) obj;
                y82Var.K(true, 0, 0, 0L, false);
                r87 r87Var = y82Var.P;
                if (r87Var != null) {
                    r87Var.f(true);
                    y82Var.P = null;
                    return;
                }
                return;
            case 14:
                cb2 cb2Var = (cb2) obj;
                cb2Var.w.setProgress(0.0f);
                cb2Var.w.d();
                return;
            case 15:
                ((ve2) obj).e.o0(true);
                return;
            case 16:
                gk2 gk2Var = (gk2) obj;
                if (!gk2Var.u1) {
                    int i4 = gk2Var.t1;
                    if (i4 != gk2Var.s1) {
                        gk2Var.u1 = true;
                        int i5 = 70;
                        if (i4 == 3) {
                            i2 = 2678400;
                        } else if (i4 == 2) {
                            i2 = 604800;
                        } else if (i4 == 1) {
                            i2 = 86400;
                        } else {
                            i5 = 71;
                        }
                        int i6 = i5;
                        wg1 wg1Var = gk2Var.v1.a;
                        ye7 messagesController = wg1Var.getMessagesController();
                        TLRPC.Chat chat = wg1Var.f;
                        messagesController.W4(i2, -chat.id);
                        TLRPC.ChatFull O0 = wg1Var.getMessagesController().O0(chat.id);
                        if (O0 != null) {
                            wg1Var.x.k(-chat.id, i6, null, Integer.valueOf(O0.ttl_period), null, null);
                        }
                    }
                    if (gk2Var.u1) {
                        hm.d3(new rd2(gk2Var, (byte) 7), 200L);
                        return;
                    } else {
                        gk2Var.dismiss();
                        return;
                    }
                }
                return;
            case 17:
                ((zn2) obj).dismiss();
                return;
            case 18:
                dp2 dp2Var = (dp2) obj;
                TLRPC.Chat chat2 = dp2Var.J;
                if (chat2 != null && !chat2.title.equals(((wc) dp2Var.r.b).getText().toString())) {
                    dp2Var.getMessagesController().A(dp2Var.J.id, ((wc) dp2Var.r.b).getText().toString(), new yo2(dp2Var, (byte) 1));
                }
                TLRPC.Chat chat3 = dp2Var.J;
                if (chat3 != null && dp2Var.n != dp2Var.h) {
                    if (chat3.default_banned_rights == null) {
                        chat3.default_banned_rights = new TLRPC.TL_chatBannedRights();
                    }
                    dp2Var.J.default_banned_rights.manage_linked_peers = !dp2Var.n;
                    dp2Var.getMessagesController().V4(dp2Var.c, dp2Var.J.default_banned_rights, false, dp2Var);
                }
                dp2Var.finishFragment();
                return;
            case 19:
                ((ep2) obj).dismiss();
                return;
            case 20:
                ((xp2) obj).n.n1.F(0);
                return;
            case 21:
                dq2 dq2Var = ((yp2) obj).r;
                if (!de2.w(27, dq2Var.p1)) {
                    dq2Var.dismiss();
                    return;
                }
                c61 c61Var = dq2Var.r1;
                if (!c61Var.R) {
                    c61Var.setLoading(true);
                    ye7 t1 = ye7.t1(dq2Var.a);
                    rp2 rp2Var = new rp2(dq2Var, (byte) 2);
                    TLRPC.TL_channels_getAdminedPublicChannels tL_channels_getAdminedPublicChannels = new TLRPC.TL_channels_getAdminedPublicChannels();
                    tL_channels_getAdminedPublicChannels.for_community_peer = true;
                    t1.getConnectionsManager().sendRequestTyped(tL_channels_getAdminedPublicChannels, new lc((byte) 0), new yb7(t1, rp2Var, (byte) 0));
                    return;
                }
                return;
            case 22:
                ((ContactsActivity) obj).m0();
                return;
            case 23:
                ((v13) obj).run();
                return;
            case 24:
                xt9 xt9Var = (xt9) obj;
                rcb rcbVar = (rcb) xt9Var.b;
                rcbVar.a0.A1 = true;
                ((e33[]) xt9Var.c)[0].dismiss();
                rcbVar.h(true);
                return;
            case 25:
                l63 l63Var = (l63) obj;
                if (l63Var.k) {
                    l63Var.d();
                    return;
                }
                return;
            case 26:
                xnb xnbVar = ((xnb[]) obj)[0];
                xnbVar.setChecked(!xnbVar.e.h);
                return;
            case 27:
                ((my0) ((jcd) obj).b).y0.run();
                return;
            case 28:
                mk9.o(3, (e) obj);
                return;
            default:
                ((vf3) obj).e1(true);
                return;
        }
    }

    public l81(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }
}
