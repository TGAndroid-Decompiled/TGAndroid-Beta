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
public final class mu1 implements yz1 {
    public int a;
    public final yv1 b;

    public mu1(yv1 yv1Var) {
        this.b = yv1Var;
    }

    @Override
    public final void A0() {
        this.b.Z4();
    }

    @Override
    public final void B() {
        enb enbVar = this.b.w1;
        if (enbVar != null) {
            enbVar.f();
        }
    }

    @Override
    public final void B0() {
        boolean z;
        boolean z2;
        int i;
        float f;
        int i2;
        yv1 yv1Var = this.b;
        yv1Var.p5();
        rs1 rs1Var = yv1Var.e0;
        boolean z3 = rs1Var.r4;
        oz1 oz1Var = rs1Var.Y0;
        if (oz1Var != null && oz1Var.getCurrentPage() == 0) {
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
            n41 n41Var = n41.x;
            if (n41Var != null && n41Var.m) {
                n41Var.b();
            }
        } else {
            Activity parentActivity2 = yv1Var.getParentActivity();
            i = ((e) yv1Var).classGuid;
            nm.a3(parentActivity2, i);
        }
        js1 js1Var = yv1Var.b2;
        float f2 = 0.0f;
        if (js1Var != null) {
            ViewPropertyAnimator animate = js1Var.animate();
            if (!z3 && !yv1Var.isInPreviewMode()) {
                f = 1.0f;
            } else {
                f = 0.0f;
            }
            animate.alpha(f).setInterpolator(h63.f).start();
        }
        enb enbVar = yv1Var.w1;
        if (enbVar != null) {
            enbVar.setVisibility(0);
            ViewPropertyAnimator animate2 = yv1Var.w1.animate();
            if (!z3 && !yv1Var.isInPreviewMode()) {
                f2 = 1.0f;
            }
            animate2.alpha(f2).setInterpolator(h63.f).withEndAction(new a6f(this, z3, (byte) 9)).start();
        }
    }

    @Override
    public final pv1 D() {
        return this.b.I5;
    }

    @Override
    public final void D0(View view, CharSequence charSequence, boolean z) {
        yv1 yv1Var = this.b;
        yv1Var.Kc(view, charSequence, z);
        r7 r7Var = yv1Var.n0;
        if (r7Var != null && r7Var.getVisibility() != 0) {
            yv1Var.n0.setVisibility(0);
            q6 q6Var = yv1Var.k0;
            if (q6Var != null) {
                q6Var.e(8);
            }
            us2 us2Var = yv1Var.j0;
            if (us2Var != null) {
                us2Var.b(false);
            }
        }
    }

