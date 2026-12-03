package defpackage;

import android.app.Activity;
import android.text.TextUtils;
import android.util.LongSparseArray;
import android.util.SparseArray;
import android.view.View;
import android.view.ViewPropertyAnimator;
import java.util.ArrayList;
import org.telegram.messenger.MediaController;
import org.telegram.messenger.camera.CameraView;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stories;
import org.telegram.ui.ActionBar.a;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.r;
public final class nu1 implements a02 {
    public int a;
    public final cw1 b;

    public nu1(cw1 cw1Var) {
        this.b = cw1Var;
    }

    @Override
    public final void B() {
        boolean z;
        cw1 cw1Var = this.b;
        os1 os1Var = cw1Var.a0;
        boolean z2 = os1Var.o4;
        pz1 pz1Var = os1Var.V0;
        boolean z3 = false;
        if (pz1Var != null && pz1Var.getCurrentPage() == 0) {
            z = true;
        } else {
            z = false;
        }
        dn0 dn0Var = cw1Var.xd;
        if (z2 && !z) {
            z3 = true;
        }
        dn0Var.a(z3, true);
    }

    @Override
    public final void B1() {
        wkb wkbVar = this.b.s1;
        if (wkbVar != null) {
            wkbVar.e();
        }
    }

    @Override
    public final void C(boolean z) {
        this.b.yc(false, z);
    }

    @Override
    public final void C1(int i) {
        int i2;
        int currentActionBarHeight = a.getCurrentActionBarHeight() + pl.M(72.0f);
        cw1 cw1Var = this.b;
        if (i < currentActionBarHeight) {
            cw1Var.r5 = false;
            if (cw1Var.s1.getVisibility() == 0) {
                cw1Var.s1.setVisibility(4);
            }
        } else {
            cw1Var.r5 = true;
            if (cw1Var.s1.getVisibility() == 4 && !cw1Var.isInPreviewMode()) {
                cw1Var.s1.setVisibility(0);
            }
        }
        cw1Var.s5 = !cw1Var.a0.T0();
        if (cw1Var.a0.T0()) {
            i2 = 65536;
        } else {
            i2 = 0;
        }
        int i3 = i + i2;
        if (this.a != i3) {
            cw1Var.d0 = 0;
        }
        this.a = i3;
    }

    @Override
    public final int D0() {
        return this.b.m1.getHeight();
    }

    @Override
    public final void D1() {
        int indexOfChild;
        int i;
        cw1 cw1Var = this.b;
        if (cw1Var.getParentActivity() != null) {
            if ((cw1Var.e != null || cw1Var.t8 != null) && cw1Var.fragmentView != null) {
                gk5 gk5Var = cw1Var.u2;
                if ((gk5Var == null || !gk5Var.W) && (indexOfChild = cw1Var.m1.indexOfChild(cw1Var.U)) != -1) {
                    try {
                        cw1Var.fragmentView.performHapticFeedback(3, 2);
                    } catch (Exception e) {
                        ve4.g(e, true);
                    }
                    gk5 gk5Var2 = cw1Var.u2;
                    if (gk5Var2 == null) {
                        gk5Var2 = cw1Var.x4(310.0f, 3, indexOfChild + 1, false);
                        cw1Var.u2 = gk5Var2;
                    }
                    TLRPC.UserFull userFull = cw1Var.t8;
                    if (userFull != null && userFull.voice_messages_forbidden) {
                        if (cw1Var.a0.d1) {
                            i = 2131743232;
                        } else {
                            i = 2131743155;
                        }
                        gk5Var2.u(pl.U2(qf6.a0(null, null, i, cw1Var.f.first_name)));
                    } else if (!oe2.v(cw1Var.e) && !oe2.s(cw1Var.e)) {
                        if (!cw1Var.V4()) {
                            boolean z = cw1Var.a0.d1;
                            gk5 gk5Var3 = cw1Var.u2;
                            TLRPC.Chat chat = cw1Var.e;
                            if (z) {
                                gk5Var3.u(oe2.L(21, chat));
                            } else {
                                gk5Var3.u(oe2.L(20, chat));
                            }
                        } else {
                            return;
                        }
                    } else if (oe2.P(20, cw1Var.e)) {
                        cw1Var.u2.u(qf6.M0(2131749300, null));
                    } else if (oe2.P(21, cw1Var.e)) {
                        cw1Var.u2.u(qf6.M0(2131749303, null));
                    } else if (oe2.P(7, cw1Var.e)) {
                        cw1Var.u2.u(qf6.M0(2131749306, null));
                    } else {
                        TLRPC.TL_chatBannedRights tL_chatBannedRights = cw1Var.e.banned_rights;
                        if (tL_chatBannedRights != null) {
                            boolean D1 = pl.D1(tL_chatBannedRights);
                            gk5 gk5Var4 = cw1Var.u2;
                            if (D1) {
                                gk5Var4.u(qf6.M0(2131753940, null));
                            } else {
                                gk5Var4.u(qf6.a0("AttachMediaRestricted", null, 2131753941, qf6.v(cw1Var.e.banned_rights.until_date)));
                            }
                        } else {
                            return;
                        }
                    }
                    View sendButton = cw1Var.a0.getSendButton();
                    View audioVideoButtonContainer = cw1Var.a0.getAudioVideoButtonContainer();
                    if (sendButton.getAlpha() < audioVideoButtonContainer.getAlpha()) {
                        sendButton = audioVideoButtonContainer;
                    }
                    cw1Var.u2.y(sendButton, true);
                }
            }
        }
    }

