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
import org.telegram.ui.Components.s;
public final class kv1 implements c12 {
    public int a;
    public final zw1 b;

    public kv1(zw1 zw1Var) {
        this.b = zw1Var;
    }

    @Override
    public final boolean A0() {
        s sVar = this.b.t3;
        if (sVar != null && sVar.y()) {
            return true;
        }
        return false;
    }

    @Override
    public final void A1() {
        a aVar;
        zw1 zw1Var = this.b;
        aVar = ((e) zw1Var).actionBar;
        if (!aVar.r0) {
            t7 t7Var = zw1Var.m0;
            if (t7Var != null) {
                t7Var.setVisibility(0);
            }
            r6 r6Var = zw1Var.j0;
            if (r6Var != null) {
                r6Var.e(8);
            }
            ou2 ou2Var = zw1Var.i0;
            if (ou2Var != null) {
                ou2Var.b(false);
            }
        }
    }

    @Override
    public final void B1() {
        zw1 zw1Var = this.b;
        f61 f61Var = zw1Var.b2;
        if (f61Var != null) {
            f61Var.U0(0, null);
        }
        zw1Var.qa();
    }

    @Override
    public final void C() {
        gxb gxbVar = this.b.v1;
        if (gxbVar != null) {
            gxbVar.f();
        }
    }

    @Override
    public final void C0(CharSequence charSequence, boolean z, boolean z2) {
        boolean z3;
        CharSequence charSequence2;
        long j;
        pr5 pr5Var;
        TLRPC.ChatFull chatFull;
        MediaController x = MediaController.x();
        boolean isEmpty = TextUtils.isEmpty(charSequence);
        boolean z4 = false;
        zw1 zw1Var = this.b;
        if (isEmpty && !zw1Var.d0.V0()) {
            z3 = false;
        } else {
            z3 = true;
        }
        x.Q = z3;
        gt1 gt1Var = zw1Var.a2;
        if (gt1Var != null && gt1Var.getAdapter() != null) {
            charSequence2 = charSequence;
            zw1Var.a2.getAdapter().U(charSequence2, zw1Var.d0.getCursorPosition(), zw1Var.P6, false, false);
        } else {
            charSequence2 = charSequence;
        }
        a15 a15Var = zw1Var.e6;
        if (a15Var != null) {
            cm.r(a15Var);
            zw1Var.e6 = null;
        }
        TLRPC.Chat chat = zw1Var.e;
        if (chat == null || dg2.m(chat)) {
            ot1 ot1Var = zw1Var.d0;
            if (ot1Var.Q3 && (!ot1Var.V0() || !zw1Var.d0.S2)) {
                if (z) {
                    zw1Var.yb(charSequence2, true);
                } else {
                    zw1Var.e5(charSequence2);
                    a15 a15Var2 = new a15((Object) this, (Object) charSequence2, false, (byte) 4);
                    zw1Var.e6 = a15Var2;
                    if (cm.S == null) {
                        j = 3000;
                    } else {
                        j = 1000;
                    }
                    cm.g3(a15Var2, j);
                }
            }
        }
        yt1 yt1Var = zw1Var.db;
        if (yt1Var != null) {
            ArrayList arrayList = yt1Var.J;
            for (int i = 0; i < arrayList.size(); i++) {
                ((p14) arrayList.get(i)).n = true;
            }
        }
        rk9 rk9Var = rk9.B;
        if (rk9Var != null) {
            rk9Var.l = true;
        }
        rk9 rk9Var2 = rk9.C;
        if (rk9Var2 != null) {
            rk9Var2.l = true;
        }
        if (!z2) {
            pr5 pr5Var2 = zw1Var.y2;
            if ((pr5Var2 != null && pr5Var2.c0) || ((pr5Var = zw1Var.A2) != null && pr5Var.c0)) {
                if (pr5Var2 != null) {
                    pr5Var2.f(true);
                }
                pr5 pr5Var3 = zw1Var.A2;
                if (pr5Var3 != null) {
                    pr5Var3.f(true);
                    return;
                }
                return;
            }
            ko1 ko1Var = zw1Var.ub;
            if (muc.D(zw1Var.f) || ((chatFull = zw1Var.v8) != null && chatFull.slowmode_next_send_date > 0 && zw1Var.j4 == 0)) {
                z4 = true;
            }
            if (!zw1Var.B2 && !zw1Var.z2 && !z4 && hwa.L < 3 && !zw1Var.d0.V0()) {
                cm.r(ko1Var);
                cm.g3(ko1Var, 4000L);
            }
        }
    }

