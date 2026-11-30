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
public final class t81 implements View.OnClickListener {
    public final byte a;
    public final Object b;

    public t81(h23 h23Var, tw9 tw9Var, d51 d51Var) {
        this.a = (byte) 23;
        this.b = tw9Var;
    }

    @Override
    public final void onClick(View view) {
        CameraSessionWrapper cameraSession;
        int i;
        vl5 vl5Var;
        vl5 vl5Var2;
        byte b = this.a;
        int i2 = 0;
        Object obj = this.b;
        switch (b) {
            case 0:
                ((ig7) obj).run();
                return;
            case 1:
                m49 m49Var = (m49) ((jo0) obj).e;
                if (!m49Var.b()) {
                    m49Var.setProgress(0.0f);
                    m49Var.d();
                    return;
                }
                return;
            case 2:
                na1 na1Var = (na1) obj;
                CameraView cameraView = na1Var.d;
                if (cameraView != null && (cameraSession = cameraView.getCameraSession()) != null) {
                    ShapeDrawable shapeDrawable = (ShapeDrawable) na1Var.w.getBackground();
                    AnimatorSet animatorSet = na1Var.x;
                    if (animatorSet != null) {
                        animatorSet.cancel();
                        na1Var.x = null;
                    }
                    na1Var.x = new AnimatorSet();
                    pn pnVar = rn.e;
                    if (na1Var.w.getTag() == null) {
                        i = 68;
                    } else {
                        i = 34;
                    }
                    ObjectAnimator ofInt = ObjectAnimator.ofInt(shapeDrawable, pnVar, i);
                    ofInt.addUpdateListener(new ga1(na1Var, (byte) 1));
                    na1Var.x.playTogether(ofInt);
                    na1Var.x.setDuration(200L);
                    na1Var.x.setInterpolator(t43.f);
                    na1Var.x.addListener(new h0(na1Var, (byte) 29));
                    na1Var.x.start();
                    Object tag = na1Var.w.getTag();
                    ImageView imageView = na1Var.w;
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
                sb1 sb1Var = (sb1) obj;
                mb1 mb1Var = sb1Var.f;
                mb1Var.d();
                mb1Var.k(true);
                jb1 jb1Var = sb1Var.d0;
                gl.r(jb1Var);
                jb1Var.run();
                return;
            case 4:
                wb1 wb1Var = (wb1) obj;
                ce7.e1().edit().putInt("aihintshown", 3).apply();
                b1 b1Var = new b1(wb1Var.getContext(), new g63());
                b1Var.q1(wb1Var.f.getText());
                b1Var.e2 = new cf2(wb1Var, (byte) 12);
                b1Var.o1(0L, true, new h02(wb1Var, (byte) 2));
                b1Var.show();
                return;
            case 5:
                ((zdb) obj).B();
                return;
            case 6:
                ((va7) obj).run();
                return;
            case 7:
                ((yh1) obj).z0();
                return;
            case 8:
                cv1 cv1Var = ((qq1) obj).b;
                cv1Var.j0.p();
                g41 g41Var = cv1Var.Y1;
                if (g41Var != null) {
                    g41Var.s1(0, null);
                }
                cv1Var.ma();
                return;
            case 9:
                cv1 cv1Var2 = ((mu1) obj).a;
                vl5Var = ((e) cv1Var2).parentLayout;
                if (vl5Var != null) {
                    vl5Var2 = ((e) cv1Var2).parentLayout;
                    ((ActionBarLayout) vl5Var2).p();
                    return;
                }
                return;
            case 10:
                int i3 = ChatActivityEnterView.X7;
                ((ew1) obj).a(Boolean.TRUE, 0, 0);
                return;
            case 11:
                ((x42) obj).r.U(null, null);
                return;
            case 12:
                b82 b82Var = (b82) obj;
                b82Var.L(true, 0, 0, 0L, false);
                x77 x77Var = b82Var.P;
                if (x77Var != null) {
                    x77Var.f(true);
                    b82Var.P = null;
                    return;
                }
                return;
            case 13:
                fa2 fa2Var = (fa2) obj;
                fa2Var.w.setProgress(0.0f);
                fa2Var.w.d();
                return;
            case 14:
                ((xd2) obj).e.m0(true);
                return;
            case 15:
                hj2 hj2Var = (hj2) obj;
                if (!hj2Var.u1) {
                    int i4 = hj2Var.t1;
                    if (i4 != hj2Var.s1) {
                        hj2Var.u1 = true;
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
                        yf1 yf1Var = hj2Var.v1.a;
                        ce7 messagesController = yf1Var.getMessagesController();
                        TLRPC.Chat chat = yf1Var.f;
                        messagesController.V4(i2, -chat.id);
                        TLRPC.ChatFull N0 = yf1Var.getMessagesController().N0(chat.id);
                        if (N0 != null) {
                            yf1Var.x.k(-chat.id, i6, null, Integer.valueOf(N0.ttl_period), null, null);
                        }
                    }
                    if (hj2Var.u1) {
                        gl.e3(new ee2(hj2Var, (byte) 5), 200L);
                        return;
                    } else {
                        hj2Var.dismiss();
                        return;
                    }
                }
                return;
            case 16:
                ((bn2) obj).dismiss();
                return;
            case 17:
                go2 go2Var = (go2) obj;
                TLRPC.Chat chat2 = go2Var.J;
                if (chat2 != null && !chat2.title.equals(((xs0) go2Var.r.b).getText().toString())) {
                    go2Var.getMessagesController().A(go2Var.J.id, ((xs0) go2Var.r.b).getText().toString(), new bo2(go2Var, (byte) 1));
                }
                TLRPC.Chat chat3 = go2Var.J;
                if (chat3 != null && go2Var.n != go2Var.h) {
                    if (chat3.default_banned_rights == null) {
                        chat3.default_banned_rights = new TLRPC.TL_chatBannedRights();
                    }
                    go2Var.J.default_banned_rights.manage_linked_peers = !go2Var.n;
                    go2Var.getMessagesController().U4(go2Var.c, go2Var.J.default_banned_rights, false, go2Var);
                }
                go2Var.finishFragment();
                return;
            case 18:
                ((ho2) obj).dismiss();
                return;
            case 19:
                ((zo2) obj).n.n1.F(0);
                return;
            case 20:
                gp2 gp2Var = ((ap2) obj).r;
                if (!fd2.w(27, gp2Var.p1)) {
                    gp2Var.dismiss();
                    return;
                }
                d51 d51Var = gp2Var.r1;
                if (!d51Var.R) {
                    d51Var.setLoading(true);
                    ce7 s1 = ce7.s1(gp2Var.a);
                    uo2 uo2Var = new uo2(gp2Var, (byte) 2);
                    TLRPC.TL_channels_getAdminedPublicChannels tL_channels_getAdminedPublicChannels = new TLRPC.TL_channels_getAdminedPublicChannels();
                    tL_channels_getAdminedPublicChannels.for_community_peer = true;
                    s1.getConnectionsManager().sendRequestTyped(tL_channels_getAdminedPublicChannels, new hc((byte) 0), new ze2(s1, uo2Var, (byte) 28));
                    return;
                }
                return;
            case 21:
                ((ContactsActivity) obj).k0();
                return;
            case 22:
                ((z03) obj).run();
                return;
            case 23:
                tw9 tw9Var = (tw9) obj;
                jcb jcbVar = (jcb) tw9Var.b;
                jcbVar.a0.A1 = true;
                ((h23[]) tw9Var.c)[0].dismiss();
                jcbVar.h(true);
                return;
            case 24:
                n53 n53Var = (n53) obj;
                if (n53Var.k) {
                    n53Var.d();
                    return;
                }
                return;
            case 25:
                lnb lnbVar = ((lnb[]) obj)[0];
                lnbVar.setChecked(!lnbVar.e.h);
                return;
            case 26:
                ((nx0) ((wbd) obj).b).y0.run();
                return;
            case 27:
                ck9.o(3, (e) obj);
                return;
            case 28:
                ((ve3) obj).e1(true);
                return;
            default:
                final mf3 mf3Var = (mf3) obj;
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(mf3Var.getContext());
                String M0 = sc6.M0(2131752055, null);
                hd hdVar = alertDialog$Builder.a;
                hdVar.S = M0;
                hdVar.U = sc6.M0(2131752053, null);
                alertDialog$Builder.g(sc6.M0(2131752562, null), new ed() {
                    @Override
                    public final void w(hd hdVar2, int i7) {
                        byte b2 = r2;
                        mf3 mf3Var2 = mf3Var;
                        switch (b2) {
                            case 0:
                                mf3Var2.dismiss();
                                return;
                            default:
                                mf3Var2.dismiss();
                                uy6 uy6Var = mf3Var2.U1;
                                ((a71) uy6Var.c).d0(mf3Var2.T1, mf3Var2.W1, mf3Var2.b2);
                                return;
                        }
                    }
                });
                alertDialog$Builder.j(sc6.M0(2131752058, null), new ed() {
                    @Override
                    public final void w(hd hdVar2, int i7) {
                        byte b2 = r2;
                        mf3 mf3Var2 = mf3Var;
                        switch (b2) {
                            case 0:
                                mf3Var2.dismiss();
                                return;
                            default:
                                mf3Var2.dismiss();
                                uy6 uy6Var = mf3Var2.U1;
                                ((a71) uy6Var.c).d0(mf3Var2.T1, mf3Var2.W1, mf3Var2.b2);
                                return;
                        }
                    }
                });
                hdVar.show();
                hdVar.h();
                return;
        }
    }

    public t81(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }
}
