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
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stories;
import org.telegram.ui.ActionBar.a;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.s;
public final class nu1 implements zz1 {
    public int a;
    public final yv1 b;

    public nu1(yv1 yv1Var) {
        this.b = yv1Var;
    }

    @Override
    public final void A0() {
        int i;
        yv1 yv1Var = this.b;
        Activity parentActivity = yv1Var.getParentActivity();
        i = ((e) yv1Var).currentAccount;
        long j = yv1Var.q6;
        ne7 ne7Var = yv1Var.D5;
        if (ne7Var == null) {
            ne7Var = ne7.a();
        }
        new me7(parentActivity, i, j, ne7Var, yv1Var, yv1Var.getResourceProvider(), 0, new sm1(yv1Var, (byte) 10)).show();
    }

    @Override
    public final void B() {
        mpb mpbVar = this.b.w1;
        if (mpbVar != null) {
            mpbVar.f();
        }
    }

    @Override
    public final void B0() {
        this.b.Z4();
    }

    @Override
    public final pv1 D() {
        return this.b.I5;
    }

    @Override
    public final void D0() {
        boolean z;
        boolean z2;
        int i;
        float f;
        int i2;
        yv1 yv1Var = this.b;
        yv1Var.p5();
        ts1 ts1Var = yv1Var.e0;
        boolean z3 = ts1Var.r4;
        pz1 pz1Var = ts1Var.Y0;
        if (pz1Var != null && pz1Var.getCurrentPage() == 0) {
            z = true;
        } else {
            z = false;
        }
        fo0 fo0Var = yv1Var.Od;
        if (z3 && !z) {
            z2 = true;
        } else {
            z2 = false;
        }
        fo0Var.a(z2, true);
        if (z3) {
            Activity parentActivity = yv1Var.getParentActivity();
            i2 = ((e) yv1Var).classGuid;
            nm.l3(parentActivity, i2);
            o41 o41Var = o41.x;
            if (o41Var != null && o41Var.m) {
                o41Var.b();
            }
        } else {
            Activity parentActivity2 = yv1Var.getParentActivity();
            i = ((e) yv1Var).classGuid;
            nm.a3(parentActivity2, i);
        }
        ls1 ls1Var = yv1Var.b2;
        float f2 = 0.0f;
        if (ls1Var != null) {
            ViewPropertyAnimator animate = ls1Var.animate();
            if (!z3 && !yv1Var.isInPreviewMode()) {
                f = 1.0f;
            } else {
                f = 0.0f;
            }
            animate.alpha(f).setInterpolator(i63.f).start();
        }
        mpb mpbVar = yv1Var.w1;
        if (mpbVar != null) {
            mpbVar.setVisibility(0);
            ViewPropertyAnimator animate2 = yv1Var.w1.animate();
            if (!z3 && !yv1Var.isInPreviewMode()) {
                f2 = 1.0f;
            }
            animate2.alpha(f2).setInterpolator(i63.f).withEndAction(new s9f(this, z3, (byte) 9)).start();
        }
    }

    @Override
    public final void E0(View view, CharSequence charSequence, boolean z) {
        yv1 yv1Var = this.b;
        yv1Var.Mc(view, charSequence, z);
        r7 r7Var = yv1Var.n0;
        if (r7Var != null && r7Var.getVisibility() != 0) {
            yv1Var.n0.setVisibility(0);
            q6 q6Var = yv1Var.k0;
            if (q6Var != null) {
                q6Var.e(8);
            }
            vs2 vs2Var = yv1Var.j0;
            if (vs2Var != null) {
                vs2Var.b(false);
            }
        }
    }

    @Override
    public final void G() {
        a aVar;
        yv1 yv1Var = this.b;
        aVar = ((e) yv1Var).actionBar;
        if (!aVar.r0 && !yv1Var.q8() && TextUtils.isEmpty(yv1Var.e0.getSlowModeTimer())) {
            r7 r7Var = yv1Var.n0;
            if (r7Var != null) {
                r7Var.setVisibility(8);
            }
            q6 q6Var = yv1Var.k0;
            if (q6Var != null) {
                q6Var.e(0);
            }
            vs2 vs2Var = yv1Var.j0;
            if (vs2Var != null) {
                vs2Var.b(true);
            }
        }
    }