    @Override
    public final void E0() {
        s sVar = this.b.t3;
        if (sVar != null) {
            sVar.W();
        }
    }

    @Override
    public final ow1 F() {
        return this.b.G5;
    }

    @Override
    public final boolean F0() {
        zw1 zw1Var = this.b;
        TLRPC.User user = zw1Var.f;
        if (user != null && !muc.D(user) && !zw1Var.f.bot && zw1Var.h == null && zw1Var.j4 == 0) {
            return true;
        }
        return false;
    }

    @Override
    public final void G0() {
        int i;
        zw1 zw1Var = this.b;
        Activity parentActivity = zw1Var.getParentActivity();
        i = ((e) zw1Var).currentAccount;
        long j = zw1Var.o6;
        ij7 ij7Var = zw1Var.B5;
        if (ij7Var == null) {
            ij7Var = ij7.a();
        }
        new hj7(parentActivity, i, j, ij7Var, zw1Var, zw1Var.getResourceProvider(), 0, new kn1(zw1Var, (byte) 10)).show();
    }

    @Override
    public final void J0() {
        this.b.Y4();
    }

    @Override
    public final void K0() {
        boolean z;
        boolean z2;
        int i;
        float f;
        int i2;
        zw1 zw1Var = this.b;
        zw1Var.o5();
        ot1 ot1Var = zw1Var.d0;
        boolean z3 = ot1Var.r4;
        s02 s02Var = ot1Var.Y0;
        if (s02Var != null && s02Var.getCurrentPage() == 0) {
            z = true;
        } else {
            z = false;
        }
        fo0 fo0Var = zw1Var.Jd;
        if (z3 && !z) {
            z2 = true;
        } else {
            z2 = false;
        }
        fo0Var.a(z2, true);
        if (z3) {
            Activity parentActivity = zw1Var.getParentActivity();
            i2 = ((e) zw1Var).classGuid;
            cm.j3(parentActivity, i2);
            w41 w41Var = w41.x;
            if (w41Var != null && w41Var.m) {
                w41Var.b();
            }
        } else {
            Activity parentActivity2 = zw1Var.getParentActivity();
            i = ((e) zw1Var).classGuid;
            cm.Y2(parentActivity2, i);
        }
        gt1 gt1Var = zw1Var.a2;
        float f2 = 0.0f;
        if (gt1Var != null) {
            ViewPropertyAnimator animate = gt1Var.animate();
            if (!z3 && !zw1Var.isInPreviewMode()) {
                f = 1.0f;
            } else {
                f = 0.0f;
            }
            animate.alpha(f).setInterpolator(i83.f).start();
        }
        gxb gxbVar = zw1Var.v1;
        if (gxbVar != null) {
            gxbVar.setVisibility(0);
            ViewPropertyAnimator animate2 = zw1Var.v1.animate();
            if (!z3 && !zw1Var.isInPreviewMode()) {
                f2 = 1.0f;
            }
            animate2.alpha(f2).setInterpolator(i83.f).withEndAction(new ytc((byte) 9, this, z3)).start();
        }
    }

    @Override
    public final void M() {
        a aVar;
        zw1 zw1Var = this.b;
        aVar = ((e) zw1Var).actionBar;
        if (!aVar.r0 && !zw1Var.j8() && TextUtils.isEmpty(zw1Var.d0.getSlowModeTimer())) {
            t7 t7Var = zw1Var.m0;
            if (t7Var != null) {
                t7Var.setVisibility(8);
            }
            r6 r6Var = zw1Var.j0;
            if (r6Var != null) {
                r6Var.e(0);
            }
            ou2 ou2Var = zw1Var.i0;
            if (ou2Var != null) {
                ou2Var.b(true);
            }
        }
    }

