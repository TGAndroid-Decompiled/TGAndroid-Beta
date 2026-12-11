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
public final class u81 implements View.OnClickListener {
    public final byte a;
    public final Object b;

    public u81(e43 e43Var, yn9 yn9Var, l61 l61Var) {
        this.a = (byte) 24;
        this.b = yn9Var;
    }

    @Override
    public final void onClick(View view) {
        CameraSessionWrapper cameraSession;
        int i;
        iq5 iq5Var;
        iq5 iq5Var2;
        byte b = this.a;
        int i2 = 0;
        Object obj = this.b;
        switch (b) {
            case 0:
                x81 x81Var = (x81) obj;
                switch (x81Var.f) {
                    case 0:
                        ((y81) x81Var.h).r.G.k(null, (l81) x81Var.getTag(), true);
                        return;
                    default:
                        ((d91) x81Var.h).n.G.k(null, (l81) x81Var.getTag(), true);
                        return;
                }
            case 1:
                ((pk7) obj).run();
                return;
            case 2:
                ca9 ca9Var = (ca9) ((sp0) obj).e;
                if (!ca9Var.b()) {
                    ca9Var.setProgress(0.0f);
                    ca9Var.d();
                    return;
                }
                return;
            case 3:
                wb1 wb1Var = (wb1) obj;
                CameraView cameraView = wb1Var.d;
                if (cameraView != null && (cameraSession = cameraView.getCameraSession()) != null) {
                    ShapeDrawable shapeDrawable = (ShapeDrawable) wb1Var.w.getBackground();
                    AnimatorSet animatorSet = wb1Var.x;
                    if (animatorSet != null) {
                        animatorSet.cancel();
                        wb1Var.x = null;
                    }
                    wb1Var.x = new AnimatorSet();
                    qo qoVar = so.e;
                    if (wb1Var.w.getTag() == null) {
                        i = 68;
                    } else {
                        i = 34;
                    }
                    ObjectAnimator ofInt = ObjectAnimator.ofInt(shapeDrawable, qoVar, i);
                    ofInt.addUpdateListener(new pb1(wb1Var, (byte) 1));
                    wb1Var.x.playTogether(ofInt);
                    wb1Var.x.setDuration(200L);
                    wb1Var.x.setInterpolator(r63.f);
                    wb1Var.x.addListener(new l91(wb1Var, (byte) 1));
                    wb1Var.x.start();
                    Object tag = wb1Var.w.getTag();
                    ImageView imageView = wb1Var.w;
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
                ad1 ad1Var = (ad1) obj;
                uc1 uc1Var = ad1Var.f;
                uc1Var.l();
                uc1Var.m(true);
                sc1 sc1Var = ad1Var.d0;
                am.r(sc1Var);
                sc1Var.run();
                return;
            case 5:
                ed1 ed1Var = (ed1) obj;
                li7.e1().edit().putInt("aihintshown", 3).apply();
                b1 b1Var = new b1(ed1Var.getContext(), new e83());
                b1Var.k1(ed1Var.f.getText());
                b1Var.a2 = new rg2(ed1Var, (byte) 12);
                b1Var.i1(0L, true, new k12(ed1Var, (byte) 2));
                b1Var.show();
                return;
            case 6:
                ((rjb) obj).C();
                return;
            case 7:
                ((bf7) obj).run();
                return;
            case 8:
                ((fj1) obj).B0();
                return;
            case 9:
                hw1 hw1Var = ((yr1) obj).b;
                hw1Var.j0.p();
                o51 o51Var = hw1Var.Y1;
                if (o51Var != null) {
                    o51Var.U0(0, null);
                }
                hw1Var.na();
                return;
            case 10:
                hw1 hw1Var2 = ((rv1) obj).a;
                iq5Var = ((e) hw1Var2).parentLayout;
                if (iq5Var != null) {
                    iq5Var2 = ((e) hw1Var2).parentLayout;
                    ((ActionBarLayout) iq5Var2).o();
                    return;
                }
                return;
            case 11:
                int i3 = ChatActivityEnterView.W7;
                ((ix1) obj).a(Boolean.TRUE, 0, 0);
                return;
            case 12:
                ((i62) obj).K.U(null, null);
                return;
            case 13:
                q92 q92Var = (q92) obj;
                q92Var.W(true, 0, 0, 0L, false);
                dc7 dc7Var = q92Var.l0;
                if (dc7Var != null) {
                    dc7Var.f(true);
                    q92Var.l0 = null;
                    return;
                }
                return;
            case 14:
                vb2 vb2Var = (vb2) obj;
                vb2Var.w.setProgress(0.0f);
                vb2Var.w.d();
                return;
            case 15:
                ((nf2) obj).e.p0(true);
                return;
            case 16:
                xk2 xk2Var = (xk2) obj;
                if (!xk2Var.q1) {
                    int i4 = xk2Var.p1;
                    if (i4 != xk2Var.o1) {
                        xk2Var.q1 = true;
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
                        fh1 fh1Var = xk2Var.r1.a;
                        li7 messagesController = fh1Var.getMessagesController();
                        TLRPC.Chat chat = fh1Var.f;
                        messagesController.W4(i2, -chat.id);
                        TLRPC.ChatFull N0 = fh1Var.getMessagesController().N0(chat.id);
                        if (N0 != null) {
                            fh1Var.x.k(-chat.id, i6, null, Integer.valueOf(N0.ttl_period), null, null);
                        }
                    }
                    if (xk2Var.q1) {
                        am.g3(new je2(xk2Var, (byte) 7), 200L);
                        return;
                    } else {
                        xk2Var.dismiss();
                        return;
                    }
                }
                return;
            case 17:
                ((to2) obj).dismiss();
                return;
            case 18:
                wp2 wp2Var = (wp2) obj;
                TLRPC.Chat chat2 = wp2Var.J;
                if (chat2 != null && !chat2.title.equals(((gu0) wp2Var.r.b).getText().toString())) {
                    wp2Var.getMessagesController().A(wp2Var.J.id, ((gu0) wp2Var.r.b).getText().toString(), new rp2(wp2Var, (byte) 1));
                }
                TLRPC.Chat chat3 = wp2Var.J;
                if (chat3 != null && wp2Var.n != wp2Var.h) {
                    if (chat3.default_banned_rights == null) {
                        chat3.default_banned_rights = new TLRPC.TL_chatBannedRights();
                    }
                    wp2Var.J.default_banned_rights.manage_linked_peers = !wp2Var.n;
                    wp2Var.getMessagesController().V4(wp2Var.c, wp2Var.J.default_banned_rights, false, wp2Var);
                }
                wp2Var.finishFragment();
                return;
            case 19:
                ((xp2) obj).dismiss();
                return;
            case 20:
                ((qq2) obj).n.j1.C(0);
                return;
            case 21:
                wq2 wq2Var = ((rq2) obj).r;
                if (!ve2.w(27, wq2Var.l1)) {
                    wq2Var.dismiss();
                    return;
                }
                l61 l61Var = wq2Var.n1;
                if (!l61Var.R) {
                    l61Var.setLoading(true);
                    li7 s1 = li7.s1(wq2Var.a);
                    kq2 kq2Var = new kq2(wq2Var, (byte) 2);
                    TLRPC.TL_channels_getAdminedPublicChannels tL_channels_getAdminedPublicChannels = new TLRPC.TL_channels_getAdminedPublicChannels();
                    tL_channels_getAdminedPublicChannels.for_community_peer = true;
                    s1.getConnectionsManager().sendRequestTyped(tL_channels_getAdminedPublicChannels, new sc((byte) 0), new og2(s1, kq2Var, (byte) 28));
                    return;
                }
                return;
            case 22:
                ((ContactsActivity) obj).m0();
                return;
            case 23:
                ((v23) obj).run();
                return;
            case 24:
                yn9 yn9Var = (yn9) obj;
                zhb zhbVar = (zhb) yn9Var.c;
                zhbVar.a0.w1 = true;
                ((e43[]) yn9Var.b)[0].dismiss();
                zhbVar.h(true);
                return;
            case 25:
                l73 l73Var = (l73) obj;
                if (l73Var.k) {
                    l73Var.d();
                    return;
                }
                return;
            case 26:
                ftb ftbVar = ((ftb[]) obj)[0];
                ftbVar.setChecked(!ftbVar.e.h);
                return;
            case 27:
                ((vy0) ((xhd) obj).a).w0.run();
                return;
            case 28:
                gp9.o(3, (e) obj);
                return;
            default:
                ((vg3) obj).Y0(true);
                return;
        }
    }

    public u81(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }
}
