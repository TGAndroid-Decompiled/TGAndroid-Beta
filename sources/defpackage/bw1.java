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
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stories;
import org.telegram.ui.ActionBar.a;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.s;
public final class bw1 implements t12 {
    public int a;
    public final rx1 b;

    public bw1(rx1 rx1Var) {
        this.b = rx1Var;
    }

    @Override
    public final void A0(CharSequence charSequence, boolean z, boolean z2) {
        boolean z3;
        CharSequence charSequence2;
        long j;
        ns5 ns5Var;
        TLRPC.ChatFull chatFull;
        MediaController x = MediaController.x();
        boolean isEmpty = TextUtils.isEmpty(charSequence);
        boolean z4 = false;
        rx1 rx1Var = this.b;
        if (isEmpty && !rx1Var.e0.Y0()) {
            z3 = false;
        } else {
            z3 = true;
        }
        x.Q = z3;
        wt1 wt1Var = rx1Var.b2;
        if (wt1Var != null && wt1Var.getAdapter() != null) {
            charSequence2 = charSequence;
            rx1Var.b2.getAdapter().U(charSequence2, rx1Var.e0.getCursorPosition(), rx1Var.R6, false, false);
        } else {
            charSequence2 = charSequence;
        }
        z15 z15Var = rx1Var.g6;
        if (z15Var != null) {
            an.r(z15Var);
            rx1Var.g6 = null;
        }
        TLRPC.Chat chat = rx1Var.e;
        if (chat == null || yg2.m(chat)) {
            eu1 eu1Var = rx1Var.e0;
            if (eu1Var.Q3 && (!eu1Var.Y0() || !rx1Var.e0.S2)) {
                if (z) {
                    rx1Var.Fb(charSequence2, true);
                } else {
                    rx1Var.f5(charSequence2);
                    z15 z15Var2 = new z15((Object) this, (Object) charSequence2, false, (byte) 4);
                    rx1Var.g6 = z15Var2;
                    if (an.S == null) {
                        j = 3000;
                    } else {
                        j = 1000;
                    }
                    an.i3(z15Var2, j);
                }
            }
        }
        ou1 ou1Var = rx1Var.gb;
        if (ou1Var != null) {
            ArrayList arrayList = ou1Var.J;
            for (int i = 0; i < arrayList.size(); i++) {
                ((s24) arrayList.get(i)).n = true;
            }
        }
        fm9 fm9Var = fm9.B;
        if (fm9Var != null) {
            fm9Var.l = true;
        }
        fm9 fm9Var2 = fm9.C;
        if (fm9Var2 != null) {
            fm9Var2.l = true;
        }
        if (!z2) {
            ns5 ns5Var2 = rx1Var.z2;
            if ((ns5Var2 != null && ns5Var2.c0) || ((ns5Var = rx1Var.B2) != null && ns5Var.c0)) {
                if (ns5Var2 != null) {
                    ns5Var2.f(true);
                }
                ns5 ns5Var3 = rx1Var.B2;
                if (ns5Var3 != null) {
                    ns5Var3.f(true);
                    return;
                }
                return;
            }
            ro1 ro1Var = rx1Var.xb;
            if (zfe.D(rx1Var.f) || ((chatFull = rx1Var.y8) != null && chatFull.slowmode_next_send_date > 0 && rx1Var.k4 == 0)) {
                z4 = true;
            }
            if (!rx1Var.C2 && !rx1Var.A2 && !z4 && pxa.K < 3 && !rx1Var.e0.Y0()) {
                an.r(ro1Var);
                an.i3(ro1Var, 4000L);
            }
        }
    }

    @Override
    public final void C0() {
        s sVar = this.b.u3;
        if (sVar != null) {
            sVar.Z();
        }
    }

    @Override
    public final gx1 D() {
        return this.b.I5;
    }

    @Override
    public final boolean E0() {
        rx1 rx1Var = this.b;
        TLRPC.User user = rx1Var.f;
        if (user != null && !zfe.D(user) && !rx1Var.f.bot && rx1Var.h == null && rx1Var.k4 == 0) {
            return true;
        }
        return false;
    }

