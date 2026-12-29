package defpackage;

import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.graphics.drawable.ShapeDrawable;
import android.view.View;
import android.widget.ImageView;
import org.telegram.messenger.camera.CameraSessionWrapper;
import org.telegram.messenger.camera.CameraView;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.ActionBarLayout;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.ChatActivityEnterView;
import org.telegram.ui.ContactsActivity;
public final class p81 implements View.OnClickListener {
    public final byte a;
    public final Object b;

    public p81(u33 u33Var, yn9 yn9Var, w61 w61Var) {
        this.a = (byte) 25;
        this.b = yn9Var;
    }

    @Override
    public final void onClick(View view) {
        CameraSessionWrapper cameraSession;
        int i;
        lr5 lr5Var;
        lr5 lr5Var2;
        byte b = this.a;
        int i2 = 0;
        Object obj = this.b;
        switch (b) {
            case 0:
                t81 t81Var = (t81) ((r81) obj).f;
                t81Var.P = !t81Var.P;
                t81Var.I0(true);
                t81Var.G0();
                return;
            case 1:
                h91 h91Var = (h91) obj;
                switch (h91Var.f) {
                    case 0:
                        ((i91) h91Var.h).r.J.a(null, (w81) h91Var.getTag(), true);
                        return;
                    default:
                        ((n91) h91Var.h).n.J.a(null, (w81) h91Var.getTag(), true);
                        return;
                }
            case 2:
                ((qm7) obj).run();
                return;
            case 3:
                lc9 lc9Var = (lc9) ((fq0) obj).e;
                if (!lc9Var.b()) {
                    lc9Var.setProgress(0.0f);
                    lc9Var.d();
                    return;
                }
                return;
            case 4:
                cc1 cc1Var = (cc1) obj;
                CameraView cameraView = cc1Var.d;
                if (cameraView != null && (cameraSession = cameraView.getCameraSession()) != null) {
                    ShapeDrawable shapeDrawable = (ShapeDrawable) cc1Var.w.getBackground();
                    AnimatorSet animatorSet = cc1Var.x;
                    if (animatorSet != null) {
                        animatorSet.cancel();
                        cc1Var.x = null;
                    }
                    cc1Var.x = new AnimatorSet();
                    dp dpVar = fp.e;
                    if (cc1Var.w.getTag() == null) {
                        i = 68;
                    } else {
                        i = 34;
                    }
                    ObjectAnimator ofInt = ObjectAnimator.ofInt(shapeDrawable, dpVar, i);
                    ofInt.addUpdateListener(new vb1(cc1Var, (byte) 1));
                    cc1Var.x.playTogether(ofInt);
                    cc1Var.x.setDuration(200L);
                    cc1Var.x.setInterpolator(i63.f);
                    cc1Var.x.addListener(new sz0(cc1Var, (byte) 2));
                    cc1Var.x.start();
                    Object tag = cc1Var.w.getTag();
                    ImageView imageView = cc1Var.w;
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
            case 5:
                fd1 fd1Var = (fd1) obj;
                ad1 ad1Var = fd1Var.f;
                ad1Var.l();
                ad1Var.m(true);
                yc1 yc1Var = fd1Var.g0;
                nm.r(yc1Var);
                yc1Var.run();
                return;
            case 6:
                jd1 jd1Var = (jd1) obj;
                mk7.g1().edit().putInt("aihintshown", 3).apply();
                a1 a1Var = new a1(jd1Var.getContext(), new y73());
                a1Var.l1(jd1Var.f.getText());
                a1Var.d2 = new ng2(jd1Var, (byte) 11);
                a1Var.j1(0L, true, new i12(jd1Var, (byte) 2));
                a1Var.show();
                return;
            case 7:
                ((ilb) obj).B();
                return;
            case 8:
                ((jg7) obj).run();
                return;
            case 9:
                ((kj1) obj).I0();
                return;
            case 10:
                yv1 yv1Var = ((xr1) obj).b;
                yv1Var.n0.p();
                x51 x51Var = yv1Var.c2;
                if (x51Var != null) {
                    x51Var.U0(0, null);
                }
                yv1Var.xa();
                return;
            case 11:
                yv1 yv1Var2 = ((kv1) obj).a;
                lr5Var = ((e) yv1Var2).parentLayout;
                if (lr5Var != null) {
                    lr5Var2 = ((e) yv1Var2).parentLayout;
                    ((ActionBarLayout) lr5Var2).p();
                    return;
                }
                return;
            case 12:
                float f = ChatActivityEnterView.s9;
                ((ex1) obj).a(Boolean.TRUE, 0, 0);
                return;
            case 13:
                ((b62) obj).N.V(null, null);
                return;
            case 14:
                i92 i92Var = (i92) obj;
                i92Var.X(true, 0, 0, 0L, false);
                be7 be7Var = i92Var.o0;
                if (be7Var != null) {
                    be7Var.f(true);
                    i92Var.o0 = null;
                    return;
                }
                return;
            case 15:
                tb2 tb2Var = (tb2) obj;
                tb2Var.w.setProgress(0.0f);
                tb2Var.w.d();
                return;
            case 16:
                ((lf2) obj).e.w0(true);
                return;
            case 17:
                sk2 sk2Var = (sk2) obj;
                if (!sk2Var.t1) {
                    int i3 = sk2Var.s1;
                    if (i3 != sk2Var.r1) {
                        sk2Var.t1 = true;
                        int i4 = 70;
                        if (i3 == 3) {
                            i2 = 2678400;
                        } else if (i3 == 2) {
                            i2 = 604800;
                        } else if (i3 == 1) {
                            i2 = 86400;
                        } else {
                            i4 = 71;
                        }
                        int i5 = i4;
                        kh1 kh1Var = (kh1) sk2Var.u1.b;
                        mk7 messagesController = kh1Var.getMessagesController();
                        bxb bxbVar = kh1Var.f;
                        messagesController.a5(i2, -bxbVar.id);
                        dxb P0 = kh1Var.getMessagesController().P0(bxbVar.id);
                        if (P0 != null) {
                            kh1Var.x.k(-bxbVar.id, i5, null, Integer.valueOf(P0.ttl_period), null, null);
                        }
                    }
                    if (sk2Var.t1) {
                        nm.i3(new wa2(sk2Var, (byte) 9), 200L);
                        return;
                    } else {
                        sk2Var.dismiss();
                        return;
                    }
                }
                return;
            case 18:
                ((qo2) obj).dismiss();
                return;
            case 19:
                up2 up2Var = (up2) obj;
                bxb bxbVar2 = up2Var.M;
                if (bxbVar2 != null && !bxbVar2.title.equals(((wc) up2Var.r.b).getText().toString())) {
                    up2Var.getMessagesController().A(up2Var.M.id, ((wc) up2Var.r.b).getText().toString(), new pp2(up2Var, (byte) 1));
                }
                bxb bxbVar3 = up2Var.M;
                if (bxbVar3 != null && up2Var.n != up2Var.h) {
                    if (bxbVar3.default_banned_rights == null) {
                        bxbVar3.default_banned_rights = new TLRPC.TL_chatBannedRights();
                    }
                    up2Var.M.default_banned_rights.manage_linked_peers = !up2Var.n;
                    up2Var.getMessagesController().Z4(up2Var.c, up2Var.M.default_banned_rights, false, up2Var);
                }
                up2Var.finishFragment();
                return;
            case 20:
                ((vp2) obj).dismiss();
                return;
            case 21:
                ((oq2) obj).n.m1.E(0);
                return;
            case 22:
                uq2 uq2Var = ((pq2) obj).r;
                if (!qe2.w(27, uq2Var.o1)) {
                    uq2Var.dismiss();
                    return;
                }
                w61 w61Var = uq2Var.q1;
                if (!w61Var.U) {
                    w61Var.setLoading(true);
                    mk7 w1 = mk7.w1(uq2Var.a);
                    jq2 jq2Var = new jq2(uq2Var, (byte) 2);
                    ?? tLMethod = new TLMethod();
                    tLMethod.for_community_peer = true;
                    w1.getConnectionsManager().sendRequestTyped(tLMethod, new lc((byte) 0), new kg2(w1, jq2Var, (byte) 29));
                    return;
                }
                return;
            case 23:
                ((ContactsActivity) obj).t0();
                return;
            case 24:
                ((n23) obj).run();
                return;
            case 25:
                yn9 yn9Var = (yn9) obj;
                sjb sjbVar = (sjb) yn9Var.b;
                sjbVar.d0.z1 = true;
                ((u33[]) yn9Var.c)[0].dismiss();
                sjbVar.h(true);
                return;
            case 26:
                c73 c73Var = (c73) obj;
                if (c73Var.k) {
                    c73Var.d();
                    return;
                }
                return;
            case 27:
                tie tieVar = ((tie[]) obj)[0];
                tieVar.setChecked(!tieVar.e.h);
                return;
            case 28:
                ((dz0) ((j75) obj).b).z0.run();
                return;
            default:
                mob.t(3, (e) obj);
                return;
        }
    }

    public p81(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }
}
