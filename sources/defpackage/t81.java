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

    public t81(i23 i23Var, wu9 wu9Var, d51 d51Var) {
        this.a = (byte) 23;
        this.b = wu9Var;
    }

    @Override
    public final void onClick(View view) {
        CameraSessionWrapper cameraSession;
        int i;
        zm5 zm5Var;
        zm5 zm5Var2;
        byte b = this.a;
        int i2 = 0;
        Object obj = this.b;
        switch (b) {
            case 0:
                ((lh7) obj).run();
                return;
            case 1:
                s59 s59Var = (s59) ((jo0) obj).e;
                if (!s59Var.b()) {
                    s59Var.setProgress(0.0f);
                    s59Var.d();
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
                    qn qnVar = sn.e;
                    if (na1Var.w.getTag() == null) {
                        i = 68;
                    } else {
                        i = 34;
                    }
                    ObjectAnimator ofInt = ObjectAnimator.ofInt(shapeDrawable, qnVar, i);
                    ofInt.addUpdateListener(new ga1(na1Var, (byte) 1));
                    na1Var.x.playTogether(ofInt);
                    na1Var.x.setDuration(200L);
                    na1Var.x.setInterpolator(v43.f);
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
                hl.r(jb1Var);
                jb1Var.run();
                return;
            case 4:
                wb1 wb1Var = (wb1) obj;
                ef7.e1().edit().putInt("aihintshown", 3).apply();
                b1 b1Var = new b1(wb1Var.getContext(), new j63());
                b1Var.q1(wb1Var.f.getText());
                b1Var.e2 = new df2(wb1Var, (byte) 12);
                b1Var.o1(0L, true, new h02(wb1Var, (byte) 2));
                b1Var.show();
                return;
            case 5:
                ((gfb) obj).B();
                return;
            case 6:
                ((xb7) obj).run();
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
                cv1Var.la();
                return;
            case 9:
                cv1 cv1Var2 = ((mu1) obj).a;
                zm5Var = ((e) cv1Var2).parentLayout;
                if (zm5Var != null) {
                    zm5Var2 = ((e) cv1Var2).parentLayout;
                    ((ActionBarLayout) zm5Var2).p();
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
                c82 c82Var = (c82) obj;
                c82Var.L(true, 0, 0, 0L, false);
                z87 z87Var = c82Var.P;
                if (z87Var != null) {
                    z87Var.f(true);
                    c82Var.P = null;
                    return;
                }
                return;
            case 13:
                ga2 ga2Var = (ga2) obj;
                ga2Var.w.setProgress(0.0f);
                ga2Var.w.d();
                return;
            case 14:
                ((yd2) obj).e.n0(true);
                return;
            case 15:
                ij2 ij2Var = (ij2) obj;
                if (!ij2Var.u1) {
                    int i4 = ij2Var.t1;
                    if (i4 != ij2Var.s1) {
                        ij2Var.u1 = true;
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
                        yf1 yf1Var = ij2Var.v1.a;
                        ef7 messagesController = yf1Var.getMessagesController();
                        TLRPC.Chat chat = yf1Var.f;
                        messagesController.V4(i2, -chat.id);
                        TLRPC.ChatFull N0 = yf1Var.getMessagesController().N0(chat.id);
                        if (N0 != null) {
                            yf1Var.x.k(-chat.id, i6, null, Integer.valueOf(N0.ttl_period), null, null);
                        }
                    }
                    if (ij2Var.u1) {
                        hl.e3(new fe2(ij2Var, (byte) 5), 200L);
                        return;
                    } else {
                        ij2Var.dismiss();
                        return;
                    }
                }
                return;
            case 16:
                ((cn2) obj).dismiss();
                return;
            case 17:
                ho2 ho2Var = (ho2) obj;
                TLRPC.Chat chat2 = ho2Var.J;
                if (chat2 != null && !chat2.title.equals(((xs0) ho2Var.r.b).getText().toString())) {
                    ho2Var.getMessagesController().A(ho2Var.J.id, ((xs0) ho2Var.r.b).getText().toString(), new co2(ho2Var, (byte) 1));
                }
                TLRPC.Chat chat3 = ho2Var.J;
                if (chat3 != null && ho2Var.n != ho2Var.h) {
                    if (chat3.default_banned_rights == null) {
                        chat3.default_banned_rights = new TLRPC.TL_chatBannedRights();
                    }
                    ho2Var.J.default_banned_rights.manage_linked_peers = !ho2Var.n;
                    ho2Var.getMessagesController().U4(ho2Var.c, ho2Var.J.default_banned_rights, false, ho2Var);
                }
                ho2Var.finishFragment();
                return;
            case 18:
                ((io2) obj).dismiss();
                return;
            case 19:
                ((ap2) obj).n.n1.F(0);
                return;
            case 20:
                hp2 hp2Var = ((bp2) obj).r;
                if (!gd2.w(27, hp2Var.p1)) {
                    hp2Var.dismiss();
                    return;
                }
                d51 d51Var = hp2Var.r1;
                if (!d51Var.R) {
                    d51Var.setLoading(true);
                    ef7 s1 = ef7.s1(hp2Var.a);
                    vo2 vo2Var = new vo2(hp2Var, (byte) 2);
                    TLRPC.TL_channels_getAdminedPublicChannels tL_channels_getAdminedPublicChannels = new TLRPC.TL_channels_getAdminedPublicChannels();
                    tL_channels_getAdminedPublicChannels.for_community_peer = true;
                    s1.getConnectionsManager().sendRequestTyped(tL_channels_getAdminedPublicChannels, new ic((byte) 0), new af2(s1, vo2Var, (byte) 28));
                    return;
                }
                return;
            case 21:
                ((ContactsActivity) obj).l0();
                return;
            case 22:
                ((a13) obj).run();
                return;
            case 23:
                wu9 wu9Var = (wu9) obj;
                pdb pdbVar = (pdb) wu9Var.b;
                pdbVar.a0.A1 = true;
                ((i23[]) wu9Var.c)[0].dismiss();
                pdbVar.h(true);
                return;
            case 24:
                p53 p53Var = (p53) obj;
                if (p53Var.k) {
                    p53Var.d();
                    return;
                }
                return;
            case 25:
                tob tobVar = ((tob[]) obj)[0];
                tobVar.setChecked(!tobVar.e.h);
                return;
            case 26:
                ((nx0) ((pdd) obj).b).y0.run();
                return;
            case 27:
                jl9.n(3, (e) obj);
                return;
            case 28:
                ((ye3) obj).e1(true);
                return;
            default:
                final pf3 pf3Var = (pf3) obj;
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(pf3Var.getContext());
                String M0 = xd6.M0(2131752055, null);
                id idVar = alertDialog$Builder.a;
                idVar.S = M0;
                idVar.U = xd6.M0(2131752053, null);
                alertDialog$Builder.g(xd6.M0(2131752562, null), new fd() {
                    @Override
                    public final void u(id idVar2, int i7) {
                        byte b2 = r2;
                        pf3 pf3Var2 = pf3Var;
                        switch (b2) {
                            case 0:
                                pf3Var2.dismiss();
                                return;
                            default:
                                pf3Var2.dismiss();
                                vz6 vz6Var = pf3Var2.U1;
                                ((a71) vz6Var.c).e0(pf3Var2.T1, pf3Var2.W1, pf3Var2.b2);
                                return;
                        }
                    }
                });
                alertDialog$Builder.j(xd6.M0(2131752058, null), new fd() {
                    @Override
                    public final void u(id idVar2, int i7) {
                        byte b2 = r2;
                        pf3 pf3Var2 = pf3Var;
                        switch (b2) {
                            case 0:
                                pf3Var2.dismiss();
                                return;
                            default:
                                pf3Var2.dismiss();
                                vz6 vz6Var = pf3Var2.U1;
                                ((a71) vz6Var.c).e0(pf3Var2.T1, pf3Var2.W1, pf3Var2.b2);
                                return;
                        }
                    }
                });
                idVar.show();
                idVar.h();
                return;
        }
    }

    public t81(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }
}