    @Override
    public final void F0() {
        int i;
        rx1 rx1Var = this.b;
        Activity parentActivity = rx1Var.getParentActivity();
        i = ((e) rx1Var).currentAccount;
        long j = rx1Var.q6;
        kk7 kk7Var = rx1Var.D5;
        if (kk7Var == null) {
            kk7Var = kk7.a();
        }
        new jk7(parentActivity, i, j, kk7Var, rx1Var, rx1Var.getResourceProvider(), 0, new co1(rx1Var, (byte) 10)).show();
    }

    @Override
    public final void G0() {
        this.b.Z4();
    }

    @Override
    public final void H0() {
        boolean z;
        boolean z2;
        int i;
        float f;
        int i2;
        rx1 rx1Var = this.b;
        rx1Var.p5();
        eu1 eu1Var = rx1Var.e0;
        boolean z3 = eu1Var.r4;
        j12 j12Var = eu1Var.Y0;
        if (j12Var != null && j12Var.getCurrentPage() == 0) {
            z = true;
        } else {
            z = false;
        }
        bp0 bp0Var = rx1Var.Od;
        if (z3 && !z) {
            z2 = true;
        } else {
            z2 = false;
        }
        bp0Var.a(z2, true);
        if (z3) {
            Activity parentActivity = rx1Var.getParentActivity();
            i2 = ((e) rx1Var).classGuid;
            an.l3(parentActivity, i2);
            q51 q51Var = q51.x;
            if (q51Var != null && q51Var.m) {
                q51Var.b();
            }
        } else {
            Activity parentActivity2 = rx1Var.getParentActivity();
            i = ((e) rx1Var).classGuid;
            an.a3(parentActivity2, i);
        }
        wt1 wt1Var = rx1Var.b2;
        float f2 = 0.0f;
        if (wt1Var != null) {
            ViewPropertyAnimator animate = wt1Var.animate();
            if (!z3 && !rx1Var.isInPreviewMode()) {
                f = 1.0f;
            } else {
                f = 0.0f;
            }
            animate.alpha(f).setInterpolator(d93.f).start();
        }
        czb czbVar = rx1Var.w1;
        if (czbVar != null) {
            czbVar.setVisibility(0);
            ViewPropertyAnimator animate2 = rx1Var.w1.animate();
            if (!z3 && !rx1Var.isInPreviewMode()) {
                f2 = 1.0f;
            }
            animate2.alpha(f2).setInterpolator(d93.f).withEndAction(new lfe((byte) 9, this, z3)).start();
        }
    }

    @Override
    public final void I() {
        a aVar;
        rx1 rx1Var = this.b;
        aVar = ((e) rx1Var).actionBar;
        if (!aVar.r0 && !rx1Var.q8() && TextUtils.isEmpty(rx1Var.e0.getSlowModeTimer())) {
            t7 t7Var = rx1Var.n0;
            if (t7Var != null) {
                t7Var.setVisibility(8);
            }
            r6 r6Var = rx1Var.k0;
            if (r6Var != null) {
                r6Var.e(0);
            }
            jv2 jv2Var = rx1Var.j0;
            if (jv2Var != null) {
                jv2Var.b(true);
            }
        }
    }

    @Override
    public final void J0(View view, CharSequence charSequence, boolean z) {
        rx1 rx1Var = this.b;
        rx1Var.Kc(view, charSequence, z);
        t7 t7Var = rx1Var.n0;
        if (t7Var != null && t7Var.getVisibility() != 0) {
            rx1Var.n0.setVisibility(0);
            r6 r6Var = rx1Var.k0;
            if (r6Var != null) {
                r6Var.e(8);
            }
            jv2 jv2Var = rx1Var.j0;
            if (jv2Var != null) {
                jv2Var.b(false);
            }
        }
    }

    @Override
    public final void K0(CharSequence charSequence) {
        this.b.Fb(charSequence, true);
    }

