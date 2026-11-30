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
public final class nt1 implements az1 {
    public int a;
    public final cv1 b;

    public nt1(cv1 cv1Var) {
        this.b = cv1Var;
    }

    @Override
    public final void B(float f, int i) {
        r rVar = this.b.q3;
        if (rVar != null) {
            rVar.h(f, i);
        }
    }

    @Override
    public final void B1() {
        xib xibVar = this.b.s1;
        if (xibVar != null) {
            xibVar.e();
        }
    }

    @Override
    public final void C() {
        boolean z;
        cv1 cv1Var = this.b;
        pr1 pr1Var = cv1Var.a0;
        boolean z2 = pr1Var.o4;
        py1 py1Var = pr1Var.V0;
        boolean z3 = false;
        if (py1Var != null && py1Var.getCurrentPage() == 0) {
            z = true;
        } else {
            z = false;
        }
        fm0 fm0Var = cv1Var.xd;
        if (z2 && !z) {
            z3 = true;
        }
        fm0Var.a(z3, true);
    }

    @Override
    public final void C1(int i) {
        int i2;
        int currentActionBarHeight = a.getCurrentActionBarHeight() + hl.M(72.0f);
        cv1 cv1Var = this.b;
        if (i < currentActionBarHeight) {
            cv1Var.r5 = false;
            if (cv1Var.s1.getVisibility() == 0) {
                cv1Var.s1.setVisibility(4);
            }
        } else {
            cv1Var.r5 = true;
            if (cv1Var.s1.getVisibility() == 4 && !cv1Var.isInPreviewMode()) {
                cv1Var.s1.setVisibility(0);
            }
        }
        cv1Var.s5 = !cv1Var.a0.U0();
        if (cv1Var.a0.U0()) {
            i2 = 65536;
        } else {
            i2 = 0;
        }
        int i3 = i + i2;
        if (this.a != i3) {
            cv1Var.d0 = 0;
        }
        this.a = i3;
    }

    @Override
    public final void D(boolean z) {
        this.b.yc(false, z);
    }

    @Override
    public final void D1() {
        int indexOfChild;
        int i;
        cv1 cv1Var = this.b;
        if (cv1Var.getParentActivity() != null) {
            if ((cv1Var.e != null || cv1Var.t8 != null) && cv1Var.fragmentView != null) {
                ni5 ni5Var = cv1Var.u2;
                if ((ni5Var == null || !ni5Var.W) && (indexOfChild = cv1Var.m1.indexOfChild(cv1Var.U)) != -1) {
                    try {
                        cv1Var.fragmentView.performHapticFeedback(3, 2);
                    } catch (Exception e) {
                        ed4.g(e, true);
                    }
                    ni5 ni5Var2 = cv1Var.u2;
                    if (ni5Var2 == null) {
                        ni5Var2 = cv1Var.w4(310.0f, 3, indexOfChild + 1, false);
                        cv1Var.u2 = ni5Var2;
                    }
                    TLRPC.UserFull userFull = cv1Var.t8;
                    if (userFull != null && userFull.voice_messages_forbidden) {
                        if (cv1Var.a0.d1) {
                            i = 2131743241;
                        } else {
                            i = 2131743164;
                        }
                        ni5Var2.u(hl.T2(xd6.a0(null, null, i, cv1Var.f.first_name)));
                    } else if (!gd2.v(cv1Var.e) && !gd2.s(cv1Var.e)) {
                        if (!cv1Var.U4()) {
                            boolean z = cv1Var.a0.d1;
                            ni5 ni5Var3 = cv1Var.u2;
                            TLRPC.Chat chat = cv1Var.e;
                            if (z) {
                                ni5Var3.u(gd2.L(21, chat));
                            } else {
                                ni5Var3.u(gd2.L(20, chat));
                            }
                        } else {
                            return;
                        }
                    } else if (gd2.P(20, cv1Var.e)) {
                        cv1Var.u2.u(xd6.M0(2131749300, null));
                    } else if (gd2.P(21, cv1Var.e)) {
                        cv1Var.u2.u(xd6.M0(2131749303, null));
                    } else if (gd2.P(7, cv1Var.e)) {
                        cv1Var.u2.u(xd6.M0(2131749306, null));
                    } else {
                        TLRPC.TL_chatBannedRights tL_chatBannedRights = cv1Var.e.banned_rights;
                        if (tL_chatBannedRights != null) {
                            boolean C1 = hl.C1(tL_chatBannedRights);
                            ni5 ni5Var4 = cv1Var.u2;
                            if (C1) {
                                ni5Var4.u(xd6.M0(2131753940, null));
                            } else {
                                ni5Var4.u(xd6.a0("AttachMediaRestricted", null, 2131753941, xd6.v(cv1Var.e.banned_rights.until_date)));
                            }
                        } else {
                            return;
                        }
                    }
                    View sendButton = cv1Var.a0.getSendButton();
                    View audioVideoButtonContainer = cv1Var.a0.getAudioVideoButtonContainer();
                    if (sendButton.getAlpha() < audioVideoButtonContainer.getAlpha()) {
                        sendButton = audioVideoButtonContainer;
                    }
                    cv1Var.u2.y(sendButton, true);
                }
            }
        }
    }