    @Override
    public final void I0(CharSequence charSequence) {
        this.b.Fb(charSequence, true);
    }

    @Override
    public final boolean J0() {
        fc7 fc7Var;
        hc7 hc7Var = this.b.C5;
        if (hc7Var != null && (fc7Var = hc7Var.b) != null && !fc7Var.e.isEmpty()) {
            return true;
        }
        return false;
    }

    @Override
    public final void K0() {
        int i;
        long j;
        long j2;
        yv1 yv1Var = this.b;
        i = ((e) yv1Var).currentAccount;
        sr0 b = sr0.b(i);
        long j3 = yv1Var.q6;
        long b2 = (int) yv1Var.b();
        j75 j75Var = b.a;
        LongSparseArray z = j75Var.z(j3, b2);
        if (z != null && z.size() > 0) {
            int size = z.size();
            nr0 nr0Var = null;
            int i2 = 0;
            long j4 = 0;
            while (true) {
                if (i2 < size) {
                    j4 = z.keyAt(i2);
                    nr0Var = (nr0) z.valueAt(i2);
                    j = 0;
                    if (!nr0Var.e) {
                        break;
                    }
                    i2++;
                } else {
                    j = 0;
                    break;
                }
            }
            nr0 nr0Var2 = nr0Var;
            long j5 = j4;
            if (nr0Var2 != null && !nr0Var2.e) {
                Runnable runnable = nr0Var2.f;
                if (runnable != null) {
                    nm.r(runnable);
                }
                b.b.J(j3, b2, j5, new Object());
                if (nr0Var2.d) {
                    nr0Var2.e = true;
                    j2 = j5;
                } else {
                    j75Var.K(j3, b2, j5);
                    j2 = j5;
                    ex7 notificationCenter = b.getNotificationCenter();
                    or0 or0Var = new or0(j3, nr0Var2.b, b2);
                    b2 = b2;
                    notificationCenter.k(ex7.U5, or0Var);
                }
                ?? tLObject = new TLObject();
                tLObject.random_id = j2;
                ?? tLMethod = new TLMethod();
                tLMethod.peer = b.getMessagesController().n1(j3);
                tLMethod.action = tLObject;
                if (b2 != j) {
                    tLMethod.flags |= 1;
                    tLMethod.top_msg_id = (int) b2;
                }
                b.getConnectionsManager().sendRequestTyped(tLMethod, new lr0((byte) 0));
            }
        }
        yv1Var.v5(true);
    }

    @Override
    public final void L0() {
        int i;
        int i2;
        yv1 yv1Var = this.b;
        if (!yv1Var.l8() && (i = yv1Var.k4) != 6 && i != 8) {
            mk7 messagesController = yv1Var.getMessagesController();
            long j = yv1Var.q6;
            long j2 = yv1Var.w4;
            i2 = ((e) yv1Var).classGuid;
            messagesController.U4(0, i2, j, j2, null);
        }
    }

    @Override
    public final boolean M() {
        int i;
        yv1 yv1Var = this.b;
        if ((!yv1Var.getMessagesController().z2(yv1Var.a()) || yv1Var.B4) && (i = yv1Var.k4) != 9 && yv1Var.l4 > 0) {
            if (i != 0) {
                if (i == 3 && yv1Var.o7() == yv1Var.getUserConfig().e()) {
                    return true;
                }
                return false;
            }
            return true;
        }
        return false;
    }

    @Override
    public final void O0() {
        mpb mpbVar = this.b.w1;
        if (mpbVar != null) {
            mpbVar.e();
        }
    }