    @Override
    public final boolean N() {
        int i;
        rx1 rx1Var = this.b;
        if ((!rx1Var.getMessagesController().z2(rx1Var.a()) || rx1Var.B4) && (i = rx1Var.k4) != 9 && rx1Var.l4 > 0) {
            if (i != 0) {
                if (i == 3 && rx1Var.o7() == rx1Var.getUserConfig().e()) {
                    return true;
                }
                return false;
            }
            return true;
        }
        return false;
    }

    @Override
    public final void S() {
        rx1 rx1Var = this.b;
        rx1Var.U9 = true;
        zv1 zv1Var = rx1Var.H0;
        if (zv1Var != null) {
            zv1Var.F(true);
        }
    }

    @Override
    public final boolean V0() {
        xh7 xh7Var;
        zh7 zh7Var = this.b.C5;
        if (zh7Var != null && (xh7Var = zh7Var.b) != null && !xh7Var.e.isEmpty()) {
            return true;
        }
        return false;
    }

    @Override
    public final void X0() {
        int i;
        long j;
        long j2;
        rx1 rx1Var = this.b;
        i = ((e) rx1Var).currentAccount;
        qs0 b = qs0.b(i);
        long j3 = rx1Var.q6;
        long c = (int) rx1Var.c();
        g4a g4aVar = b.a;
        LongSparseArray B = g4aVar.B(j3, c);
        if (B != null && B.size() > 0) {
            int size = B.size();
            ls0 ls0Var = null;
            int i2 = 0;
            long j4 = 0;
            while (true) {
                if (i2 < size) {
                    j4 = B.keyAt(i2);
                    ls0Var = (ls0) B.valueAt(i2);
                    j = 0;
                    if (!ls0Var.e) {
                        break;
                    }
                    i2++;
                } else {
                    j = 0;
                    break;
                }
            }
            ls0 ls0Var2 = ls0Var;
            long j5 = j4;
            if (ls0Var2 != null && !ls0Var2.e) {
                Runnable runnable = ls0Var2.f;
                if (runnable != null) {
                    an.r(runnable);
                }
                b.b.R(j3, c, j5, new Object());
                if (ls0Var2.d) {
                    ls0Var2.e = true;
                    j2 = j5;
                } else {
                    g4aVar.S(j3, c, j5);
                    j2 = j5;
                    e38 notificationCenter = b.getNotificationCenter();
                    ms0 ms0Var = new ms0(j3, ls0Var2.b, c);
                    c = c;
                    notificationCenter.k(e38.U5, ms0Var);
                }
                TLRPC.TL_sendMessageStopDraftAction tL_sendMessageStopDraftAction = new TLRPC.TL_sendMessageStopDraftAction();
                tL_sendMessageStopDraftAction.random_id = j2;
                ?? tLMethod = new TLMethod();
                tLMethod.peer = b.getMessagesController().n1(j3);
                tLMethod.action = tL_sendMessageStopDraftAction;
                if (c != j) {
                    tLMethod.flags |= 1;
                    tLMethod.top_msg_id = (int) c;
                }
                b.getConnectionsManager().sendRequestTyped(tLMethod, new js0((byte) 0));
            }
        }
        rx1Var.v5(true);
    }

    @Override
    public final void Y() {
        this.b.Ka(0, false);
    }

    @Override
    public final void a() {
        this.b.wd();
    }

    @Override
    public final void a1() {
        int i;
        int i2;
        rx1 rx1Var = this.b;
        if (!rx1Var.l8() && (i = rx1Var.k4) != 6 && i != 8) {
            kq7 messagesController = rx1Var.getMessagesController();
            long j = rx1Var.q6;
            long j2 = rx1Var.w4;
            i2 = ((e) rx1Var).classGuid;
            messagesController.W4(0, i2, j, j2, null);
        }
    }

    @Override
    public final void c() {
        czb czbVar = this.b.w1;
        if (czbVar != null) {
            czbVar.f();
        }
    }