    @Override
    public final boolean N() {
        int i;
        zw1 zw1Var = this.b;
        if ((!zw1Var.getMessagesController().v2(zw1Var.a()) || zw1Var.A4) && (i = zw1Var.j4) != 9 && zw1Var.k4 > 0) {
            if (i != 0) {
                if (i == 3 && zw1Var.k7() == zw1Var.getUserConfig().e()) {
                    return true;
                }
                return false;
            }
            return true;
        }
        return false;
    }

    @Override
    public final void N0(View view, CharSequence charSequence, boolean z) {
        zw1 zw1Var = this.b;
        zw1Var.Bc(view, charSequence, z);
        t7 t7Var = zw1Var.m0;
        if (t7Var != null && t7Var.getVisibility() != 0) {
            zw1Var.m0.setVisibility(0);
            r6 r6Var = zw1Var.j0;
            if (r6Var != null) {
                r6Var.e(8);
            }
            ou2 ou2Var = zw1Var.i0;
            if (ou2Var != null) {
                ou2Var.b(false);
            }
        }
    }

    @Override
    public final void O() {
        zw1 zw1Var = this.b;
        zw1Var.R9 = true;
        iv1 iv1Var = zw1Var.G0;
        if (iv1Var != null) {
            iv1Var.F(true);
        }
    }

    @Override
    public final void V0(CharSequence charSequence) {
        this.b.yb(charSequence, true);
    }

    @Override
    public final boolean X0() {
        wg7 wg7Var;
        yg7 yg7Var = this.b.A5;
        if (yg7Var != null && (wg7Var = yg7Var.b) != null && !wg7Var.e.isEmpty()) {
            return true;
        }
        return false;
    }

