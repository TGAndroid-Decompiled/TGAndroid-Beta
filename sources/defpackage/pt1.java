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
import org.telegram.ui.ActionBar.a;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.s;
public final class pt1 implements vy1 {
    public int a;
    public final wu1 b;

    public pt1(wu1 wu1Var) {
        this.b = wu1Var;
    }

    @Override
    public final void B0() {
        this.b.Z4();
    }

    @Override
    public final void D() {
        this.b.Qc(true, false);
    }

    @Override
    public final void E0() {
        boolean z;
        boolean z2;
        int i;
        float f;
        int i2;
        wu1 wu1Var = this.b;
        wu1Var.p5();
        xr1 xr1Var = wu1Var.e0;
        boolean z3 = xr1Var.r4;
        ny1 ny1Var = xr1Var.Y0;
        if (ny1Var != null && ny1Var.getCurrentPage() == 0) {
            z = true;
        } else {
            z = false;
        }
        zn0 zn0Var = wu1Var.Od;
        if (z3 && !z) {
            z2 = true;
        } else {
            z2 = false;
        }
        zn0Var.a(z2, true);
        if (z3) {
            Activity parentActivity = wu1Var.getParentActivity();
            i2 = ((e) wu1Var).classGuid;
            pm.l3(parentActivity, i2);
            c41 c41Var = c41.x;
            if (c41Var != null && c41Var.m) {
                c41Var.b();
            }
        } else {
            Activity parentActivity2 = wu1Var.getParentActivity();
            i = ((e) wu1Var).classGuid;
            pm.a3(parentActivity2, i);
        }
        qr1 qr1Var = wu1Var.b2;
        float f2 = 0.0f;
        if (qr1Var != null) {
            ViewPropertyAnimator animate = qr1Var.animate();
            if (!z3 && !wu1Var.isInPreviewMode()) {
                f = 1.0f;
            } else {
                f = 0.0f;
            }
            animate.alpha(f).setInterpolator(t43.f).start();
        }
        bib bibVar = wu1Var.w1;
        if (bibVar != null) {
            bibVar.setVisibility(0);
            ViewPropertyAnimator animate2 = wu1Var.w1.animate();
            if (!z3 && !wu1Var.isInPreviewMode()) {
                f2 = 1.0f;
            }
            animate2.alpha(f2).setInterpolator(t43.f).withEndAction(new yhf(this, z3, (byte) 9)).start();
        }
    }

    @Override
    public final void H0(View view, CharSequence charSequence, boolean z) {
        wu1 wu1Var = this.b;
        wu1Var.Mc(view, charSequence, z);
        t7 t7Var = wu1Var.n0;
        if (t7Var != null && t7Var.getVisibility() != 0) {
            wu1Var.n0.setVisibility(0);
            s6 s6Var = wu1Var.k0;
            if (s6Var != null) {
                s6Var.e(8);
            }
            fr2 fr2Var = wu1Var.j0;
            if (fr2Var != null) {
                fr2Var.b(false);
            }
        }
    }

    @Override
    public final void I() {
        bib bibVar = this.b.w1;
        if (bibVar != null) {
            bibVar.e();
        }
    }