    @Override
    public final void c0() {
        rx1 rx1Var = this.b;
        wpa sendMessagesHelper = rx1Var.getSendMessagesHelper();
        long j = rx1Var.q6;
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
            rx1Var.l(i4, 0, true, 0, true, 0);
        }
    }

    @Override
    public final boolean d() {
        return this.b.c5();
    }

    @Override
    public final void d1() {
        czb czbVar = this.b.w1;
        if (czbVar != null) {
            czbVar.e();
        }
    }

    @Override
    public final int e() {
        return this.b.q1.J();
    }

    @Override
    public final void e1(int i) {
        int i2;
        int currentActionBarHeight = a.getCurrentActionBarHeight() + an.M(72.0f);
        rx1 rx1Var = this.b;
        if (i < currentActionBarHeight) {
            rx1Var.w5 = false;
            if (rx1Var.w1.getVisibility() == 0) {
                rx1Var.w1.setVisibility(4);
            }
        } else {
            rx1Var.w5 = true;
            if (rx1Var.w1.getVisibility() == 4 && !rx1Var.isInPreviewMode()) {
                rx1Var.w1.setVisibility(0);
            }
        }
        rx1Var.x5 = !rx1Var.e0.Z0();
        if (rx1Var.e0.Z0()) {
            i2 = 65536;
        } else {
            i2 = 0;
        }
        int i3 = i + i2;
        if (this.a != i3) {
            rx1Var.h0 = 0;
        }
        this.a = i3;
    }

    @Override
    public final TLRPC.Peer f() {
        return null;
    }

    @Override
    public final void g() {
        boolean z;
        rx1 rx1Var = this.b;
        if (rx1Var.F0 != null) {
            rx1Var.h0 = rx1Var.e0.getBackgroundTop();
        }
        wt1 wt1Var = rx1Var.b2;
        if (wt1Var != null) {
            wt1Var.getAdapter().j0 = true;
        }
        if (rx1Var.M5 != null) {
            an.i3(new tq1(this, (byte) 10), 30L);
        }
        if (rx1Var.e0.Z0()) {
            rx1Var.e0.V1();
            z = true;
        } else {
            z = false;
        }
        rx1Var.e0.M1(true, true, z);
        if (rx1Var.L5 != 0) {
            rx1Var.getConnectionsManager().cancelRequest(rx1Var.L5, true);
            rx1Var.L5 = 0;
        }
        rx1Var.zd(0, true);
        rx1Var.fd(false);
        rx1Var.Zd(false);
    }

    @Override
    public final void h(float f) {
        int i = (f > 0.0f ? 1 : (f == 0.0f ? 0 : -1));
        rx1 rx1Var = this.b;
        if (i != 0) {
            rx1Var.W4 = true;
        }
        rx1Var.W7();
        rx1Var.Y7();
        rx1Var.Od(false, false);
        rx1Var.q1.invalidate();
        q51 q51Var = q51.x;
        if (q51Var != null && rx1Var.nd != null) {
            q51Var.l();
        }
    }

    @Override
    public final void k(boolean z) {
        int i;
        int i2;
        rx1 rx1Var = this.b;
        if (z) {
            Activity parentActivity = rx1Var.getParentActivity();
            i2 = ((e) rx1Var).classGuid;
            an.l3(parentActivity, i2);
            rx1Var.fragmentView.requestLayout();
            return;
        }
        Activity parentActivity2 = rx1Var.getParentActivity();
        i = ((e) rx1Var).classGuid;
        an.a3(parentActivity2, i);
    }

    @Override
    public final void l() {
        this.b.Oc(true, false);
    }

    @Override
    public final void m() {
        czb czbVar = this.b.w1;
        if (czbVar != null) {
            czbVar.e();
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
        rx1 rx1Var = this.b;
        if (rx1Var.v3.getVisibility() != i2) {
            rx1Var.v3.setVisibility(i2);
        }
    }

    @Override
    public final void n1() {
        int indexOfChild;
        int i;
        rx1 rx1Var = this.b;
        if (rx1Var.getParentActivity() != null) {
            if ((rx1Var.e != null || rx1Var.z8 != null) && rx1Var.fragmentView != null) {
                ns5 ns5Var = rx1Var.y2;
                if ((ns5Var == null || !ns5Var.c0) && (indexOfChild = rx1Var.q1.indexOfChild(rx1Var.Y)) != -1) {
                    try {
                        rx1Var.fragmentView.performHapticFeedback(3, 2);
                    } catch (Exception e) {
                        mk4.g(e, true);
                    }
                    ns5 ns5Var2 = rx1Var.y2;
                    if (ns5Var2 == null) {
                        ns5Var2 = rx1Var.D4(310.0f, 3, indexOfChild + 1, false);
                        rx1Var.y2 = ns5Var2;
                    }
                    TLRPC.UserFull userFull = rx1Var.z8;
                    if (userFull != null && userFull.voice_messages_forbidden) {
                        if (rx1Var.e0.g1) {
                            i = 2131743043;
                        } else {
                            i = 2131742966;
                        }
                        ns5Var2.v(an.X2(qo6.a0(null, null, i, rx1Var.f.first_name)));
                    } else if (!yg2.v(rx1Var.e) && !yg2.s(rx1Var.e)) {
                        if (!rx1Var.c5()) {
                            boolean z = rx1Var.e0.g1;
                            ns5 ns5Var3 = rx1Var.y2;
                            TLRPC.Chat chat = rx1Var.e;
                            if (z) {
                                ns5Var3.v(yg2.L(21, chat));
                            } else {
                                ns5Var3.v(yg2.L(20, chat));
                            }
                        } else {
                            return;
                        }
                    } else if (yg2.P(20, rx1Var.e)) {
                        rx1Var.y2.v(qo6.M0(2131749196, null));
                    } else if (yg2.P(21, rx1Var.e)) {
                        rx1Var.y2.v(qo6.M0(2131749199, null));
                    } else if (yg2.P(7, rx1Var.e)) {
                        rx1Var.y2.v(qo6.M0(2131749202, null));
                    } else {
                        TLRPC.TL_chatBannedRights tL_chatBannedRights = rx1Var.e.banned_rights;
                        if (tL_chatBannedRights != null) {
                            boolean F1 = an.F1(tL_chatBannedRights);
                            ns5 ns5Var4 = rx1Var.y2;
                            if (F1) {
                                ns5Var4.v(qo6.M0(2131753908, null));
                            } else {
                                ns5Var4.v(qo6.a0("AttachMediaRestricted", null, 2131753909, qo6.v(rx1Var.e.banned_rights.until_date)));
                            }
                        } else {
                            return;
                        }
                    }
                    View sendButton = rx1Var.e0.getSendButton();
                    View audioVideoButtonContainer = rx1Var.e0.getAudioVideoButtonContainer();
                    if (sendButton.getAlpha() < audioVideoButtonContainer.getAlpha()) {
                        sendButton = audioVideoButtonContainer;
                    }
                    rx1Var.y2.A(sendButton, true);
                }
            }
        }
    }

    @Override
    public final void o(CharSequence charSequence, boolean z, int i, int i2, long j) {
        d74 d74Var;
        vh7 vh7Var;
        int i3;
        long i22;
        zh7 zh7Var;
        xh7 xh7Var;
        boolean z2;
        TLRPC.Message message;
        xh7 xh7Var2;
        rx1 rx1Var = this.b;
        ArrayList arrayList = rx1Var.R6;
        if (rx1Var.F0 != null) {
            rx1Var.h0 = rx1Var.e0.getBackgroundTop();
        }
        wt1 wt1Var = rx1Var.b2;
        if (wt1Var != null && wt1Var.getAdapter() != null) {
            rx1Var.b2.getAdapter().x.a(charSequence);
        }
        if (i != 0) {
            int i4 = rx1Var.l4;
            if (i4 == -1) {
                rx1Var.l4 = 0;
                i4 = 0;
            }
            if (charSequence != null) {
                rx1Var.l4 = i4 + 1;
            }
            zh7 zh7Var2 = rx1Var.C5;
            if (zh7Var2 != null && (xh7Var2 = zh7Var2.b) != null && !xh7Var2.e.isEmpty()) {
                rx1Var.l4 = rx1Var.C5.b.e.size() + rx1Var.l4;
            }
            rx1Var.Fd(false);
        }
        if (!TextUtils.isEmpty(charSequence) && (zh7Var = rx1Var.C5) != null && (xh7Var = zh7Var.b) != null && !xh7Var.e.isEmpty() && rx1Var.C5.d == null && j <= 0) {
            ArrayList arrayList2 = new ArrayList();
            rx1Var.C5.b.b(arrayList2);
            if (arrayList2.size() > 0) {
                z2 = true;
            } else {
                z2 = false;
            }
            TLRPC.Peer C1 = rx1Var.getMessagesController().C1(rx1Var.q6);
            int i5 = 0;
            while (true) {
                if (i5 >= arrayList2.size()) {
                    break;
                }
                vh7 vh7Var2 = (vh7) arrayList2.get(i5);
                if (vh7Var2 != null && (message = vh7Var2.k) != null && !vh7.J5(message.peer_id, C1)) {
                    z2 = false;
                    break;
                }
                i5++;
            }
            if (z2) {
                q51 I = x51.b0(rx1Var).I(2131624064, qo6.M0(2131743755, null), qo6.M0(2131743754, null));
                tj9 tj9Var = ((n51) I.e).a;
                tj9Var.setScaleX(1.8f);
                tj9Var.setScaleY(1.8f);
                I.k(true);
            }
        }
        if (yg2.c0(rx1Var.e) && !rx1Var.B4 && (vh7Var = rx1Var.K5) != null) {
            TLRPC.TL_forumTopic tL_forumTopic = vh7Var.j1;
            if (tL_forumTopic == null) {
                i3 = ((e) rx1Var).currentAccount;
                i22 = vh7.i2(i3, rx1Var.K5.k, true, false);
            } else {
                i22 = tL_forumTopic.id;
            }
            long j2 = i22;
            if (j2 != 0) {
                rx1Var.getMediaDataController().G(rx1Var.q6, j2, false);
            }
        }
        rx1Var.pc(false, null, null, null, null, z, i, null, false, j, null, true);
        eu1 eu1Var = rx1Var.e0;
        if (eu1Var != null && eu1Var.getEmojiView() != null && (d74Var = rx1Var.e0.getEmojiView().X0) != null) {
            if (d74Var.e) {
                kq7.w1(d74Var.a).W4(2, 0, d74Var.b, d74Var.c, null);
            }
            d74Var.f = -1L;
        }
        if (!rx1Var.getMessagesController().T3() && rx1Var.getMessagesController().M3 <= 0 && rx1Var.getMessagesController().g4 < 2 && !rx1Var.getUserConfig().p() && !TextUtils.isEmpty(charSequence) && arrayList != null) {
            for (int i6 = 1; i6 < Math.min(5, arrayList.size()); i6++) {
                vh7 vh7Var3 = (vh7) arrayList.get(i6);
                if (vh7Var3 != null && !vh7Var3.a4() && ((vh7.d5(vh7Var3.k) || vh7Var3.s4()) && vh7Var3.k.media_unread)) {
                    v6e.z(vh7Var3, true);
                }
            }
        }
    }

    @Override
    public final void o1(boolean z) {
        rx1 rx1Var = this.b;
        View view = rx1Var.P2;
        if (view != null) {
            view.setVisibility(8);
        }
        rx1Var.y5 = !z;
    }

    @Override
    public final TLRPC.TL_channels_sendAsPeers p() {
        return this.b.Qa;
    }

    @Override
    public final void p1(int i, int i2, int i3, long j, long j2, boolean z) {
        boolean z2;
        rx1 rx1Var = this.b;
        boolean z3 = false;
        if (rx1Var.u3 == null && CameraView.isCameraAllowed() && rx1Var.getParentActivity() != null) {
            Activity parentActivity = rx1Var.getParentActivity();
            px1 px1Var = rx1Var.Na;
            int i4 = q36.e;
            s sVar = new s(parentActivity, rx1Var, px1Var, true);
            rx1Var.u3 = sVar;
            sVar.setAnimationCallback(new bo1(rx1Var, (byte) 7));
            rx1Var.u3.setTrimCallback(new bo1(rx1Var, (byte) 8));
            rx1Var.u3.setRecordingUiFrameCallback(new xv6(rx1Var));
            rx1Var.u3.setClipToPadding(false);
            s sVar2 = rx1Var.u3;
            go0 go0Var = rx1Var.P;
            et1 et1Var = rx1Var.x;
            ele eleVar = sVar2.R1;
            krd krdVar = sVar2.h;
            if (krdVar != null && krdVar.a()) {
                z2 = true;
            } else {
                z2 = false;
            }
            rz rzVar = new rz(sVar2, et1Var, z2, (byte) 5);
            eo0 c = go0Var.c(eleVar, rzVar, false);
            sVar2.P2 = c;
            c.r(0);
            eleVar.setGlass(sVar2.P2);
            View[] viewArr = {sVar2.M, sVar2.L, sVar2.X0};
            for (int i5 = 0; i5 < 3; i5++) {
                View view = viewArr[i5];
                eo0 c2 = go0Var.c(view, rzVar, false);
                c2.r(an.M(3.0f));
                c2.s(an.M(22.0f));
                view.setBackground(c2);
            }
            int indexOfChild = rx1Var.q1.indexOfChild(rx1Var.Y);
            if (indexOfChild < 0) {
                indexOfChild = rx1Var.q1.getChildCount();
            }
            rx1Var.q1.addView(rx1Var.u3, Math.min(indexOfChild + 1, rx1Var.q1.getChildCount()), tzg.e(-1, -1, 51));
        }
        s sVar3 = rx1Var.u3;
        if (sVar3 != null) {
            if (i == 0) {
                sVar3.O();
                rx1Var.E0.I0();
                rx1Var.H0.O();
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
    public final void q1() {
        rx1 rx1Var = this.b;
        ns5 ns5Var = rx1Var.z2;
        if (ns5Var != null) {
            ns5Var.f(true);
        }
        ns5 ns5Var2 = rx1Var.B2;
        if (ns5Var2 != null) {
            ns5Var2.f(true);
        }
    }

    @Override
    public final void s(float f, int i) {
        s sVar = this.b.u3;
        if (sVar != null) {
            sVar.n(f, i);
        }
    }

    @Override
    public final int s0() {
        return this.b.q1.getHeight();
    }

    @Override
    public final void t1() {
        a aVar;
        rx1 rx1Var = this.b;
        aVar = ((e) rx1Var).actionBar;
        if (!aVar.r0) {
            t7 t7Var = rx1Var.n0;
            if (t7Var != null) {
                t7Var.setVisibility(0);
            }
            r6 r6Var = rx1Var.k0;
            if (r6Var != null) {
                r6Var.e(8);
            }
            jv2 jv2Var = rx1Var.j0;
            if (jv2Var != null) {
                jv2Var.b(false);
            }
        }
    }

    @Override
    public final void v() {
        boolean z;
        rx1 rx1Var = this.b;
        eu1 eu1Var = rx1Var.e0;
        boolean z2 = eu1Var.r4;
        j12 j12Var = eu1Var.Y0;
        boolean z3 = false;
        if (j12Var != null && j12Var.getCurrentPage() == 0) {
            z = true;
        } else {
            z = false;
        }
        bp0 bp0Var = rx1Var.Od;
        if (z2 && !z) {
            z3 = true;
        }
        bp0Var.a(z3, true);
    }

    @Override
    public final TL_stories.StoryItem w0() {
        return null;
    }

    @Override
    public final void x(boolean z) {
        this.b.Oc(false, z);
    }

    @Override
    public final boolean x0(long j) {
        return false;
    }

    @Override
    public final void z() {
        czb czbVar = this.b.w1;
        if (czbVar != null) {
            czbVar.f();
        }
    }

    @Override
    public final boolean z0() {
        s sVar = this.b.u3;
        if (sVar != null && sVar.z()) {
            return true;
        }
        return false;
    }

    @Override
    public final void z1() {
        rx1 rx1Var = this.b;
        z61 z61Var = rx1Var.c2;
        if (z61Var != null) {
            z61Var.U0(0, null);
        }
        rx1Var.xa();
    }
}
