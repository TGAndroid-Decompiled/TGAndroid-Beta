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
    public final int A0() {
        return this.b.m1.getHeight();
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
        dn0 dn0Var = bw1Var.Cd;
        if (z2 && !z) {
            z3 = true;
        }
        dn0Var.a(z3, true);
    }

    @Override
    public final void C(boolean z) {
        this.b.zc(false, z);
    }

    @Override
    public final void C1(int i) {
        int i2;
        int currentActionBarHeight = a.getCurrentActionBarHeight() + pl.M(72.0f);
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
        bw1Var.s5 = !bw1Var.a0.T0();
        if (bw1Var.a0.T0()) {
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
    public final void D1() {
        int indexOfChild;
        int i;
        bw1 bw1Var = this.b;
        if (bw1Var.getParentActivity() != null) {
            if ((bw1Var.e != null || bw1Var.t8 != null) && bw1Var.fragmentView != null) {
                ok5 ok5Var = bw1Var.u2;
                if ((ok5Var == null || !ok5Var.W) && (indexOfChild = bw1Var.m1.indexOfChild(bw1Var.U)) != -1) {
                    try {
                        bw1Var.fragmentView.performHapticFeedback(3, 2);
                    } catch (Exception e) {
                        ef4.g(e, true);
                    }
                    ok5 ok5Var2 = bw1Var.u2;
                    if (ok5Var2 == null) {
                        ok5Var2 = bw1Var.x4(310.0f, 3, indexOfChild + 1, false);
                        bw1Var.u2 = ok5Var2;
                    }
                    TLRPC.UserFull userFull = bw1Var.t8;
                    if (userFull != null && userFull.voice_messages_forbidden) {
                        if (bw1Var.a0.d1) {
                            i = 2131743190;
                        } else {
                            i = 2131743113;
                        }
                        ok5Var2.u(pl.U2(ag6.a0(null, null, i, bw1Var.f.first_name)));
                    } else if (!ne2.v(bw1Var.e) && !ne2.s(bw1Var.e)) {
                        if (!bw1Var.V4()) {
                            boolean z = bw1Var.a0.d1;
                            ok5 ok5Var3 = bw1Var.u2;
                            TLRPC.Chat chat = bw1Var.e;
                            if (z) {
                                ok5Var3.u(ne2.L(21, chat));
                            } else {
                                ok5Var3.u(ne2.L(20, chat));
                            }
                        } else {
                            return;
                        }
                    } else if (ne2.P(20, bw1Var.e)) {
                        bw1Var.u2.u(ag6.M0(2131749300, null));
                    } else if (ne2.P(21, bw1Var.e)) {
                        bw1Var.u2.u(ag6.M0(2131749303, null));
                    } else if (ne2.P(7, bw1Var.e)) {
                        bw1Var.u2.u(ag6.M0(2131749306, null));
                    } else {
                        TLRPC.TL_chatBannedRights tL_chatBannedRights = bw1Var.e.banned_rights;
                        if (tL_chatBannedRights != null) {
                            boolean D1 = pl.D1(tL_chatBannedRights);
                            ok5 ok5Var4 = bw1Var.u2;
                            if (D1) {
                                ok5Var4.u(ag6.M0(2131753940, null));
                            } else {
                                ok5Var4.u(ag6.a0("AttachMediaRestricted", null, 2131753941, ag6.v(bw1Var.e.banned_rights.until_date)));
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
    public final void F1(int i, int i2, int i3, long j, long j2, boolean z) {
        bw1 bw1Var = this.b;
        boolean z2 = false;
        if (bw1Var.q3 == null && CameraView.isCameraAllowed() && bw1Var.getParentActivity() != null) {
            Activity parentActivity = bw1Var.getParentActivity();
            zv1 zv1Var = bw1Var.Da;
            int i4 = gv5.e;
            r rVar = new r(parentActivity, bw1Var, zv1Var, true);
            bw1Var.q3 = rVar;
            rVar.setAnimationCallback(new hm1(bw1Var, (byte) 7));
            bw1Var.q3.setTrimCallback(new hm1(bw1Var, (byte) 8));
            bw1Var.q3.setRecordingUiFrameCallback(new ng9(bw1Var, (byte) 18));
            bw1Var.q3.setClipToPadding(false);
            r rVar2 = bw1Var.q3;
            jm0 jm0Var = bw1Var.L;
            lr1 lr1Var = bw1Var.x;
            View view = rVar2.G;
            hm0 c = jm0Var.c(view, lr1Var, false);
            c.r(pl.M(6.0f));
            c.s(pl.M(21.0f));
            view.setBackground(c);
            int indexOfChild = bw1Var.m1.indexOfChild(bw1Var.U);
            if (indexOfChild < 0) {
                indexOfChild = bw1Var.m1.getChildCount();
            }
            bw1Var.m1.addView(bw1Var.q3, Math.min(indexOfChild + 1, bw1Var.m1.getChildCount()), j0f.e(-1, -1, 51));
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
    public final boolean G0() {
        xv9 xv9Var;
        r rVar = this.b.q3;
        if (rVar != null && (xv9Var = rVar.S) != null) {
            int i = xv9Var.a;
            if (i == 4 || i == 5 || i == 6) {
                return true;
            }
            return false;
        }
        return false;
    }

    @Override
    public final void I() {
        jmb jmbVar = this.b.s1;
        if (jmbVar != null) {
            jmbVar.f();
        }
    }

    @Override
    public final void I0(CharSequence charSequence, boolean z, boolean z2) {
        boolean z3;
        CharSequence charSequence2;
        long j;
        ok5 ok5Var;
        TLRPC.ChatFull chatFull;
        MediaController z4 = MediaController.z();
        boolean isEmpty = TextUtils.isEmpty(charSequence);
        boolean z5 = false;
        bw1 bw1Var = this.b;
        if (isEmpty && !bw1Var.a0.S0()) {
            z3 = false;
        } else {
            z3 = true;
        }
        z4.N = z3;
        fs1 fs1Var = bw1Var.X1;
        if (fs1Var != null && fs1Var.getAdapter() != null) {
            charSequence2 = charSequence;
            bw1Var.X1.getAdapter().U(charSequence2, bw1Var.a0.getCursorPosition(), bw1Var.M6, false, false);
        } else {
            charSequence2 = charSequence;
        }
        yv4 yv4Var = bw1Var.b6;
        if (yv4Var != null) {
            pl.r(yv4Var);
            bw1Var.b6 = null;
        }
        TLRPC.Chat chat = bw1Var.e;
        if (chat == null || ne2.m(chat)) {
            ns1 ns1Var = bw1Var.a0;
            if (ns1Var.N3 && (!ns1Var.S0() || !bw1Var.a0.P2)) {
                if (z) {
                    bw1Var.ub(charSequence2, true);
                } else {
                    bw1Var.Y4(charSequence2);
                    yv4 yv4Var2 = new yv4(this, charSequence2, false, (byte) 4);
                    bw1Var.b6 = yv4Var2;
                    if (pl.S == null) {
                        j = 3000;
                    } else {
                        j = 1000;
                    }
                    pl.f3(yv4Var2, j);
                }
            }
        }
        ys1 ys1Var = bw1Var.Wa;
        if (ys1Var != null) {
            ArrayList arrayList = ys1Var.G;
            for (int i = 0; i < arrayList.size(); i++) {
                ((xx3) arrayList.get(i)).n = true;
            }
        }
        jb9 jb9Var = jb9.B;
        if (jb9Var != null) {
            jb9Var.l = true;
        }
        jb9 jb9Var2 = jb9.C;
        if (jb9Var2 != null) {
            jb9Var2.l = true;
        }
        if (!z2) {
            ok5 ok5Var2 = bw1Var.v2;
            if ((ok5Var2 != null && ok5Var2.W) || ((ok5Var = bw1Var.x2) != null && ok5Var.W)) {
                if (ok5Var2 != null) {
                    ok5Var2.f(true);
                }
                ok5 ok5Var3 = bw1Var.x2;
                if (ok5Var3 != null) {
                    ok5Var3.f(true);
                    return;
                }
                return;
            }
            hn1 hn1Var = bw1Var.nb;
            if (bjc.D(bw1Var.f) || ((chatFull = bw1Var.s8) != null && chatFull.slowmode_next_send_date > 0 && bw1Var.g4 == 0)) {
                z5 = true;
            }
            if (!bw1Var.y2 && !bw1Var.w2 && !z5 && tla.K < 3 && !bw1Var.a0.S0()) {
                pl.r(hn1Var);
                pl.f3(hn1Var, 4000L);
            }
        }
    }

    @Override
    public final void I1() {
        bw1 bw1Var = this.b;
        ok5 ok5Var = bw1Var.v2;
        if (ok5Var != null) {
            ok5Var.f(true);
        }
        ok5 ok5Var2 = bw1Var.x2;
        if (ok5Var2 != null) {
            ok5Var2.f(true);
        }
    }

    @Override
    public final qv1 J() {
        return this.b.D5;
    }

    @Override
    public final void L() {
        a aVar;
        bw1 bw1Var = this.b;
        aVar = ((e) bw1Var).actionBar;
        if (!aVar.o0 && !bw1Var.f8() && TextUtils.isEmpty(bw1Var.a0.getSlowModeTimer())) {
            s7 s7Var = bw1Var.j0;
            if (s7Var != null) {
                s7Var.setVisibility(8);
            }
            q6 q6Var = bw1Var.g0;
            if (q6Var != null) {
                q6Var.e(0);
            }
            ps2 ps2Var = bw1Var.f0;
            if (ps2Var != null) {
                ps2Var.b(true);
            }
        }
    }

    @Override
    public final void M0() {
        r rVar = this.b.q3;
        if (rVar != null) {
            rVar.y();
        }
    }

    @Override
    public final void P1() {
        a aVar;
        bw1 bw1Var = this.b;
        aVar = ((e) bw1Var).actionBar;
        if (!aVar.o0) {
            s7 s7Var = bw1Var.j0;
            if (s7Var != null) {
                s7Var.setVisibility(0);
            }
            q6 q6Var = bw1Var.g0;
            if (q6Var != null) {
                q6Var.e(8);
            }
            ps2 ps2Var = bw1Var.f0;
            if (ps2Var != null) {
                ps2Var.b(false);
            }
        }
    }

    @Override
    public final void R1() {
        bw1 bw1Var = this.b;
        e51 e51Var = bw1Var.Y1;
        if (e51Var != null) {
            e51Var.U0(0, null);
        }
        bw1Var.ma();
    }

    @Override
    public final boolean S0() {
        bw1 bw1Var = this.b;
        TLRPC.User user = bw1Var.f;
        if (user != null && !bjc.D(user) && !bw1Var.f.bot && bw1Var.h == null && bw1Var.g4 == 0) {
            return true;
        }
        return false;
    }

    @Override
    public final void V0() {
        int i;
        bw1 bw1Var = this.b;
        Activity parentActivity = bw1Var.getParentActivity();
        i = ((e) bw1Var).currentAccount;
        long j = bw1Var.l6;
        qb7 qb7Var = bw1Var.y5;
        if (qb7Var == null) {
            qb7Var = qb7.a();
        }
        new pb7(parentActivity, i, j, qb7Var, bw1Var, bw1Var.getResourceProvider(), 0, new im1(bw1Var, (byte) 9)).show();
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
        dn0 dn0Var = bw1Var.Cd;
        if (z3 && !z) {
            z2 = true;
        } else {
            z2 = false;
        }
        dn0Var.a(z2, true);
        if (z3) {
            Activity parentActivity = bw1Var.getParentActivity();
            i2 = ((e) bw1Var).classGuid;
            pl.i3(parentActivity, i2);
            u31 u31Var = u31.x;
            if (u31Var != null && u31Var.m) {
                u31Var.b();
            }
        } else {
            Activity parentActivity2 = bw1Var.getParentActivity();
            i = ((e) bw1Var).classGuid;
            pl.X2(parentActivity2, i);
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
        jmb jmbVar = bw1Var.s1;
        if (jmbVar != null) {
            jmbVar.setVisibility(0);
            ViewPropertyAnimator animate2 = bw1Var.s1.animate();
            if (!z3 && !bw1Var.isInPreviewMode()) {
                f2 = 1.0f;
            }
            animate2.alpha(f2).setInterpolator(j63.f).withEndAction(new mic((byte) 9, this, z3)).start();
        }
    }

    @Override
    public final void a1(View view, CharSequence charSequence, boolean z) {
        bw1 bw1Var = this.b;
        bw1Var.vc(view, charSequence, z);
        s7 s7Var = bw1Var.j0;
        if (s7Var != null && s7Var.getVisibility() != 0) {
            bw1Var.j0.setVisibility(0);
            q6 q6Var = bw1Var.g0;
            if (q6Var != null) {
                q6Var.e(8);
            }
            ps2 ps2Var = bw1Var.f0;
            if (ps2Var != null) {
                ps2Var.b(false);
            }
        }
    }

    @Override
    public final boolean b0() {
        int i;
        bw1 bw1Var = this.b;
        if ((!bw1Var.getMessagesController().v2(bw1Var.a()) || bw1Var.x4) && (i = bw1Var.g4) != 9 && bw1Var.h4 > 0) {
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
    public final void c() {
        this.b.ed();
    }

    @Override
    public final void c1(CharSequence charSequence) {
        this.b.ub(charSequence, true);
    }

    @Override
    public final boolean d1() {
        g97 g97Var;
        i97 i97Var = this.b.x5;
        if (i97Var != null && (g97Var = i97Var.b) != null && !g97Var.e.isEmpty()) {
            return true;
        }
        return false;
    }

    @Override
    public final void e() {
        jmb jmbVar = this.b.s1;
        if (jmbVar != null) {
            jmbVar.f();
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
        uq0 b = uq0.b(i);
        long j3 = bw1Var.l6;
        long c = (int) bw1Var.c();
        qt9 qt9Var = b.a;
        LongSparseArray p = qt9Var.p(j3, c);
        if (p != null && p.size() > 0) {
            int size = p.size();
            pq0 pq0Var = null;
            int i2 = 0;
            long j4 = 0;
            while (true) {
                if (i2 < size) {
                    j4 = p.keyAt(i2);
                    pq0Var = (pq0) p.valueAt(i2);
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
                b.b.C(j3, c, j5, new Object());
                if (pq0Var2.d) {
                    pq0Var2.e = true;
                    j2 = j5;
                } else {
                    qt9Var.E(j3, c, j5);
                    j2 = j5;
                    rt7 notificationCenter = b.getNotificationCenter();
                    qq0 qq0Var = new qq0(j3, pq0Var2.b, c);
                    c = c;
                    notificationCenter.k(rt7.Q5, qq0Var);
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
        bw1Var.o5(true);
    }

    @Override
    public final void f0() {
        this.b.za(0, false);
    }

    @Override
    public final void h1() {
        int i;
        int i2;
        bw1 bw1Var = this.b;
        if (!bw1Var.a8() && (i = bw1Var.g4) != 6 && i != 8) {
            kh7 messagesController = bw1Var.getMessagesController();
            long j = bw1Var.l6;
            long j2 = bw1Var.s4;
            i2 = ((e) bw1Var).classGuid;
            messagesController.Q4(0, i2, j, j2, null);
        }
    }

    @Override
    public final boolean i() {
        return this.b.V4();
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
            pl.f3(new bp1(this, (byte) 9), 30L);
        }
        if (bw1Var.a0.T0()) {
            bw1Var.a0.O1();
            z = true;
        } else {
            z = false;
        }
        bw1Var.a0.F1(true, true, z);
        if (bw1Var.G5 != 0) {
            bw1Var.getConnectionsManager().cancelRequest(bw1Var.G5, true);
            bw1Var.G5 = 0;
        }
        bw1Var.hd(0, true);
        bw1Var.Pc(false);
        bw1Var.Hd(false);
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
        bw1Var.wd(false, false);
        bw1Var.m1.invalidate();
        u31 u31Var = u31.x;
        if (u31Var != null && bw1Var.bd != null) {
            u31Var.l();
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
            pl.i3(parentActivity, i2);
            bw1Var.fragmentView.requestLayout();
            return;
        }
        Activity parentActivity2 = bw1Var.getParentActivity();
        i = ((e) bw1Var).classGuid;
        pl.X2(parentActivity2, i);
    }

    @Override
    public final void p0() {
        bw1 bw1Var = this.b;
        kea sendMessagesHelper = bw1Var.getSendMessagesHelper();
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
    public final void v() {
        jmb jmbVar = this.b.s1;
        if (jmbVar != null) {
            jmbVar.e();
        }
    }

    @Override
    public final void w(CharSequence charSequence, boolean z, int i, int i2, long j) {
        l24 l24Var;
        e97 e97Var;
        int i3;
        long c2;
        i97 i97Var;
        g97 g97Var;
        boolean z2;
        TLRPC.Message message;
        g97 g97Var2;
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
            i97 i97Var2 = bw1Var.x5;
            if (i97Var2 != null && (g97Var2 = i97Var2.b) != null && !g97Var2.e.isEmpty()) {
                bw1Var.h4 = bw1Var.x5.b.e.size() + bw1Var.h4;
            }
            bw1Var.nd(false);
        }
        if (!TextUtils.isEmpty(charSequence) && (i97Var = bw1Var.x5) != null && (g97Var = i97Var.b) != null && !g97Var.e.isEmpty() && bw1Var.x5.d == null && j <= 0) {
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
                e97 e97Var2 = (e97) arrayList2.get(i5);
                if (e97Var2 != null && (message = e97Var2.k) != null && !e97.w5(message.peer_id, y1)) {
                    z2 = false;
                    break;
                }
                i5++;
            }
            if (z2) {
                u31 I = c41.b0(bw1Var).I(2131624048, ag6.M0(2131743900, null), ag6.M0(2131743899, null));
                x89 x89Var = ((r31) I.e).a;
                x89Var.setScaleX(1.8f);
                x89Var.setScaleY(1.8f);
                I.k(true);
            }
        }
        if (ne2.c0(bw1Var.e) && !bw1Var.x4 && (e97Var = bw1Var.F5) != null) {
            TLRPC.TL_forumTopic tL_forumTopic = e97Var.j1;
            if (tL_forumTopic == null) {
                i3 = ((e) bw1Var).currentAccount;
                c2 = e97.c2(i3, bw1Var.F5.k, true, false);
            } else {
                c2 = tL_forumTopic.id;
            }
            long j2 = c2;
            if (j2 != 0) {
                bw1Var.getMediaDataController().F(bw1Var.l6, j2, false);
            }
        }
        bw1Var.bc(false, null, null, null, null, z, i, null, false, j, null, true);
        ns1 ns1Var = bw1Var.a0;
        if (ns1Var != null && ns1Var.getEmojiView() != null && (l24Var = bw1Var.a0.getEmojiView().U0) != null) {
            if (l24Var.e) {
                kh7.s1(l24Var.a).Q4(2, 0, l24Var.b, l24Var.c, null);
            }
            l24Var.f = -1L;
        }
        if (!bw1Var.getMessagesController().N3() && bw1Var.getMessagesController().J3 <= 0 && bw1Var.getMessagesController().d4 < 2 && !bw1Var.getUserConfig().p() && !TextUtils.isEmpty(charSequence) && arrayList != null) {
            for (int i6 = 1; i6 < Math.min(5, arrayList.size()); i6++) {
                e97 e97Var3 = (e97) arrayList.get(i6);
                if (e97Var3 != null && !e97Var3.P3() && ((e97.R4(e97Var3.k) || e97Var3.h4()) && e97Var3.k.media_unread)) {
                    gac.z(e97Var3, true);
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
    public final void y1() {
        jmb jmbVar = this.b.s1;
        if (jmbVar != null) {
            jmbVar.e();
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