    @Override
    public final TL_stories.StoryItem E0() {
        return null;
    }

    @Override
    public final void E1(boolean z) {
        cw1 cw1Var = this.b;
        View view = cw1Var.L2;
        if (view != null) {
            view.setVisibility(8);
        }
        cw1Var.t5 = !z;
    }

    @Override
    public final boolean F0(long j) {
        return false;
    }

    @Override
    public final boolean H0() {
        su9 su9Var;
        r rVar = this.b.q3;
        if (rVar != null && (su9Var = rVar.S) != null) {
            int i = su9Var.a;
            if (i == 4 || i == 5 || i == 6) {
                return true;
            }
            return false;
        }
        return false;
    }

    @Override
    public final void H1(int i, int i2, int i3, long j, long j2, boolean z) {
        cw1 cw1Var = this.b;
        boolean z2 = false;
        if (cw1Var.q3 == null && CameraView.isCameraAllowed() && cw1Var.getParentActivity() != null) {
            Activity parentActivity = cw1Var.getParentActivity();
            aw1 aw1Var = cw1Var.Da;
            int i4 = yu5.e;
            r rVar = new r(parentActivity, cw1Var, aw1Var, true);
            cw1Var.q3 = rVar;
            rVar.setAnimationCallback(new gm1(cw1Var, (byte) 7));
            cw1Var.q3.setTrimCallback(new gm1(cw1Var, (byte) 8));
            cw1Var.q3.setRecordingUiFrameCallback(new if9(cw1Var, (byte) 17));
            cw1Var.q3.setClipToPadding(false);
            r rVar2 = cw1Var.q3;
            jm0 jm0Var = cw1Var.L;
            mr1 mr1Var = cw1Var.x;
            View view = rVar2.G;
            hm0 c = jm0Var.c(view, mr1Var, false);
            c.r(pl.M(6.0f));
            c.s(pl.M(21.0f));
            view.setBackground(c);
            int indexOfChild = cw1Var.m1.indexOfChild(cw1Var.U);
            if (indexOfChild < 0) {
                indexOfChild = cw1Var.m1.getChildCount();
            }
            cw1Var.m1.addView(cw1Var.q3, Math.min(indexOfChild + 1, cw1Var.m1.getChildCount()), sye.e(-1, -1, 51));
        }
        r rVar3 = cw1Var.q3;
        if (rVar3 != null) {
            if (i == 0) {
                rVar3.v();
                cw1Var.A0.G0();
                cw1Var.D0.O();
            } else if (i != 1 && i != 3 && i != 4) {
                if (i != 2) {
                    if (i != 5) {
                        return;
                    }
                } else {
                    z2 = true;
                }
                rVar3.f(z2);
            } else {
                rVar3.u(i, i2, i3, j, j2, z);
            }
        }
    }

    @Override
    public final void I() {
        wkb wkbVar = this.b.s1;
        if (wkbVar != null) {
            wkbVar.f();
        }
    }