    @Override
    public final void Q0(int i) {
        int i2;
        int currentActionBarHeight = a.getCurrentActionBarHeight() + nm.M(72.0f);
        yv1 yv1Var = this.b;
        if (i < currentActionBarHeight) {
            yv1Var.w5 = false;
            if (yv1Var.w1.getVisibility() == 0) {
                yv1Var.w1.setVisibility(4);
            }
        } else {
            yv1Var.w5 = true;
            if (yv1Var.w1.getVisibility() == 4 && !yv1Var.isInPreviewMode()) {
                yv1Var.w1.setVisibility(0);
            }
        }
        yv1Var.x5 = !yv1Var.e0.Z0();
        if (yv1Var.e0.Z0()) {
            i2 = 65536;
        } else {
            i2 = 0;
        }
        int i3 = i + i2;
        if (this.a != i3) {
            yv1Var.h0 = 0;
        }
        this.a = i3;
    }

    @Override
    public final void R0() {
        int indexOfChild;
        int i;
        yv1 yv1Var = this.b;
        if (yv1Var.getParentActivity() != null) {
            if ((yv1Var.e != null || yv1Var.z8 != null) && yv1Var.fragmentView != null) {
                an5 an5Var = yv1Var.y2;
                if ((an5Var == null || !an5Var.c0) && (indexOfChild = yv1Var.q1.indexOfChild(yv1Var.Y)) != -1) {
                    try {
                        yv1Var.fragmentView.performHapticFeedback(3, 2);
                    } catch (Exception e) {
                        ug4.g(e, true);
                    }
                    an5 an5Var2 = yv1Var.y2;
                    if (an5Var2 == null) {
                        an5Var2 = yv1Var.D4(310.0f, 3, indexOfChild + 1, false);
                        yv1Var.y2 = an5Var2;
                    }
                    l2d l2dVar = yv1Var.z8;
                    if (l2dVar != null && l2dVar.voice_messages_forbidden) {
                        if (yv1Var.e0.g1) {
                            i = 2131743009;
                        } else {
                            i = 2131742931;
                        }
                        an5Var2.v(nm.X2(fj6.a0(null, null, i, yv1Var.f.first_name)));
                    } else if (!qe2.v(yv1Var.e) && !qe2.s(yv1Var.e)) {
                        if (!yv1Var.c5()) {
                            boolean z = yv1Var.e0.g1;
                            an5 an5Var3 = yv1Var.y2;
                            bxb bxbVar = yv1Var.e;
                            if (z) {
                                an5Var3.v(qe2.L(21, bxbVar));
                            } else {
                                an5Var3.v(qe2.L(20, bxbVar));
                            }
                        } else {
                            return;
                        }
                    } else if (qe2.P(20, yv1Var.e)) {
                        yv1Var.y2.v(fj6.M0(2131749196, null));
                    } else if (qe2.P(21, yv1Var.e)) {
                        yv1Var.y2.v(fj6.M0(2131749199, null));
                    } else if (qe2.P(7, yv1Var.e)) {
                        yv1Var.y2.v(fj6.M0(2131749202, null));
                    } else {
                        TLRPC.TL_chatBannedRights tL_chatBannedRights = yv1Var.e.banned_rights;
                        if (tL_chatBannedRights != null) {
                            boolean F1 = nm.F1(tL_chatBannedRights);
                            an5 an5Var4 = yv1Var.y2;
                            if (F1) {
                                an5Var4.v(fj6.M0(2131753908, null));
                            } else {
                                an5Var4.v(fj6.a0("AttachMediaRestricted", null, 2131753909, fj6.v(yv1Var.e.banned_rights.until_date)));
                            }
                        } else {
                            return;
                        }
                    }
                    View sendButton = yv1Var.e0.getSendButton();
                    View audioVideoButtonContainer = yv1Var.e0.getAudioVideoButtonContainer();
                    if (sendButton.getAlpha() < audioVideoButtonContainer.getAlpha()) {
                        sendButton = audioVideoButtonContainer;
                    }
                    yv1Var.y2.A(sendButton, true);
                }
            }
        }
    }

    @Override
    public final void T() {
        yv1 yv1Var = this.b;
        yv1Var.U9 = true;
        lu1 lu1Var = yv1Var.H0;
        if (lu1Var != null) {
            lu1Var.F(true);
        }
    }

    @Override
    public final void U() {
        this.b.Ka(0, false);
    }