    @Override
    public final void Z0() {
        int i;
        long j;
        long j2;
        zw1 zw1Var = this.b;
        i = ((e) zw1Var).currentAccount;
        vr0 b = vr0.b(i);
        long j3 = zw1Var.o6;
        long c = (int) zw1Var.c();
        y2a y2aVar = b.a;
        LongSparseArray U = y2aVar.U(j3, c);
        if (U != null && U.size() > 0) {
            int size = U.size();
            qr0 qr0Var = null;
            int i2 = 0;
            long j4 = 0;
            while (true) {
                if (i2 < size) {
                    j4 = U.keyAt(i2);
                    qr0Var = (qr0) U.valueAt(i2);
                    j = 0;
                    if (!qr0Var.e) {
                        break;
                    }
                    i2++;
                } else {
                    j = 0;
                    break;
                }
            }
            qr0 qr0Var2 = qr0Var;
            long j5 = j4;
            if (qr0Var2 != null && !qr0Var2.e) {
                Runnable runnable = qr0Var2.f;
                if (runnable != null) {
                    cm.r(runnable);
                }
                b.b.c0(j3, c, j5, new Object());
                if (qr0Var2.d) {
                    qr0Var2.e = true;
                    j2 = j5;
                } else {
                    y2aVar.d0(j3, c, j5);
                    j2 = j5;
                    v18 notificationCenter = b.getNotificationCenter();
                    rr0 rr0Var = new rr0(j3, qr0Var2.b, c);
                    c = c;
                    notificationCenter.k(v18.Q5, rr0Var);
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
                b.getConnectionsManager().sendRequestTyped(tL_messages_setTyping, new or0((byte) 0));
            }
        }
        zw1Var.u5(true);
    }

    @Override
    public final void a() {
        this.b.ld();
    }

    @Override
    public final void b0() {
        this.b.Da(0, false);
    }

    @Override
    public final void c() {
        gxb gxbVar = this.b.v1;
        if (gxbVar != null) {
            gxbVar.f();
        }
    }

    @Override
    public final void c1() {
        int i;
        int i2;
        zw1 zw1Var = this.b;
        if (!zw1Var.e8() && (i = zw1Var.j4) != 6 && i != 8) {
            ep7 messagesController = zw1Var.getMessagesController();
            long j = zw1Var.o6;
            long j2 = zw1Var.v4;
            i2 = ((e) zw1Var).classGuid;
            messagesController.Q4(0, i2, j, j2, null);
        }
    }

    @Override
    public final boolean d() {
        return this.b.b5();
    }

    @Override
    public final void d1() {
        gxb gxbVar = this.b.v1;
        if (gxbVar != null) {
            gxbVar.e();
        }
    }

    @Override
    public final int e() {
        return this.b.p1.J();
    }

    @Override
    public final TLRPC.Peer f() {
        return null;
    }

    @Override
    public final void g() {
        boolean z;
        zw1 zw1Var = this.b;
        if (zw1Var.E0 != null) {
            zw1Var.g0 = zw1Var.d0.getBackgroundTop();
        }
        gt1 gt1Var = zw1Var.a2;
        if (gt1Var != null) {
            gt1Var.getAdapter().j0 = true;
        }
        if (zw1Var.K5 != null) {
            cm.g3(new fq1(this, (byte) 8), 30L);
        }
        if (zw1Var.d0.W0()) {
            zw1Var.d0.R1();
            z = true;
        } else {
            z = false;
        }
        zw1Var.d0.I1(true, true, z);
        if (zw1Var.J5 != 0) {
            zw1Var.getConnectionsManager().cancelRequest(zw1Var.J5, true);
            zw1Var.J5 = 0;
        }
        zw1Var.od(0, true);
        zw1Var.Vc(false);
        zw1Var.Od(false);
    }

    @Override
    public final void h(float f) {
        int i = (f > 0.0f ? 1 : (f == 0.0f ? 0 : -1));
        zw1 zw1Var = this.b;
        if (i != 0) {
            zw1Var.U4 = true;
        }
        zw1Var.R7();
        zw1Var.T7();
        zw1Var.Dd(false, false);
        zw1Var.p1.invalidate();
        w41 w41Var = w41.x;
        if (w41Var != null && zw1Var.id != null) {
            w41Var.l();
        }
    }

    @Override
    public final void i0() {
        zw1 zw1Var = this.b;
        noa sendMessagesHelper = zw1Var.getSendMessagesHelper();
        long j = zw1Var.o6;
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
            zw1Var.l(i4, 0, true, 0, true, 0);
        }
    }

    @Override
    public final void j(boolean z) {
        int i;
        int i2;
        zw1 zw1Var = this.b;
        if (z) {
            Activity parentActivity = zw1Var.getParentActivity();
            i2 = ((e) zw1Var).classGuid;
            cm.j3(parentActivity, i2);
            zw1Var.fragmentView.requestLayout();
            return;
        }
        Activity parentActivity2 = zw1Var.getParentActivity();
        i = ((e) zw1Var).classGuid;
        cm.Y2(parentActivity2, i);
    }

    @Override
    public final void l() {
        this.b.Fc(true, false);
    }

    @Override
    public final void m1(int i) {
        int i2;
        int currentActionBarHeight = a.getCurrentActionBarHeight() + cm.M(72.0f);
        zw1 zw1Var = this.b;
        if (i < currentActionBarHeight) {
            zw1Var.u5 = false;
            if (zw1Var.v1.getVisibility() == 0) {
                zw1Var.v1.setVisibility(4);
            }
        } else {
            zw1Var.u5 = true;
            if (zw1Var.v1.getVisibility() == 4 && !zw1Var.isInPreviewMode()) {
                zw1Var.v1.setVisibility(0);
            }
        }
        zw1Var.v5 = !zw1Var.d0.W0();
        if (zw1Var.d0.W0()) {
            i2 = 65536;
        } else {
            i2 = 0;
        }
        int i3 = i + i2;
        if (this.a != i3) {
            zw1Var.g0 = 0;
        }
        this.a = i3;
    }

    @Override
    public final void n() {
        gxb gxbVar = this.b.v1;
        if (gxbVar != null) {
            gxbVar.e();
        }
    }