    @Override
    public final rv1 J() {
        return this.b.D5;
    }

    @Override
    public final void L0(CharSequence charSequence, boolean z, boolean z2) {
        boolean z3;
        CharSequence charSequence2;
        long j;
        gk5 gk5Var;
        TLRPC.ChatFull chatFull;
        MediaController z4 = MediaController.z();
        boolean isEmpty = TextUtils.isEmpty(charSequence);
        boolean z5 = false;
        cw1 cw1Var = this.b;
        if (isEmpty && !cw1Var.a0.S0()) {
            z3 = false;
        } else {
            z3 = true;
        }
        z4.N = z3;
        gs1 gs1Var = cw1Var.X1;
        if (gs1Var != null && gs1Var.getAdapter() != null) {
            charSequence2 = charSequence;
            cw1Var.X1.getAdapter().U(charSequence2, cw1Var.a0.getCursorPosition(), cw1Var.M6, false, false);
        } else {
            charSequence2 = charSequence;
        }
        qv4 qv4Var = cw1Var.b6;
        if (qv4Var != null) {
            pl.r(qv4Var);
            cw1Var.b6 = null;
        }
        TLRPC.Chat chat = cw1Var.e;
        if (chat == null || oe2.m(chat)) {
            os1 os1Var = cw1Var.a0;
            if (os1Var.N3 && (!os1Var.S0() || !cw1Var.a0.P2)) {
                if (z) {
                    cw1Var.ub(charSequence2, true);
                } else {
                    cw1Var.Y4(charSequence2);
                    qv4 qv4Var2 = new qv4(this, charSequence2, false, (byte) 4);
                    cw1Var.b6 = qv4Var2;
                    if (pl.S == null) {
                        j = 3000;
                    } else {
                        j = 1000;
                    }
                    pl.f3(qv4Var2, j);
                }
            }
        }
        zs1 zs1Var = cw1Var.Wa;
        if (zs1Var != null) {
            ArrayList arrayList = zs1Var.G;
            for (int i = 0; i < arrayList.size(); i++) {
                ((wx3) arrayList.get(i)).n = true;
            }
        }
        ca9 ca9Var = ca9.B;
        if (ca9Var != null) {
            ca9Var.l = true;
        }
        ca9 ca9Var2 = ca9.C;
        if (ca9Var2 != null) {
            ca9Var2.l = true;
        }
        if (!z2) {
            gk5 gk5Var2 = cw1Var.v2;
            if ((gk5Var2 != null && gk5Var2.W) || ((gk5Var = cw1Var.x2) != null && gk5Var.W)) {
                if (gk5Var2 != null) {
                    gk5Var2.f(true);
                }
                gk5 gk5Var3 = cw1Var.x2;
                if (gk5Var3 != null) {
                    gk5Var3.f(true);
                    return;
                }
                return;
            }
            jn1 jn1Var = cw1Var.nb;
            if (mhc.D(cw1Var.f) || ((chatFull = cw1Var.s8) != null && chatFull.slowmode_next_send_date > 0 && cw1Var.g4 == 0)) {
                z5 = true;
            }
            if (!cw1Var.y2 && !cw1Var.w2 && !z5 && mka.K < 3 && !cw1Var.a0.S0()) {
                pl.r(jn1Var);
                pl.f3(jn1Var, 4000L);
            }
        }
    }

    @Override
    public final void O1() {
        cw1 cw1Var = this.b;
        gk5 gk5Var = cw1Var.v2;
        if (gk5Var != null) {
            gk5Var.f(true);
        }
        gk5 gk5Var2 = cw1Var.x2;
        if (gk5Var2 != null) {
            gk5Var2.f(true);
        }
    }

    @Override
    public final void P1() {
        a aVar;
        cw1 cw1Var = this.b;
        aVar = ((e) cw1Var).actionBar;
        if (!aVar.o0) {
            r7 r7Var = cw1Var.j0;
            if (r7Var != null) {
                r7Var.setVisibility(0);
            }
            q6 q6Var = cw1Var.g0;
            if (q6Var != null) {
                q6Var.e(8);
            }
            ps2 ps2Var = cw1Var.f0;
            if (ps2Var != null) {
                ps2Var.b(false);
            }
        }
    }

