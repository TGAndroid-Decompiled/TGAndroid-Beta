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
public final class mu1 implements zz1 {
    public int a;
    public final bw1 b;

    public mu1(bw1 bw1Var) {
        this.b = bw1Var;
    }

    @Override
    public final void B() {
        boolean z;
        bw1 bw1Var = this.b;
        ns1 ns1Var = bw1Var.a0;
        boolean z2 = ns1Var.o4;
        oz1 oz1Var = ns1Var.V0;
        boolean z3 = false;
        if (oz1Var != null && oz1Var.getCurrentPage() == 0) {
            z = true;
        } else {
            z = false;
        }
        cn0 cn0Var = bw1Var.xd;
        if (z2 && !z) {
            z3 = true;
        }
        cn0Var.a(z3, true);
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
        this.b.zc(false, z);
    }

    @Override
    public final void C1(int i) {
        int i2;
        int currentActionBarHeight = a.getCurrentActionBarHeight() + ol.M(72.0f);
        bw1 bw1Var = this.b;
        if (i < currentActionBarHeight) {
            bw1Var.r5 = false;
            if (bw1Var.s1.getVisibility() == 0) {
                bw1Var.s1.setVisibility(4);
            }
        } else {
            bw1Var.r5 = true;
            if (bw1Var.s1.getVisibility() == 4 && !bw1Var.isInPreviewMode()) {
                bw1Var.s1.setVisibility(0);
            }
        }
        bw1Var.s5 = !bw1Var.a0.U0();
        if (bw1Var.a0.U0()) {
            i2 = 65536;
        } else {
            i2 = 0;
        }
        int i3 = i + i2;
        if (this.a != i3) {
            bw1Var.d0 = 0;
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
        bw1 bw1Var = this.b;
        if (bw1Var.getParentActivity() != null) {
            if ((bw1Var.e != null || bw1Var.t8 != null) && bw1Var.fragmentView != null) {
                fk5 fk5Var = bw1Var.u2;
                if ((fk5Var == null || !fk5Var.W) && (indexOfChild = bw1Var.m1.indexOfChild(bw1Var.U)) != -1) {
                    try {
                        bw1Var.fragmentView.performHapticFeedback(3, 2);
                    } catch (Exception e) {
                        ve4.g(e, true);
                    }
                    fk5 fk5Var2 = bw1Var.u2;
                    if (fk5Var2 == null) {
                        fk5Var2 = bw1Var.x4(310.0f, 3, indexOfChild + 1, false);
                        bw1Var.u2 = fk5Var2;
                    }
                    TLRPC.UserFull userFull = bw1Var.t8;
                    if (userFull != null && userFull.voice_messages_forbidden) {
                        if (bw1Var.a0.d1) {
                            i = 2131743235;
                        } else {
                            i = 2131743158;
                        }
                        fk5Var2.u(ol.T2(pf6.a0(null, null, i, bw1Var.f.first_name)));
                    } else if (!ne2.v(bw1Var.e) && !ne2.s(bw1Var.e)) {
                        if (!bw1Var.V4()) {
                            boolean z = bw1Var.a0.d1;
                            fk5 fk5Var3 = bw1Var.u2;
                            TLRPC.Chat chat = bw1Var.e;
                            if (z) {
                                fk5Var3.u(ne2.L(21, chat));
                            } else {
                                fk5Var3.u(ne2.L(20, chat));
                            }
                        } else {
                            return;
                        }
                    } else if (ne2.P(20, bw1Var.e)) {
                        bw1Var.u2.u(pf6.M0(2131749300, null));
                    } else if (ne2.P(21, bw1Var.e)) {
                        bw1Var.u2.u(pf6.M0(2131749303, null));
                    } else if (ne2.P(7, bw1Var.e)) {
                        bw1Var.u2.u(pf6.M0(2131749306, null));
                    } else {
                        TLRPC.TL_chatBannedRights tL_chatBannedRights = bw1Var.e.banned_rights;
                        if (tL_chatBannedRights != null) {
                            boolean C1 = ol.C1(tL_chatBannedRights);
                            fk5 fk5Var4 = bw1Var.u2;
                            if (C1) {
                                fk5Var4.u(pf6.M0(2131753940, null));
                            } else {
                                fk5Var4.u(pf6.a0("AttachMediaRestricted", null, 2131753941, pf6.v(bw1Var.e.banned_rights.until_date)));
                            }
                        } else {
                            return;
                        }
                    }
                    View sendButton = bw1Var.a0.getSendButton();
                    View audioVideoButtonContainer = bw1Var.a0.getAudioVideoButtonContainer();
                    if (sendButton.getAlpha() < audioVideoButtonContainer.getAlpha()) {
                        sendButton = audioVideoButtonContainer;
                    }
                    bw1Var.u2.y(sendButton, true);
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
        bw1 bw1Var = this.b;
        View view = bw1Var.L2;
        if (view != null) {
            view.setVisibility(8);
        }
        bw1Var.t5 = !z;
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
        bw1 bw1Var = this.b;
        boolean z2 = false;
        if (bw1Var.q3 == null && CameraView.isCameraAllowed() && bw1Var.getParentActivity() != null) {
            Activity parentActivity = bw1Var.getParentActivity();
            zv1 zv1Var = bw1Var.Da;
            int i4 = xu5.e;
            r rVar = new r(parentActivity, bw1Var, zv1Var, true);
            bw1Var.q3 = rVar;
            rVar.setAnimationCallback(new fm1(bw1Var, (byte) 7));
            bw1Var.q3.setTrimCallback(new fm1(bw1Var, (byte) 8));
            bw1Var.q3.setRecordingUiFrameCallback(new if9(bw1Var, (byte) 17));
            bw1Var.q3.setClipToPadding(false);
            r rVar2 = bw1Var.q3;
            im0 im0Var = bw1Var.L;
            lr1 lr1Var = bw1Var.x;
            View view = rVar2.G;
            gm0 c = im0Var.c(view, lr1Var, false);
            c.r(ol.M(6.0f));
            c.s(ol.M(21.0f));
            view.setBackground(c);
            int indexOfChild = bw1Var.m1.indexOfChild(bw1Var.U);
            if (indexOfChild < 0) {
                indexOfChild = bw1Var.m1.getChildCount();
            }
            bw1Var.m1.addView(bw1Var.q3, Math.min(indexOfChild + 1, bw1Var.m1.getChildCount()), tye.e(-1, -1, 51));
        }
        r rVar3 = bw1Var.q3;
        if (rVar3 != null) {
            if (i == 0) {
                rVar3.v();
                bw1Var.A0.G0();
                bw1Var.D0.O();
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
    public final qv1 J() {
        return this.b.D5;
    }

    @Override
    public final void L0(CharSequence charSequence, boolean z, boolean z2) {
        boolean z3;
        CharSequence charSequence2;
        long j;
        fk5 fk5Var;
        TLRPC.ChatFull chatFull;
        MediaController y = MediaController.y();
        boolean isEmpty = TextUtils.isEmpty(charSequence);
        boolean z4 = false;
        bw1 bw1Var = this.b;
        if (isEmpty && !bw1Var.a0.T0()) {
            z3 = false;
        } else {
            z3 = true;
        }
        y.N = z3;
        fs1 fs1Var = bw1Var.X1;
        if (fs1Var != null && fs1Var.getAdapter() != null) {
            charSequence2 = charSequence;
            bw1Var.X1.getAdapter().U(charSequence2, bw1Var.a0.getCursorPosition(), bw1Var.M6, false, false);
        } else {
            charSequence2 = charSequence;
        }
        pv4 pv4Var = bw1Var.b6;
        if (pv4Var != null) {
            ol.r(pv4Var);
            bw1Var.b6 = null;
        }
        TLRPC.Chat chat = bw1Var.e;
        if (chat == null || ne2.m(chat)) {
            ns1 ns1Var = bw1Var.a0;
            if (ns1Var.N3 && (!ns1Var.T0() || !bw1Var.a0.P2)) {
                if (z) {
                    bw1Var.ub(charSequence2, true);
                } else {
                    bw1Var.Y4(charSequence2);
                    pv4 pv4Var2 = new pv4(this, charSequence2, false, (byte) 4);
                    bw1Var.b6 = pv4Var2;
                    if (ol.S == null) {
                        j = 3000;
                    } else {
                        j = 1000;
                    }
                    ol.e3(pv4Var2, j);
                }
            }
        }
        ys1 ys1Var = bw1Var.Wa;
        if (ys1Var != null) {
            ArrayList arrayList = ys1Var.G;
            for (int i = 0; i < arrayList.size(); i++) {
                ((vx3) arrayList.get(i)).n = true;
            }
        }
        ba9 ba9Var = ba9.B;
        if (ba9Var != null) {
            ba9Var.l = true;
        }
        ba9 ba9Var2 = ba9.C;
        if (ba9Var2 != null) {
            ba9Var2.l = true;
        }
        if (!z2) {
            fk5 fk5Var2 = bw1Var.v2;
            if ((fk5Var2 != null && fk5Var2.W) || ((fk5Var = bw1Var.x2) != null && fk5Var.W)) {
                if (fk5Var2 != null) {
                    fk5Var2.f(true);
                }
                fk5 fk5Var3 = bw1Var.x2;
                if (fk5Var3 != null) {
                    fk5Var3.f(true);
                    return;
                }
                return;
            }
            in1 in1Var = bw1Var.nb;
            if (mhc.D(bw1Var.f) || ((chatFull = bw1Var.s8) != null && chatFull.slowmode_next_send_date > 0 && bw1Var.g4 == 0)) {
                z4 = true;
            }
            if (!bw1Var.y2 && !bw1Var.w2 && !z4 && mka.K < 3 && !bw1Var.a0.T0()) {
                ol.r(in1Var);
                ol.e3(in1Var, 4000L);
            }
        }
    }

    @Override
    public final void O1() {
        bw1 bw1Var = this.b;
        fk5 fk5Var = bw1Var.v2;
        if (fk5Var != null) {
            fk5Var.f(true);
        }
        fk5 fk5Var2 = bw1Var.x2;
        if (fk5Var2 != null) {
            fk5Var2.f(true);
        }
    }

    @Override
    public final void P1() {
        a aVar;
        bw1 bw1Var = this.b;
        aVar = ((e) bw1Var).actionBar;
        if (!aVar.o0) {
            r7 r7Var = bw1Var.j0;
            if (r7Var != null) {
                r7Var.setVisibility(0);
            }
            q6 q6Var = bw1Var.g0;
            if (q6Var != null) {
                q6Var.e(8);
            }
            os2 os2Var = bw1Var.f0;
            if (os2Var != null) {
                os2Var.b(false);
            }
        }
    }

    @Override
    public final void R() {
        a aVar;
        bw1 bw1Var = this.b;
        aVar = ((e) bw1Var).actionBar;
        if (!aVar.o0 && !bw1Var.f8() && TextUtils.isEmpty(bw1Var.a0.getSlowModeTimer())) {
            r7 r7Var = bw1Var.j0;
            if (r7Var != null) {
                r7Var.setVisibility(8);
            }
            q6 q6Var = bw1Var.g0;
            if (q6Var != null) {
                q6Var.e(0);
            }
            os2 os2Var = bw1Var.f0;
            if (os2Var != null) {
                os2Var.b(true);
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
        bw1 bw1Var = this.b;
        TLRPC.User user = bw1Var.f;
        if (user != null && !mhc.D(user) && !bw1Var.f.bot && bw1Var.h == null && bw1Var.g4 == 0) {
            return true;
        }
        return false;
    }

    @Override
    public final void S1() {
        bw1 bw1Var = this.b;
        d51 d51Var = bw1Var.Y1;
        if (d51Var != null) {
            d51Var.U0(0, null);
        }
        bw1Var.ma();
    }

    @Override
    public final void V0() {
        int i;
        bw1 bw1Var = this.b;
        Activity parentActivity = bw1Var.getParentActivity();
        i = ((e) bw1Var).currentAccount;
        long j = bw1Var.l6;
        eb7 eb7Var = bw1Var.y5;
        if (eb7Var == null) {
            eb7Var = eb7.a();
        }
        new db7(parentActivity, i, j, eb7Var, bw1Var, bw1Var.getResourceProvider(), 0, new hm1(bw1Var, (byte) 9)).show();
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
        bw1 bw1Var = this.b;
        bw1Var.i5();
        ns1 ns1Var = bw1Var.a0;
        boolean z3 = ns1Var.o4;
        oz1 oz1Var = ns1Var.V0;
        if (oz1Var != null && oz1Var.getCurrentPage() == 0) {
            z = true;
        } else {
            z = false;
        }
        cn0 cn0Var = bw1Var.xd;
        if (z3 && !z) {
            z2 = true;
        } else {
            z2 = false;
        }
        cn0Var.a(z2, true);
        if (z3) {
            Activity parentActivity = bw1Var.getParentActivity();
            i2 = ((e) bw1Var).classGuid;
            ol.h3(parentActivity, i2);
            t31 t31Var = t31.x;
            if (t31Var != null && t31Var.m) {
                t31Var.b();
            }
        } else {
            Activity parentActivity2 = bw1Var.getParentActivity();
            i = ((e) bw1Var).classGuid;
            ol.W2(parentActivity2, i);
        }
        fs1 fs1Var = bw1Var.X1;
        float f2 = 0.0f;
        if (fs1Var != null) {
            ViewPropertyAnimator animate = fs1Var.animate();
            if (!z3 && !bw1Var.isInPreviewMode()) {
                f = 1.0f;
            } else {
                f = 0.0f;
            }
            animate.alpha(f).setInterpolator(j63.f).start();
        }
        wkb wkbVar = bw1Var.s1;
        if (wkbVar != null) {
            wkbVar.setVisibility(0);
            ViewPropertyAnimator animate2 = bw1Var.s1.animate();
            if (!z3 && !bw1Var.isInPreviewMode()) {
                f2 = 1.0f;
            }
            animate2.alpha(f2).setInterpolator(j63.f).withEndAction(new xgc((byte) 9, this, z3)).start();
        }
    }

    @Override
    public final void a() {
        this.b.dd();
    }

    @Override
    public final void a1(View view, CharSequence charSequence, boolean z) {
        bw1 bw1Var = this.b;
        bw1Var.vc(view, charSequence, z);
        r7 r7Var = bw1Var.j0;
        if (r7Var != null && r7Var.getVisibility() != 0) {
            bw1Var.j0.setVisibility(0);
            q6 q6Var = bw1Var.g0;
            if (q6Var != null) {
                q6Var.e(8);
            }
            os2 os2Var = bw1Var.f0;
            if (os2Var != null) {
                os2Var.b(false);
            }
        }
    }

    @Override
    public final boolean b0() {
        int i;
        bw1 bw1Var = this.b;
        if ((!bw1Var.getMessagesController().u2(bw1Var.a()) || bw1Var.x4) && (i = bw1Var.g4) != 9 && bw1Var.h4 > 0) {
            if (i != 0) {
                if (i == 3 && bw1Var.e7() == bw1Var.getUserConfig().e()) {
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
        v87 v87Var;
        x87 x87Var = this.b.x5;
        if (x87Var != null && (v87Var = x87Var.b) != null && !v87Var.e.isEmpty()) {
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
        bw1 bw1Var = this.b;
        bw1Var.N9 = true;
        ku1 ku1Var = bw1Var.D0;
        if (ku1Var != null) {
            ku1Var.F(true);
        }
    }

    @Override
    public final void e1() {
        int i;
        long j;
        long j2;
        bw1 bw1Var = this.b;
        i = ((e) bw1Var).currentAccount;
        tq0 b = tq0.b(i);
        long j3 = bw1Var.l6;
        long c = (int) bw1Var.c();
        ls9 ls9Var = b.a;
        LongSparseArray q = ls9Var.q(j3, c);
        if (q != null && q.size() > 0) {
            int size = q.size();
            oq0 oq0Var = null;
            int i2 = 0;
            long j4 = 0;
            while (true) {
                if (i2 < size) {
                    j4 = q.keyAt(i2);
                    oq0Var = (oq0) q.valueAt(i2);
                    j = 0;
                    if (!oq0Var.e) {
                        break;
                    }
                    i2++;
                } else {
                    j = 0;
                    break;
                }
            }
            oq0 oq0Var2 = oq0Var;
            long j5 = j4;
            if (oq0Var2 != null && !oq0Var2.e) {
                Runnable runnable = oq0Var2.f;
                if (runnable != null) {
                    ol.r(runnable);
                }
                b.b.H(j3, c, j5, new Object());
                if (oq0Var2.d) {
                    oq0Var2.e = true;
                    j2 = j5;
                } else {
                    ls9Var.I(j3, c, j5);
                    j2 = j5;
                    es7 notificationCenter = b.getNotificationCenter();
                    pq0 pq0Var = new pq0(j3, oq0Var2.b, c);
                    c = c;
                    notificationCenter.k(es7.O5, pq0Var);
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
                b.getConnectionsManager().sendRequestTyped(tL_messages_setTyping, new mq0((byte) 0));
            }
        }
        bw1Var.o5(true);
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
        bw1 bw1Var = this.b;
        if (bw1Var.B0 != null) {
            bw1Var.d0 = bw1Var.a0.getBackgroundTop();
        }
        fs1 fs1Var = bw1Var.X1;
        if (fs1Var != null) {
            fs1Var.getAdapter().g0 = true;
        }
        if (bw1Var.H5 != null) {
            ol.e3(new ap1(this, (byte) 9), 30L);
        }
        if (bw1Var.a0.U0()) {
            bw1Var.a0.P1();
            z = true;
        } else {
            z = false;
        }
        bw1Var.a0.G1(true, true, z);
        if (bw1Var.G5 != 0) {
            bw1Var.getConnectionsManager().cancelRequest(bw1Var.G5, true);
            bw1Var.G5 = 0;
        }
        bw1Var.gd(0, true);
        bw1Var.Pc(false);
        bw1Var.Gd(false);
    }

    @Override
    public final void n(float f) {
        int i = (f > 0.0f ? 1 : (f == 0.0f ? 0 : -1));
        bw1 bw1Var = this.b;
        if (i != 0) {
            bw1Var.R4 = true;
        }
        bw1Var.N7();
        bw1Var.P7();
        bw1Var.vd(false, false);
        bw1Var.m1.invalidate();
        t31 t31Var = t31.x;
        if (t31Var != null && bw1Var.Wc != null) {
            t31Var.l();
        }
    }

    @Override
    public final void o(boolean z) {
        int i;
        int i2;
        bw1 bw1Var = this.b;
        if (z) {
            Activity parentActivity = bw1Var.getParentActivity();
            i2 = ((e) bw1Var).classGuid;
            ol.h3(parentActivity, i2);
            bw1Var.fragmentView.requestLayout();
            return;
        }
        Activity parentActivity2 = bw1Var.getParentActivity();
        i = ((e) bw1Var).classGuid;
        ol.W2(parentActivity2, i);
    }

    @Override
    public final void o1() {
        int i;
        int i2;
        bw1 bw1Var = this.b;
        if (!bw1Var.a8() && (i = bw1Var.g4) != 6 && i != 8) {
            zg7 messagesController = bw1Var.getMessagesController();
            long j = bw1Var.l6;
            long j2 = bw1Var.s4;
            i2 = ((e) bw1Var).classGuid;
            messagesController.O4(0, i2, j, j2, null);
        }
    }

    @Override
    public final void p0() {
        bw1 bw1Var = this.b;
        dda sendMessagesHelper = bw1Var.getSendMessagesHelper();
        long j = bw1Var.l6;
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
            bw1Var.k(i4, 0, true, 0, true, 0);
        }
    }

    @Override
    public final void q() {
        this.b.zc(true, false);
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
        k24 k24Var;
        t87 t87Var;
        int i3;
        long b2;
        x87 x87Var;
        v87 v87Var;
        boolean z2;
        TLRPC.Message message;
        v87 v87Var2;
        bw1 bw1Var = this.b;
        ArrayList arrayList = bw1Var.M6;
        if (bw1Var.B0 != null) {
            bw1Var.d0 = bw1Var.a0.getBackgroundTop();
        }
        fs1 fs1Var = bw1Var.X1;
        if (fs1Var != null && fs1Var.getAdapter() != null) {
            bw1Var.X1.getAdapter().x.a(charSequence);
        }
        if (i != 0) {
            int i4 = bw1Var.h4;
            if (i4 == -1) {
                bw1Var.h4 = 0;
                i4 = 0;
            }
            if (charSequence != null) {
                bw1Var.h4 = i4 + 1;
            }
            x87 x87Var2 = bw1Var.x5;
            if (x87Var2 != null && (v87Var2 = x87Var2.b) != null && !v87Var2.e.isEmpty()) {
                bw1Var.h4 = bw1Var.x5.b.e.size() + bw1Var.h4;
            }
            bw1Var.md(false);
        }
        if (!TextUtils.isEmpty(charSequence) && (x87Var = bw1Var.x5) != null && (v87Var = x87Var.b) != null && !v87Var.e.isEmpty() && bw1Var.x5.d == null && j <= 0) {
            ArrayList arrayList2 = new ArrayList();
            bw1Var.x5.b.b(arrayList2);
            if (arrayList2.size() > 0) {
                z2 = true;
            } else {
                z2 = false;
            }
            TLRPC.Peer y1 = bw1Var.getMessagesController().y1(bw1Var.l6);
            int i5 = 0;
            while (true) {
                if (i5 >= arrayList2.size()) {
                    break;
                }
                t87 t87Var2 = (t87) arrayList2.get(i5);
                if (t87Var2 != null && (message = t87Var2.k) != null && !t87.v5(message.peer_id, y1)) {
                    z2 = false;
                    break;
                }
                i5++;
            }
            if (z2) {
                t31 I = b41.b0(bw1Var).I(2131624048, pf6.M0(2131743945, null), pf6.M0(2131743944, null));
                o79 o79Var = ((q31) I.e).a;
                o79Var.setScaleX(1.8f);
                o79Var.setScaleY(1.8f);
                I.k(true);
            }
        }
        if (ne2.c0(bw1Var.e) && !bw1Var.x4 && (t87Var = bw1Var.F5) != null) {
            TLRPC.TL_forumTopic tL_forumTopic = t87Var.j1;
            if (tL_forumTopic == null) {
                i3 = ((e) bw1Var).currentAccount;
                b2 = t87.b2(i3, bw1Var.F5.k, true, false);
            } else {
                b2 = tL_forumTopic.id;
            }
            long j2 = b2;
            if (j2 != 0) {
                bw1Var.getMediaDataController().F(bw1Var.l6, j2, false);
            }
        }
        bw1Var.ac(false, null, null, null, null, z, i, null, false, j, null, true);
        ns1 ns1Var = bw1Var.a0;
        if (ns1Var != null && ns1Var.getEmojiView() != null && (k24Var = bw1Var.a0.getEmojiView().U0) != null) {
            if (k24Var.e) {
                zg7.s1(k24Var.a).O4(2, 0, k24Var.b, k24Var.c, null);
            }
            k24Var.f = -1L;
        }
        if (!bw1Var.getMessagesController().L3() && bw1Var.getMessagesController().H3 <= 0 && bw1Var.getMessagesController().b4 < 2 && !bw1Var.getUserConfig().p() && !TextUtils.isEmpty(charSequence) && arrayList != null) {
            for (int i6 = 1; i6 < Math.min(5, arrayList.size()); i6++) {
                t87 t87Var3 = (t87) arrayList.get(i6);
                if (t87Var3 != null && !t87Var3.O3() && ((t87.Q4(t87Var3.k) || t87Var3.g4()) && t87Var3.k.media_unread)) {
                    s8c.z(t87Var3, true);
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
        bw1 bw1Var = this.b;
        if (bw1Var.r3.getVisibility() != i2) {
            bw1Var.r3.setVisibility(i2);
        }
    }
}
