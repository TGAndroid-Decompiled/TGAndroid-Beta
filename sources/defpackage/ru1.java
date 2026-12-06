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
public final class ru1 implements e02 {
    public int a;
    public final gw1 b;

    public ru1(gw1 gw1Var) {
        this.b = gw1Var;
    }

    @Override
    public final void B(boolean z) {
        this.b.Ac(false, z);
    }

    @Override
    public final void C() {
        rmb rmbVar = this.b.s1;
        if (rmbVar != null) {
            rmbVar.f();
        }
    }

    @Override
    public final void C0(int i) {
        int i2;
        if (i == 0) {
            i2 = 8;
        } else {
            i2 = 0;
        }
        gw1 gw1Var = this.b;
        if (gw1Var.r3.getVisibility() != i2) {
            gw1Var.r3.setVisibility(i2);
        }
    }

    @Override
    public final vv1 D() {
        return this.b.D5;
    }

    @Override
    public final void G1() {
        rmb rmbVar = this.b.s1;
        if (rmbVar != null) {
            rmbVar.e();
        }
    }

    @Override
    public final int I0() {
        return this.b.m1.getHeight();
    }

    @Override
    public final TL_stories.StoryItem K0() {
        return null;
    }

    @Override
    public final boolean L0(long j) {
        return false;
    }

    @Override
    public final void N1(int i) {
        int i2;
        int currentActionBarHeight = a.getCurrentActionBarHeight() + ul.M(72.0f);
        gw1 gw1Var = this.b;
        if (i < currentActionBarHeight) {
            gw1Var.r5 = false;
            if (gw1Var.s1.getVisibility() == 0) {
                gw1Var.s1.setVisibility(4);
            }
        } else {
            gw1Var.r5 = true;
            if (gw1Var.s1.getVisibility() == 4 && !gw1Var.isInPreviewMode()) {
                gw1Var.s1.setVisibility(0);
            }
        }
        gw1Var.s5 = !gw1Var.a0.T0();
        if (gw1Var.a0.T0()) {
            i2 = 65536;
        } else {
            i2 = 0;
        }
        int i3 = i + i2;
        if (this.a != i3) {
            gw1Var.d0 = 0;
        }
        this.a = i3;
    }

    @Override
    public final void O1() {
        int indexOfChild;
        int i;
        gw1 gw1Var = this.b;
        if (gw1Var.getParentActivity() != null) {
            if ((gw1Var.e != null || gw1Var.t8 != null) && gw1Var.fragmentView != null) {
                uk5 uk5Var = gw1Var.u2;
                if ((uk5Var == null || !uk5Var.W) && (indexOfChild = gw1Var.m1.indexOfChild(gw1Var.U)) != -1) {
                    try {
                        gw1Var.fragmentView.performHapticFeedback(3, 2);
                    } catch (Exception e) {
                        if4.g(e, true);
                    }
                    uk5 uk5Var2 = gw1Var.u2;
                    if (uk5Var2 == null) {
                        uk5Var2 = gw1Var.x4(310.0f, 3, indexOfChild + 1, false);
                        gw1Var.u2 = uk5Var2;
                    }
                    TLRPC.UserFull userFull = gw1Var.t8;
                    if (userFull != null && userFull.voice_messages_forbidden) {
                        if (gw1Var.a0.d1) {
                            i = 2131743191;
                        } else {
                            i = 2131743114;
                        }
                        uk5Var2.u(ul.U2(fg6.a0(null, null, i, gw1Var.f.first_name)));
                    } else if (!se2.v(gw1Var.e) && !se2.s(gw1Var.e)) {
                        if (!gw1Var.V4()) {
                            boolean z = gw1Var.a0.d1;
                            uk5 uk5Var3 = gw1Var.u2;
                            TLRPC.Chat chat = gw1Var.e;
                            if (z) {
                                uk5Var3.u(se2.L(21, chat));
                            } else {
                                uk5Var3.u(se2.L(20, chat));
                            }
                        } else {
                            return;
                        }
                    } else if (se2.P(20, gw1Var.e)) {
                        gw1Var.u2.u(fg6.M0(2131749301, null));
                    } else if (se2.P(21, gw1Var.e)) {
                        gw1Var.u2.u(fg6.M0(2131749304, null));
                    } else if (se2.P(7, gw1Var.e)) {
                        gw1Var.u2.u(fg6.M0(2131749307, null));
                    } else {
                        TLRPC.TL_chatBannedRights tL_chatBannedRights = gw1Var.e.banned_rights;
                        if (tL_chatBannedRights != null) {
                            boolean D1 = ul.D1(tL_chatBannedRights);
                            uk5 uk5Var4 = gw1Var.u2;
                            if (D1) {
                                uk5Var4.u(fg6.M0(2131753940, null));
                            } else {
                                uk5Var4.u(fg6.a0("AttachMediaRestricted", null, 2131753941, fg6.v(gw1Var.e.banned_rights.until_date)));
                            }
                        } else {
                            return;
                        }
                    }
                    View sendButton = gw1Var.a0.getSendButton();
                    View audioVideoButtonContainer = gw1Var.a0.getAudioVideoButtonContainer();
                    if (sendButton.getAlpha() < audioVideoButtonContainer.getAlpha()) {
                        sendButton = audioVideoButtonContainer;
                    }
                    gw1Var.u2.y(sendButton, true);
                }
            }
        }
    }