    @Override
    public final void R() {
        a aVar;
        cw1 cw1Var = this.b;
        aVar = ((e) cw1Var).actionBar;
        if (!aVar.o0 && !cw1Var.f8() && TextUtils.isEmpty(cw1Var.a0.getSlowModeTimer())) {
            r7 r7Var = cw1Var.j0;
            if (r7Var != null) {
                r7Var.setVisibility(8);
            }
            q6 q6Var = cw1Var.g0;
            if (q6Var != null) {
                q6Var.e(0);
            }
            ps2 ps2Var = cw1Var.f0;
            if (ps2Var != null) {
                ps2Var.b(true);
            }
        }
    }

    @Override
    public final void R0() {
        r rVar = this.b.q3;
        if (rVar != null) {
            rVar.y();
        }
    }

    @Override
    public final boolean S0() {
        cw1 cw1Var = this.b;
        TLRPC.User user = cw1Var.f;
        if (user != null && !mhc.D(user) && !cw1Var.f.bot && cw1Var.h == null && cw1Var.g4 == 0) {
            return true;
        }
        return false;
    }

    @Override
    public final void S1() {
        cw1 cw1Var = this.b;
        e51 e51Var = cw1Var.Y1;
        if (e51Var != null) {
            e51Var.U0(0, null);
        }
        cw1Var.ma();
    }

    @Override
    public final void V0() {
        int i;
        cw1 cw1Var = this.b;
        Activity parentActivity = cw1Var.getParentActivity();
        i = ((e) cw1Var).currentAccount;
        long j = cw1Var.l6;
        fb7 fb7Var = cw1Var.y5;
        if (fb7Var == null) {
            fb7Var = fb7.a();
        }
        new eb7(parentActivity, i, j, fb7Var, cw1Var, cw1Var.getResourceProvider(), 0, new im1(cw1Var, (byte) 9)).show();
    }

    @Override
    public final void W0() {
        this.b.S4();
    }

    @Override
    public final void Y0() {
        boolean z;
        boolean z2;
        int i;
        float f;
        int i2;
        cw1 cw1Var = this.b;
        cw1Var.i5();
        os1 os1Var = cw1Var.a0;
        boolean z3 = os1Var.o4;
        pz1 pz1Var = os1Var.V0;
        if (pz1Var != null && pz1Var.getCurrentPage() == 0) {
            z = true;
        } else {
            z = false;
        }
        dn0 dn0Var = cw1Var.xd;
        if (z3 && !z) {
            z2 = true;
        } else {
            z2 = false;
        }
        dn0Var.a(z2, true);
        if (z3) {
            Activity parentActivity = cw1Var.getParentActivity();
            i2 = ((e) cw1Var).classGuid;
            pl.i3(parentActivity, i2);
            u31 u31Var = u31.x;
            if (u31Var != null && u31Var.m) {
                u31Var.b();
            }
        } else {
            Activity parentActivity2 = cw1Var.getParentActivity();
            i = ((e) cw1Var).classGuid;
            pl.X2(parentActivity2, i);
        }
        gs1 gs1Var = cw1Var.X1;
        float f2 = 0.0f;
        if (gs1Var != null) {
            ViewPropertyAnimator animate = gs1Var.animate();
            if (!z3 && !cw1Var.isInPreviewMode()) {
                f = 1.0f;
            } else {
                f = 0.0f;
            }
            animate.alpha(f).setInterpolator(k63.f).start();
        }
        wkb wkbVar = cw1Var.s1;
        if (wkbVar != null) {
            wkbVar.setVisibility(0);
            ViewPropertyAnimator animate2 = cw1Var.s1.animate();
            if (!z3 && !cw1Var.isInPreviewMode()) {
                f2 = 1.0f;
            }
            animate2.alpha(f2).setInterpolator(k63.f).withEndAction(new xgc((byte) 9, this, z3)).start();
        }
    }

    @Override
    public final void a() {
        this.b.dd();
    }

    @Override
    public final void a1(View view, CharSequence charSequence, boolean z) {
        cw1 cw1Var = this.b;
        cw1Var.uc(view, charSequence, z);
        r7 r7Var = cw1Var.j0;
        if (r7Var != null && r7Var.getVisibility() != 0) {
            cw1Var.j0.setVisibility(0);
            q6 q6Var = cw1Var.g0;
            if (q6Var != null) {
                q6Var.e(8);
            }
            ps2 ps2Var = cw1Var.f0;
            if (ps2Var != null) {
                ps2Var.b(false);
            }
        }
    }