    @Override
    public final void V() {
        yv1 yv1Var = this.b;
        oha sendMessagesHelper = yv1Var.getSendMessagesHelper();
        long j = yv1Var.q6;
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
            yv1Var.l(i4, 0, true, 0, true, 0);
        }
    }

    @Override
    public final void X0(boolean z) {
        yv1 yv1Var = this.b;
        View view = yv1Var.P2;
        if (view != null) {
            view.setVisibility(8);
        }
        yv1Var.y5 = !z;
    }

    @Override
    public final void a() {
        this.b.yd();
    }

    @Override
    public final void b() {
        mpb mpbVar = this.b.w1;
        if (mpbVar != null) {
            mpbVar.f();
        }
    }

    @Override
    public final boolean d() {
        return this.b.c5();
    }

    @Override
    public final int f() {
        return this.b.q1.J();
    }

    @Override
    public final void f0(int i) {
        int i2;
        if (i == 0) {
            i2 = 8;
        } else {
            i2 = 0;
        }
        yv1 yv1Var = this.b;
        if (yv1Var.v3.getVisibility() != i2) {
            yv1Var.v3.setVisibility(i2);
        }
    }

    @Override
    public final ukc g() {
        return null;
    }

    @Override
    public final void h() {
        boolean z;
        yv1 yv1Var = this.b;
        if (yv1Var.F0 != null) {
            yv1Var.h0 = yv1Var.e0.getBackgroundTop();
        }
        ls1 ls1Var = yv1Var.b2;
        if (ls1Var != null) {
            ls1Var.getAdapter().j0 = true;
        }
        if (yv1Var.M5 != null) {
            nm.i3(new jp1(this, (byte) 10), 30L);
        }
        if (yv1Var.e0.Z0()) {
            yv1Var.e0.V1();
            z = true;
        } else {
            z = false;
        }
        yv1Var.e0.M1(true, true, z);
        if (yv1Var.L5 != 0) {
            yv1Var.getConnectionsManager().cancelRequest(yv1Var.L5, true);
            yv1Var.L5 = 0;
        }
        yv1Var.Bd(0, true);
        yv1Var.hd(false);
        yv1Var.be(false);
    }

    @Override
    public final void i(float f) {
        int i = (f > 0.0f ? 1 : (f == 0.0f ? 0 : -1));
        yv1 yv1Var = this.b;
        if (i != 0) {
            yv1Var.W4 = true;
        }
        yv1Var.W7();
        yv1Var.Y7();
        yv1Var.Qd(false, false);
        yv1Var.q1.invalidate();
        o41 o41Var = o41.x;
        if (o41Var != null && yv1Var.nd != null) {
            o41Var.l();
        }
    }

    @Override
    public final int i0() {
        return this.b.q1.getHeight();
    }

    @Override
    public final void i1(int i, int i2, int i3, long j, long j2, boolean z) {
        boolean z2;
        yv1 yv1Var = this.b;
        boolean z3 = false;
        if (yv1Var.u3 == null && CameraView.isCameraAllowed() && yv1Var.getParentActivity() != null) {
            Activity parentActivity = yv1Var.getParentActivity();
            wv1 wv1Var = yv1Var.Na;
            int i4 = dy5.e;
            s sVar = new s(parentActivity, yv1Var, wv1Var, true);
            yv1Var.u3 = sVar;
            sVar.setAnimationCallback(new rm1(yv1Var, (byte) 7));
            yv1Var.u3.setTrimCallback(new rm1(yv1Var, (byte) 8));
            yv1Var.u3.setRecordingUiFrameCallback(new as1(yv1Var));
            yv1Var.u3.setClipToPadding(false);
            s sVar2 = yv1Var.u3;
            kn0 kn0Var = yv1Var.P;
            ur1 ur1Var = yv1Var.x;
            lff lffVar = sVar2.S1;
            ule uleVar = sVar2.h;
            if (uleVar != null && uleVar.a()) {
                z2 = true;
            } else {
                z2 = false;
            }
            cz czVar = new cz(sVar2, ur1Var, z2, (byte) 5);
            in0 c = kn0Var.c(lffVar, czVar, false);
            sVar2.Q2 = c;
            c.r(0);
            lffVar.setGlass(sVar2.Q2);
            View[] viewArr = {sVar2.N, sVar2.M, sVar2.Y0};
            for (int i5 = 0; i5 < 3; i5++) {
                View view = viewArr[i5];
                in0 c2 = kn0Var.c(view, czVar, false);
                c2.r(nm.M(3.0f));
                c2.s(nm.M(22.0f));
                view.setBackground(c2);
            }
            int indexOfChild = yv1Var.q1.indexOfChild(yv1Var.Y);
            if (indexOfChild < 0) {
                indexOfChild = yv1Var.q1.getChildCount();
            }
            yv1Var.q1.addView(yv1Var.u3, Math.min(indexOfChild + 1, yv1Var.q1.getChildCount()), euh.e(-1, -1, 51));
        }
        s sVar3 = yv1Var.u3;
        if (sVar3 != null) {
            if (i == 0) {
                sVar3.O();
                yv1Var.E0.I0();
                yv1Var.H0.O();
            } else if (i != 1 && i != 3 && i != 4) {
                if (i != 2) {
                    if (i != 5) {
                        return;
                    }
                } else {
                    z3 = true;
                }
                sVar3.l(z3);
            } else {
                sVar3.K(i, i2, i3, j, j2, z);
            }
        }
    }

    @Override
    public final void k(boolean z) {
        int i;
        int i2;
        yv1 yv1Var = this.b;
        if (z) {
            Activity parentActivity = yv1Var.getParentActivity();
            i2 = ((e) yv1Var).classGuid;
            nm.l3(parentActivity, i2);
            yv1Var.fragmentView.requestLayout();
            return;
        }
        Activity parentActivity2 = yv1Var.getParentActivity();
        i = ((e) yv1Var).classGuid;
        nm.a3(parentActivity2, i);
    }

    @Override
    public final TL_stories.StoryItem k0() {
        return null;
    }

    @Override
    public final void l() {
        this.b.Qc(true, false);
    }

    @Override
    public final void m() {
        mpb mpbVar = this.b.w1;
        if (mpbVar != null) {
            mpbVar.e();
        }
    }

    @Override
    public final boolean m0(long j) {
        return false;
    }

    @Override
    public final boolean n0() {
        s sVar = this.b.u3;
        if (sVar != null && sVar.z()) {
            return true;
        }
        return false;
    }

    @Override
    public final void o(CharSequence charSequence, boolean z, int i, int i2, long j) {
        t34 t34Var;
        dc7 dc7Var;
        int i3;
        long j2;
        hc7 hc7Var;
        fc7 fc7Var;
        boolean z2;
        TLRPC.Message message;
        fc7 fc7Var2;
        yv1 yv1Var = this.b;
        ArrayList arrayList = yv1Var.R6;
        if (yv1Var.F0 != null) {
            yv1Var.h0 = yv1Var.e0.getBackgroundTop();
        }
        ls1 ls1Var = yv1Var.b2;
        if (ls1Var != null && ls1Var.getAdapter() != null) {
            yv1Var.b2.getAdapter().x.a(charSequence);
        }
        if (i != 0) {
            int i4 = yv1Var.l4;
            if (i4 == -1) {
                yv1Var.l4 = 0;
                i4 = 0;
            }
            if (charSequence != null) {
                yv1Var.l4 = i4 + 1;
            }
            hc7 hc7Var2 = yv1Var.C5;
            if (hc7Var2 != null && (fc7Var2 = hc7Var2.b) != null && !fc7Var2.e.isEmpty()) {
                yv1Var.l4 = yv1Var.C5.b.e.size() + yv1Var.l4;
            }
            yv1Var.Hd(false);
        }
        if (!TextUtils.isEmpty(charSequence) && (hc7Var = yv1Var.C5) != null && (fc7Var = hc7Var.b) != null && !fc7Var.e.isEmpty() && yv1Var.C5.d == null && j <= 0) {
            ArrayList arrayList2 = new ArrayList();
            yv1Var.C5.b.b(arrayList2);
            if (arrayList2.size() > 0) {
                z2 = true;
            } else {
                z2 = false;
            }
            ukc C1 = yv1Var.getMessagesController().C1(yv1Var.q6);
            int i5 = 0;
            while (true) {
                if (i5 >= arrayList2.size()) {
                    break;
                }
                dc7 dc7Var2 = (dc7) arrayList2.get(i5);
                if (dc7Var2 != null && (message = dc7Var2.k) != null && !dc7.L5(message.peer_id, C1)) {
                    z2 = false;
                    break;
                }
                i5++;
            }
            if (z2) {
                o41 I = v41.b0(yv1Var).I(2131624064, fj6.M0(2131743721, null), fj6.M0(2131743720, null));
                lc9 lc9Var = ((l41) I.e).a;
                lc9Var.setScaleX(1.8f);
                lc9Var.setScaleY(1.8f);
                I.k(true);
            }
        }
        if (qe2.c0(yv1Var.e) && !yv1Var.B4 && (dc7Var = yv1Var.K5) != null) {
            TLRPC.TL_forumTopic tL_forumTopic = dc7Var.j1;
            if (tL_forumTopic == null) {
                i3 = ((e) yv1Var).currentAccount;
                j2 = dc7.j2(i3, yv1Var.K5.k, true, false);
            } else {
                j2 = tL_forumTopic.id;
            }
            long j3 = j2;
            if (j3 != 0) {
                yv1Var.getMediaDataController().G(yv1Var.q6, j3, false);
            }
        }
        yv1Var.rc(false, null, null, null, null, z, i, null, false, j, null, true);
        ts1 ts1Var = yv1Var.e0;
        if (ts1Var != null && ts1Var.getEmojiView() != null && (t34Var = yv1Var.e0.getEmojiView().X0) != null) {
            if (t34Var.e) {
                mk7.w1(t34Var.a).U4(2, 0, t34Var.b, t34Var.c, null);
            }
            t34Var.f = -1L;
        }
        if (!yv1Var.getMessagesController().R3() && yv1Var.getMessagesController().M3 <= 0 && yv1Var.getMessagesController().g4 < 2 && !yv1Var.getUserConfig().p() && !TextUtils.isEmpty(charSequence) && arrayList != null) {
            for (int i6 = 1; i6 < Math.min(5, arrayList.size()); i6++) {
                dc7 dc7Var3 = (dc7) arrayList.get(i6);
                if (dc7Var3 != null && !dc7Var3.c4() && ((dc7.f5(dc7Var3.k) || dc7Var3.u4()) && dc7Var3.k.media_unread)) {
                    a1f.z(dc7Var3, true);
                }
            }
        }
    }

    @Override
    public final void o0(CharSequence charSequence, boolean z, boolean z2) {
        boolean z3;
        CharSequence charSequence2;
        long j;
        an5 an5Var;
        dxb dxbVar;
        MediaController x = MediaController.x();
        boolean isEmpty = TextUtils.isEmpty(charSequence);
        boolean z4 = false;
        yv1 yv1Var = this.b;
        if (isEmpty && !yv1Var.e0.Y0()) {
            z3 = false;
        } else {
            z3 = true;
        }
        x.Q = z3;
        ls1 ls1Var = yv1Var.b2;
        if (ls1Var != null && ls1Var.getAdapter() != null) {
            charSequence2 = charSequence;
            yv1Var.b2.getAdapter().U(charSequence2, yv1Var.e0.getCursorPosition(), yv1Var.R6, false, false);
        } else {
            charSequence2 = charSequence;
        }
        ay4 ay4Var = yv1Var.g6;
        if (ay4Var != null) {
            nm.r(ay4Var);
            yv1Var.g6 = null;
        }
        bxb bxbVar = yv1Var.e;
        if (bxbVar == null || qe2.m(bxbVar)) {
            ts1 ts1Var = yv1Var.e0;
            if (ts1Var.Q3 && (!ts1Var.Y0() || !yv1Var.e0.S2)) {
                if (z) {
                    yv1Var.Fb(charSequence2, true);
                } else {
                    yv1Var.f5(charSequence2);
                    ay4 ay4Var2 = new ay4((Object) this, (Object) charSequence2, false, (byte) 4);
                    yv1Var.g6 = ay4Var2;
                    if (nm.S == null) {
                        j = 3000;
                    } else {
                        j = 1000;
                    }
                    nm.i3(ay4Var2, j);
                }
            }
        }
        ct1 ct1Var = yv1Var.gb;
        if (ct1Var != null) {
            ArrayList arrayList = ct1Var.J;
            for (int i = 0; i < arrayList.size(); i++) {
                ((rz3) arrayList.get(i)).n = true;
            }
        }
        we9 we9Var = we9.B;
        if (we9Var != null) {
            we9Var.l = true;
        }
        we9 we9Var2 = we9.C;
        if (we9Var2 != null) {
            we9Var2.l = true;
        }
        if (!z2) {
            an5 an5Var2 = yv1Var.z2;
            if ((an5Var2 != null && an5Var2.c0) || ((an5Var = yv1Var.B2) != null && an5Var.c0)) {
                if (an5Var2 != null) {
                    an5Var2.f(true);
                }
                an5 an5Var3 = yv1Var.B2;
                if (an5Var3 != null) {
                    an5Var3.f(true);
                    return;
                }
                return;
            }
            hn1 hn1Var = yv1Var.xb;
            if (faf.D(yv1Var.f) || ((dxbVar = yv1Var.y8) != null && dxbVar.slowmode_next_send_date > 0 && yv1Var.k4 == 0)) {
                z4 = true;
            }
            if (!yv1Var.C2 && !yv1Var.A2 && !z4 && apa.K < 3 && !yv1Var.e0.Y0()) {
                nm.r(hn1Var);
                nm.i3(hn1Var, 4000L);
            }
        }
    }

    @Override
    public final void p0() {
        s sVar = this.b.u3;
        if (sVar != null) {
            sVar.Z();
        }
    }

    @Override
    public final i9d q() {
        return this.b.Qa;
    }

    @Override
    public final void q1() {
        yv1 yv1Var = this.b;
        an5 an5Var = yv1Var.z2;
        if (an5Var != null) {
            an5Var.f(true);
        }
        an5 an5Var2 = yv1Var.B2;
        if (an5Var2 != null) {
            an5Var2.f(true);
        }
    }

    @Override
    public final boolean t0() {
        yv1 yv1Var = this.b;
        k2d k2dVar = yv1Var.f;
        if (k2dVar != null && !faf.D(k2dVar) && !yv1Var.f.bot && yv1Var.h == null && yv1Var.k4 == 0) {
            return true;
        }
        return false;
    }

    @Override
    public final void u1() {
        a aVar;
        yv1 yv1Var = this.b;
        aVar = ((e) yv1Var).actionBar;
        if (!aVar.r0) {
            r7 r7Var = yv1Var.n0;
            if (r7Var != null) {
                r7Var.setVisibility(0);
            }
            q6 q6Var = yv1Var.k0;
            if (q6Var != null) {
                q6Var.e(8);
            }
            vs2 vs2Var = yv1Var.j0;
            if (vs2Var != null) {
                vs2Var.b(false);
            }
        }
    }

    @Override
    public final void v(float f, int i) {
        s sVar = this.b.u3;
        if (sVar != null) {
            sVar.n(f, i);
        }
    }

    @Override
    public final void v1() {
        yv1 yv1Var = this.b;
        x51 x51Var = yv1Var.c2;
        if (x51Var != null) {
            x51Var.U0(0, null);
        }
        yv1Var.xa();
    }

    @Override
    public final void x() {
        boolean z;
        yv1 yv1Var = this.b;
        ts1 ts1Var = yv1Var.e0;
        boolean z2 = ts1Var.r4;
        pz1 pz1Var = ts1Var.Y0;
        boolean z3 = false;
        if (pz1Var != null && pz1Var.getCurrentPage() == 0) {
            z = true;
        } else {
            z = false;
        }
        fo0 fo0Var = yv1Var.Od;
        if (z2 && !z) {
            z3 = true;
        }
        fo0Var.a(z3, true);
    }

    @Override
    public final void y(boolean z) {
        this.b.Qc(false, z);
    }
}