    @Override
    public final void K(CharSequence charSequence, boolean z, int i, int i2, long j) {
        z14 z14Var;
        z77 z77Var;
        int i3;
        long j2;
        d87 d87Var;
        b87 b87Var;
        boolean z2;
        fac facVar;
        b87 b87Var2;
        wu1 wu1Var = this.b;
        ArrayList arrayList = wu1Var.R6;
        if (wu1Var.F0 != null) {
            wu1Var.h0 = wu1Var.e0.getBackgroundTop();
        }
        qr1 qr1Var = wu1Var.b2;
        if (qr1Var != null && qr1Var.getAdapter() != null) {
            wu1Var.b2.getAdapter().x.a(charSequence);
        }
        if (i != 0) {
            int i4 = wu1Var.l4;
            if (i4 == -1) {
                wu1Var.l4 = 0;
                i4 = 0;
            }
            if (charSequence != null) {
                wu1Var.l4 = i4 + 1;
            }
            d87 d87Var2 = wu1Var.C5;
            if (d87Var2 != null && (b87Var2 = d87Var2.b) != null && !b87Var2.e.isEmpty()) {
                wu1Var.l4 = wu1Var.C5.b.e.size() + wu1Var.l4;
            }
            wu1Var.Hd(false);
        }
        if (!TextUtils.isEmpty(charSequence) && (d87Var = wu1Var.C5) != null && (b87Var = d87Var.b) != null && !b87Var.e.isEmpty() && wu1Var.C5.d == null && j <= 0) {
            ArrayList arrayList2 = new ArrayList();
            wu1Var.C5.b.b(arrayList2);
            if (arrayList2.size() > 0) {
                z2 = true;
            } else {
                z2 = false;
            }
            bnc C1 = wu1Var.getMessagesController().C1(wu1Var.q6);
            int i5 = 0;
            while (true) {
                if (i5 >= arrayList2.size()) {
                    break;
                }
                z77 z77Var2 = (z77) arrayList2.get(i5);
                if (z77Var2 != null && (facVar = z77Var2.k) != null && !z77.L5(facVar.peer_id, C1)) {
                    z2 = false;
                    break;
                }
                i5++;
            }
            if (z2) {
                c41 I = j41.b0(wu1Var).I(2131624064, rf6.M0(2131743719, null), rf6.M0(2131743718, null));
                d79 d79Var = ((z31) I.e).a;
                d79Var.setScaleX(1.8f);
                d79Var.setScaleY(1.8f);
                I.k(true);
            }
        }
        if (gd2.c0(wu1Var.e) && !wu1Var.B4 && (z77Var = wu1Var.K5) != null) {
            fyb fybVar = z77Var.j1;
            if (fybVar == null) {
                i3 = ((e) wu1Var).currentAccount;
                j2 = z77.j2(i3, wu1Var.K5.k, true, false);
            } else {
                j2 = fybVar.id;
            }
            long j3 = j2;
            if (j3 != 0) {
                wu1Var.getMediaDataController().G(wu1Var.q6, j3, false);
            }
        }
        wu1Var.sc(false, null, null, null, z, i, null, false, j, true);
        xr1 xr1Var = wu1Var.e0;
        if (xr1Var != null && xr1Var.getEmojiView() != null && (z14Var = wu1Var.e0.getEmojiView().X0) != null) {
            if (z14Var.e) {
                gg7.w1(z14Var.a).U4(2, 0, z14Var.b, z14Var.c, null);
            }
            z14Var.f = -1L;
        }
        if (!wu1Var.getMessagesController().R3() && wu1Var.getMessagesController().M3 <= 0 && wu1Var.getMessagesController().g4 < 2 && !wu1Var.getUserConfig().p() && !TextUtils.isEmpty(charSequence) && arrayList != null) {
            for (int i6 = 1; i6 < Math.min(5, arrayList.size()); i6++) {
                z77 z77Var3 = (z77) arrayList.get(i6);
                if (z77Var3 != null && !z77Var3.c4() && ((z77.f5(z77Var3.k) || z77Var3.u4()) && z77Var3.k.media_unread)) {
                    k9f.z(z77Var3, true);
                }
            }
        }
    }

    @Override
    public final khd L() {
        return this.b.Qa;
    }

    @Override
    public final void L0(CharSequence charSequence) {
        this.b.Fb(charSequence, true);
    }

    @Override
    public final boolean M0() {
        b87 b87Var;
        d87 d87Var = this.b.C5;
        if (d87Var != null && (b87Var = d87Var.b) != null && !b87Var.e.isEmpty()) {
            return true;
        }
        return false;
    }

    @Override
    public final void N(float f, int i) {
        s sVar = this.b.u3;
        if (sVar != null) {
            sVar.n(f, i);
        }
    }

    @Override
    public final void O() {
        boolean z;
        wu1 wu1Var = this.b;
        xr1 xr1Var = wu1Var.e0;
        boolean z2 = xr1Var.r4;
        ny1 ny1Var = xr1Var.Y0;
        boolean z3 = false;
        if (ny1Var != null && ny1Var.getCurrentPage() == 0) {
            z = true;
        } else {
            z = false;
        }
        zn0 zn0Var = wu1Var.Od;
        if (z2 && !z) {
            z3 = true;
        }
        zn0Var.a(z3, true);
    }