    @Override
    public final boolean b0() {
        int i;
        cw1 cw1Var = this.b;
        if ((!cw1Var.getMessagesController().v2(cw1Var.a()) || cw1Var.x4) && (i = cw1Var.g4) != 9 && cw1Var.h4 > 0) {
            if (i != 0) {
                if (i == 3 && cw1Var.e7() == cw1Var.getUserConfig().e()) {
                    return true;
                }
                return false;
            }
            return true;
        }
        return false;
    }

    @Override
    public final void c1(CharSequence charSequence) {
        this.b.ub(charSequence, true);
    }

    @Override
    public final boolean d1() {
        w87 w87Var;
        y87 y87Var = this.b.x5;
        if (y87Var != null && (w87Var = y87Var.b) != null && !w87Var.e.isEmpty()) {
            return true;
        }
        return false;
    }

    @Override
    public final void e() {
        wkb wkbVar = this.b.s1;
        if (wkbVar != null) {
            wkbVar.f();
        }
    }

    @Override
    public final void e0() {
        cw1 cw1Var = this.b;
        cw1Var.N9 = true;
        lu1 lu1Var = cw1Var.D0;
        if (lu1Var != null) {
            lu1Var.F(true);
        }
    }

    @Override
    public final void e1() {
        int i;
        long j;
        long j2;
        cw1 cw1Var = this.b;
        i = ((e) cw1Var).currentAccount;
        uq0 b = uq0.b(i);
        long j3 = cw1Var.l6;
        long c = (int) cw1Var.c();
        ls9 ls9Var = b.a;
        LongSparseArray q = ls9Var.q(j3, c);
        if (q != null && q.size() > 0) {
            int size = q.size();
            pq0 pq0Var = null;
            int i2 = 0;
            long j4 = 0;
            while (true) {
                if (i2 < size) {
                    j4 = q.keyAt(i2);
                    pq0Var = (pq0) q.valueAt(i2);
                    j = 0;
                    if (!pq0Var.e) {
                        break;
                    }
                    i2++;
                } else {
                    j = 0;
                    break;
                }
            }
            pq0 pq0Var2 = pq0Var;
            long j5 = j4;
            if (pq0Var2 != null && !pq0Var2.e) {
                Runnable runnable = pq0Var2.f;
                if (runnable != null) {
                    pl.r(runnable);
                }
                b.b.H(j3, c, j5, new Object());
                if (pq0Var2.d) {
                    pq0Var2.e = true;
                    j2 = j5;
                } else {
                    ls9Var.I(j3, c, j5);
                    j2 = j5;
                    es7 notificationCenter = b.getNotificationCenter();
                    qq0 qq0Var = new qq0(j3, pq0Var2.b, c);
                    c = c;
                    notificationCenter.k(es7.O5, qq0Var);
                }
                TLRPC.TL_sendMessageStopDraftAction tL_sendMessageStopDraftAction = new TLRPC.TL_sendMessageStopDraftAction();
                tL_sendMessageStopDraftAction.random_id = j2;
                TLRPC.TL_messages_setTyping tL_messages_setTyping = new TLRPC.TL_messages_setTyping();
                tL_messages_setTyping.peer = b.getMessagesController().j1(j3);
                tL_messages_setTyping.action = tL_sendMessageStopDraftAction;
                if (c != j) {
                    tL_messages_setTyping.flags |= 1;
                    tL_messages_setTyping.top_msg_id = (int) c;
                }
                b.getConnectionsManager().sendRequestTyped(tL_messages_setTyping, new nq0((byte) 0));
            }
        }
        cw1Var.o5(true);
    }

    @Override
    public final boolean f() {
        return this.b.V4();
    }

    @Override
    public final void f0() {
        this.b.za(0, false);
    }

    @Override
    public final int j() {
        return this.b.m1.R();
    }

    @Override
    public final TLRPC.Peer k() {
        return null;
    }