    @Override
    public final void F0(CharSequence charSequence) {
        this.b.Fb(charSequence, true);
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
            us2 us2Var = yv1Var.j0;
            if (us2Var != null) {
                us2Var.b(true);
            }
        }
    }

    @Override
    public final boolean I0() {
        za7 za7Var;
        bb7 bb7Var = this.b.C5;
        if (bb7Var != null && (za7Var = bb7Var.b) != null && !za7Var.e.isEmpty()) {
            return true;
        }
        return false;
    }

    @Override
    public final void J0() {
        int i;
        long j;
        long j2;
        yv1 yv1Var = this.b;
        i = ((e) yv1Var).currentAccount;
        sr0 b = sr0.b(i);
        long j3 = yv1Var.q6;
        long b2 = (int) yv1Var.b();
        i75 i75Var = b.a;
        LongSparseArray z = i75Var.z(j3, b2);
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
                    i75Var.K(j3, b2, j5);
                    j2 = j5;
                    yv7 notificationCenter = b.getNotificationCenter();
                    or0 or0Var = new or0(j3, nr0Var2.b, b2);
                    b2 = b2;
                    notificationCenter.k(yv7.U5, or0Var);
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
    public final void K0() {
        int i;
        int i2;
        yv1 yv1Var = this.b;
        if (!yv1Var.l8() && (i = yv1Var.k4) != 6 && i != 8) {
            gj7 messagesController = yv1Var.getMessagesController();
            long j = yv1Var.q6;
            long j2 = yv1Var.w4;
            i2 = ((e) yv1Var).classGuid;
            messagesController.W4(0, i2, j, j2, null);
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
    public final void N0() {
        enb enbVar = this.b.w1;
        if (enbVar != null) {
            enbVar.e();
        }
    }

    @Override
    public final void O0(int i) {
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
    public final void Q0() {
        int indexOfChild;
        int i;
        yv1 yv1Var = this.b;
        if (yv1Var.getParentActivity() != null) {
            if ((yv1Var.e != null || yv1Var.z8 != null) && yv1Var.fragmentView != null) {
                ym5 ym5Var = yv1Var.y2;
                if ((ym5Var == null || !ym5Var.c0) && (indexOfChild = yv1Var.q1.indexOfChild(yv1Var.Y)) != -1) {
                    try {
                        yv1Var.fragmentView.performHapticFeedback(3, 2);
                    } catch (Exception e) {
                        tg4.g(e, true);
                    }
                    ym5 ym5Var2 = yv1Var.y2;
                    if (ym5Var2 == null) {
                        ym5Var2 = yv1Var.D4(310.0f, 3, indexOfChild + 1, false);
                        yv1Var.y2 = ym5Var2;
                    }
                    rzc rzcVar = yv1Var.z8;
                    if (rzcVar != null && rzcVar.voice_messages_forbidden) {
                        if (yv1Var.e0.g1) {
                            i = 2131743043;
                        } else {
                            i = 2131742966;
                        }
                        ym5Var2.v(nm.X2(ki6.a0(null, null, i, yv1Var.f.first_name)));
                    } else if (!pe2.v(yv1Var.e) && !pe2.s(yv1Var.e)) {
                        if (!yv1Var.c5()) {
                            boolean z = yv1Var.e0.g1;
                            ym5 ym5Var3 = yv1Var.y2;
                            tub tubVar = yv1Var.e;
                            if (z) {
                                ym5Var3.v(pe2.L(21, tubVar));
                            } else {
                                ym5Var3.v(pe2.L(20, tubVar));
                            }
                        } else {
                            return;
                        }
                    } else if (pe2.P(20, yv1Var.e)) {
                        yv1Var.y2.v(ki6.M0(2131749196, null));
                    } else if (pe2.P(21, yv1Var.e)) {
                        yv1Var.y2.v(ki6.M0(2131749199, null));
                    } else if (pe2.P(7, yv1Var.e)) {
                        yv1Var.y2.v(ki6.M0(2131749202, null));
                    } else {
                        TLRPC.TL_chatBannedRights tL_chatBannedRights = yv1Var.e.banned_rights;
                        if (tL_chatBannedRights != null) {
                            boolean F1 = nm.F1(tL_chatBannedRights);
                            ym5 ym5Var4 = yv1Var.y2;
                            if (F1) {
                                ym5Var4.v(ki6.M0(2131753908, null));
                            } else {
                                ym5Var4.v(ki6.a0("AttachMediaRestricted", null, 2131753909, ki6.v(yv1Var.e.banned_rights.until_date)));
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
    public final void R0(boolean z) {
        yv1 yv1Var = this.b;
        View view = yv1Var.P2;
        if (view != null) {
            view.setVisibility(8);
        }
        yv1Var.y5 = !z;
    }

    @Override
    public final void S() {
        yv1 yv1Var = this.b;
        yv1Var.U9 = true;
        ku1 ku1Var = yv1Var.H0;
        if (ku1Var != null) {
            ku1Var.F(true);
        }
    }

    @Override
    public final void U() {
        this.b.Ka(0, false);
    }

    @Override
    public final void V() {
        yv1 yv1Var = this.b;
        vfa sendMessagesHelper = yv1Var.getSendMessagesHelper();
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
    public final void a() {
        this.b.wd();
    }

    @Override
    public final void a0(int i) {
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
    public final void b() {
        enb enbVar = this.b.w1;
        if (enbVar != null) {
            enbVar.f();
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
    public final cic g() {
        return null;
    }

    @Override
    public final int g0() {
        return this.b.q1.getHeight();
    }

    @Override
    public final void h() {
        boolean z;
        yv1 yv1Var = this.b;
        if (yv1Var.F0 != null) {
            yv1Var.h0 = yv1Var.e0.getBackgroundTop();
        }
        js1 js1Var = yv1Var.b2;
        if (js1Var != null) {
            js1Var.getAdapter().j0 = true;
        }
        if (yv1Var.M5 != null) {
            nm.i3(new ep1(this, (byte) 10), 30L);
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
        yv1Var.zd(0, true);
        yv1Var.fd(false);
        yv1Var.Zd(false);
    }

    @Override
    public final void h1(int i, int i2, int i3, long j, long j2, boolean z) {
        boolean z2;
        yv1 yv1Var = this.b;
        boolean z3 = false;
        if (yv1Var.u3 == null && CameraView.isCameraAllowed() && yv1Var.getParentActivity() != null) {
            Activity parentActivity = yv1Var.getParentActivity();
            wv1 wv1Var = yv1Var.Na;
            int i4 = cy5.e;
            s sVar = new s(parentActivity, yv1Var, wv1Var, true);
            yv1Var.u3 = sVar;
            sVar.setAnimationCallback(new qm1(yv1Var, (byte) 7));
            yv1Var.u3.setTrimCallback(new qm1(yv1Var, (byte) 8));
            yv1Var.u3.setRecordingUiFrameCallback(new yr1(yv1Var));
            yv1Var.u3.setClipToPadding(false);
            s sVar2 = yv1Var.u3;
            kn0 kn0Var = yv1Var.P;
            sr1 sr1Var = yv1Var.x;
            pbf pbfVar = sVar2.R1;
            wie wieVar = sVar2.h;
            if (wieVar != null && wieVar.a()) {
                z2 = true;
            } else {
                z2 = false;
            }
            cz czVar = new cz(sVar2, sr1Var, z2, (byte) 5);
            in0 c = kn0Var.c(pbfVar, czVar, false);
            sVar2.P2 = c;
            c.r(0);
            pbfVar.setGlass(sVar2.P2);
            View[] viewArr = {sVar2.M, sVar2.L, sVar2.X0};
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
            yv1Var.q1.addView(yv1Var.u3, Math.min(indexOfChild + 1, yv1Var.q1.getChildCount()), nqh.e(-1, -1, 51));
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
    public final void i(float f) {
        int i = (f > 0.0f ? 1 : (f == 0.0f ? 0 : -1));
        yv1 yv1Var = this.b;
        if (i != 0) {
            yv1Var.W4 = true;
        }
        yv1Var.W7();
        yv1Var.Y7();
        yv1Var.Od(false, false);
        yv1Var.q1.invalidate();
        n41 n41Var = n41.x;
        if (n41Var != null && yv1Var.nd != null) {
            n41Var.l();
        }
    }

    @Override
    public final TL_stories.StoryItem j0() {
        return null;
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
    public final void l() {
        this.b.Oc(true, false);
    }

    @Override
    public final boolean l0(long j) {
        return false;
    }

    @Override
    public final void l1() {
        yv1 yv1Var = this.b;
        ym5 ym5Var = yv1Var.z2;
        if (ym5Var != null) {
            ym5Var.f(true);
        }
        ym5 ym5Var2 = yv1Var.B2;
        if (ym5Var2 != null) {
            ym5Var2.f(true);
        }
    }

    @Override
    public final void m() {
        enb enbVar = this.b.w1;
        if (enbVar != null) {
            enbVar.e();
        }
    }

    @Override
    public final void o(CharSequence charSequence, boolean z, int i, int i2, long j) {
        s34 s34Var;
        xa7 xa7Var;
        int i3;
        long j2;
        bb7 bb7Var;
        za7 za7Var;
        boolean z2;
        TLRPC.Message message;
        za7 za7Var2;
        yv1 yv1Var = this.b;
        ArrayList arrayList = yv1Var.R6;
        if (yv1Var.F0 != null) {
            yv1Var.h0 = yv1Var.e0.getBackgroundTop();
        }
        js1 js1Var = yv1Var.b2;
        if (js1Var != null && js1Var.getAdapter() != null) {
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
            bb7 bb7Var2 = yv1Var.C5;
            if (bb7Var2 != null && (za7Var2 = bb7Var2.b) != null && !za7Var2.e.isEmpty()) {
                yv1Var.l4 = yv1Var.C5.b.e.size() + yv1Var.l4;
            }
            yv1Var.Fd(false);
        }
        if (!TextUtils.isEmpty(charSequence) && (bb7Var = yv1Var.C5) != null && (za7Var = bb7Var.b) != null && !za7Var.e.isEmpty() && yv1Var.C5.d == null && j <= 0) {
            ArrayList arrayList2 = new ArrayList();
            yv1Var.C5.b.b(arrayList2);
            if (arrayList2.size() > 0) {
                z2 = true;
            } else {
                z2 = false;
            }
            cic C1 = yv1Var.getMessagesController().C1(yv1Var.q6);
            int i5 = 0;
            while (true) {
                if (i5 >= arrayList2.size()) {
                    break;
                }
                xa7 xa7Var2 = (xa7) arrayList2.get(i5);
                if (xa7Var2 != null && (message = xa7Var2.k) != null && !xa7.K5(message.peer_id, C1)) {
                    z2 = false;
                    break;
                }
                i5++;
            }
            if (z2) {
                n41 I = u41.b0(yv1Var).I(2131624064, ki6.M0(2131743755, null), ki6.M0(2131743754, null));
                sa9 sa9Var = ((k41) I.e).a;
                sa9Var.setScaleX(1.8f);
                sa9Var.setScaleY(1.8f);
                I.k(true);
            }
        }
        if (pe2.c0(yv1Var.e) && !yv1Var.B4 && (xa7Var = yv1Var.K5) != null) {
            TLRPC.TL_forumTopic tL_forumTopic = xa7Var.j1;
            if (tL_forumTopic == null) {
                i3 = ((e) yv1Var).currentAccount;
                j2 = xa7.j2(i3, yv1Var.K5.k, true, false);
            } else {
                j2 = tL_forumTopic.id;
            }
            long j3 = j2;
            if (j3 != 0) {
                yv1Var.getMediaDataController().G(yv1Var.q6, j3, false);
            }
        }
        yv1Var.pc(false, null, null, null, null, z, i, null, false, j, null, true);
        rs1 rs1Var = yv1Var.e0;
        if (rs1Var != null && rs1Var.getEmojiView() != null && (s34Var = yv1Var.e0.getEmojiView().X0) != null) {
            if (s34Var.e) {
                gj7.w1(s34Var.a).W4(2, 0, s34Var.b, s34Var.c, null);
            }
            s34Var.f = -1L;
        }
        if (!yv1Var.getMessagesController().T3() && yv1Var.getMessagesController().M3 <= 0 && yv1Var.getMessagesController().g4 < 2 && !yv1Var.getUserConfig().p() && !TextUtils.isEmpty(charSequence) && arrayList != null) {
            for (int i6 = 1; i6 < Math.min(5, arrayList.size()); i6++) {
                xa7 xa7Var3 = (xa7) arrayList.get(i6);
                if (xa7Var3 != null && !xa7Var3.b4() && ((xa7.e5(xa7Var3.k) || xa7Var3.t4()) && xa7Var3.k.media_unread)) {
                    xxe.z(xa7Var3, true);
                }
            }
        }
    }

    @Override
    public final boolean o0() {
        s sVar = this.b.u3;
        if (sVar != null && sVar.z()) {
            return true;
        }
        return false;
    }

    @Override
    public final void p0(CharSequence charSequence, boolean z, boolean z2) {
        boolean z3;
        CharSequence charSequence2;
        long j;
        ym5 ym5Var;
        vub vubVar;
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
        js1 js1Var = yv1Var.b2;
        if (js1Var != null && js1Var.getAdapter() != null) {
            charSequence2 = charSequence;
            yv1Var.b2.getAdapter().U(charSequence2, yv1Var.e0.getCursorPosition(), yv1Var.R6, false, false);
        } else {
            charSequence2 = charSequence;
        }
        zx4 zx4Var = yv1Var.g6;
        if (zx4Var != null) {
            nm.r(zx4Var);
            yv1Var.g6 = null;
        }
        tub tubVar = yv1Var.e;
        if (tubVar == null || pe2.m(tubVar)) {
            rs1 rs1Var = yv1Var.e0;
            if (rs1Var.Q3 && (!rs1Var.Y0() || !yv1Var.e0.S2)) {
                if (z) {
                    yv1Var.Fb(charSequence2, true);
                } else {
                    yv1Var.f5(charSequence2);
                    zx4 zx4Var2 = new zx4((Object) this, (Object) charSequence2, false, (byte) 4);
                    yv1Var.g6 = zx4Var2;
                    if (nm.S == null) {
                        j = 3000;
                    } else {
                        j = 1000;
                    }
                    nm.i3(zx4Var2, j);
                }
            }
        }
        at1 at1Var = yv1Var.gb;
        if (at1Var != null) {
            ArrayList arrayList = at1Var.J;
            for (int i = 0; i < arrayList.size(); i++) {
                ((qz3) arrayList.get(i)).n = true;
            }
        }
        ed9 ed9Var = ed9.B;
        if (ed9Var != null) {
            ed9Var.l = true;
        }
        ed9 ed9Var2 = ed9.C;
        if (ed9Var2 != null) {
            ed9Var2.l = true;
        }
        if (!z2) {
            ym5 ym5Var2 = yv1Var.z2;
            if ((ym5Var2 != null && ym5Var2.c0) || ((ym5Var = yv1Var.B2) != null && ym5Var.c0)) {
                if (ym5Var2 != null) {
                    ym5Var2.f(true);
                }
                ym5 ym5Var3 = yv1Var.B2;
                if (ym5Var3 != null) {
                    ym5Var3.f(true);
                    return;
                }
                return;
            }
            gn1 gn1Var = yv1Var.xb;
            if (n6f.D(yv1Var.f) || ((vubVar = yv1Var.y8) != null && vubVar.slowmode_next_send_date > 0 && yv1Var.k4 == 0)) {
                z4 = true;
            }
            if (!yv1Var.C2 && !yv1Var.A2 && !z4 && fna.K < 3 && !yv1Var.e0.Y0()) {
                nm.r(gn1Var);
                nm.i3(gn1Var, 4000L);
            }
        }
    }

    @Override
    public final o6d q() {
        return this.b.Qa;
    }

    @Override
    public final void q0() {
        s sVar = this.b.u3;
        if (sVar != null) {
            sVar.Z();
        }
    }

    @Override
    public final void r1() {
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
            us2 us2Var = yv1Var.j0;
            if (us2Var != null) {
                us2Var.b(false);
            }
        }
    }

    @Override
    public final boolean u0() {
        yv1 yv1Var = this.b;
        qzc qzcVar = yv1Var.f;
        if (qzcVar != null && !n6f.D(qzcVar) && !yv1Var.f.bot && yv1Var.h == null && yv1Var.k4 == 0) {
            return true;
        }
        return false;
    }

    @Override
    public final void u1() {
        yv1 yv1Var = this.b;
        w51 w51Var = yv1Var.c2;
        if (w51Var != null) {
            w51Var.U0(0, null);
        }
        yv1Var.xa();
    }

    @Override
    public final void v(float f, int i) {
        s sVar = this.b.u3;
        if (sVar != null) {
            sVar.n(f, i);
        }
    }

    @Override
    public final void x() {
        boolean z;
        yv1 yv1Var = this.b;
        rs1 rs1Var = yv1Var.e0;
        boolean z2 = rs1Var.r4;
        oz1 oz1Var = rs1Var.Y0;
        boolean z3 = false;
        if (oz1Var != null && oz1Var.getCurrentPage() == 0) {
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
        this.b.Oc(false, z);
    }

    @Override
    public final void z0() {
        int i;
        yv1 yv1Var = this.b;
        Activity parentActivity = yv1Var.getParentActivity();
        i = ((e) yv1Var).currentAccount;
        long j = yv1Var.q6;
        hd7 hd7Var = yv1Var.D5;
        if (hd7Var == null) {
            hd7Var = hd7.a();
        }
        new gd7(parentActivity, i, j, hd7Var, yv1Var, yv1Var.getResourceProvider(), 0, new rm1(yv1Var, (byte) 10)).show();
    }
}