    @Override
    public final int E0() {
        return this.b.m1.getHeight();
    }

    @Override
    public final void E1(boolean z) {
        cv1 cv1Var = this.b;
        View view = cv1Var.L2;
        if (view != null) {
            view.setVisibility(8);
        }
        cv1Var.t5 = !z;
    }

    @Override
    public final TL_stories.StoryItem F0() {
        return null;
    }

    @Override
    public final boolean H0(long j) {
        return false;
    }

    @Override
    public final void H1(int i, int i2, int i3, long j, long j2, boolean z) {
        cv1 cv1Var = this.b;
        boolean z2 = false;
        if (cv1Var.q3 == null && CameraView.isCameraAllowed() && cv1Var.getParentActivity() != null) {
            Activity parentActivity = cv1Var.getParentActivity();
            av1 av1Var = cv1Var.Da;
            int i4 = ft5.e;
            r rVar = new r(parentActivity, cv1Var, av1Var, true);
            cv1Var.q3 = rVar;
            rVar.setAnimationCallback(new gl1(cv1Var, (byte) 7));
            cv1Var.q3.setTrimCallback(new gl1(cv1Var, (byte) 8));
            cv1Var.q3.setRecordingUiFrameCallback(new al6(cv1Var, (byte) 16));
            cv1Var.q3.setClipToPadding(false);
            r rVar2 = cv1Var.q3;
            ll0 ll0Var = cv1Var.L;
            mq1 mq1Var = cv1Var.x;
            View view = rVar2.G;
            jl0 c = ll0Var.c(view, mq1Var, false);
            c.r(hl.M(6.0f));
            c.s(hl.M(21.0f));
            view.setBackground(c);
            int indexOfChild = cv1Var.m1.indexOfChild(cv1Var.U);
            if (indexOfChild < 0) {
                indexOfChild = cv1Var.m1.getChildCount();
            }
            cv1Var.m1.addView(cv1Var.q3, Math.min(indexOfChild + 1, cv1Var.m1.getChildCount()), rwe.e(-1, -1, 51));
        }
        r rVar3 = cv1Var.q3;
        if (rVar3 != null) {
            if (i == 0) {
                rVar3.v();
                cv1Var.A0.F0();
                cv1Var.D0.O();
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
    public final void J() {
        xib xibVar = this.b.s1;
        if (xibVar != null) {
            xibVar.f();
        }
    }

    @Override
    public final boolean L0() {
        zs9 zs9Var;
        r rVar = this.b.q3;
        if (rVar != null && (zs9Var = rVar.S) != null) {
            int i = zs9Var.a;
            if (i == 4 || i == 5 || i == 6) {
                return true;
            }
            return false;
        }
        return false;
    }

    @Override
    public final void O1() {
        cv1 cv1Var = this.b;
        ni5 ni5Var = cv1Var.v2;
        if (ni5Var != null) {
            ni5Var.f(true);
        }
        ni5 ni5Var2 = cv1Var.x2;
        if (ni5Var2 != null) {
            ni5Var2.f(true);
        }
    }

    @Override
    public final void P1() {
        a aVar;
        cv1 cv1Var = this.b;
        aVar = ((e) cv1Var).actionBar;
        if (!aVar.o0) {
            r7 r7Var = cv1Var.j0;
            if (r7Var != null) {
                r7Var.setVisibility(0);
            }
            q6 q6Var = cv1Var.g0;
            if (q6Var != null) {
                q6Var.e(8);
            }
            ir2 ir2Var = cv1Var.f0;
            if (ir2Var != null) {
                ir2Var.b(false);
            }
        }
    }

    @Override
    public final ru1 R() {
        return this.b.D5;
    }

    @Override
    public final void R0(CharSequence charSequence, boolean z, boolean z2) {
        boolean z3;
        CharSequence charSequence2;
        long j;
        ni5 ni5Var;
        TLRPC.ChatFull chatFull;
        MediaController z4 = MediaController.z();
        boolean isEmpty = TextUtils.isEmpty(charSequence);
        boolean z5 = false;
        cv1 cv1Var = this.b;
        if (isEmpty && !cv1Var.a0.T0()) {
            z3 = false;
        } else {
            z3 = true;
        }
        z4.N = z3;
        hr1 hr1Var = cv1Var.X1;
        if (hr1Var != null && hr1Var.getAdapter() != null) {
            charSequence2 = charSequence;
            cv1Var.X1.getAdapter().U(charSequence2, cv1Var.a0.getCursorPosition(), cv1Var.M6, false, false);
        } else {
            charSequence2 = charSequence;
        }
        zt4 zt4Var = cv1Var.b6;
        if (zt4Var != null) {
            hl.r(zt4Var);
            cv1Var.b6 = null;
        }
        TLRPC.Chat chat = cv1Var.e;
        if (chat == null || gd2.m(chat)) {
            pr1 pr1Var = cv1Var.a0;
            if (pr1Var.N3 && (!pr1Var.T0() || !cv1Var.a0.P2)) {
                if (z) {
                    cv1Var.tb(charSequence2, true);
                } else {
                    cv1Var.X4(charSequence2);
                    zt4 zt4Var2 = new zt4(this, charSequence2, false, (byte) 4);
                    cv1Var.b6 = zt4Var2;
                    if (hl.S == null) {
                        j = 3000;
                    } else {
                        j = 1000;
                    }
                    hl.e3(zt4Var2, j);
                }
            }
        }
        as1 as1Var = cv1Var.Wa;
        if (as1Var != null) {
            ArrayList arrayList = as1Var.G;
            for (int i = 0; i < arrayList.size(); i++) {
                ((ew3) arrayList.get(i)).n = true;
            }
        }
        g89 g89Var = g89.B;
        if (g89Var != null) {
            g89Var.l = true;
        }
        g89 g89Var2 = g89.C;
        if (g89Var2 != null) {
            g89Var2.l = true;
        }
        if (!z2) {
            ni5 ni5Var2 = cv1Var.v2;
            if ((ni5Var2 != null && ni5Var2.W) || ((ni5Var = cv1Var.x2) != null && ni5Var.W)) {
                if (ni5Var2 != null) {
                    ni5Var2.f(true);
                }
                ni5 ni5Var3 = cv1Var.x2;
                if (ni5Var3 != null) {
                    ni5Var3.f(true);
                    return;
                }
                return;
            }
            jm1 jm1Var = cv1Var.nb;
            if (jfc.D(cv1Var.f) || ((chatFull = cv1Var.s8) != null && chatFull.slowmode_next_send_date > 0 && cv1Var.g4 == 0)) {
                z5 = true;
            }
            if (!cv1Var.y2 && !cv1Var.w2 && !z5 && qia.L < 3 && !cv1Var.a0.T0()) {
                hl.r(jm1Var);
                hl.e3(jm1Var, 4000L);
            }
        }
    }

    @Override
    public final void S0() {
        r rVar = this.b.q3;
        if (rVar != null) {
            rVar.y();
        }
    }

    @Override
    public final void S1() {
        cv1 cv1Var = this.b;
        g41 g41Var = cv1Var.Y1;
        if (g41Var != null) {
            g41Var.s1(0, null);
        }
        cv1Var.la();
    }

    @Override
    public final boolean T0() {
        cv1 cv1Var = this.b;
        TLRPC.User user = cv1Var.f;
        if (user != null && !jfc.D(user) && !cv1Var.f.bot && cv1Var.h == null && cv1Var.g4 == 0) {
            return true;
        }
        return false;
    }

    @Override
    public final void V() {
        a aVar;
        cv1 cv1Var = this.b;
        aVar = ((e) cv1Var).actionBar;
        if (!aVar.o0 && !cv1Var.e8() && TextUtils.isEmpty(cv1Var.a0.getSlowModeTimer())) {
            r7 r7Var = cv1Var.j0;
            if (r7Var != null) {
                r7Var.setVisibility(8);
            }
            q6 q6Var = cv1Var.g0;
            if (q6Var != null) {
                q6Var.e(0);
            }
            ir2 ir2Var = cv1Var.f0;
            if (ir2Var != null) {
                ir2Var.b(true);
            }
        }
    }

    @Override
    public final void W0() {
        int i;
        cv1 cv1Var = this.b;
        Activity parentActivity = cv1Var.getParentActivity();
        i = ((e) cv1Var).currentAccount;
        long j = cv1Var.l6;
        k97 k97Var = cv1Var.y5;
        if (k97Var == null) {
            k97Var = k97.a();
        }
        new j97(parentActivity, i, j, k97Var, cv1Var, cv1Var.getResourceProvider(), 0, new il1(cv1Var, (byte) 9)).show();
    }

    @Override
    public final void X0() {
        this.b.R4();
    }

    @Override
    public final void Z0() {
        boolean z;
        boolean z2;
        int i;
        float f;
        int i2;
        cv1 cv1Var = this.b;
        cv1Var.h5();
        pr1 pr1Var = cv1Var.a0;
        boolean z3 = pr1Var.o4;
        py1 py1Var = pr1Var.V0;
        if (py1Var != null && py1Var.getCurrentPage() == 0) {
            z = true;
        } else {
            z = false;
        }
        fm0 fm0Var = cv1Var.xd;
        if (z3 && !z) {
            z2 = true;
        } else {
            z2 = false;
        }
        fm0Var.a(z2, true);
        if (z3) {
            Activity parentActivity = cv1Var.getParentActivity();
            i2 = ((e) cv1Var).classGuid;
            hl.h3(parentActivity, i2);
            w21 w21Var = w21.x;
            if (w21Var != null && w21Var.m) {
                w21Var.b();
            }
        } else {
            Activity parentActivity2 = cv1Var.getParentActivity();
            i = ((e) cv1Var).classGuid;
            hl.W2(parentActivity2, i);
        }
        hr1 hr1Var = cv1Var.X1;
        float f2 = 0.0f;
        if (hr1Var != null) {
            ViewPropertyAnimator animate = hr1Var.animate();
            if (!z3 && !cv1Var.isInPreviewMode()) {
                f = 1.0f;
            } else {
                f = 0.0f;
            }
            animate.alpha(f).setInterpolator(v43.f).start();
        }
        xib xibVar = cv1Var.s1;
        if (xibVar != null) {
            xibVar.setVisibility(0);
            ViewPropertyAnimator animate2 = cv1Var.s1.animate();
            if (!z3 && !cv1Var.isInPreviewMode()) {
                f2 = 1.0f;
            }
            animate2.alpha(f2).setInterpolator(v43.f).withEndAction(new vec((byte) 9, this, z3)).start();
        }
    }

    @Override
    public final void a() {
        this.b.cd();
    }

    @Override
    public final void b1(View view, CharSequence charSequence, boolean z) {
        cv1 cv1Var = this.b;
        cv1Var.uc(view, charSequence, z);
        r7 r7Var = cv1Var.j0;
        if (r7Var != null && r7Var.getVisibility() != 0) {
            cv1Var.j0.setVisibility(0);
            q6 q6Var = cv1Var.g0;
            if (q6Var != null) {
                q6Var.e(8);
            }
            ir2 ir2Var = cv1Var.f0;
            if (ir2Var != null) {
                ir2Var.b(false);
            }
        }
    }

    @Override
    public final void d1(CharSequence charSequence) {
        this.b.tb(charSequence, true);
    }

    @Override
    public final void e() {
        xib xibVar = this.b.s1;
        if (xibVar != null) {
            xibVar.f();
        }
    }

    @Override
    public final boolean e0() {
        int i;
        cv1 cv1Var = this.b;
        if ((!cv1Var.getMessagesController().v2(cv1Var.a()) || cv1Var.x4) && (i = cv1Var.g4) != 9 && cv1Var.h4 > 0) {
            if (i != 0) {
                if (i == 3 && cv1Var.d7() == cv1Var.getUserConfig().e()) {
                    return true;
                }
                return false;
            }
            return true;
        }
        return false;
    }

    @Override
    public final boolean e1() {
        c77 c77Var;
        e77 e77Var = this.b.x5;
        if (e77Var != null && (c77Var = e77Var.b) != null && !c77Var.e.isEmpty()) {
            return true;
        }
        return false;
    }

    @Override
    public final void f0() {
        cv1 cv1Var = this.b;
        cv1Var.N9 = true;
        lt1 lt1Var = cv1Var.D0;
        if (lt1Var != null) {
            lt1Var.F(true);
        }
    }

    @Override
    public final boolean g() {
        return this.b.U4();
    }

    @Override
    public final void g1() {
        int i;
        long j;
        long j2;
        cv1 cv1Var = this.b;
        i = ((e) cv1Var).currentAccount;
        wp0 b = wp0.b(i);
        long j3 = cv1Var.l6;
        long c = (int) cv1Var.c();
        rq9 rq9Var = b.a;
        LongSparseArray C0 = rq9Var.C0(j3, c);
        if (C0 != null && C0.size() > 0) {
            int size = C0.size();
            rp0 rp0Var = null;
            int i2 = 0;
            long j4 = 0;
            while (true) {
                if (i2 < size) {
                    j4 = C0.keyAt(i2);
                    rp0Var = (rp0) C0.valueAt(i2);
                    j = 0;
                    if (!rp0Var.e) {
                        break;
                    }
                    i2++;
                } else {
                    j = 0;
                    break;
                }
            }
            rp0 rp0Var2 = rp0Var;
            long j5 = j4;
            if (rp0Var2 != null && !rp0Var2.e) {
                Runnable runnable = rp0Var2.f;
                if (runnable != null) {
                    hl.r(runnable);
                }
                b.b.J0(j3, c, j5, new Object());
                if (rp0Var2.d) {
                    rp0Var2.e = true;
                    j2 = j5;
                } else {
                    rq9Var.K0(j3, c, j5);
                    j2 = j5;
                    lq7 notificationCenter = b.getNotificationCenter();
                    sp0 sp0Var = new sp0(j3, rp0Var2.b, c);
                    c = c;
                    notificationCenter.k(lq7.O5, sp0Var);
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
                b.getConnectionsManager().sendRequestTyped(tL_messages_setTyping, new pp0((byte) 0));
            }
        }
        cv1Var.n5(true);
    }

    @Override
    public final void i0() {
        this.b.ya(0, false);
    }

    @Override
    public final int j() {
        return this.b.m1.Q();
    }

    @Override
    public final TLRPC.Peer l() {
        return null;
    }

    @Override
    public final void m0() {
        cv1 cv1Var = this.b;
        kba sendMessagesHelper = cv1Var.getSendMessagesHelper();
        long j = cv1Var.l6;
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
            cv1Var.I(i4, 0, 0, 0, true, true);
        }
    }

    @Override
    public final void n() {
        boolean z;
        cv1 cv1Var = this.b;
        if (cv1Var.B0 != null) {
            cv1Var.d0 = cv1Var.a0.getBackgroundTop();
        }
        hr1 hr1Var = cv1Var.X1;
        if (hr1Var != null) {
            hr1Var.getAdapter().g0 = true;
        }
        if (cv1Var.H5 != null) {
            hl.e3(new io1(this, (byte) 7), 30L);
        }
        if (cv1Var.a0.U0()) {
            cv1Var.a0.P1();
            z = true;
        } else {
            z = false;
        }
        cv1Var.a0.G1(true, true, z);
        if (cv1Var.G5 != 0) {
            cv1Var.getConnectionsManager().cancelRequest(cv1Var.G5, true);
            cv1Var.G5 = 0;
        }
        cv1Var.fd(0, true);
        cv1Var.Oc(false);
        cv1Var.Fd(false);
    }

    @Override
    public final void o(float f) {
        int i = (f > 0.0f ? 1 : (f == 0.0f ? 0 : -1));
        cv1 cv1Var = this.b;
        if (i != 0) {
            cv1Var.R4 = true;
        }
        cv1Var.M7();
        cv1Var.O7();
        cv1Var.ud(false, false);
        cv1Var.m1.invalidate();
        w21 w21Var = w21.x;
        if (w21Var != null && cv1Var.Wc != null) {
            w21Var.l();
        }
    }

    @Override
    public final void o1() {
        int i;
        int i2;
        cv1 cv1Var = this.b;
        if (!cv1Var.Z7() && (i = cv1Var.g4) != 6 && i != 8) {
            ef7 messagesController = cv1Var.getMessagesController();
            long j = cv1Var.l6;
            long j2 = cv1Var.s4;
            i2 = ((e) cv1Var).classGuid;
            messagesController.P4(0, i2, j, j2, null);
        }
    }

    @Override
    public final void p(boolean z) {
        int i;
        int i2;
        cv1 cv1Var = this.b;
        if (z) {
            Activity parentActivity = cv1Var.getParentActivity();
            i2 = ((e) cv1Var).classGuid;
            hl.h3(parentActivity, i2);
            cv1Var.fragmentView.requestLayout();
            return;
        }
        Activity parentActivity2 = cv1Var.getParentActivity();
        i = ((e) cv1Var).classGuid;
        hl.W2(parentActivity2, i);
    }

    @Override
    public final void s() {
        this.b.yc(true, false);
    }

    @Override
    public final void w() {
        xib xibVar = this.b.s1;
        if (xibVar != null) {
            xibVar.e();
        }
    }

    @Override
    public final void x(CharSequence charSequence, boolean z, int i, int i2, long j) {
        t04 t04Var;
        a77 a77Var;
        int i3;
        long b2;
        e77 e77Var;
        c77 c77Var;
        boolean z2;
        TLRPC.Message message;
        c77 c77Var2;
        cv1 cv1Var = this.b;
        ArrayList arrayList = cv1Var.M6;
        if (cv1Var.B0 != null) {
            cv1Var.d0 = cv1Var.a0.getBackgroundTop();
        }
        hr1 hr1Var = cv1Var.X1;
        if (hr1Var != null && hr1Var.getAdapter() != null) {
            cv1Var.X1.getAdapter().x.a(charSequence);
        }
        if (i != 0) {
            int i4 = cv1Var.h4;
            if (i4 == -1) {
                cv1Var.h4 = 0;
                i4 = 0;
            }
            if (charSequence != null) {
                cv1Var.h4 = i4 + 1;
            }
            e77 e77Var2 = cv1Var.x5;
            if (e77Var2 != null && (c77Var2 = e77Var2.b) != null && !c77Var2.e.isEmpty()) {
                cv1Var.h4 = cv1Var.x5.b.e.size() + cv1Var.h4;
            }
            cv1Var.ld(false);
        }
        if (!TextUtils.isEmpty(charSequence) && (e77Var = cv1Var.x5) != null && (c77Var = e77Var.b) != null && !c77Var.e.isEmpty() && cv1Var.x5.d == null && j <= 0) {
            ArrayList arrayList2 = new ArrayList();
            cv1Var.x5.b.b(arrayList2);
            if (arrayList2.size() > 0) {
                z2 = true;
            } else {
                z2 = false;
            }
            TLRPC.Peer y1 = cv1Var.getMessagesController().y1(cv1Var.l6);
            int i5 = 0;
            while (true) {
                if (i5 >= arrayList2.size()) {
                    break;
                }
                a77 a77Var2 = (a77) arrayList2.get(i5);
                if (a77Var2 != null && (message = a77Var2.k) != null && !a77.u5(message.peer_id, y1)) {
                    z2 = false;
                    break;
                }
                i5++;
            }
            if (z2) {
                w21 I = e31.b0(cv1Var).I(2131624048, xd6.M0(2131743951, null), xd6.M0(2131743950, null));
                s59 s59Var = ((t21) I.e).a;
                s59Var.setScaleX(1.8f);
                s59Var.setScaleY(1.8f);
                I.k(true);
            }
        }
        if (gd2.c0(cv1Var.e) && !cv1Var.x4 && (a77Var = cv1Var.F5) != null) {
            TLRPC.TL_forumTopic tL_forumTopic = a77Var.j1;
            if (tL_forumTopic == null) {
                i3 = ((e) cv1Var).currentAccount;
                b2 = a77.b2(i3, cv1Var.F5.k, true, false);
            } else {
                b2 = tL_forumTopic.id;
            }
            long j2 = b2;
            if (j2 != 0) {
                cv1Var.getMediaDataController().F(cv1Var.l6, j2, false);
            }
        }
        cv1Var.ac(false, null, null, null, z, i, null, false, j, true);
        pr1 pr1Var = cv1Var.a0;
        if (pr1Var != null && pr1Var.getEmojiView() != null && (t04Var = cv1Var.a0.getEmojiView().U0) != null) {
            if (t04Var.e) {
                ef7.s1(t04Var.a).P4(2, 0, t04Var.b, t04Var.c, null);
            }
            t04Var.f = -1L;
        }
        if (!cv1Var.getMessagesController().M3() && cv1Var.getMessagesController().H3 <= 0 && cv1Var.getMessagesController().b4 < 2 && !cv1Var.getUserConfig().p() && !TextUtils.isEmpty(charSequence) && arrayList != null) {
            for (int i6 = 1; i6 < Math.min(5, arrayList.size()); i6++) {
                a77 a77Var3 = (a77) arrayList.get(i6);
                if (a77Var3 != null && !a77Var3.O3() && ((a77.Q4(a77Var3.k) || a77Var3.g4()) && a77Var3.k.media_unread)) {
                    s6c.z(a77Var3, true);
                }
            }
        }
    }

    @Override
    public final TLRPC.TL_channels_sendAsPeers y() {
        return this.b.Ga;
    }

    @Override
    public final void z0(int i) {
        int i2;
        if (i == 0) {
            i2 = 8;
        } else {
            i2 = 0;
        }
        cv1 cv1Var = this.b;
        if (cv1Var.r3.getVisibility() != i2) {
            cv1Var.r3.setVisibility(i2);
        }
    }
}