    @Override
    public final void m() {
        boolean z;
        cw1 cw1Var = this.b;
        if (cw1Var.B0 != null) {
            cw1Var.d0 = cw1Var.a0.getBackgroundTop();
        }
        gs1 gs1Var = cw1Var.X1;
        if (gs1Var != null) {
            gs1Var.getAdapter().g0 = true;
        }
        if (cw1Var.H5 != null) {
            pl.f3(new cp1(this, (byte) 9), 30L);
        }
        if (cw1Var.a0.T0()) {
            cw1Var.a0.O1();
            z = true;
        } else {
            z = false;
        }
        cw1Var.a0.F1(true, true, z);
        if (cw1Var.G5 != 0) {
            cw1Var.getConnectionsManager().cancelRequest(cw1Var.G5, true);
            cw1Var.G5 = 0;
        }
        cw1Var.gd(0, true);
        cw1Var.Oc(false);
        cw1Var.Gd(false);
    }

    @Override
    public final void n(float f) {
        int i = (f > 0.0f ? 1 : (f == 0.0f ? 0 : -1));
        cw1 cw1Var = this.b;
        if (i != 0) {
            cw1Var.R4 = true;
        }
        cw1Var.N7();
        cw1Var.P7();
        cw1Var.vd(false, false);
        cw1Var.m1.invalidate();
        u31 u31Var = u31.x;
        if (u31Var != null && cw1Var.Wc != null) {
            u31Var.l();
        }
    }

    @Override
    public final void o(boolean z) {
        int i;
        int i2;
        cw1 cw1Var = this.b;
        if (z) {
            Activity parentActivity = cw1Var.getParentActivity();
            i2 = ((e) cw1Var).classGuid;
            pl.i3(parentActivity, i2);
            cw1Var.fragmentView.requestLayout();
            return;
        }
        Activity parentActivity2 = cw1Var.getParentActivity();
        i = ((e) cw1Var).classGuid;
        pl.X2(parentActivity2, i);
    }

    @Override
    public final void o1() {
        int i;
        int i2;
        cw1 cw1Var = this.b;
        if (!cw1Var.a8() && (i = cw1Var.g4) != 6 && i != 8) {
            ah7 messagesController = cw1Var.getMessagesController();
            long j = cw1Var.l6;
            long j2 = cw1Var.s4;
            i2 = ((e) cw1Var).classGuid;
            messagesController.Q4(0, i2, j, j2, null);
        }
    }

    @Override
    public final void p0() {
        cw1 cw1Var = this.b;
        dda sendMessagesHelper = cw1Var.getSendMessagesHelper();
        long j = cw1Var.l6;
        SparseArray sparseArray = sendMessagesHelper.e;
        SparseArray sparseArray2 = sendMessagesHelper.c;
        int i = 0;
        int i2 = 0;
        while (true) {
            if (i2 < sparseArray2.size()) {
                TLRPC.Message message = (TLRPC.Message) sparseArray2.valueAt(i2);
                if (message.dialog_id == j) {
                    i = message.id;
                    break;
                }
                i2++;
            } else {
                int i3 = 0;
                while (true) {
                    if (i3 >= sparseArray.size()) {
                        break;
                    }
                    TLRPC.Message message2 = (TLRPC.Message) sparseArray.valueAt(i3);
                    if (message2.dialog_id == j) {
                        i = message2.id;
                        break;
                    }
                    i3++;
                }
            }
        }
        int i4 = i;
        if (i4 != 0) {
            cw1Var.k(i4, 0, true, 0, true, 0);
        }
    }

    @Override
    public final void q() {
        this.b.yc(true, false);
    }

    @Override
    public final void t() {
        wkb wkbVar = this.b.s1;
        if (wkbVar != null) {
            wkbVar.e();
        }
    }

