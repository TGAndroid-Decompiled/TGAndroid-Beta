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
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.ChatActivityEnterView;
import org.telegram.ui.ContactsActivity;
public final class r91 implements View.OnClickListener {
    public final byte a;
    public final Object b;

    public r91(v33 v33Var, ow9 ow9Var, a61 a61Var) {
        this.a = (byte) 23;
        this.b = ow9Var;
    }

    @Override
    public final void onClick(View view) {
        CameraSessionWrapper cameraSession;
        int i;
        qo5 qo5Var;
        qo5 qo5Var2;
        byte b = this.a;
        int i2 = 0;
        Object obj = this.b;
        switch (b) {
            case 0:
                ((ej7) obj).run();
                return;
            case 1:
                n79 n79Var = (n79) ((gp0) obj).e;
                if (!n79Var.b()) {
                    n79Var.setProgress(0.0f);
                    n79Var.d();
                    return;
                }
                return;
            case 2:
                lb1 lb1Var = (lb1) obj;
                CameraView cameraView = lb1Var.d;
                if (cameraView != null && (cameraSession = cameraView.getCameraSession()) != null) {
                    ShapeDrawable shapeDrawable = (ShapeDrawable) lb1Var.w.getBackground();
                    AnimatorSet animatorSet = lb1Var.x;
                    if (animatorSet != null) {
                        animatorSet.cancel();
                        lb1Var.x = null;
                    }
                    lb1Var.x = new AnimatorSet();
                    co coVar = fo.e;
                    if (lb1Var.w.getTag() == null) {
                        i = 68;
                    } else {
                        i = 34;
                    }
                    ObjectAnimator ofInt = ObjectAnimator.ofInt(shapeDrawable, coVar, i);
                    ofInt.addUpdateListener(new eb1(lb1Var, (byte) 1));
                    lb1Var.x.playTogether(ofInt);
                    lb1Var.x.setDuration(200L);
                    lb1Var.x.setInterpolator(j63.f);
                    lb1Var.x.addListener(new z81(lb1Var, (byte) 1));
                    lb1Var.x.start();
                    Object tag = lb1Var.w.getTag();
                    ImageView imageView = lb1Var.w;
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
            case 3:
                pc1 pc1Var = (pc1) obj;
                jc1 jc1Var = pc1Var.f;
                jc1Var.l();
                jc1Var.m(true);
                hc1 hc1Var = pc1Var.d0;
                ol.r(hc1Var);
                hc1Var.run();
                return;
            case 4:
                tc1 tc1Var = (tc1) obj;
                yg7.e1().edit().putInt("aihintshown", 3).apply();
                b1 b1Var = new b1(tc1Var.getContext(), new w73());
                b1Var.k1(tc1Var.f.getText());
                b1Var.a2 = new jg2(tc1Var, (byte) 12);
                b1Var.i1(0L, true, new f12(tc1Var, (byte) 2));
                b1Var.show();
                return;
            case 5:
                ((dhb) obj).B();
                return;
            case 6:
                ((qd7) obj).run();
                return;
            case 7:
                ((xi1) obj).A0();
                return;
            case 8:
                bw1 bw1Var = ((pr1) obj).b;
                bw1Var.j0.p();
                d51 d51Var = bw1Var.Y1;
                if (d51Var != null) {
                    d51Var.U0(0, null);
                }
                bw1Var.ma();
                return;
            case 9:
                bw1 bw1Var2 = ((lv1) obj).a;
                qo5Var = ((e) bw1Var2).parentLayout;
                if (qo5Var != null) {
                    qo5Var2 = ((e) bw1Var2).parentLayout;
                    ((ActionBarLayout) qo5Var2).p();
                    return;
                }
                return;
            case 10:
                int i3 = ChatActivityEnterView.Y7;
                ((dx1) obj).a(Boolean.TRUE, 0, 0);
                return;
            case 11:
                ((c62) obj).K.U(null, null);
                return;
            case 12:
                j92 j92Var = (j92) obj;
                j92Var.W(true, 0, 0, 0L, false);
                sa7 sa7Var = j92Var.l0;
                if (sa7Var != null) {
                    sa7Var.f(true);
                    j92Var.l0 = null;
                    return;
                }
                return;
            case 13:
                nb2 nb2Var = (nb2) obj;
                nb2Var.w.setProgress(0.0f);
                nb2Var.w.d();
                return;
            case 14:
                ((ff2) obj).e.o0(true);
                return;
            case 15:
                ok2 ok2Var = (ok2) obj;
                if (!ok2Var.q1) {
                    int i4 = ok2Var.p1;
                    if (i4 != ok2Var.o1) {
                        ok2Var.q1 = true;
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
                        xg1 xg1Var = ok2Var.r1.a;
                        yg7 messagesController = xg1Var.getMessagesController();
                        TLRPC.Chat chat = xg1Var.f;
                        messagesController.U4(i2, -chat.id);
                        TLRPC.ChatFull N0 = xg1Var.getMessagesController().N0(chat.id);
                        if (N0 != null) {
                            xg1Var.x.k(-chat.id, i6, null, Integer.valueOf(N0.ttl_period), null, null);
                        }
                    }
                    if (ok2Var.q1) {
                        ol.e3(new be2(ok2Var, (byte) 7), 200L);
                        return;
                    } else {
                        ok2Var.dismiss();
                        return;
                    }
                }
                return;
            case 16:
                ((jo2) obj).dismiss();
                return;
            case 17:
                np2 np2Var = (np2) obj;
                TLRPC.Chat chat2 = np2Var.J;
                if (chat2 != null && !chat2.title.equals(((vt0) np2Var.r.b).getText().toString())) {
                    np2Var.getMessagesController().A(np2Var.J.id, ((vt0) np2Var.r.b).getText().toString(), new ip2(np2Var, (byte) 1));
                }
                TLRPC.Chat chat3 = np2Var.J;
                if (chat3 != null && np2Var.n != np2Var.h) {
                    if (chat3.default_banned_rights == null) {
                        chat3.default_banned_rights = new TLRPC.TL_chatBannedRights();
                    }
                    np2Var.J.default_banned_rights.manage_linked_peers = !np2Var.n;
                    np2Var.getMessagesController().T4(np2Var.c, np2Var.J.default_banned_rights, false, np2Var);
                }
                np2Var.finishFragment();
                return;
            case 18:
                ((op2) obj).dismiss();
                return;
            case 19:
                ((hq2) obj).n.j1.D(0);
                return;
            case 20:
                nq2 nq2Var = ((iq2) obj).r;
                if (!ne2.w(27, nq2Var.l1)) {
                    nq2Var.dismiss();
                    return;
                }
                a61 a61Var = nq2Var.n1;
                if (!a61Var.R) {
                    a61Var.setLoading(true);
                    yg7 s1 = yg7.s1(nq2Var.a);
                    bq2 bq2Var = new bq2(nq2Var, (byte) 2);
                    TLRPC.TL_channels_getAdminedPublicChannels tL_channels_getAdminedPublicChannels = new TLRPC.TL_channels_getAdminedPublicChannels();
                    tL_channels_getAdminedPublicChannels.for_community_peer = true;
                    s1.getConnectionsManager().sendRequestTyped(tL_channels_getAdminedPublicChannels, new pc((byte) 0), new gg2(s1, bq2Var, (byte) 28));
                    return;
                }
                return;
            case 21:
                ((ContactsActivity) obj).m0();
                return;
            case 22:
                ((m23) obj).run();
                return;
            case 23:
                ow9 ow9Var = (ow9) obj;
                mfb mfbVar = (mfb) ow9Var.b;
                mfbVar.a0.w1 = true;
                ((v33[]) ow9Var.c)[0].dismiss();
                mfbVar.h(true);
                return;
            case 24:
                d73 d73Var = (d73) obj;
                if (d73Var.k) {
                    d73Var.d();
                    return;
                }
                return;
            case 25:
                tqb tqbVar = ((tqb[]) obj)[0];
                tqbVar.setChecked(!tqbVar.e.h);
                return;
            case 26:
                ((ky0) ((rfd) obj).a).w0.run();
                return;
            case 27:
                cn9.o(3, (e) obj);
                return;
            case 28:
                ((lg3) obj).Y0(true);
                return;
            default:
                final bh3 bh3Var = (bh3) obj;
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(bh3Var.getContext());
                String M0 = of6.M0(2131752055, null);
                pd pdVar = alertDialog$Builder.a;
                pdVar.S = M0;
                pdVar.U = of6.M0(2131752053, null);
                alertDialog$Builder.g(of6.M0(2131752562, null), new md() {
                    @Override
                    public final void n(pd pdVar2, int i7) {
                        byte b2 = r2;
                        bh3 bh3Var2 = bh3Var;
                        switch (b2) {
                            case 0:
                                bh3Var2.dismiss();
                                return;
                            default:
                                bh3Var2.dismiss();
                                m17 m17Var = bh3Var2.Q1;
                                ((x71) m17Var.c).f0(bh3Var2.P1, bh3Var2.S1, bh3Var2.X1);
                                return;
                        }
                    }
                });
                alertDialog$Builder.j(of6.M0(2131752058, null), new md() {
                    @Override
                    public final void n(pd pdVar2, int i7) {
                        byte b2 = r2;
                        bh3 bh3Var2 = bh3Var;
                        switch (b2) {
                            case 0:
                                bh3Var2.dismiss();
                                return;
                            default:
                                bh3Var2.dismiss();
                                m17 m17Var = bh3Var2.Q1;
                                ((x71) m17Var.c).f0(bh3Var2.P1, bh3Var2.S1, bh3Var2.X1);
                                return;
                        }
                    }
                });
                pdVar.show();
                pdVar.h();
                return;
        }
    }

    public r91(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }
}
