package defpackage;

import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.graphics.drawable.ShapeDrawable;
import android.view.View;
import android.widget.ImageView;
import org.telegram.messenger.camera.CameraSessionWrapper;
import org.telegram.messenger.camera.CameraView;
import org.telegram.tgnet.TLRPC;
import org.telegram.tlgen.TLMethod_channels_getAdminedPublicChannels;
import org.telegram.ui.ActionBar.ActionBarLayout;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.ChatActivityEnterView;
import org.telegram.ui.ContactsActivity;
public final class u81 implements View.OnClickListener {
    public final byte a;
    public final Object b;

    public u81(n43 n43Var, co9 co9Var, l61 l61Var) {
        this.a = (byte) 24;
        this.b = co9Var;
    }

    @Override
    public final void onClick(View view) {
        CameraSessionWrapper cameraSession;
        int i;
        tr5 tr5Var;
        tr5 tr5Var2;
        byte b = this.a;
        int i2 = 0;
        Object obj = this.b;
        switch (b) {
            case 0:
                x81 x81Var = (x81) obj;
                switch (x81Var.f) {
                    case 0:
                        ((y81) x81Var.h).r.G.d(null, (l81) x81Var.getTag(), true);
                        return;
                    default:
                        ((d91) x81Var.h).n.G.d(null, (l81) x81Var.getTag(), true);
                        return;
                }
            case 1:
                ((um7) obj).run();
                return;
            case 2:
                fd9 fd9Var = (fd9) ((qp0) obj).e;
                if (!fd9Var.b()) {
                    fd9Var.setProgress(0.0f);
                    fd9Var.d();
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
                    ro roVar = to.e;
                    if (wb1Var.w.getTag() == null) {
                        i = 68;
                    } else {
                        i = 34;
                    }
                    ObjectAnimator ofInt = ObjectAnimator.ofInt(shapeDrawable, roVar, i);
                    ofInt.addUpdateListener(new pb1(wb1Var, (byte) 1));
                    wb1Var.x.playTogether(ofInt);
                    wb1Var.x.setDuration(200L);
                    wb1Var.x.setInterpolator(a73.f);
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
                pk7.e1().edit().putInt("aihintshown", 3).apply();
                b1 b1Var = new b1(ed1Var.getContext(), new n83());
                b1Var.l1(ed1Var.f.getText());
                b1Var.a2 = new ah2(ed1Var, (byte) 12);
                b1Var.j1(0L, true, new d12(ed1Var, (byte) 2));
                b1Var.show();
                return;
            case 6:
                ((onb) obj).B();
                return;
            case 7:
                ((og7) obj).run();
                return;
            case 8:
                ((fj1) obj).B0();
                return;
            case 9:
                zv1 zv1Var = ((qr1) obj).b;
                zv1Var.k0.p();
                l51 l51Var = zv1Var.Z1;
                if (l51Var != null) {
                    l51Var.U0(0, null);
                }
                zv1Var.la();
                return;
            case 10:
                zv1 zv1Var2 = ((jv1) obj).a;
                tr5Var = ((e) zv1Var2).parentLayout;
                if (tr5Var != null) {
                    tr5Var2 = ((e) zv1Var2).parentLayout;
                    ((ActionBarLayout) tr5Var2).o();
                    return;
                }
                return;
            case 11:
                int i3 = ChatActivityEnterView.V7;
                ((cx1) obj).a(Boolean.TRUE, 0, 0);
                return;
            case 12:
                ((c62) obj).K.U(null, null);
                return;
            case 13:
                l92 l92Var = (l92) obj;
                l92Var.W(true, 0, 0, 0L, false);
                fe7 fe7Var = l92Var.l0;
                if (fe7Var != null) {
                    fe7Var.f(true);
                    l92Var.l0 = null;
                    return;
                }
                return;
            case 14:
                yb2 yb2Var = (yb2) obj;
                yb2Var.w.setProgress(0.0f);
                yb2Var.w.d();
                return;
            case 15:
                ((wf2) obj).e.p0(true);
                return;
            case 16:
                jl2 jl2Var = (jl2) obj;
                if (!jl2Var.q1) {
                    int i4 = jl2Var.p1;
                    if (i4 != jl2Var.o1) {
                        jl2Var.q1 = true;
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
                        fh1 fh1Var = jl2Var.r1.a;
                        pk7 messagesController = fh1Var.getMessagesController();
                        TLRPC.Chat chat = fh1Var.f;
                        messagesController.Y4(i2, -chat.id);
                        TLRPC.ChatFull N0 = fh1Var.getMessagesController().N0(chat.id);
                        if (N0 != null) {
                            fh1Var.x.k(-chat.id, i6, null, Integer.valueOf(N0.ttl_period), null, null);
                        }
                    }
                    if (jl2Var.q1) {
                        bm.h3(new pe2(jl2Var, (byte) 7), 200L);
                        return;
                    } else {
                        jl2Var.dismiss();
                        return;
                    }
                }
                return;
            case 17:
                ((dp2) obj).dismiss();
                return;
            case 18:
                gq2 gq2Var = (gq2) obj;
                TLRPC.Chat chat2 = gq2Var.J;
                if (chat2 != null && !chat2.title.equals(((cu0) gq2Var.r.b).getText().toString())) {
                    gq2Var.getMessagesController().A(gq2Var.J.id, ((cu0) gq2Var.r.b).getText().toString(), new bq2(gq2Var, (byte) 1));
                }
                TLRPC.Chat chat3 = gq2Var.J;
                if (chat3 != null && gq2Var.n != gq2Var.h) {
                    if (chat3.default_banned_rights == null) {
                        chat3.default_banned_rights = new TLRPC.TL_chatBannedRights();
                    }
                    gq2Var.J.default_banned_rights.manage_linked_peers = !gq2Var.n;
                    gq2Var.getMessagesController().X4(gq2Var.c, gq2Var.J.default_banned_rights, false, gq2Var);
                }
                gq2Var.finishFragment();
                return;
            case 19:
                ((hq2) obj).dismiss();
                return;
            case 20:
                ((ar2) obj).n.j1.E(0);
                return;
            case 21:
                gr2 gr2Var = ((br2) obj).r;
                if (!bf2.w(27, gr2Var.l1)) {
                    gr2Var.dismiss();
                    return;
                }
                l61 l61Var = gr2Var.n1;
                if (!l61Var.R) {
                    l61Var.setLoading(true);
                    pk7 u1 = pk7.u1(gr2Var.a);
                    uq2 uq2Var = new uq2(gr2Var, (byte) 2);
                    TLMethod_channels_getAdminedPublicChannels tLMethod_channels_getAdminedPublicChannels = new TLMethod_channels_getAdminedPublicChannels();
                    tLMethod_channels_getAdminedPublicChannels.for_community_peer = true;
                    u1.getConnectionsManager().sendRequestTyped(tLMethod_channels_getAdminedPublicChannels, new tc((byte) 0), new xg2(u1, uq2Var, (byte) 27));
                    return;
                }
                return;
            case 22:
                ((ContactsActivity) obj).l0();
                return;
            case 23:
                ((f33) obj).run();
                return;
            case 24:
                co9 co9Var = (co9) obj;
                vlb vlbVar = (vlb) co9Var.b;
                vlbVar.a0.w1 = true;
                ((n43[]) co9Var.c)[0].dismiss();
                vlbVar.h(true);
                return;
            case 25:
                u73 u73Var = (u73) obj;
                if (u73Var.k) {
                    u73Var.d();
                    return;
                }
                return;
            case 26:
                kxb kxbVar = ((kxb[]) obj)[0];
                kxbVar.setChecked(!kxbVar.e.h);
                return;
            case 27:
                ((ry0) ((mnd) obj).b).w0.run();
                return;
            case 28:
                nu9.o(3, (e) obj);
                return;
            default:
                ((eh3) obj).Z0(true);
                return;
        }
    }

    public u81(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }
}
