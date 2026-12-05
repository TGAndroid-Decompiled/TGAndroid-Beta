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
public final class s91 implements View.OnClickListener {
    public final byte a;
    public final Object b;

    public s91(v33 v33Var, xx9 xx9Var, b61 b61Var) {
        this.a = (byte) 23;
        this.b = xx9Var;
    }

    @Override
    public final void onClick(View view) {
        CameraSessionWrapper cameraSession;
        int i;
        zo5 zo5Var;
        zo5 zo5Var2;
        byte b = this.a;
        int i2 = 0;
        Object obj = this.b;
        switch (b) {
            case 0:
                ((qj7) obj).run();
                return;
            case 1:
                x89 x89Var = (x89) ((hp0) obj).e;
                if (!x89Var.b()) {
                    x89Var.setProgress(0.0f);
                    x89Var.d();
                    return;
                }
                return;
            case 2:
                mb1 mb1Var = (mb1) obj;
                CameraView cameraView = mb1Var.d;
                if (cameraView != null && (cameraSession = cameraView.getCameraSession()) != null) {
                    ShapeDrawable shapeDrawable = (ShapeDrawable) mb1Var.w.getBackground();
                    AnimatorSet animatorSet = mb1Var.x;
                    if (animatorSet != null) {
                        animatorSet.cancel();
                        mb1Var.x = null;
                    }
                    mb1Var.x = new AnimatorSet();
                    eo eoVar = go.e;
                    if (mb1Var.w.getTag() == null) {
                        i = 68;
                    } else {
                        i = 34;
                    }
                    ObjectAnimator ofInt = ObjectAnimator.ofInt(shapeDrawable, eoVar, i);
                    ofInt.addUpdateListener(new fb1(mb1Var, (byte) 1));
                    mb1Var.x.playTogether(ofInt);
                    mb1Var.x.setDuration(200L);
                    mb1Var.x.setInterpolator(j63.f);
                    mb1Var.x.addListener(new a91(mb1Var, (byte) 1));
                    mb1Var.x.start();
                    Object tag = mb1Var.w.getTag();
                    ImageView imageView = mb1Var.w;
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
                qc1 qc1Var = (qc1) obj;
                kc1 kc1Var = qc1Var.f;
                kc1Var.l();
                kc1Var.m(true);
                ic1 ic1Var = qc1Var.d0;
                pl.r(ic1Var);
                ic1Var.run();
                return;
            case 4:
                uc1 uc1Var = (uc1) obj;
                kh7.e1().edit().putInt("aihintshown", 3).apply();
                b1 b1Var = new b1(uc1Var.getContext(), new w73());
                b1Var.k1(uc1Var.f.getText());
                b1Var.a2 = new jg2(uc1Var, (byte) 12);
                b1Var.i1(0L, true, new f12(uc1Var, (byte) 2));
                b1Var.show();
                return;
            case 5:
                ((rib) obj).B();
                return;
            case 6:
                ((ed7) obj).run();
                return;
            case 7:
                ((xi1) obj).A0();
                return;
            case 8:
                bw1 bw1Var = ((pr1) obj).b;
                bw1Var.j0.p();
                e51 e51Var = bw1Var.Y1;
                if (e51Var != null) {
                    e51Var.U0(0, null);
                }
                bw1Var.ma();
                return;
            case 9:
                bw1 bw1Var2 = ((lv1) obj).a;
                zo5Var = ((e) bw1Var2).parentLayout;
                if (zo5Var != null) {
                    zo5Var2 = ((e) bw1Var2).parentLayout;
                    ((ActionBarLayout) zo5Var2).p();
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
                eb7 eb7Var = j92Var.l0;
                if (eb7Var != null) {
                    eb7Var.f(true);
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
                        kh7 messagesController = xg1Var.getMessagesController();
                        TLRPC.Chat chat = xg1Var.f;
                        messagesController.W4(i2, -chat.id);
                        TLRPC.ChatFull N0 = xg1Var.getMessagesController().N0(chat.id);
                        if (N0 != null) {
                            xg1Var.x.k(-chat.id, i6, null, Integer.valueOf(N0.ttl_period), null, null);
                        }
                    }
                    if (ok2Var.q1) {
                        pl.f3(new be2(ok2Var, (byte) 7), 200L);
                        return;
                    } else {
                        ok2Var.dismiss();
                        return;
                    }
                }
                return;
            case 16:
                ((ko2) obj).dismiss();
                return;
            case 17:
                op2 op2Var = (op2) obj;
                TLRPC.Chat chat2 = op2Var.J;
                if (chat2 != null && !chat2.title.equals(((wt0) op2Var.r.b).getText().toString())) {
                    op2Var.getMessagesController().A(op2Var.J.id, ((wt0) op2Var.r.b).getText().toString(), new jp2(op2Var, (byte) 1));
                }
                TLRPC.Chat chat3 = op2Var.J;
                if (chat3 != null && op2Var.n != op2Var.h) {
                    if (chat3.default_banned_rights == null) {
                        chat3.default_banned_rights = new TLRPC.TL_chatBannedRights();
                    }
                    op2Var.J.default_banned_rights.manage_linked_peers = !op2Var.n;
                    op2Var.getMessagesController().V4(op2Var.c, op2Var.J.default_banned_rights, false, op2Var);
                }
                op2Var.finishFragment();
                return;
            case 18:
                ((pp2) obj).dismiss();
                return;
            case 19:
                ((iq2) obj).n.j1.D(0);
                return;
            case 20:
                oq2 oq2Var = ((jq2) obj).r;
                if (!ne2.w(27, oq2Var.l1)) {
                    oq2Var.dismiss();
                    return;
                }
                b61 b61Var = oq2Var.n1;
                if (!b61Var.R) {
                    b61Var.setLoading(true);
                    kh7 s1 = kh7.s1(oq2Var.a);
                    cq2 cq2Var = new cq2(oq2Var, (byte) 2);
                    TLRPC.TL_channels_getAdminedPublicChannels tL_channels_getAdminedPublicChannels = new TLRPC.TL_channels_getAdminedPublicChannels();
                    tL_channels_getAdminedPublicChannels.for_community_peer = true;
                    s1.getConnectionsManager().sendRequestTyped(tL_channels_getAdminedPublicChannels, new qc((byte) 0), new gg2(s1, cq2Var, (byte) 28));
                    return;
                }
                return;
            case 21:
                ((ContactsActivity) obj).l0();
                return;
            case 22:
                ((m23) obj).run();
                return;
            case 23:
                xx9 xx9Var = (xx9) obj;
                ahb ahbVar = (ahb) xx9Var.b;
                ahbVar.a0.w1 = true;
                ((v33[]) xx9Var.c)[0].dismiss();
                ahbVar.h(true);
                return;
            case 24:
                d73 d73Var = (d73) obj;
                if (d73Var.k) {
                    d73Var.d();
                    return;
                }
                return;
            case 25:
                hsb hsbVar = ((hsb[]) obj)[0];
                hsbVar.setChecked(!hsbVar.e.h);
                return;
            case 26:
                ((ly0) ((ghd) obj).a).w0.run();
                return;
            case 27:
                io9.n(3, (e) obj);
                return;
            case 28:
                ((lg3) obj).Y0(true);
                return;
            default:
                final bh3 bh3Var = (bh3) obj;
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(bh3Var.getContext());
                String M0 = ag6.M0(2131752055, null);
                qd qdVar = alertDialog$Builder.a;
                qdVar.S = M0;
                qdVar.U = ag6.M0(2131752053, null);
                alertDialog$Builder.g(ag6.M0(2131752562, null), new nd() {
                    @Override
                    public final void n(qd qdVar2, int i7) {
                        byte b2 = r2;
                        bh3 bh3Var2 = bh3Var;
                        switch (b2) {
                            case 0:
                                bh3Var2.dismiss();
                                return;
                            default:
                                bh3Var2.dismiss();
                                y17 y17Var = bh3Var2.Q1;
                                ((y71) y17Var.c).f0(bh3Var2.P1, bh3Var2.S1, bh3Var2.X1);
                                return;
                        }
                    }
                });
                alertDialog$Builder.j(ag6.M0(2131752058, null), new nd() {
                    @Override
                    public final void n(qd qdVar2, int i7) {
                        byte b2 = r2;
                        bh3 bh3Var2 = bh3Var;
                        switch (b2) {
                            case 0:
                                bh3Var2.dismiss();
                                return;
                            default:
                                bh3Var2.dismiss();
                                y17 y17Var = bh3Var2.Q1;
                                ((y71) y17Var.c).f0(bh3Var2.P1, bh3Var2.S1, bh3Var2.X1);
                                return;
                        }
                    }
                });
                qdVar.show();
                qdVar.h();
                return;
        }
    }

    public s91(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }
}