    @Override
    public final void n1() {
        int indexOfChild;
        int i;
        zw1 zw1Var = this.b;
        if (zw1Var.getParentActivity() != null) {
            if ((zw1Var.e != null || zw1Var.w8 != null) && zw1Var.fragmentView != null) {
                pr5 pr5Var = zw1Var.x2;
                if ((pr5Var == null || !pr5Var.c0) && (indexOfChild = zw1Var.p1.indexOfChild(zw1Var.X)) != -1) {
                    try {
                        zw1Var.fragmentView.performHapticFeedback(3, 2);
                    } catch (Exception e) {
                        pj4.g(e, true);
                    }
                    pr5 pr5Var2 = zw1Var.x2;
                    if (pr5Var2 == null) {
                        pr5Var2 = zw1Var.D4(310.0f, 3, indexOfChild + 1, false);
                        zw1Var.x2 = pr5Var2;
                    }
                    TLRPC.UserFull userFull = zw1Var.w8;
                    if (userFull != null && userFull.voice_messages_forbidden) {
                        if (zw1Var.d0.g1) {
                            i = 2131743116;
                        } else {
                            i = 2131743039;
                        }
                        pr5Var2.v(cm.V2(on6.a0(null, null, i, zw1Var.f.first_name)));
                    } else if (!dg2.v(zw1Var.e) && !dg2.s(zw1Var.e)) {
                        if (!zw1Var.b5()) {
                            boolean z = zw1Var.d0.g1;
                            pr5 pr5Var3 = zw1Var.x2;
                            TLRPC.Chat chat = zw1Var.e;
                            if (z) {
                                pr5Var3.v(dg2.L(21, chat));
                            } else {
                                pr5Var3.v(dg2.L(20, chat));
                            }
                        } else {
                            return;
                        }
                    } else if (dg2.P(20, zw1Var.e)) {
                        zw1Var.x2.v(on6.M0(2131749239, null));
                    } else if (dg2.P(21, zw1Var.e)) {
                        zw1Var.x2.v(on6.M0(2131749242, null));
                    } else if (dg2.P(7, zw1Var.e)) {
                        zw1Var.x2.v(on6.M0(2131749245, null));
                    } else {
                        TLRPC.TL_chatBannedRights tL_chatBannedRights = zw1Var.e.banned_rights;
                        if (tL_chatBannedRights != null) {
                            boolean E1 = cm.E1(tL_chatBannedRights);
                            pr5 pr5Var4 = zw1Var.x2;
                            if (E1) {
                                pr5Var4.v(on6.M0(2131753940, null));
                            } else {
                                pr5Var4.v(on6.a0("AttachMediaRestricted", null, 2131753941, on6.v(zw1Var.e.banned_rights.until_date)));
                            }
                        } else {
                            return;
                        }
                    }
                    View sendButton = zw1Var.d0.getSendButton();
                    View audioVideoButtonContainer = zw1Var.d0.getAudioVideoButtonContainer();
                    if (sendButton.getAlpha() < audioVideoButtonContainer.getAlpha()) {
                        sendButton = audioVideoButtonContainer;
                    }
                    zw1Var.x2.z(sendButton, true);
                }
            }
        }
    }