    @Override
    public final void P1(boolean z) {
        gw1 gw1Var = this.b;
        View view = gw1Var.L2;
        if (view != null) {
            view.setVisibility(8);
        }
        gw1Var.t5 = !z;
    }

    @Override
    public final void Q() {
        a aVar;
        gw1 gw1Var = this.b;
        aVar = ((e) gw1Var).actionBar;
        if (!aVar.o0 && !gw1Var.f8() && TextUtils.isEmpty(gw1Var.a0.getSlowModeTimer())) {
            t7 t7Var = gw1Var.j0;
            if (t7Var != null) {
                t7Var.setVisibility(8);
            }
            r6 r6Var = gw1Var.g0;
            if (r6Var != null) {
                r6Var.e(0);
            }
            ts2 ts2Var = gw1Var.f0;
            if (ts2Var != null) {
                ts2Var.b(true);
            }
        }
    }

    @Override
    public final boolean Q0() {
        iw9 iw9Var;
        r rVar = this.b.q3;
        if (rVar != null && (iw9Var = rVar.S) != null) {
            int i = iw9Var.a;
            if (i == 4 || i == 5 || i == 6) {
                return true;
            }
            return false;
        }
        return false;
    }

    @Override
    public final void R1(int i, int i2, int i3, long j, long j2, boolean z) {
        gw1 gw1Var = this.b;
        boolean z2 = false;
        if (gw1Var.q3 == null && CameraView.isCameraAllowed() && gw1Var.getParentActivity() != null) {
            Activity parentActivity = gw1Var.getParentActivity();
            ew1 ew1Var = gw1Var.Da;
            int i4 = lv5.e;
            r rVar = new r(parentActivity, gw1Var, ew1Var, true);
            gw1Var.q3 = rVar;
            rVar.setAnimationCallback(new nm1(gw1Var, (byte) 7));
            gw1Var.q3.setTrimCallback(new nm1(gw1Var, (byte) 8));
            gw1Var.q3.setRecordingUiFrameCallback(new v35(gw1Var, (byte) 15));
            gw1Var.q3.setClipToPadding(false);
            r rVar2 = gw1Var.q3;
            nm0 nm0Var = gw1Var.L;
            rr1 rr1Var = gw1Var.x;
            View view = rVar2.G;
            lm0 c = nm0Var.c(view, rr1Var, false);
            c.r(ul.M(6.0f));
            c.s(ul.M(21.0f));
            view.setBackground(c);
            int indexOfChild = gw1Var.m1.indexOfChild(gw1Var.U);
            if (indexOfChild < 0) {
                indexOfChild = gw1Var.m1.getChildCount();
            }
            gw1Var.m1.addView(gw1Var.q3, Math.min(indexOfChild + 1, gw1Var.m1.getChildCount()), n0f.e(-1, -1, 51));
        }
        r rVar3 = gw1Var.q3;
        if (rVar3 != null) {
            if (i == 0) {
                rVar3.v();
                gw1Var.A0.G0();
                gw1Var.D0.O();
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
    public final void T0(CharSequence charSequence, boolean z, boolean z2) {
        boolean z3;
        CharSequence charSequence2;
        long j;
        uk5 uk5Var;
        TLRPC.ChatFull chatFull;
        MediaController z4 = MediaController.z();
        boolean isEmpty = TextUtils.isEmpty(charSequence);
        boolean z5 = false;
        gw1 gw1Var = this.b;
        if (isEmpty && !gw1Var.a0.S0()) {
            z3 = false;
        } else {
            z3 = true;
        }
        z4.N = z3;
        ls1 ls1Var = gw1Var.X1;
        if (ls1Var != null && ls1Var.getAdapter() != null) {
            charSequence2 = charSequence;
            gw1Var.X1.getAdapter().U(charSequence2, gw1Var.a0.getCursorPosition(), gw1Var.M6, false, false);
        } else {
            charSequence2 = charSequence;
        }
        dw4 dw4Var = gw1Var.b6;
        if (dw4Var != null) {
            ul.r(dw4Var);
            gw1Var.b6 = null;
        }
        TLRPC.Chat chat = gw1Var.e;
        if (chat == null || se2.m(chat)) {
            ts1 ts1Var = gw1Var.a0;
            if (ts1Var.N3 && (!ts1Var.S0() || !gw1Var.a0.P2)) {
                if (z) {
                    gw1Var.ub(charSequence2, true);
                } else {
                    gw1Var.Y4(charSequence2);
                    dw4 dw4Var2 = new dw4(this, charSequence2, false, (byte) 4);
                    gw1Var.b6 = dw4Var2;
                    if (ul.S == null) {
                        j = 3000;
                    } else {
                        j = 1000;
                    }
                    ul.f3(dw4Var2, j);
                }
            }
        }
        et1 et1Var = gw1Var.Wa;
        if (et1Var != null) {
            ArrayList arrayList = et1Var.G;
            for (int i = 0; i < arrayList.size(); i++) {
                ((by3) arrayList.get(i)).n = true;
            }
        }
        sb9 sb9Var = sb9.B;
        if (sb9Var != null) {
            sb9Var.l = true;
        }
        sb9 sb9Var2 = sb9.C;
        if (sb9Var2 != null) {
            sb9Var2.l = true;
        }
        if (!z2) {
            uk5 uk5Var2 = gw1Var.v2;
            if ((uk5Var2 != null && uk5Var2.W) || ((uk5Var = gw1Var.x2) != null && uk5Var.W)) {
                if (uk5Var2 != null) {
                    uk5Var2.f(true);
                }
                uk5 uk5Var3 = gw1Var.x2;
                if (uk5Var3 != null) {
                    uk5Var3.f(true);
                    return;
                }
                return;
            }
            nn1 nn1Var = gw1Var.nb;
            if (ijc.D(gw1Var.f) || ((chatFull = gw1Var.s8) != null && chatFull.slowmode_next_send_date > 0 && gw1Var.g4 == 0)) {
                z5 = true;
            }
            if (!gw1Var.y2 && !gw1Var.w2 && !z5 && fma.L < 3 && !gw1Var.a0.S0()) {
                ul.r(nn1Var);
                ul.f3(nn1Var, 4000L);
            }
        }
    }

    @Override
    public final void U0() {
        r rVar = this.b.q3;
        if (rVar != null) {
            rVar.y();
        }
    }

    @Override
    public final boolean V0() {
        gw1 gw1Var = this.b;
        TLRPC.User user = gw1Var.f;
        if (user != null && !ijc.D(user) && !gw1Var.f.bot && gw1Var.h == null && gw1Var.g4 == 0) {
            return true;
        }
        return false;
    }

    @Override
    public final void W1() {
        gw1 gw1Var = this.b;
        uk5 uk5Var = gw1Var.v2;
        if (uk5Var != null) {
            uk5Var.f(true);
        }
        uk5 uk5Var2 = gw1Var.x2;
        if (uk5Var2 != null) {
            uk5Var2.f(true);
        }
    }

    @Override
    public final void Y0() {
        int i;
        gw1 gw1Var = this.b;
        Activity parentActivity = gw1Var.getParentActivity();
        i = ((e) gw1Var).currentAccount;
        long j = gw1Var.l6;
        wb7 wb7Var = gw1Var.y5;
        if (wb7Var == null) {
            wb7Var = wb7.a();
        }
        new vb7(parentActivity, i, j, wb7Var, gw1Var, gw1Var.getResourceProvider(), 0, new om1(gw1Var, (byte) 9)).show();
    }

    @Override
    public final void Y1() {
        a aVar;
        gw1 gw1Var = this.b;
        aVar = ((e) gw1Var).actionBar;
        if (!aVar.o0) {
            t7 t7Var = gw1Var.j0;
            if (t7Var != null) {
                t7Var.setVisibility(0);
            }
            r6 r6Var = gw1Var.g0;
            if (r6Var != null) {
                r6Var.e(8);
            }
            ts2 ts2Var = gw1Var.f0;
            if (ts2Var != null) {
                ts2Var.b(false);
            }
        }
    }

    @Override
    public final void Z0() {
        this.b.S4();
    }

    @Override
    public final void b1() {
        boolean z;
        boolean z2;
        int i;
        float f;
        int i2;
        gw1 gw1Var = this.b;
        gw1Var.i5();
        ts1 ts1Var = gw1Var.a0;
        boolean z3 = ts1Var.o4;
        tz1 tz1Var = ts1Var.V0;
        if (tz1Var != null && tz1Var.getCurrentPage() == 0) {
            z = true;
        } else {
            z = false;
        }
        in0 in0Var = gw1Var.Cd;
        if (z3 && !z) {
            z2 = true;
        } else {
            z2 = false;
        }
        in0Var.a(z2, true);
        if (z3) {
            Activity parentActivity = gw1Var.getParentActivity();
            i2 = ((e) gw1Var).classGuid;
            ul.i3(parentActivity, i2);
            z31 z31Var = z31.x;
            if (z31Var != null && z31Var.m) {
                z31Var.b();
            }
        } else {
            Activity parentActivity2 = gw1Var.getParentActivity();
            i = ((e) gw1Var).classGuid;
            ul.X2(parentActivity2, i);
        }
        ls1 ls1Var = gw1Var.X1;
        float f2 = 0.0f;
        if (ls1Var != null) {
            ViewPropertyAnimator animate = ls1Var.animate();
            if (!z3 && !gw1Var.isInPreviewMode()) {
                f = 1.0f;
            } else {
                f = 0.0f;
            }
            animate.alpha(f).setInterpolator(n63.f).start();
        }
        rmb rmbVar = gw1Var.s1;
        if (rmbVar != null) {
            rmbVar.setVisibility(0);
            ViewPropertyAnimator animate2 = gw1Var.s1.animate();
            if (!z3 && !gw1Var.isInPreviewMode()) {
                f2 = 1.0f;
            }
            animate2.alpha(f2).setInterpolator(n63.f).withEndAction(new tic((byte) 9, this, z3)).start();
        }
    }

    @Override
    public final void b2() {
        gw1 gw1Var = this.b;
        j51 j51Var = gw1Var.Y1;
        if (j51Var != null) {
            j51Var.U0(0, null);
        }
        gw1Var.ma();
    }

    @Override
    public final void c() {
        this.b.fd();
    }

    @Override
    public final void d() {
        rmb rmbVar = this.b.s1;
        if (rmbVar != null) {
            rmbVar.f();
        }
    }

    @Override
    public final void d1(View view, CharSequence charSequence, boolean z) {
        gw1 gw1Var = this.b;
        gw1Var.wc(view, charSequence, z);
        t7 t7Var = gw1Var.j0;
        if (t7Var != null && t7Var.getVisibility() != 0) {
            gw1Var.j0.setVisibility(0);
            r6 r6Var = gw1Var.g0;
            if (r6Var != null) {
                r6Var.e(8);
            }
            ts2 ts2Var = gw1Var.f0;
            if (ts2Var != null) {
                ts2Var.b(false);
            }
        }
    }

    @Override
    public final boolean e() {
        return this.b.V4();
    }

    @Override
    public final boolean e0() {
        int i;
        gw1 gw1Var = this.b;
        if ((!gw1Var.getMessagesController().v2(gw1Var.a()) || gw1Var.x4) && (i = gw1Var.g4) != 9 && gw1Var.h4 > 0) {
            if (i != 0) {
                if (i == 3 && gw1Var.e7() == gw1Var.getUserConfig().e()) {
                    return true;
                }
                return false;
            }
            return true;
        }
        return false;
    }

    @Override
    public final void f1(CharSequence charSequence) {
        this.b.ub(charSequence, true);
    }

    @Override
    public final boolean g1() {
        m97 m97Var;
        o97 o97Var = this.b.x5;
        if (o97Var != null && (m97Var = o97Var.b) != null && !m97Var.e.isEmpty()) {
            return true;
        }
        return false;
    }

    @Override
    public final void h0() {
        gw1 gw1Var = this.b;
        gw1Var.N9 = true;
        pu1 pu1Var = gw1Var.D0;
        if (pu1Var != null) {
            pu1Var.F(true);
        }
    }

    @Override
    public final int i() {
        return this.b.m1.J();
    }

    @Override
    public final TLRPC.Peer j() {
        return null;
    }

    @Override
    public final void k1() {
        int i;
        long j;
        long j2;
        gw1 gw1Var = this.b;
        i = ((e) gw1Var).currentAccount;
        zq0 b = zq0.b(i);
        long j3 = gw1Var.l6;
        long c = (int) gw1Var.c();
        mhd mhdVar = b.a;
        LongSparseArray x = mhdVar.x(j3, c);
        if (x != null && x.size() > 0) {
            int size = x.size();
            uq0 uq0Var = null;
            int i2 = 0;
            long j4 = 0;
            while (true) {
                if (i2 < size) {
                    j4 = x.keyAt(i2);
                    uq0Var = (uq0) x.valueAt(i2);
                    j = 0;
                    if (!uq0Var.e) {
                        break;
                    }
                    i2++;
                } else {
                    j = 0;
                    break;
                }
            }
            uq0 uq0Var2 = uq0Var;
            long j5 = j4;
            if (uq0Var2 != null && !uq0Var2.e) {
                Runnable runnable = uq0Var2.f;
                if (runnable != null) {
                    ul.r(runnable);
                }
                b.b.I(j3, c, j5, new Object());
                if (uq0Var2.d) {
                    uq0Var2.e = true;
                    j2 = j5;
                } else {
                    mhdVar.J(j3, c, j5);
                    j2 = j5;
                    yt7 notificationCenter = b.getNotificationCenter();
                    vq0 vq0Var = new vq0(j3, uq0Var2.b, c);
                    c = c;
                    notificationCenter.k(yt7.Q5, vq0Var);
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
                b.getConnectionsManager().sendRequestTyped(tL_messages_setTyping, new sq0((byte) 0));
            }
        }
        gw1Var.o5(true);
    }

    @Override
    public final void l() {
        boolean z;
        gw1 gw1Var = this.b;
        if (gw1Var.B0 != null) {
            gw1Var.d0 = gw1Var.a0.getBackgroundTop();
        }
        ls1 ls1Var = gw1Var.X1;
        if (ls1Var != null) {
            ls1Var.getAdapter().g0 = true;
        }
        if (gw1Var.H5 != null) {
            ul.f3(new hp1(this, (byte) 9), 30L);
        }
        if (gw1Var.a0.T0()) {
            gw1Var.a0.O1();
            z = true;
        } else {
            z = false;
        }
        gw1Var.a0.F1(true, true, z);
        if (gw1Var.G5 != 0) {
            gw1Var.getConnectionsManager().cancelRequest(gw1Var.G5, true);
            gw1Var.G5 = 0;
        }
        gw1Var.id(0, true);
        gw1Var.Qc(false);
        gw1Var.Id(false);
    }

    @Override
    public final void n(float f) {
        int i = (f > 0.0f ? 1 : (f == 0.0f ? 0 : -1));
        gw1 gw1Var = this.b;
        if (i != 0) {
            gw1Var.R4 = true;
        }
        gw1Var.N7();
        gw1Var.P7();
        gw1Var.xd(false, false);
        gw1Var.m1.invalidate();
        z31 z31Var = z31.x;
        if (z31Var != null && gw1Var.bd != null) {
            z31Var.l();
        }
    }

    @Override
    public final void o(boolean z) {
        int i;
        int i2;
        gw1 gw1Var = this.b;
        if (z) {
            Activity parentActivity = gw1Var.getParentActivity();
            i2 = ((e) gw1Var).classGuid;
            ul.i3(parentActivity, i2);
            gw1Var.fragmentView.requestLayout();
            return;
        }
        Activity parentActivity2 = gw1Var.getParentActivity();
        i = ((e) gw1Var).classGuid;
        ul.X2(parentActivity2, i);
    }

    @Override
    public final void o0() {
        this.b.za(0, false);
    }

    @Override
    public final void p() {
        this.b.Ac(true, false);
    }

    @Override
    public final void s() {
        rmb rmbVar = this.b.s1;
        if (rmbVar != null) {
            rmbVar.e();
        }
    }

    @Override
    public final void s1() {
        int i;
        int i2;
        gw1 gw1Var = this.b;
        if (!gw1Var.a8() && (i = gw1Var.g4) != 6 && i != 8) {
            qh7 messagesController = gw1Var.getMessagesController();
            long j = gw1Var.l6;
            long j2 = gw1Var.s4;
            i2 = ((e) gw1Var).classGuid;
            messagesController.Q4(0, i2, j, j2, null);
        }
    }

    @Override
    public final void v(CharSequence charSequence, boolean z, int i, int i2, long j) {
        p24 p24Var;
        k97 k97Var;
        int i3;
        long c2;
        o97 o97Var;
        m97 m97Var;
        boolean z2;
        TLRPC.Message message;
        m97 m97Var2;
        gw1 gw1Var = this.b;
        ArrayList arrayList = gw1Var.M6;
        if (gw1Var.B0 != null) {
            gw1Var.d0 = gw1Var.a0.getBackgroundTop();
        }
        ls1 ls1Var = gw1Var.X1;
        if (ls1Var != null && ls1Var.getAdapter() != null) {
            gw1Var.X1.getAdapter().x.a(charSequence);
        }
        if (i != 0) {
            int i4 = gw1Var.h4;
            if (i4 == -1) {
                gw1Var.h4 = 0;
                i4 = 0;
            }
            if (charSequence != null) {
                gw1Var.h4 = i4 + 1;
            }
            o97 o97Var2 = gw1Var.x5;
            if (o97Var2 != null && (m97Var2 = o97Var2.b) != null && !m97Var2.e.isEmpty()) {
                gw1Var.h4 = gw1Var.x5.b.e.size() + gw1Var.h4;
            }
            gw1Var.od(false);
        }
        if (!TextUtils.isEmpty(charSequence) && (o97Var = gw1Var.x5) != null && (m97Var = o97Var.b) != null && !m97Var.e.isEmpty() && gw1Var.x5.d == null && j <= 0) {
            ArrayList arrayList2 = new ArrayList();
            gw1Var.x5.b.b(arrayList2);
            if (arrayList2.size() > 0) {
                z2 = true;
            } else {
                z2 = false;
            }
            TLRPC.Peer y1 = gw1Var.getMessagesController().y1(gw1Var.l6);
            int i5 = 0;
            while (true) {
                if (i5 >= arrayList2.size()) {
                    break;
                }
                k97 k97Var2 = (k97) arrayList2.get(i5);
                if (k97Var2 != null && (message = k97Var2.k) != null && !k97.w5(message.peer_id, y1)) {
                    z2 = false;
                    break;
                }
                i5++;
            }
            if (z2) {
                z31 I = h41.b0(gw1Var).I(2131624049, fg6.M0(2131743901, null), fg6.M0(2131743900, null));
                g99 g99Var = ((w31) I.e).a;
                g99Var.setScaleX(1.8f);
                g99Var.setScaleY(1.8f);
                I.k(true);
            }
        }
        if (se2.c0(gw1Var.e) && !gw1Var.x4 && (k97Var = gw1Var.F5) != null) {
            TLRPC.TL_forumTopic tL_forumTopic = k97Var.j1;
            if (tL_forumTopic == null) {
                i3 = ((e) gw1Var).currentAccount;
                c2 = k97.c2(i3, gw1Var.F5.k, true, false);
            } else {
                c2 = tL_forumTopic.id;
            }
            long j2 = c2;
            if (j2 != 0) {
                gw1Var.getMediaDataController().F(gw1Var.l6, j2, false);
            }
        }
        gw1Var.cc(false, null, null, null, z, i, null, false, j, true);
        ts1 ts1Var = gw1Var.a0;
        if (ts1Var != null && ts1Var.getEmojiView() != null && (p24Var = gw1Var.a0.getEmojiView().U0) != null) {
            if (p24Var.e) {
                qh7.s1(p24Var.a).Q4(2, 0, p24Var.b, p24Var.c, null);
            }
            p24Var.f = -1L;
        }
        if (!gw1Var.getMessagesController().N3() && gw1Var.getMessagesController().J3 <= 0 && gw1Var.getMessagesController().d4 < 2 && !gw1Var.getUserConfig().p() && !TextUtils.isEmpty(charSequence) && arrayList != null) {
            for (int i6 = 1; i6 < Math.min(5, arrayList.size()); i6++) {
                k97 k97Var3 = (k97) arrayList.get(i6);
                if (k97Var3 != null && !k97Var3.P3() && ((k97.R4(k97Var3.k) || k97Var3.h4()) && k97Var3.k.media_unread)) {
                    mac.z(k97Var3, true);
                }
            }
        }
    }

    @Override
    public final TLRPC.TL_channels_sendAsPeers w() {
        return this.b.Ga;
    }

    @Override
    public final void x(float f, int i) {
        r rVar = this.b.q3;
        if (rVar != null) {
            rVar.h(f, i);
        }
    }

    @Override
    public final void y() {
        boolean z;
        gw1 gw1Var = this.b;
        ts1 ts1Var = gw1Var.a0;
        boolean z2 = ts1Var.o4;
        tz1 tz1Var = ts1Var.V0;
        boolean z3 = false;
        if (tz1Var != null && tz1Var.getCurrentPage() == 0) {
            z = true;
        } else {
            z = false;
        }
        in0 in0Var = gw1Var.Cd;
        if (z2 && !z) {
            z3 = true;
        }
        in0Var.a(z3, true);
    }

    @Override
    public final void y0() {
        gw1 gw1Var = this.b;
        vea sendMessagesHelper = gw1Var.getSendMessagesHelper();
        long j = gw1Var.l6;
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
            gw1Var.k(i4, 0, true, 0, true, 0);
        }
    }
}
