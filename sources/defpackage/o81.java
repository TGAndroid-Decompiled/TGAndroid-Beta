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
public final class o81 implements View.OnClickListener {
    public final byte a;
    public final Object b;

    public o81(t33 t33Var, jl9 jl9Var, v61 v61Var) {
        this.a = (byte) 25;
        this.b = jl9Var;
    }

    @Override
    public final void onClick(View view) {
        CameraSessionWrapper cameraSession;
        int i;
        jr5 jr5Var;
        jr5 jr5Var2;
        byte b = this.a;
        int i2 = 0;
        Object obj = this.b;
        switch (b) {
            case 0:
                s81 s81Var = (s81) ((q81) obj).f;
                s81Var.P = !s81Var.P;
                s81Var.I0(true);
                s81Var.G0();
                return;
            case 1:
                g91 g91Var = (g91) obj;
                switch (g91Var.f) {
                    case 0:
                        ((h91) g91Var.h).r.J.a(null, (v81) g91Var.getTag(), true);
                        return;
                    default:
                        ((m91) g91Var.h).n.J.a(null, (v81) g91Var.getTag(), true);
                        return;
                }
            case 2:
                ((ll7) obj).run();
                return;
            case 3:
                sa9 sa9Var = (sa9) ((fq0) obj).e;
                if (!sa9Var.b()) {
                    sa9Var.setProgress(0.0f);
                    sa9Var.d();
                    return;
                }
                return;
            case 4:
                bc1 bc1Var = (bc1) obj;
                CameraView cameraView = bc1Var.d;
                if (cameraView != null && (cameraSession = cameraView.getCameraSession()) != null) {
                    ShapeDrawable shapeDrawable = (ShapeDrawable) bc1Var.w.getBackground();
                    AnimatorSet animatorSet = bc1Var.x;
                    if (animatorSet != null) {
                        animatorSet.cancel();
                        bc1Var.x = null;
                    }
                    bc1Var.x = new AnimatorSet();
                    dp dpVar = fp.e;
                    if (bc1Var.w.getTag() == null) {
                        i = 68;
                    } else {
                        i = 34;
                    }
                    ObjectAnimator ofInt = ObjectAnimator.ofInt(shapeDrawable, dpVar, i);
                    ofInt.addUpdateListener(new ub1(bc1Var, (byte) 1));
                    bc1Var.x.playTogether(ofInt);
                    bc1Var.x.setDuration(200L);
                    bc1Var.x.setInterpolator(h63.f);
                    bc1Var.x.addListener(new sz0(bc1Var, (byte) 2));
                    bc1Var.x.start();
                    Object tag = bc1Var.w.getTag();
                    ImageView imageView = bc1Var.w;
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
                ed1 ed1Var = (ed1) obj;
                zc1 zc1Var = ed1Var.f;
                zc1Var.l();
                zc1Var.m(true);
                xc1 xc1Var = ed1Var.g0;
                nm.r(xc1Var);
                xc1Var.run();
                return;
            case 6:
                id1 id1Var = (id1) obj;
                gj7.g1().edit().putInt("aihintshown", 3).apply();
                a1 a1Var = new a1(id1Var.getContext(), new x73());
                a1Var.l1(id1Var.f.getText());
                a1Var.d2 = new mg2(id1Var, (byte) 11);
                a1Var.j1(0L, true, new h12(id1Var, (byte) 2));
                a1Var.show();
                return;
            case 7:
                ((njb) obj).B();
                return;
            case 8:
                ((cf7) obj).run();
                return;
            case 9:
                ((jj1) obj).I0();
                return;
            case 10:
                yv1 yv1Var = ((vr1) obj).b;
                yv1Var.n0.p();
                w51 w51Var = yv1Var.c2;
                if (w51Var != null) {
                    w51Var.U0(0, null);
                }
                yv1Var.xa();
                return;
            case 11:
                yv1 yv1Var2 = ((kv1) obj).a;
                jr5Var = ((e) yv1Var2).parentLayout;
                if (jr5Var != null) {
                    jr5Var2 = ((e) yv1Var2).parentLayout;
                    ((ActionBarLayout) jr5Var2).p();
                    return;
                }
                return;
            case 12:
                float f = ChatActivityEnterView.s9;
                ((ex1) obj).a(Boolean.TRUE, 0, 0);
                return;
            case 13:
                ((a62) obj).N.U(null, null);
                return;
            case 14:
                h92 h92Var = (h92) obj;
                h92Var.W(true, 0, 0, 0L, false);
                vc7 vc7Var = h92Var.o0;
                if (vc7Var != null) {
                    vc7Var.f(true);
                    h92Var.o0 = null;
                    return;
                }
                return;
            case 15:
                sb2 sb2Var = (sb2) obj;
                sb2Var.w.setProgress(0.0f);
                sb2Var.w.d();
                return;
            case 16:
                ((kf2) obj).e.w0(true);
                return;
            case 17:
                rk2 rk2Var = (rk2) obj;
                if (!rk2Var.t1) {
                    int i3 = rk2Var.s1;
                    if (i3 != rk2Var.r1) {
                        rk2Var.t1 = true;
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
                        jh1 jh1Var = (jh1) rk2Var.u1.b;
                        gj7 messagesController = jh1Var.getMessagesController();
                        tub tubVar = jh1Var.f;
                        messagesController.c5(i2, -tubVar.id);
                        vub P0 = jh1Var.getMessagesController().P0(tubVar.id);
                        if (P0 != null) {
                            jh1Var.x.k(-tubVar.id, i5, null, Integer.valueOf(P0.ttl_period), null, null);
                        }
                    }
                    if (rk2Var.t1) {
                        nm.i3(new va2(rk2Var, (byte) 9), 200L);
                        return;
                    } else {
                        rk2Var.dismiss();
                        return;
                    }
                }
                return;
            case 18:
                ((po2) obj).dismiss();
                return;
            case 19:
                tp2 tp2Var = (tp2) obj;
                tub tubVar2 = tp2Var.M;
                if (tubVar2 != null && !tubVar2.title.equals(((wc) tp2Var.r.b).getText().toString())) {
                    tp2Var.getMessagesController().A(tp2Var.M.id, ((wc) tp2Var.r.b).getText().toString(), new op2(tp2Var, (byte) 1));
                }
                tub tubVar3 = tp2Var.M;
                if (tubVar3 != null && tp2Var.n != tp2Var.h) {
                    if (tubVar3.default_banned_rights == null) {
                        tubVar3.default_banned_rights = new TLRPC.TL_chatBannedRights();
                    }
                    tp2Var.M.default_banned_rights.manage_linked_peers = !tp2Var.n;
                    tp2Var.getMessagesController().b5(tp2Var.c, tp2Var.M.default_banned_rights, false, tp2Var);
                }
                tp2Var.finishFragment();
                return;
            case 20:
                ((up2) obj).dismiss();
                return;
            case 21:
                ((nq2) obj).n.m1.E(0);
                return;
            case 22:
                tq2 tq2Var = ((oq2) obj).r;
                if (!pe2.w(27, tq2Var.o1)) {
                    tq2Var.dismiss();
                    return;
                }
                v61 v61Var = tq2Var.q1;
                if (!v61Var.U) {
                    v61Var.setLoading(true);
                    gj7 w1 = gj7.w1(tq2Var.a);
                    iq2 iq2Var = new iq2(tq2Var, (byte) 2);
                    ?? tLMethod = new TLMethod();
                    tLMethod.for_community_peer = true;
                    w1.getConnectionsManager().sendRequestTyped(tLMethod, new lc((byte) 0), new jg2(w1, iq2Var, (byte) 29));
                    return;
                }
                return;
            case 23:
                ((ContactsActivity) obj).t0();
                return;
            case 24:
                ((m23) obj).run();
                return;
            case 25:
                jl9 jl9Var = (jl9) obj;
                xhb xhbVar = (xhb) jl9Var.b;
                xhbVar.d0.z1 = true;
                ((t33[]) jl9Var.c)[0].dismiss();
                xhbVar.h(true);
                return;
            case 26:
                b73 b73Var = (b73) obj;
                if (b73Var.k) {
                    b73Var.d();
                    return;
                }
                return;
            case 27:
                xfe xfeVar = ((xfe[]) obj)[0];
                xfeVar.setChecked(!xfeVar.e.h);
                return;
            case 28:
                ((dz0) ((i75) obj).b).z0.run();
                return;
            default:
                emb.t(3, (e) obj);
                return;
        }
    }

    public o81(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }
}