    @Override
    public final void o(CharSequence charSequence, boolean z, int i, int i2, long j) {
        c64 c64Var;
        ug7 ug7Var;
        int i3;
        long e2;
        yg7 yg7Var;
        wg7 wg7Var;
        boolean z2;
        TLRPC.Message message;
        wg7 wg7Var2;
        zw1 zw1Var = this.b;
        ArrayList arrayList = zw1Var.P6;
        if (zw1Var.E0 != null) {
            zw1Var.g0 = zw1Var.d0.getBackgroundTop();
        }
        gt1 gt1Var = zw1Var.a2;
        if (gt1Var != null && gt1Var.getAdapter() != null) {
            zw1Var.a2.getAdapter().x.a(charSequence);
        }
        if (i != 0) {
            int i4 = zw1Var.k4;
            if (i4 == -1) {
                zw1Var.k4 = 0;
                i4 = 0;
            }
            if (charSequence != null) {
                zw1Var.k4 = i4 + 1;
            }
            yg7 yg7Var2 = zw1Var.A5;
            if (yg7Var2 != null && (wg7Var2 = yg7Var2.b) != null && !wg7Var2.e.isEmpty()) {
                zw1Var.k4 = zw1Var.A5.b.e.size() + zw1Var.k4;
            }
            zw1Var.ud(false);
        }
        if (!TextUtils.isEmpty(charSequence) && (yg7Var = zw1Var.A5) != null && (wg7Var = yg7Var.b) != null && !wg7Var.e.isEmpty() && zw1Var.A5.d == null && j <= 0) {
            ArrayList arrayList2 = new ArrayList();
            zw1Var.A5.b.b(arrayList2);
            if (arrayList2.size() > 0) {
                z2 = true;
            } else {
                z2 = false;
            }
            TLRPC.Peer y1 = zw1Var.getMessagesController().y1(zw1Var.o6);
            int i5 = 0;
            while (true) {
                if (i5 >= arrayList2.size()) {
                    break;
                }
                ug7 ug7Var2 = (ug7) arrayList2.get(i5);
                if (ug7Var2 != null && (message = ug7Var2.k) != null && !ug7.C5(message.peer_id, y1)) {
                    z2 = false;
                    break;
                }
                i5++;
            }
            if (z2) {
                w41 I = d51.b0(zw1Var).I(2131624063, on6.M0(2131743826, null), on6.M0(2131743825, null));
                ei9 ei9Var = ((t41) I.e).a;
                ei9Var.setScaleX(1.8f);
                ei9Var.setScaleY(1.8f);
                I.k(true);
            }
        }
        if (dg2.c0(zw1Var.e) && !zw1Var.A4 && (ug7Var = zw1Var.I5) != null) {
            TLRPC.TL_forumTopic tL_forumTopic = ug7Var.j1;
            if (tL_forumTopic == null) {
                i3 = ((e) zw1Var).currentAccount;
                e2 = ug7.e2(i3, zw1Var.I5.k, true, false);
            } else {
                e2 = tL_forumTopic.id;
            }
            long j2 = e2;
            if (j2 != 0) {
                zw1Var.getMediaDataController().F(zw1Var.o6, j2, false);
            }
        }
        zw1Var.hc(false, null, null, null, null, z, i, null, false, j, null, true);
        ot1 ot1Var = zw1Var.d0;
        if (ot1Var != null && ot1Var.getEmojiView() != null && (c64Var = zw1Var.d0.getEmojiView().X0) != null) {
            if (c64Var.e) {
                ep7.s1(c64Var.a).Q4(2, 0, c64Var.b, c64Var.c, null);
            }
            c64Var.f = -1L;
        }
        if (!zw1Var.getMessagesController().N3() && zw1Var.getMessagesController().M3 <= 0 && zw1Var.getMessagesController().g4 < 2 && !zw1Var.getUserConfig().p() && !TextUtils.isEmpty(charSequence) && arrayList != null) {
            for (int i6 = 1; i6 < Math.min(5, arrayList.size()); i6++) {
                ug7 ug7Var3 = (ug7) arrayList.get(i6);
                if (ug7Var3 != null && !ug7Var3.T3() && ((ug7.W4(ug7Var3.k) || ug7Var3.l4()) && ug7Var3.k.media_unread)) {
                    nlc.z(ug7Var3, true);
                }
            }
        }
    }

    @Override
    public final void o1(boolean z) {
        zw1 zw1Var = this.b;
        View view = zw1Var.O2;
        if (view != null) {
            view.setVisibility(8);
        }
        zw1Var.w5 = !z;
    }

    @Override
    public final TLRPC.TL_channels_sendAsPeers q() {
        return this.b.Na;
    }

    @Override
    public final void s(float f, int i) {
        s sVar = this.b.t3;
        if (sVar != null) {
            sVar.n(f, i);
        }
    }