    @Override
    public final void w(CharSequence charSequence, boolean z, int i, int i2, long j) {
        l24 l24Var;
        u87 u87Var;
        int i3;
        long c2;
        y87 y87Var;
        w87 w87Var;
        boolean z2;
        TLRPC.Message message;
        w87 w87Var2;
        cw1 cw1Var = this.b;
        ArrayList arrayList = cw1Var.M6;
        if (cw1Var.B0 != null) {
            cw1Var.d0 = cw1Var.a0.getBackgroundTop();
        }
        gs1 gs1Var = cw1Var.X1;
        if (gs1Var != null && gs1Var.getAdapter() != null) {
            cw1Var.X1.getAdapter().x.a(charSequence);
        }
        if (i != 0) {
            int i4 = cw1Var.h4;
            if (i4 == -1) {
                cw1Var.h4 = 0;
                i4 = 0;
            }
            if (charSequence != null) {
                cw1Var.h4 = i4 + 1;
            }
            y87 y87Var2 = cw1Var.x5;
            if (y87Var2 != null && (w87Var2 = y87Var2.b) != null && !w87Var2.e.isEmpty()) {
                cw1Var.h4 = cw1Var.x5.b.e.size() + cw1Var.h4;
            }
            cw1Var.md(false);
        }
        if (!TextUtils.isEmpty(charSequence) && (y87Var = cw1Var.x5) != null && (w87Var = y87Var.b) != null && !w87Var.e.isEmpty() && cw1Var.x5.d == null && j <= 0) {
            ArrayList arrayList2 = new ArrayList();
            cw1Var.x5.b.b(arrayList2);
            if (arrayList2.size() > 0) {
                z2 = true;
            } else {
                z2 = false;
            }
            TLRPC.Peer y1 = cw1Var.getMessagesController().y1(cw1Var.l6);
            int i5 = 0;
            while (true) {
                if (i5 >= arrayList2.size()) {
                    break;
                }
                u87 u87Var2 = (u87) arrayList2.get(i5);
                if (u87Var2 != null && (message = u87Var2.k) != null && !u87.w5(message.peer_id, y1)) {
                    z2 = false;
                    break;
                }
                i5++;
            }
            if (z2) {
                u31 I = c41.b0(cw1Var).I(2131624048, qf6.M0(2131743942, null), qf6.M0(2131743941, null));
                o79 o79Var = ((r31) I.e).a;
                o79Var.setScaleX(1.8f);
                o79Var.setScaleY(1.8f);
                I.k(true);
            }
        }
        if (oe2.c0(cw1Var.e) && !cw1Var.x4 && (u87Var = cw1Var.F5) != null) {
            TLRPC.TL_forumTopic tL_forumTopic = u87Var.j1;
            if (tL_forumTopic == null) {
                i3 = ((e) cw1Var).currentAccount;
                c2 = u87.c2(i3, cw1Var.F5.k, true, false);
            } else {
                c2 = tL_forumTopic.id;
            }
            long j2 = c2;
            if (j2 != 0) {
                cw1Var.getMediaDataController().F(cw1Var.l6, j2, false);
            }
        }
        cw1Var.ac(false, null, null, null, null, z, i, null, false, j, null, true);
        os1 os1Var = cw1Var.a0;
        if (os1Var != null && os1Var.getEmojiView() != null && (l24Var = cw1Var.a0.getEmojiView().U0) != null) {
            if (l24Var.e) {
                ah7.s1(l24Var.a).Q4(2, 0, l24Var.b, l24Var.c, null);
            }
            l24Var.f = -1L;
        }
        if (!cw1Var.getMessagesController().N3() && cw1Var.getMessagesController().J3 <= 0 && cw1Var.getMessagesController().d4 < 2 && !cw1Var.getUserConfig().p() && !TextUtils.isEmpty(charSequence) && arrayList != null) {
            for (int i6 = 1; i6 < Math.min(5, arrayList.size()); i6++) {
                u87 u87Var3 = (u87) arrayList.get(i6);
                if (u87Var3 != null && !u87Var3.P3() && ((u87.R4(u87Var3.k) || u87Var3.h4()) && u87Var3.k.media_unread)) {
                    s8c.z(u87Var3, true);
                }
            }
        }
    }

    @Override
    public final TLRPC.TL_channels_sendAsPeers x() {
        return this.b.Ga;
    }

    @Override
    public final void y(float f, int i) {
        r rVar = this.b.q3;
        if (rVar != null) {
            rVar.h(f, i);
        }
    }

    @Override
    public final void z0(int i) {
        int i2;
        if (i == 0) {
            i2 = 8;
        } else {
            i2 = 0;
        }
        cw1 cw1Var = this.b;
        if (cw1Var.r3.getVisibility() != i2) {
            cw1Var.r3.setVisibility(i2);
        }
    }
}