    @Override
    public final void P(boolean z) {
        this.b.Qc(false, z);
    }

    @Override
    public final void P0() {
        int i;
        long j;
        long j2;
        wu1 wu1Var = this.b;
        i = ((e) wu1Var).currentAccount;
        kr0 b = kr0.b(i);
        long j3 = wu1Var.q6;
        long b2 = (int) wu1Var.b();
        jt2 jt2Var = b.a;
        LongSparseArray k = jt2Var.k(j3, b2);
        if (k != null && k.size() > 0) {
            int size = k.size();
            fr0 fr0Var = null;
            int i2 = 0;
            long j4 = 0;
            while (true) {
                if (i2 < size) {
                    j4 = k.keyAt(i2);
                    fr0Var = (fr0) k.valueAt(i2);
                    j = 0;
                    if (!fr0Var.e) {
                        break;
                    }
                    i2++;
                } else {
                    j = 0;
                    break;
                }
            }
            fr0 fr0Var2 = fr0Var;
            long j5 = j4;
            if (fr0Var2 != null && !fr0Var2.e) {
                Runnable runnable = fr0Var2.f;
                if (runnable != null) {
                    pm.r(runnable);
                }
                b.b.o(j3, b2, j5, new Object());
                if (fr0Var2.d) {
                    fr0Var2.e = true;
                    j2 = j5;
                } else {
                    jt2Var.q(j3, b2, j5);
                    j2 = j5;
                    ws7 notificationCenter = b.getNotificationCenter();
                    gr0 gr0Var = new gr0(j3, fr0Var2.b, b2);
                    b2 = b2;
                    notificationCenter.k(ws7.U5, gr0Var);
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
                b.getConnectionsManager().sendRequestTyped(tLMethod, new dr0((byte) 0));
            }
        }
        wu1Var.v5(true);
    }

    @Override
    public final void Q0() {
        int i;
        int i2;
        wu1 wu1Var = this.b;
        if (!wu1Var.l8() && (i = wu1Var.k4) != 6 && i != 8) {
            gg7 messagesController = wu1Var.getMessagesController();
            long j = wu1Var.q6;
            long j2 = wu1Var.w4;
            i2 = ((e) wu1Var).classGuid;
            messagesController.U4(0, i2, j, j2, null);
        }
    }

    @Override
    public final void V0() {
        bib bibVar = this.b.w1;
        if (bibVar != null) {
            bibVar.e();
        }
    }

    @Override
    public final void W() {
        bib bibVar = this.b.w1;
        if (bibVar != null) {
            bibVar.f();
        }
    }

    @Override
    public final nu1 X() {
        return this.b.I5;
    }

    @Override
    public final void X0(int i) {
        int i2;
        int currentActionBarHeight = a.getCurrentActionBarHeight() + pm.M(72.0f);
        wu1 wu1Var = this.b;
        if (i < currentActionBarHeight) {
            wu1Var.w5 = false;
            if (wu1Var.w1.getVisibility() == 0) {
                wu1Var.w1.setVisibility(4);
            }
        } else {
            wu1Var.w5 = true;
            if (wu1Var.w1.getVisibility() == 4 && !wu1Var.isInPreviewMode()) {
                wu1Var.w1.setVisibility(0);
            }
        }
        wu1Var.x5 = !wu1Var.e0.a1();
        if (wu1Var.e0.a1()) {
            i2 = 65536;
        } else {
            i2 = 0;
        }
        int i3 = i + i2;
        if (this.a != i3) {
            wu1Var.h0 = 0;
        }
        this.a = i3;
    }

    @Override
    public final void Y0() {
        int indexOfChild;
        int i;
        wu1 wu1Var = this.b;
        if (wu1Var.getParentActivity() != null) {
            if ((wu1Var.e != null || wu1Var.z8 != null) && wu1Var.fragmentView != null) {
                wj5 wj5Var = wu1Var.y2;
                if ((wj5Var == null || !wj5Var.c0) && (indexOfChild = wu1Var.q1.indexOfChild(wu1Var.Y)) != -1) {
                    try {
                        wu1Var.fragmentView.performHapticFeedback(3, 2);
                    } catch (Exception e) {
                        qe4.g(e, true);
                    }
                    wj5 wj5Var2 = wu1Var.y2;
                    if (wj5Var2 == null) {
                        wj5Var2 = wu1Var.D4(310.0f, 3, indexOfChild + 1, false);
                        wu1Var.y2 = wj5Var2;
                    }
                    t8d t8dVar = wu1Var.z8;
                    if (t8dVar != null && t8dVar.voice_messages_forbidden) {
                        if (wu1Var.e0.g1) {
                            i = 2131743007;
                        } else {
                            i = 2131742929;
                        }
                        wj5Var2.v(pm.X2(rf6.a0(null, null, i, wu1Var.f.first_name)));
                    } else if (!gd2.v(wu1Var.e) && !gd2.s(wu1Var.e)) {
                        if (!wu1Var.c5()) {
                            boolean z = wu1Var.e0.g1;
                            wj5 wj5Var3 = wu1Var.y2;
                            iqb iqbVar = wu1Var.e;
                            if (z) {
                                wj5Var3.v(gd2.L(21, iqbVar));
                            } else {
                                wj5Var3.v(gd2.L(20, iqbVar));
                            }
                        } else {
                            return;
                        }
                    } else if (gd2.P(20, wu1Var.e)) {
                        wu1Var.y2.v(rf6.M0(2131749196, null));
                    } else if (gd2.P(21, wu1Var.e)) {
                        wu1Var.y2.v(rf6.M0(2131749199, null));
                    } else if (gd2.P(7, wu1Var.e)) {
                        wu1Var.y2.v(rf6.M0(2131749202, null));
                    } else {
                        TLRPC.TL_chatBannedRights tL_chatBannedRights = wu1Var.e.banned_rights;
                        if (tL_chatBannedRights != null) {
                            boolean F1 = pm.F1(tL_chatBannedRights);
                            wj5 wj5Var4 = wu1Var.y2;
                            if (F1) {
                                wj5Var4.v(rf6.M0(2131753908, null));
                            } else {
                                wj5Var4.v(rf6.a0("AttachMediaRestricted", null, 2131753909, rf6.v(wu1Var.e.banned_rights.until_date)));
                            }
                        } else {
                            return;
                        }
                    }
                    View sendButton = wu1Var.e0.getSendButton();
                    View audioVideoButtonContainer = wu1Var.e0.getAudioVideoButtonContainer();
                    if (sendButton.getAlpha() < audioVideoButtonContainer.getAlpha()) {
                        sendButton = audioVideoButtonContainer;
                    }
                    wu1Var.y2.A(sendButton, true);
                }
            }
        }
    }

    @Override
    public final void a1(boolean z) {
        wu1 wu1Var = this.b;
        View view = wu1Var.P2;
        if (view != null) {
            view.setVisibility(8);
        }
        wu1Var.y5 = !z;
    }

    @Override
    public final void b0() {
        a aVar;
        wu1 wu1Var = this.b;
        aVar = ((e) wu1Var).actionBar;
        if (!aVar.r0 && !wu1Var.q8() && TextUtils.isEmpty(wu1Var.e0.getSlowModeTimer())) {
            t7 t7Var = wu1Var.n0;
            if (t7Var != null) {
                t7Var.setVisibility(8);
            }
            s6 s6Var = wu1Var.k0;
            if (s6Var != null) {
                s6Var.e(0);
            }
            fr2 fr2Var = wu1Var.j0;
            if (fr2Var != null) {
                fr2Var.b(true);
            }
        }
    }

    @Override
    public final void c1(int i, int i2, int i3, long j, long j2, boolean z) {
        boolean z2;
        wu1 wu1Var = this.b;
        boolean z3 = false;
        if (wu1Var.u3 == null && CameraView.isCameraAllowed() && wu1Var.getParentActivity() != null) {
            Activity parentActivity = wu1Var.getParentActivity();
            uu1 uu1Var = wu1Var.Na;
            int i4 = tu5.e;
            s sVar = new s(parentActivity, wu1Var, uu1Var, true);
            wu1Var.u3 = sVar;
            sVar.setAnimationCallback(new xl1(wu1Var, (byte) 8));
            wu1Var.u3.setTrimCallback(new xl1(wu1Var, (byte) 9));
            wu1Var.u3.setRecordingUiFrameCallback(new dq1(wu1Var, (byte) 2));
            wu1Var.u3.setClipToPadding(false);
            s sVar2 = wu1Var.u3;
            en0 en0Var = wu1Var.P;
            ar1 ar1Var = wu1Var.x;
            onf onfVar = sVar2.S1;
            wue wueVar = sVar2.h;
            if (wueVar != null && wueVar.a()) {
                z2 = true;
            } else {
                z2 = false;
            }
            yy yyVar = new yy(sVar2, ar1Var, z2, (byte) 6);
            cn0 c = en0Var.c(onfVar, yyVar, false);
            sVar2.Q2 = c;
            c.r(0);
            onfVar.setGlass(sVar2.Q2);
            View[] viewArr = {sVar2.N, sVar2.M, sVar2.Y0};
            for (int i5 = 0; i5 < 3; i5++) {
                View view = viewArr[i5];
                cn0 c2 = en0Var.c(view, yyVar, false);
                c2.r(pm.M(3.0f));
                c2.s(pm.M(22.0f));
                view.setBackground(c2);
            }
            int indexOfChild = wu1Var.q1.indexOfChild(wu1Var.Y);
            if (indexOfChild < 0) {
                indexOfChild = wu1Var.q1.getChildCount();
            }
            wu1Var.q1.addView(wu1Var.u3, Math.min(indexOfChild + 1, wu1Var.q1.getChildCount()), g2i.e(-1, -1, 51));
        }
        s sVar3 = wu1Var.u3;
        if (sVar3 != null) {
            if (i == 0) {
                sVar3.O();
                wu1Var.E0.I0();
                wu1Var.H0.O();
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
    public final boolean e0() {
        int i;
        wu1 wu1Var = this.b;
        if ((!wu1Var.getMessagesController().z2(wu1Var.a()) || wu1Var.B4) && (i = wu1Var.k4) != 9 && wu1Var.l4 > 0) {
            if (i != 0) {
                if (i == 3 && wu1Var.o7() == wu1Var.getUserConfig().e()) {
                    return true;
                }
                return false;
            }
            return true;
        }
        return false;
    }

    @Override
    public final void e1() {
        wu1 wu1Var = this.b;
        wj5 wj5Var = wu1Var.z2;
        if (wj5Var != null) {
            wj5Var.f(true);
        }
        wj5 wj5Var2 = wu1Var.B2;
        if (wj5Var2 != null) {
            wj5Var2.f(true);
        }
    }

    @Override
    public final void f0() {
        wu1 wu1Var = this.b;
        wu1Var.U9 = true;
        nt1 nt1Var = wu1Var.H0;
        if (nt1Var != null) {
            nt1Var.F(true);
        }
    }

    @Override
    public final void f1() {
        a aVar;
        wu1 wu1Var = this.b;
        aVar = ((e) wu1Var).actionBar;
        if (!aVar.r0) {
            t7 t7Var = wu1Var.n0;
            if (t7Var != null) {
                t7Var.setVisibility(0);
            }
            s6 s6Var = wu1Var.k0;
            if (s6Var != null) {
                s6Var.e(8);
            }
            fr2 fr2Var = wu1Var.j0;
            if (fr2Var != null) {
                fr2Var.b(false);
            }
        }
    }

    @Override
    public final void g1() {
        wu1 wu1Var = this.b;
        l51 l51Var = wu1Var.c2;
        if (l51Var != null) {
            l51Var.U0(0, null);
        }
        wu1Var.xa();
    }

    @Override
    public final void h0() {
        this.b.Ka(0, false);
    }

    @Override
    public final void i() {
        this.b.yd();
    }

    @Override
    public final void j() {
        bib bibVar = this.b.w1;
        if (bibVar != null) {
            bibVar.f();
        }
    }

    @Override
    public final void l0() {
        wu1 wu1Var = this.b;
        hba sendMessagesHelper = wu1Var.getSendMessagesHelper();
        long j = wu1Var.q6;
        SparseArray sparseArray = sendMessagesHelper.e;
        SparseArray sparseArray2 = sendMessagesHelper.c;
        int i = 0;
        int i2 = 0;
        while (true) {
            if (i2 < sparseArray2.size()) {
                fac facVar = (fac) sparseArray2.valueAt(i2);
                if (facVar.dialog_id == j) {
                    i = facVar.id;
                    break;
                }
                i2++;
            } else {
                int i3 = 0;
                while (true) {
                    if (i3 >= sparseArray.size()) {
                        break;
                    }
                    fac facVar2 = (fac) sparseArray.valueAt(i3);
                    if (facVar2.dialog_id == j) {
                        i = facVar2.id;
                        break;
                    }
                    i3++;
                }
            }
        }
        int i4 = i;
        if (i4 != 0) {
            wu1Var.k(i4, 0, true, 0, true, 0);
        }
    }

    @Override
    public final void m0(int i) {
        int i2;
        if (i == 0) {
            i2 = 8;
        } else {
            i2 = 0;
        }
        wu1 wu1Var = this.b;
        if (wu1Var.v3.getVisibility() != i2) {
            wu1Var.v3.setVisibility(i2);
        }
    }

    @Override
    public final boolean n() {
        return this.b.c5();
    }

    @Override
    public final int q0() {
        return this.b.q1.getHeight();
    }

    @Override
    public final int r() {
        return this.b.q1.J();
    }

    @Override
    public final e0d r0() {
        return null;
    }

    @Override
    public final boolean s0(long j) {
        return false;
    }

    @Override
    public final bnc t() {
        return null;
    }

    @Override
    public final void u() {
        boolean z;
        wu1 wu1Var = this.b;
        if (wu1Var.F0 != null) {
            wu1Var.h0 = wu1Var.e0.getBackgroundTop();
        }
        qr1 qr1Var = wu1Var.b2;
        if (qr1Var != null) {
            qr1Var.getAdapter().j0 = true;
        }
        if (wu1Var.M5 != null) {
            pm.i3(new ro1(this, (byte) 10), 30L);
        }
        if (wu1Var.e0.a1()) {
            wu1Var.e0.W1();
            z = true;
        } else {
            z = false;
        }
        wu1Var.e0.N1(true, true, z);
        if (wu1Var.L5 != 0) {
            wu1Var.getConnectionsManager().cancelRequest(wu1Var.L5, true);
            wu1Var.L5 = 0;
        }
        wu1Var.Bd(0, true);
        wu1Var.hd(false);
        wu1Var.be(false);
    }

    @Override
    public final void v(float f) {
        int i = (f > 0.0f ? 1 : (f == 0.0f ? 0 : -1));
        wu1 wu1Var = this.b;
        if (i != 0) {
            wu1Var.W4 = true;
        }
        wu1Var.W7();
        wu1Var.Y7();
        wu1Var.Qd(false, false);
        wu1Var.q1.invalidate();
        c41 c41Var = c41.x;
        if (c41Var != null && wu1Var.nd != null) {
            c41Var.l();
        }
    }

    @Override
    public final boolean v0() {
        s sVar = this.b.u3;
        if (sVar != null && sVar.z()) {
            return true;
        }
        return false;
    }

    @Override
    public final void w0(CharSequence charSequence, boolean z, boolean z2) {
        boolean z3;
        CharSequence charSequence2;
        long j;
        wj5 wj5Var;
        lqb lqbVar;
        MediaController x = MediaController.x();
        boolean isEmpty = TextUtils.isEmpty(charSequence);
        boolean z4 = false;
        wu1 wu1Var = this.b;
        if (isEmpty && !wu1Var.e0.Z0()) {
            z3 = false;
        } else {
            z3 = true;
        }
        x.Q = z3;
        qr1 qr1Var = wu1Var.b2;
        if (qr1Var != null && qr1Var.getAdapter() != null) {
            charSequence2 = charSequence;
            wu1Var.b2.getAdapter().U(charSequence2, wu1Var.e0.getCursorPosition(), wu1Var.R6, false, false);
        } else {
            charSequence2 = charSequence;
        }
        kv4 kv4Var = wu1Var.g6;
        if (kv4Var != null) {
            pm.r(kv4Var);
            wu1Var.g6 = null;
        }
        iqb iqbVar = wu1Var.e;
        if (iqbVar == null || gd2.m(iqbVar)) {
            xr1 xr1Var = wu1Var.e0;
            if (xr1Var.Q3 && (!xr1Var.Z0() || !wu1Var.e0.S2)) {
                if (z) {
                    wu1Var.Fb(charSequence2, true);
                } else {
                    wu1Var.f5(charSequence2);
                    kv4 kv4Var2 = new kv4((Object) this, (Object) charSequence2, false, (byte) 4);
                    wu1Var.g6 = kv4Var2;
                    if (pm.S == null) {
                        j = 3000;
                    } else {
                        j = 1000;
                    }
                    pm.i3(kv4Var2, j);
                }
            }
        }
        fs1 fs1Var = wu1Var.gb;
        if (fs1Var != null) {
            ArrayList arrayList = fs1Var.J;
            for (int i = 0; i < arrayList.size(); i++) {
                ((ay3) arrayList.get(i)).n = true;
            }
        }
        l99 l99Var = l99.B;
        if (l99Var != null) {
            l99Var.l = true;
        }
        l99 l99Var2 = l99.C;
        if (l99Var2 != null) {
            l99Var2.l = true;
        }
        if (!z2) {
            wj5 wj5Var2 = wu1Var.z2;
            if ((wj5Var2 != null && wj5Var2.c0) || ((wj5Var = wu1Var.B2) != null && wj5Var.c0)) {
                if (wj5Var2 != null) {
                    wj5Var2.f(true);
                }
                wj5 wj5Var3 = wu1Var.B2;
                if (wj5Var3 != null) {
                    wj5Var3.f(true);
                    return;
                }
                return;
            }
            om1 om1Var = wu1Var.xb;
            if (iif.D(wu1Var.f) || ((lqbVar = wu1Var.y8) != null && lqbVar.slowmode_next_send_date > 0 && wu1Var.k4 == 0)) {
                z4 = true;
            }
            if (!wu1Var.C2 && !wu1Var.A2 && !z4 && oia.K < 3 && !wu1Var.e0.Z0()) {
                pm.r(om1Var);
                pm.i3(om1Var, 4000L);
            }
        }
    }

    @Override
    public final void x0() {
        s sVar = this.b.u3;
        if (sVar != null) {
            sVar.Z();
        }
    }

    @Override
    public final boolean y0() {
        wu1 wu1Var = this.b;
        s8d s8dVar = wu1Var.f;
        if (s8dVar != null && !iif.D(s8dVar) && !wu1Var.f.bot && wu1Var.h == null && wu1Var.k4 == 0) {
            return true;
        }
        return false;
    }

    @Override
    public final void z(boolean z) {
        int i;
        int i2;
        wu1 wu1Var = this.b;
        if (z) {
            Activity parentActivity = wu1Var.getParentActivity();
            i2 = ((e) wu1Var).classGuid;
            pm.l3(parentActivity, i2);
            wu1Var.fragmentView.requestLayout();
            return;
        }
        Activity parentActivity2 = wu1Var.getParentActivity();
        i = ((e) wu1Var).classGuid;
        pm.a3(parentActivity2, i);
    }

    @Override
    public final void z0() {
        int i;
        wu1 wu1Var = this.b;
        Activity parentActivity = wu1Var.getParentActivity();
        i = ((e) wu1Var).currentAccount;
        long j = wu1Var.q6;
        ha7 ha7Var = wu1Var.D5;
        if (ha7Var == null) {
            ha7Var = ha7.a();
        }
        new ga7(parentActivity, i, j, ha7Var, wu1Var, wu1Var.getResourceProvider(), 0, new zl1(wu1Var, (byte) 10)).show();
    }
}
