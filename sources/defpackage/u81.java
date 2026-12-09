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

    public u81(g43 g43Var, jp9 jp9Var, l61 l61Var) {
        this.a = (byte) 24;
        this.b = jp9Var;
    }

    @Override
    public final void onClick(View view) {
        CameraSessionWrapper cameraSession;
        int i;
        jq5 jq5Var;
        jq5 jq5Var2;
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
                ((cl7) obj).run();
                return;
            case 2:
                la9 la9Var = (la9) ((rp0) obj).e;
                if (!la9Var.b()) {
                    la9Var.setProgress(0.0f);
                    la9Var.d();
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
                    wb1Var.x.setInterpolator(t63.f);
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
                bm.r(sc1Var);
                sc1Var.run();
                return;
            case 5:
                ed1 ed1Var = (ed1) obj;
                xi7.e1().edit().putInt("aihintshown", 3).apply();
                b1 b1Var = new b1(ed1Var.getContext(), new g83());
                b1Var.k1(ed1Var.f.getText());
                b1Var.a2 = new sg2(ed1Var, (byte) 12);
                b1Var.i1(0L, true, new o12(ed1Var, (byte) 2));
                b1Var.show();
                return;
            case 6:
                ((wjb) obj).B();
                return;
            case 7:
                ((nf7) obj).run();
                return;
            case 8:
                ((hj1) obj).A0();
                return;
            case 9:
                kw1 kw1Var = ((as1) obj).b;
                kw1Var.j0.p();
                o51 o51Var = kw1Var.Y1;
                if (o51Var != null) {
                    o51Var.U0(0, null);
                }
                kw1Var.ma();
                return;
            case 10:
                kw1 kw1Var2 = ((uv1) obj).a;
                jq5Var = ((e) kw1Var2).parentLayout;
                if (jq5Var != null) {
                    jq5Var2 = ((e) kw1Var2).parentLayout;
                    ((ActionBarLayout) jq5Var2).p();
                    return;
                }
                return;
            case 11:
                int i3 = ChatActivityEnterView.W7;
                ((mx1) obj).a(Boolean.TRUE, 0, 0);
                return;
            case 12:
                ((l62) obj).K.U(null, null);
                return;
            case 13:
                s92 s92Var = (s92) obj;
                s92Var.W(true, 0, 0, 0L, false);
                pc7 pc7Var = s92Var.l0;
                if (pc7Var != null) {
                    pc7Var.f(true);
                    s92Var.l0 = null;
                    return;
                }
                return;
            case 14:
                xb2 xb2Var = (xb2) obj;
                xb2Var.w.setProgress(0.0f);
                xb2Var.w.d();
                return;
            case 15:
                ((of2) obj).e.o0(true);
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
                        hh1 hh1Var = xk2Var.r1.a;
                        xi7 messagesController = hh1Var.getMessagesController();
                        TLRPC.Chat chat = hh1Var.f;
                        messagesController.W4(i2, -chat.id);
                        TLRPC.ChatFull N0 = hh1Var.getMessagesController().N0(chat.id);
                        if (N0 != null) {
                            hh1Var.x.k(-chat.id, i6, null, Integer.valueOf(N0.ttl_period), null, null);
                        }
                    }
                    if (xk2Var.q1) {
                        bm.g3(new ab2(xk2Var, (byte) 9), 200L);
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
                xp2 xp2Var = (xp2) obj;
                TLRPC.Chat chat2 = xp2Var.J;
                if (chat2 != null && !chat2.title.equals(((gu0) xp2Var.r.b).getText().toString())) {
                    xp2Var.getMessagesController().A(xp2Var.J.id, ((gu0) xp2Var.r.b).getText().toString(), new sp2(xp2Var, (byte) 1));
                }
                TLRPC.Chat chat3 = xp2Var.J;
                if (chat3 != null && xp2Var.n != xp2Var.h) {
                    if (chat3.default_banned_rights == null) {
                        chat3.default_banned_rights = new TLRPC.TL_chatBannedRights();
                    }
                    xp2Var.J.default_banned_rights.manage_linked_peers = !xp2Var.n;
                    xp2Var.getMessagesController().V4(xp2Var.c, xp2Var.J.default_banned_rights, false, xp2Var);
                }
                xp2Var.finishFragment();
                return;
            case 19:
                ((yp2) obj).dismiss();
                return;
            case 20:
                ((rq2) obj).n.j1.E(0);
                return;
            case 21:
                xq2 xq2Var = ((sq2) obj).r;
                if (!we2.w(27, xq2Var.l1)) {
                    xq2Var.dismiss();
                    return;
                }
                l61 l61Var = xq2Var.n1;
                if (!l61Var.R) {
                    l61Var.setLoading(true);
                    xi7 s1 = xi7.s1(xq2Var.a);
                    lq2 lq2Var = new lq2(xq2Var, (byte) 2);
                    TLRPC.TL_channels_getAdminedPublicChannels tL_channels_getAdminedPublicChannels = new TLRPC.TL_channels_getAdminedPublicChannels();
                    tL_channels_getAdminedPublicChannels.for_community_peer = true;
                    s1.getConnectionsManager().sendRequestTyped(tL_channels_getAdminedPublicChannels, new tc((byte) 0), new pg2(s1, lq2Var, (byte) 28));
                    return;
                }
                return;
            case 22:
                ((ContactsActivity) obj).l0();
                return;
            case 23:
                ((x23) obj).run();
                return;
            case 24:
                jp9 jp9Var = (jp9) obj;
                fib fibVar = (fib) jp9Var.b;
                fibVar.a0.w1 = true;
                ((g43[]) jp9Var.c)[0].dismiss();
                fibVar.h(true);
                return;
            case 25:
                n73 n73Var = (n73) obj;
                if (n73Var.k) {
                    n73Var.d();
                    return;
                }
                return;
            case 26:
                ktb ktbVar = ((ktb[]) obj)[0];
                ktbVar.setChecked(!ktbVar.e.h);
                return;
            case 27:
                ((vy0) ((oo6) obj).a).w0.run();
                return;
            case 28:
                op9.o(3, (e) obj);
                return;
            default:
                ((wg3) obj).Y0(true);
                return;
        }
    }

    public u81(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }
}
