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
    public final vv1 A() {
        return this.b.D5;
    }

    @Override
    public final void B0() {
        r rVar = this.b.q3;
        if (rVar != null) {
            rVar.y();
        }
    }

    @Override
    public final void C1() {
        gw1 gw1Var = this.b;
        o51 o51Var = gw1Var.Y1;
        if (o51Var != null) {
            o51Var.U0(0, null);
        }
        gw1Var.ja();
    }

    @Override
    public final boolean E0() {
        gw1 gw1Var = this.b;
        TLRPC.User user = gw1Var.f;
        if (user != null && !rlc.D(user) && !gw1Var.f.bot && gw1Var.h == null && gw1Var.g4 == 0) {
            return true;
        }
        return false;
    }

    @Override
    public final void F() {
        a aVar;
        gw1 gw1Var = this.b;
        aVar = ((e) gw1Var).actionBar;
        if (!aVar.o0 && !gw1Var.c8() && TextUtils.isEmpty(gw1Var.a0.getSlowModeTimer())) {
            t7 t7Var = gw1Var.j0;
            if (t7Var != null) {
                t7Var.setVisibility(8);
            }
            r6 r6Var = gw1Var.g0;
            if (r6Var != null) {
                r6Var.e(0);
            }
            jt2 jt2Var = gw1Var.f0;
            if (jt2Var != null) {
                jt2Var.b(true);
            }
        }
    }

    @Override
    public final boolean I() {
        int i;
        gw1 gw1Var = this.b;
        if ((!gw1Var.getMessagesController().v2(gw1Var.a()) || gw1Var.x4) && (i = gw1Var.g4) != 9 && gw1Var.h4 > 0) {
            if (i != 0) {
                if (i == 3 && gw1Var.d7() == gw1Var.getUserConfig().e()) {
                    return true;
                }
                return false;
            }
            return true;
        }
        return false;
    }

    @Override
    public final void L() {
        gw1 gw1Var = this.b;
        gw1Var.N9 = true;
        pu1 pu1Var = gw1Var.D0;
        if (pu1Var != null) {
            pu1Var.F(true);
        }
    }

    @Override
    public final void L0() {
        int i;
        gw1 gw1Var = this.b;
        Activity parentActivity = gw1Var.getParentActivity();
        i = ((e) gw1Var).currentAccount;
        long j = gw1Var.l6;
        pd7 pd7Var = gw1Var.y5;
        if (pd7Var == null) {
            pd7Var = pd7.a();
        }
        new od7(parentActivity, i, j, pd7Var, gw1Var, gw1Var.getResourceProvider(), 0, new pm1(gw1Var, (byte) 9)).show();
    }

    @Override
    public final void O0() {
        this.b.R4();
    }

    @Override
    public final void P0() {
        boolean z;
        boolean z2;
        int i;
        float f;
        int i2;
        gw1 gw1Var = this.b;
        gw1Var.h5();
        ws1 ws1Var = gw1Var.a0;
        boolean z3 = ws1Var.o4;
        tz1 tz1Var = ws1Var.V0;
        if (tz1Var != null && tz1Var.getCurrentPage() == 0) {
            z = true;
        } else {
            z = false;
        }
        on0 on0Var = gw1Var.Fd;
        if (z3 && !z) {
            z2 = true;
        } else {
            z2 = false;
        }
        on0Var.a(z2, true);
        if (z3) {
            Activity parentActivity = gw1Var.getParentActivity();
            i2 = ((e) gw1Var).classGuid;
            bm.j3(parentActivity, i2);
            e41 e41Var = e41.x;
            if (e41Var != null && e41Var.m) {
                e41Var.b();
            }
        } else {
            Activity parentActivity2 = gw1Var.getParentActivity();
            i = ((e) gw1Var).classGuid;
            bm.Y2(parentActivity2, i);
        }
        os1 os1Var = gw1Var.X1;
        float f2 = 0.0f;
        if (os1Var != null) {
            ViewPropertyAnimator animate = os1Var.animate();
            if (!z3 && !gw1Var.isInPreviewMode()) {
                f = 1.0f;
            } else {
                f = 0.0f;
            }
            animate.alpha(f).setInterpolator(f73.f).start();
        }
        bpb bpbVar = gw1Var.s1;
        if (bpbVar != null) {
            bpbVar.setVisibility(0);
            ViewPropertyAnimator animate2 = gw1Var.s1.animate();
            if (!z3 && !gw1Var.isInPreviewMode()) {
                f2 = 1.0f;
            }
            animate2.alpha(f2).setInterpolator(f73.f).withEndAction(new clc((byte) 9, this, z3)).start();
        }
    }

    @Override
    public final void S() {
        this.b.wa(0, false);
    }

    @Override
    public final void S0(View view, CharSequence charSequence, boolean z) {
        gw1 gw1Var = this.b;
        gw1Var.uc(view, charSequence, z);
        t7 t7Var = gw1Var.j0;
        if (t7Var != null && t7Var.getVisibility() != 0) {
            gw1Var.j0.setVisibility(0);
            r6 r6Var = gw1Var.g0;
            if (r6Var != null) {
                r6Var.e(8);
            }
            jt2 jt2Var = gw1Var.f0;
            if (jt2Var != null) {
                jt2Var.b(false);
            }
        }
    }

    @Override
    public final void T0(CharSequence charSequence) {
        this.b.rb(charSequence, true);
    }

    @Override
    public final boolean U0() {
        cb7 cb7Var;
        eb7 eb7Var = this.b.x5;
        if (eb7Var != null && (cb7Var = eb7Var.b) != null && !cb7Var.e.isEmpty()) {
            return true;
        }
        return false;
    }

    @Override
    public final void V() {
        gw1 gw1Var = this.b;
        qga sendMessagesHelper = gw1Var.getSendMessagesHelper();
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

    @Override
    public final void V0() {
        int i;
        long j;
        long j2;
        gw1 gw1Var = this.b;
        i = ((e) gw1Var).currentAccount;
        fr0 b = fr0.b(i);
        long j3 = gw1Var.l6;
        long c = (int) gw1Var.c();
        yv9 yv9Var = b.a;
        LongSparseArray y = yv9Var.y(j3, c);
        if (y != null && y.size() > 0) {
            int size = y.size();
            ar0 ar0Var = null;
            int i2 = 0;
            long j4 = 0;
            while (true) {
                if (i2 < size) {
                    j4 = y.keyAt(i2);
                    ar0Var = (ar0) y.valueAt(i2);
                    j = 0;
                    if (!ar0Var.e) {
                        break;
                    }
                    i2++;
                } else {
                    j = 0;
                    break;
                }
            }
            ar0 ar0Var2 = ar0Var;
            long j5 = j4;
            if (ar0Var2 != null && !ar0Var2.e) {
                Runnable runnable = ar0Var2.f;
                if (runnable != null) {
                    bm.r(runnable);
                }
                b.b.J(j3, c, j5, new Object());
                if (ar0Var2.d) {
                    ar0Var2.e = true;
                    j2 = j5;
                } else {
                    yv9Var.K(j3, c, j5);
                    j2 = j5;
                    rv7 notificationCenter = b.getNotificationCenter();
                    br0 br0Var = new br0(j3, ar0Var2.b, c);
                    c = c;
                    notificationCenter.k(rv7.Q5, br0Var);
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
                b.getConnectionsManager().sendRequestTyped(tL_messages_setTyping, new yq0((byte) 0));
            }
        }
        gw1Var.n5(true);
    }

    @Override
    public final void Y0() {
        int i;
        int i2;
        gw1 gw1Var = this.b;
        if (!gw1Var.X7() && (i = gw1Var.g4) != 6 && i != 8) {
            lj7 messagesController = gw1Var.getMessagesController();
            long j = gw1Var.l6;
            long j2 = gw1Var.s4;
            i2 = ((e) gw1Var).classGuid;
            messagesController.Q4(0, i2, j, j2, null);
        }
    }

    @Override
    public final void c() {
        this.b.ed();
    }

    @Override
    public final void d() {
        bpb bpbVar = this.b.s1;
        if (bpbVar != null) {
            bpbVar.f();
        }
    }

    @Override
    public final boolean e() {
        return this.b.U4();
    }

    @Override
    public final int f() {
        return this.b.m1.J();
    }

    @Override
    public final TLRPC.Peer g() {
        return null;
    }

    @Override
    public final void h() {
        boolean z;
        gw1 gw1Var = this.b;
        if (gw1Var.B0 != null) {
            gw1Var.d0 = gw1Var.a0.getBackgroundTop();
        }
        os1 os1Var = gw1Var.X1;
        if (os1Var != null) {
            os1Var.getAdapter().g0 = true;
        }
        if (gw1Var.H5 != null) {
            bm.g3(new hp1(this, (byte) 9), 30L);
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
        gw1Var.hd(0, true);
        gw1Var.Oc(false);
        gw1Var.Hd(false);
    }

    @Override
    public final void i1() {
        bpb bpbVar = this.b.s1;
        if (bpbVar != null) {
            bpbVar.e();
        }
    }

    @Override
    public final void j(float f) {
        int i = (f > 0.0f ? 1 : (f == 0.0f ? 0 : -1));
        gw1 gw1Var = this.b;
        if (i != 0) {
            gw1Var.R4 = true;
        }
        gw1Var.K7();
        gw1Var.M7();
        gw1Var.wd(false, false);
        gw1Var.m1.invalidate();
        e41 e41Var = e41.x;
        if (e41Var != null && gw1Var.ed != null) {
            e41Var.l();
        }
    }

    @Override
    public final void k(boolean z) {
        int i;
        int i2;
        gw1 gw1Var = this.b;
        if (z) {
            Activity parentActivity = gw1Var.getParentActivity();
            i2 = ((e) gw1Var).classGuid;
            bm.j3(parentActivity, i2);
            gw1Var.fragmentView.requestLayout();
            return;
        }
        Activity parentActivity2 = gw1Var.getParentActivity();
        i = ((e) gw1Var).classGuid;
        bm.Y2(parentActivity2, i);
    }

    @Override
    public final void l() {
        this.b.yc(true, false);
    }

    @Override
    public final void l1(int i) {
        int i2;
        int currentActionBarHeight = a.getCurrentActionBarHeight() + bm.M(72.0f);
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
    public final void m0(int i) {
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
    public final void m1() {
        int indexOfChild;
        int i;
        gw1 gw1Var = this.b;
        if (gw1Var.getParentActivity() != null) {
            if ((gw1Var.e != null || gw1Var.t8 != null) && gw1Var.fragmentView != null) {
                um5 um5Var = gw1Var.u2;
                if ((um5Var == null || !um5Var.W) && (indexOfChild = gw1Var.m1.indexOfChild(gw1Var.U)) != -1) {
                    try {
                        gw1Var.fragmentView.performHapticFeedback(3, 2);
                    } catch (Exception e) {
                        bg4.g(e, true);
                    }
                    um5 um5Var2 = gw1Var.u2;
                    if (um5Var2 == null) {
                        um5Var2 = gw1Var.w4(310.0f, 3, indexOfChild + 1, false);
                        gw1Var.u2 = um5Var2;
                    }
                    TLRPC.UserFull userFull = gw1Var.t8;
                    if (userFull != null && userFull.voice_messages_forbidden) {
                        if (gw1Var.a0.d1) {
                            i = 2131743152;
                        } else {
                            i = 2131743075;
                        }
                        um5Var2.u(bm.V2(hi6.a0(null, null, i, gw1Var.f.first_name)));
                    } else if (!bf2.v(gw1Var.e) && !bf2.s(gw1Var.e)) {
                        if (!gw1Var.U4()) {
                            boolean z = gw1Var.a0.d1;
                            um5 um5Var3 = gw1Var.u2;
                            TLRPC.Chat chat = gw1Var.e;
                            if (z) {
                                um5Var3.u(bf2.L(21, chat));
                            } else {
                                um5Var3.u(bf2.L(20, chat));
                            }
                        } else {
                            return;
                        }
                    } else if (bf2.P(20, gw1Var.e)) {
                        gw1Var.u2.u(hi6.M0(2131749275, null));
                    } else if (bf2.P(21, gw1Var.e)) {
                        gw1Var.u2.u(hi6.M0(2131749278, null));
                    } else if (bf2.P(7, gw1Var.e)) {
                        gw1Var.u2.u(hi6.M0(2131749281, null));
                    } else {
                        TLRPC.TL_chatBannedRights tL_chatBannedRights = gw1Var.e.banned_rights;
                        if (tL_chatBannedRights != null) {
                            boolean E1 = bm.E1(tL_chatBannedRights);
                            um5 um5Var4 = gw1Var.u2;
                            if (E1) {
                                um5Var4.u(hi6.M0(2131753940, null));
                            } else {
                                um5Var4.u(hi6.a0("AttachMediaRestricted", null, 2131753941, hi6.v(gw1Var.e.banned_rights.until_date)));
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
    public final void o() {
        bpb bpbVar = this.b.s1;
        if (bpbVar != null) {
            bpbVar.e();
        }
    }

    @Override
    public final void p(CharSequence charSequence, boolean z, int i, int i2, long j) {
        h34 h34Var;
        ab7 ab7Var;
        int i3;
        long c2;
        eb7 eb7Var;
        cb7 cb7Var;
        boolean z2;
        TLRPC.Message message;
        cb7 cb7Var2;
        gw1 gw1Var = this.b;
        ArrayList arrayList = gw1Var.M6;
        if (gw1Var.B0 != null) {
            gw1Var.d0 = gw1Var.a0.getBackgroundTop();
        }
        os1 os1Var = gw1Var.X1;
        if (os1Var != null && os1Var.getAdapter() != null) {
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
            eb7 eb7Var2 = gw1Var.x5;
            if (eb7Var2 != null && (cb7Var2 = eb7Var2.b) != null && !cb7Var2.e.isEmpty()) {
                gw1Var.h4 = gw1Var.x5.b.e.size() + gw1Var.h4;
            }
            gw1Var.nd(false);
        }
        if (!TextUtils.isEmpty(charSequence) && (eb7Var = gw1Var.x5) != null && (cb7Var = eb7Var.b) != null && !cb7Var.e.isEmpty() && gw1Var.x5.d == null && j <= 0) {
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
                ab7 ab7Var2 = (ab7) arrayList2.get(i5);
                if (ab7Var2 != null && (message = ab7Var2.k) != null && !ab7.z5(message.peer_id, y1)) {
                    z2 = false;
                    break;
                }
                i5++;
            }
            if (z2) {
                e41 I = m41.b0(gw1Var).I(2131624049, hi6.M0(2131743862, null), hi6.M0(2131743861, null));
                gb9 gb9Var = ((b41) I.e).a;
                gb9Var.setScaleX(1.8f);
                gb9Var.setScaleY(1.8f);
                I.k(true);
            }
        }
        if (bf2.c0(gw1Var.e) && !gw1Var.x4 && (ab7Var = gw1Var.F5) != null) {
            TLRPC.TL_forumTopic tL_forumTopic = ab7Var.j1;
            if (tL_forumTopic == null) {
                i3 = ((e) gw1Var).currentAccount;
                c2 = ab7.c2(i3, gw1Var.F5.k, true, false);
            } else {
                c2 = tL_forumTopic.id;
            }
            long j2 = c2;
            if (j2 != 0) {
                gw1Var.getMediaDataController().F(gw1Var.l6, j2, false);
            }
        }
        gw1Var.ac(false, null, null, null, z, i, null, false, j, true);
        ws1 ws1Var = gw1Var.a0;
        if (ws1Var != null && ws1Var.getEmojiView() != null && (h34Var = gw1Var.a0.getEmojiView().U0) != null) {
            if (h34Var.e) {
                lj7.s1(h34Var.a).Q4(2, 0, h34Var.b, h34Var.c, null);
            }
            h34Var.f = -1L;
        }
        if (!gw1Var.getMessagesController().N3() && gw1Var.getMessagesController().J3 <= 0 && gw1Var.getMessagesController().d4 < 2 && !gw1Var.getUserConfig().p() && !TextUtils.isEmpty(charSequence) && arrayList != null) {
            for (int i6 = 1; i6 < Math.min(5, arrayList.size()); i6++) {
                ab7 ab7Var3 = (ab7) arrayList.get(i6);
                if (ab7Var3 != null && !ab7Var3.Q3() && ((ab7.T4(ab7Var3.k) || ab7Var3.i4()) && ab7Var3.k.media_unread)) {
                    adc.z(ab7Var3, true);
                }
            }
        }
    }

    @Override
    public final int p0() {
        return this.b.m1.getHeight();
    }

    @Override
    public final TL_stories.StoryItem q0() {
        return null;
    }

    @Override
    public final void q1(boolean z) {
        gw1 gw1Var = this.b;
        View view = gw1Var.L2;
        if (view != null) {
            view.setVisibility(8);
        }
        gw1Var.t5 = !z;
    }

    @Override
    public final void r1(int i, int i2, int i3, long j, long j2, boolean z) {
        gw1 gw1Var = this.b;
        boolean z2 = false;
        if (gw1Var.q3 == null && CameraView.isCameraAllowed() && gw1Var.getParentActivity() != null) {
            Activity parentActivity = gw1Var.getParentActivity();
            ew1 ew1Var = gw1Var.Ga;
            int i4 = lx5.e;
            r rVar = new r(parentActivity, gw1Var, ew1Var, true);
            gw1Var.q3 = rVar;
            rVar.setAnimationCallback(new om1(gw1Var, (byte) 7));
            gw1Var.q3.setTrimCallback(new om1(gw1Var, (byte) 8));
            gw1Var.q3.setRecordingUiFrameCallback(new xi9(gw1Var));
            gw1Var.q3.setClipToPadding(false);
            r rVar2 = gw1Var.q3;
            tm0 tm0Var = gw1Var.L;
            sr1 sr1Var = gw1Var.x;
            View view = rVar2.G;
            rm0 c = tm0Var.c(view, sr1Var, false);
            c.r(bm.M(6.0f));
            c.s(bm.M(21.0f));
            view.setBackground(c);
            int indexOfChild = gw1Var.m1.indexOfChild(gw1Var.U);
            if (indexOfChild < 0) {
                indexOfChild = gw1Var.m1.getChildCount();
            }
            gw1Var.m1.addView(gw1Var.q3, Math.min(indexOfChild + 1, gw1Var.m1.getChildCount()), h3f.e(-1, -1, 51));
        }
        r rVar3 = gw1Var.q3;
        if (rVar3 != null) {
            if (i == 0) {
                rVar3.v();
                gw1Var.A0.H0();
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
    public final TLRPC.TL_channels_sendAsPeers s() {
        return this.b.Ja;
    }

    @Override
    public final boolean s0(long j) {
        return false;
    }

    @Override
    public final void u1() {
        gw1 gw1Var = this.b;
        um5 um5Var = gw1Var.v2;
        if (um5Var != null) {
            um5Var.f(true);
        }
        um5 um5Var2 = gw1Var.x2;
        if (um5Var2 != null) {
            um5Var2.f(true);
        }
    }

    @Override
    public final void v(float f, int i) {
        r rVar = this.b.q3;
        if (rVar != null) {
            rVar.h(f, i);
        }
    }

    @Override
    public final boolean v0() {
        ey9 ey9Var;
        r rVar = this.b.q3;
        if (rVar != null && (ey9Var = rVar.S) != null) {
            int i = ey9Var.a;
            if (i == 4 || i == 5 || i == 6) {
                return true;
            }
            return false;
        }
        return false;
    }

    @Override
    public final void w() {
        boolean z;
        gw1 gw1Var = this.b;
        ws1 ws1Var = gw1Var.a0;
        boolean z2 = ws1Var.o4;
        tz1 tz1Var = ws1Var.V0;
        boolean z3 = false;
        if (tz1Var != null && tz1Var.getCurrentPage() == 0) {
            z = true;
        } else {
            z = false;
        }
        on0 on0Var = gw1Var.Fd;
        if (z2 && !z) {
            z3 = true;
        }
        on0Var.a(z3, true);
    }

    @Override
    public final void w0(CharSequence charSequence, boolean z, boolean z2) {
        boolean z3;
        CharSequence charSequence2;
        long j;
        um5 um5Var;
        TLRPC.ChatFull chatFull;
        MediaController y = MediaController.y();
        boolean isEmpty = TextUtils.isEmpty(charSequence);
        boolean z4 = false;
        gw1 gw1Var = this.b;
        if (isEmpty && !gw1Var.a0.S0()) {
            z3 = false;
        } else {
            z3 = true;
        }
        y.N = z3;
        os1 os1Var = gw1Var.X1;
        if (os1Var != null && os1Var.getAdapter() != null) {
            charSequence2 = charSequence;
            gw1Var.X1.getAdapter().U(charSequence2, gw1Var.a0.getCursorPosition(), gw1Var.M6, false, false);
        } else {
            charSequence2 = charSequence;
        }
        vw4 vw4Var = gw1Var.b6;
        if (vw4Var != null) {
            bm.r(vw4Var);
            gw1Var.b6 = null;
        }
        TLRPC.Chat chat = gw1Var.e;
        if (chat == null || bf2.m(chat)) {
            ws1 ws1Var = gw1Var.a0;
            if (ws1Var.N3 && (!ws1Var.S0() || !gw1Var.a0.P2)) {
                if (z) {
                    gw1Var.rb(charSequence2, true);
                } else {
                    gw1Var.X4(charSequence2);
                    vw4 vw4Var2 = new vw4(this, charSequence2, false, (byte) 4);
                    gw1Var.b6 = vw4Var2;
                    if (bm.S == null) {
                        j = 3000;
                    } else {
                        j = 1000;
                    }
                    bm.g3(vw4Var2, j);
                }
            }
        }
        gt1 gt1Var = gw1Var.Za;
        if (gt1Var != null) {
            ArrayList arrayList = gt1Var.G;
            for (int i = 0; i < arrayList.size(); i++) {
                ((ty3) arrayList.get(i)).n = true;
            }
        }
        td9 td9Var = td9.B;
        if (td9Var != null) {
            td9Var.l = true;
        }
        td9 td9Var2 = td9.C;
        if (td9Var2 != null) {
            td9Var2.l = true;
        }
        if (!z2) {
            um5 um5Var2 = gw1Var.v2;
            if ((um5Var2 != null && um5Var2.W) || ((um5Var = gw1Var.x2) != null && um5Var.W)) {
                if (um5Var2 != null) {
                    um5Var2.f(true);
                }
                um5 um5Var3 = gw1Var.x2;
                if (um5Var3 != null) {
                    um5Var3.f(true);
                    return;
                }
                return;
            }
            on1 on1Var = gw1Var.qb;
            if (rlc.D(gw1Var.f) || ((chatFull = gw1Var.s8) != null && chatFull.slowmode_next_send_date > 0 && gw1Var.g4 == 0)) {
                z4 = true;
            }
            if (!gw1Var.y2 && !gw1Var.w2 && !z4 && goa.L < 3 && !gw1Var.a0.S0()) {
                bm.r(on1Var);
                bm.g3(on1Var, 4000L);
            }
        }
    }

    @Override
    public final void x1() {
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
            jt2 jt2Var = gw1Var.f0;
            if (jt2Var != null) {
                jt2Var.b(false);
            }
        }
    }

    @Override
    public final void y(boolean z) {
        this.b.yc(false, z);
    }

    @Override
    public final void z() {
        bpb bpbVar = this.b.s1;
        if (bpbVar != null) {
            bpbVar.f();
        }
    }
}