    @Override
    public final void s0(int i) {
        int i2;
        if (i == 0) {
            i2 = 8;
        } else {
            i2 = 0;
        }
        zw1 zw1Var = this.b;
        if (zw1Var.u3.getVisibility() != i2) {
            zw1Var.u3.setVisibility(i2);
        }
    }

    @Override
    public final void w() {
        boolean z;
        zw1 zw1Var = this.b;
        ot1 ot1Var = zw1Var.d0;
        boolean z2 = ot1Var.r4;
        s02 s02Var = ot1Var.Y0;
        boolean z3 = false;
        if (s02Var != null && s02Var.getCurrentPage() == 0) {
            z = true;
        } else {
            z = false;
        }
        fo0 fo0Var = zw1Var.Jd;
        if (z2 && !z) {
            z3 = true;
        }
        fo0Var.a(z3, true);
    }

    @Override
    public final int w0() {
        return this.b.p1.getHeight();
    }

    @Override
    public final void w1(int i, int i2, int i3, long j, long j2, boolean z) {
        boolean z2;
        zw1 zw1Var = this.b;
        boolean z3 = false;
        if (zw1Var.t3 == null && CameraView.isCameraAllowed() && zw1Var.getParentActivity() != null) {
            Activity parentActivity = zw1Var.getParentActivity();
            xw1 xw1Var = zw1Var.Ka;
            int i4 = r26.e;
            s sVar = new s(parentActivity, zw1Var, xw1Var, true);
            zw1Var.t3 = sVar;
            sVar.setAnimationCallback(new jn1(zw1Var, (byte) 7));
            zw1Var.t3.setTrimCallback(new jn1(zw1Var, (byte) 8));
            zw1Var.t3.setRecordingUiFrameCallback(new uu6(zw1Var));
            zw1Var.t3.setClipToPadding(false);
            s sVar2 = zw1Var.t3;
            jn0 jn0Var = zw1Var.O;
            ms1 ms1Var = zw1Var.x;
            ozc ozcVar = sVar2.O1;
            f6c f6cVar = sVar2.h;
            if (f6cVar != null && f6cVar.a()) {
                z2 = true;
            } else {
                z2 = false;
            }
            ty tyVar = new ty(sVar2, ms1Var, z2, (byte) 5);
            hn0 c = jn0Var.c(ozcVar, tyVar, false);
            sVar2.J2 = c;
            c.r(0);
            ozcVar.setGlass(sVar2.J2);
            View[] viewArr = {sVar2.M, sVar2.L, sVar2.U0};
            for (int i5 = 0; i5 < 3; i5++) {
                View view = viewArr[i5];
                hn0 c2 = jn0Var.c(view, tyVar, false);
                c2.r(cm.M(3.0f));
                c2.s(cm.M(22.0f));
                view.setBackground(c2);
            }
            int indexOfChild = zw1Var.p1.indexOfChild(zw1Var.X);
            if (indexOfChild < 0) {
                indexOfChild = zw1Var.p1.getChildCount();
            }
            zw1Var.p1.addView(zw1Var.t3, Math.min(indexOfChild + 1, zw1Var.p1.getChildCount()), zdf.e(-1, -1, 51));
        }
        s sVar3 = zw1Var.t3;
        if (sVar3 != null) {
            if (i == 0) {
                sVar3.L();
                zw1Var.D0.I0();
                zw1Var.G0.O();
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
                sVar3.H(i, i2, i3, j, j2, z);
            }
        }
    }

    @Override
    public final void x(boolean z) {
        this.b.Fc(false, z);
    }

    @Override
    public final TL_stories.StoryItem x0() {
        return null;
    }

    @Override
    public final void x1() {
        zw1 zw1Var = this.b;
        pr5 pr5Var = zw1Var.y2;
        if (pr5Var != null) {
            pr5Var.f(true);
        }
        pr5 pr5Var2 = zw1Var.A2;
        if (pr5Var2 != null) {
            pr5Var2.f(true);
        }
    }

    @Override
    public final boolean z0(long j) {
        return false;
    }
}
