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
public final class f91 implements View.OnClickListener {
    public final byte a;
    public final Object b;

    public f91(c33 c33Var, zv9 zv9Var, o51 o51Var) {
        this.a = (byte) 23;
        this.b = zv9Var;
    }

    @Override
    public final void onClick(View view) {
        CameraSessionWrapper cameraSession;
        int i;
        wn5 wn5Var;
        wn5 wn5Var2;
        byte b = this.a;
        int i2 = 0;
        Object obj = this.b;
        switch (b) {
            case 0:
                ((li7) obj).run();
                return;
            case 1:
                w69 w69Var = (w69) ((uo0) obj).e;
                if (!w69Var.b()) {
                    w69Var.setProgress(0.0f);
                    w69Var.d();
                    return;
                }
                return;
            case 2:
                za1 za1Var = (za1) obj;
                CameraView cameraView = za1Var.d;
                if (cameraView != null && (cameraSession = cameraView.getCameraSession()) != null) {
                    ShapeDrawable shapeDrawable = (ShapeDrawable) za1Var.w.getBackground();
                    AnimatorSet animatorSet = za1Var.x;
                    if (animatorSet != null) {
                        animatorSet.cancel();
                        za1Var.x = null;
                    }
                    za1Var.x = new AnimatorSet();
                    pn pnVar = rn.e;
                    if (za1Var.w.getTag() == null) {
                        i = 68;
                    } else {
                        i = 34;
                    }
                    ObjectAnimator ofInt = ObjectAnimator.ofInt(shapeDrawable, pnVar, i);
                    ofInt.addUpdateListener(new sa1(za1Var, (byte) 1));
                    za1Var.x.playTogether(ofInt);
                    za1Var.x.setDuration(200L);
                    za1Var.x.setInterpolator(q53.f);
                    za1Var.x.addListener(new n81(za1Var, (byte) 1));
                    za1Var.x.start();
                    Object tag = za1Var.w.getTag();
                    ImageView imageView = za1Var.w;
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
                dc1 dc1Var = (dc1) obj;
                xb1 xb1Var = dc1Var.f;
                xb1Var.l();
                xb1Var.m(true);
                vb1 vb1Var = dc1Var.d0;
                gl.r(vb1Var);
                vb1Var.run();
                return;
            case 4:
                hc1 hc1Var = (hc1) obj;
                fg7.e1().edit().putInt("aihintshown", 3).apply();
                b1 b1Var = new b1(hc1Var.getContext(), new d73());
                b1Var.k1(hc1Var.f.getText());
                b1Var.a2 = new wf2(hc1Var, (byte) 12);
                b1Var.i1(0L, true, new s02(hc1Var, (byte) 2));
                b1Var.show();
                return;
            case 5:
                ((lgb) obj).B();
                return;
            case 6:
                ((yc7) obj).run();
                return;
            case 7:
                ((ki1) obj).A0();
                return;
            case 8:
                ov1 ov1Var = ((cr1) obj).b;
                ov1Var.j0.p();
                r41 r41Var = ov1Var.Y1;
                if (r41Var != null) {
                    r41Var.U0(0, null);
                }
                ov1Var.ma();
                return;
            case 9:
                ov1 ov1Var2 = ((yu1) obj).a;
                wn5Var = ((e) ov1Var2).parentLayout;
                if (wn5Var != null) {
                    wn5Var2 = ((e) ov1Var2).parentLayout;
                    ((ActionBarLayout) wn5Var2).p();
                    return;
                }
                return;
            case 10:
                int i3 = ChatActivityEnterView.X7;
                ((qw1) obj).a(Boolean.TRUE, 0, 0);
                return;
            case 11:
                ((p52) obj).K.U(null, null);
                return;
            case 12:
                w82 w82Var = (w82) obj;
                w82Var.W(true, 0, 0, 0L, false);
                z97 z97Var = w82Var.l0;
                if (z97Var != null) {
                    z97Var.f(true);
                    w82Var.l0 = null;
                    return;
                }
                return;
            case 13:
                ab2 ab2Var = (ab2) obj;
                ab2Var.w.setProgress(0.0f);
                ab2Var.w.d();
                return;
            case 14:
                ((se2) obj).e.o0(true);
                return;
            case 15:
                bk2 bk2Var = (bk2) obj;
                if (!bk2Var.q1) {
                    int i4 = bk2Var.p1;
                    if (i4 != bk2Var.o1) {
                        bk2Var.q1 = true;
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
                        kg1 kg1Var = bk2Var.r1.a;
                        fg7 messagesController = kg1Var.getMessagesController();
                        TLRPC.Chat chat = kg1Var.f;
                        messagesController.V4(i2, -chat.id);
                        TLRPC.ChatFull N0 = kg1Var.getMessagesController().N0(chat.id);
                        if (N0 != null) {
                            kg1Var.x.k(-chat.id, i6, null, Integer.valueOf(N0.ttl_period), null, null);
                        }
                    }
                    if (bk2Var.q1) {
                        gl.e3(new od2(bk2Var, (byte) 7), 200L);
                        return;
                    } else {
                        bk2Var.dismiss();
                        return;
                    }
                }
                return;
            case 16:
                ((vn2) obj).dismiss();
                return;
            case 17:
                ap2 ap2Var = (ap2) obj;
                TLRPC.Chat chat2 = ap2Var.J;
                if (chat2 != null && !chat2.title.equals(((jt0) ap2Var.r.b).getText().toString())) {
                    ap2Var.getMessagesController().A(ap2Var.J.id, ((jt0) ap2Var.r.b).getText().toString(), new vo2(ap2Var, (byte) 1));
                }
                TLRPC.Chat chat3 = ap2Var.J;
                if (chat3 != null && ap2Var.n != ap2Var.h) {
                    if (chat3.default_banned_rights == null) {
                        chat3.default_banned_rights = new TLRPC.TL_chatBannedRights();
                    }
                    ap2Var.J.default_banned_rights.manage_linked_peers = !ap2Var.n;
                    ap2Var.getMessagesController().U4(ap2Var.c, ap2Var.J.default_banned_rights, false, ap2Var);
                }
                ap2Var.finishFragment();
                return;
            case 18:
                ((bp2) obj).dismiss();
                return;
            case 19:
                ((up2) obj).n.j1.E(0);
                return;
            case 20:
                aq2 aq2Var = ((vp2) obj).r;
                if (!ae2.w(27, aq2Var.l1)) {
                    aq2Var.dismiss();
                    return;
                }
                o51 o51Var = aq2Var.n1;
                if (!o51Var.R) {
                    o51Var.setLoading(true);
                    fg7 s1 = fg7.s1(aq2Var.a);
                    op2 op2Var = new op2(aq2Var, (byte) 2);
                    TLRPC.TL_channels_getAdminedPublicChannels tL_channels_getAdminedPublicChannels = new TLRPC.TL_channels_getAdminedPublicChannels();
                    tL_channels_getAdminedPublicChannels.for_community_peer = true;
                    s1.getConnectionsManager().sendRequestTyped(tL_channels_getAdminedPublicChannels, new hc((byte) 0), new tf2(s1, op2Var, (byte) 28));
                    return;
                }
                return;
            case 21:
                ((ContactsActivity) obj).m0();
                return;
            case 22:
                ((t13) obj).run();
                return;
            case 23:
                zv9 zv9Var = (zv9) obj;
                ueb uebVar = (ueb) zv9Var.b;
                uebVar.a0.w1 = true;
                ((c33[]) zv9Var.c)[0].dismiss();
                uebVar.h(true);
                return;
            case 24:
                k63 k63Var = (k63) obj;
                if (k63Var.k) {
                    k63Var.d();
                    return;
                }
                return;
            case 25:
                bqb bqbVar = ((bqb[]) obj)[0];
                bqbVar.setChecked(!bqbVar.e.h);
                return;
            case 26:
                ((yx0) ((sed) obj).a).w0.run();
                return;
            case 27:
                nm9.n(3, (e) obj);
                return;
            case 28:
                ((sf3) obj).Y0(true);
                return;
            default:
                final ig3 ig3Var = (ig3) obj;
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(ig3Var.getContext());
                String M0 = ue6.M0(2131752055, null);
                hd hdVar = alertDialog$Builder.a;
                hdVar.S = M0;
                hdVar.U = ue6.M0(2131752053, null);
                alertDialog$Builder.g(ue6.M0(2131752562, null), new ed() {
                    @Override
                    public final void r(hd hdVar2, int i7) {
                        byte b2 = r2;
                        ig3 ig3Var2 = ig3Var;
                        switch (b2) {
                            case 0:
                                ig3Var2.dismiss();
                                return;
                            default:
                                ig3Var2.dismiss();
                                t07 t07Var = ig3Var2.Q1;
                                ((l71) t07Var.c).f0(ig3Var2.P1, ig3Var2.S1, ig3Var2.X1);
                                return;
                        }
                    }
                });
                alertDialog$Builder.j(ue6.M0(2131752058, null), new ed() {
                    @Override
                    public final void r(hd hdVar2, int i7) {
                        byte b2 = r2;
                        ig3 ig3Var2 = ig3Var;
                        switch (b2) {
                            case 0:
                                ig3Var2.dismiss();
                                return;
                            default:
                                ig3Var2.dismiss();
                                t07 t07Var = ig3Var2.Q1;
                                ((l71) t07Var.c).f0(ig3Var2.P1, ig3Var2.S1, ig3Var2.X1);
                                return;
                        }
                    }
                });
                hdVar.show();
                hdVar.h();
                return;
        }
    }

    public f91(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }
}
