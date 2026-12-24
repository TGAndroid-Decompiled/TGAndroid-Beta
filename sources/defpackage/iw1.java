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
import org.telegram.tlgen.TLMethod_messages_setTyping;
import org.telegram.ui.ActionBar.a;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.s;
public final class iw1 implements a22 {
    public int a;
    public final yx1 b;

    public iw1(yx1 yx1Var) {
        this.b = yx1Var;
    }

    @Override
    public final void A1() {
        a aVar;
        yx1 yx1Var = this.b;
        aVar = ((e) yx1Var).actionBar;
        if (!aVar.r0) {
            t7 t7Var = yx1Var.n0;
            if (t7Var != null) {
                t7Var.setVisibility(0);
            }
            r6 r6Var = yx1Var.k0;
            if (r6Var != null) {
                r6Var.e(8);
            }
            rv2 rv2Var = yx1Var.j0;
            if (rv2Var != null) {
                rv2Var.b(false);
            }
        }
    }

    @Override
    public final boolean B0() {
        s sVar = this.b.u3;
        if (sVar != null && sVar.y()) {
            return true;
        }
        return false;
    }

    @Override
    public final void B1() {
        yx1 yx1Var = this.b;
        f71 f71Var = yx1Var.c2;
        if (f71Var != null) {
            f71Var.U0(0, null);
        }
        yx1Var.ta();
    }

    @Override
    public final void C() {
        izb izbVar = this.b.w1;
        if (izbVar != null) {
            izbVar.f();
        }
    }

    @Override
    public final void D0(CharSequence charSequence, boolean z, boolean z2) {
        boolean z3;
        CharSequence charSequence2;
        long j;
        ws5 ws5Var;
        TLRPC.ChatFull chatFull;
        MediaController x = MediaController.x();
        boolean isEmpty = TextUtils.isEmpty(charSequence);
        boolean z4 = false;
        yx1 yx1Var = this.b;
        if (isEmpty && !yx1Var.e0.Y0()) {
            z3 = false;
        } else {
            z3 = true;
        }
        x.Q = z3;
        du1 du1Var = yx1Var.b2;
        if (du1Var != null && du1Var.getAdapter() != null) {
            charSequence2 = charSequence;
            yx1Var.b2.getAdapter().U(charSequence2, yx1Var.e0.getCursorPosition(), yx1Var.Q6, false, false);
        } else {
            charSequence2 = charSequence;
        }
        f25 f25Var = yx1Var.f6;
        if (f25Var != null) {
            cn.r(f25Var);
            yx1Var.f6 = null;
        }
        TLRPC.Chat chat = yx1Var.e;
        if (chat == null || hh2.m(chat)) {
            lu1 lu1Var = yx1Var.e0;
            if (lu1Var.Q3 && (!lu1Var.Y0() || !yx1Var.e0.S2)) {
                if (z) {
                    yx1Var.Bb(charSequence2, true);
                } else {
                    yx1Var.e5(charSequence2);
                    f25 f25Var2 = new f25((Object) this, (Object) charSequence2, false, (byte) 4);
                    yx1Var.f6 = f25Var2;
                    if (cn.S == null) {
                        j = 3000;
                    } else {
                        j = 1000;
                    }
                    cn.h3(f25Var2, j);
                }
            }
        }
        vu1 vu1Var = yx1Var.fb;
        if (vu1Var != null) {
            ArrayList arrayList = vu1Var.J;
            for (int i = 0; i < arrayList.size(); i++) {
                ((x24) arrayList.get(i)).n = true;
            }
        }
        lm9 lm9Var = lm9.B;
        if (lm9Var != null) {
            lm9Var.l = true;
        }
        lm9 lm9Var2 = lm9.C;
        if (lm9Var2 != null) {
            lm9Var2.l = true;
        }
        if (!z2) {
            ws5 ws5Var2 = yx1Var.z2;
            if ((ws5Var2 != null && ws5Var2.c0) || ((ws5Var = yx1Var.B2) != null && ws5Var.c0)) {
                if (ws5Var2 != null) {
                    ws5Var2.f(true);
                }
                ws5 ws5Var3 = yx1Var.B2;
                if (ws5Var3 != null) {
                    ws5Var3.f(true);
                    return;
                }
                return;
            }
            xo1 xo1Var = yx1Var.wb;
            if (uwc.D(yx1Var.f) || ((chatFull = yx1Var.x8) != null && chatFull.slowmode_next_send_date > 0 && yx1Var.k4 == 0)) {
                z4 = true;
            }
            if (!yx1Var.C2 && !yx1Var.A2 && !z4 && yxa.K < 3 && !yx1Var.e0.Y0()) {
                cn.r(xo1Var);
                cn.h3(xo1Var, 4000L);
            }
        }
    }

    @Override
    public final void E0() {
        s sVar = this.b.u3;
        if (sVar != null) {
            sVar.W();
        }
    }

    @Override
    public final boolean F0() {
        yx1 yx1Var = this.b;
        TLRPC.User user = yx1Var.f;
        if (user != null && !uwc.D(user) && !yx1Var.f.bot && yx1Var.h == null && yx1Var.k4 == 0) {
            return true;
        }
        return false;
    }

    @Override
    public final void H0() {
        int i;
        yx1 yx1Var = this.b;
        Activity parentActivity = yx1Var.getParentActivity();
        i = ((e) yx1Var).currentAccount;
        long j = yx1Var.p6;
        uk7 uk7Var = yx1Var.C5;
        if (uk7Var == null) {
            uk7Var = uk7.a();
        }
        new tk7(parentActivity, i, j, uk7Var, yx1Var, yx1Var.getResourceProvider(), 0, new io1(yx1Var, (byte) 10)).show();
    }

    @Override
    public final void J0() {
        this.b.Y4();
    }

    @Override
    public final nx1 K() {
        return this.b.H5;
    }

    @Override
    public final void K0() {
        boolean z;
        boolean z2;
        int i;
        float f;
        int i2;
        yx1 yx1Var = this.b;
        yx1Var.o5();
        lu1 lu1Var = yx1Var.e0;
        boolean z3 = lu1Var.r4;
        q12 q12Var = lu1Var.Y0;
        if (q12Var != null && q12Var.getCurrentPage() == 0) {
            z = true;
        } else {
            z = false;
        }
        fp0 fp0Var = yx1Var.Nd;
        if (z3 && !z) {
            z2 = true;
        } else {
            z2 = false;
        }
        fp0Var.a(z2, true);
        if (z3) {
            Activity parentActivity = yx1Var.getParentActivity();
            i2 = ((e) yx1Var).classGuid;
            cn.k3(parentActivity, i2);
            w51 w51Var = w51.x;
            if (w51Var != null && w51Var.m) {
                w51Var.b();
            }
        } else {
            Activity parentActivity2 = yx1Var.getParentActivity();
            i = ((e) yx1Var).classGuid;
            cn.Z2(parentActivity2, i);
        }
        du1 du1Var = yx1Var.b2;
        float f2 = 0.0f;
        if (du1Var != null) {
            ViewPropertyAnimator animate = du1Var.animate();
            if (!z3 && !yx1Var.isInPreviewMode()) {
                f = 1.0f;
            } else {
                f = 0.0f;
            }
            animate.alpha(f).setInterpolator(m93.f).start();
        }
        izb izbVar = yx1Var.w1;
        if (izbVar != null) {
            izbVar.setVisibility(0);
            ViewPropertyAnimator animate2 = yx1Var.w1.animate();
            if (!z3 && !yx1Var.isInPreviewMode()) {
                f2 = 1.0f;
            }
            animate2.alpha(f2).setInterpolator(m93.f).withEndAction(new gwc((byte) 9, this, z3)).start();
        }
    }

    @Override
    public final void M() {
        a aVar;
        yx1 yx1Var = this.b;
        aVar = ((e) yx1Var).actionBar;
        if (!aVar.r0 && !yx1Var.m8() && TextUtils.isEmpty(yx1Var.e0.getSlowModeTimer())) {
            t7 t7Var = yx1Var.n0;
            if (t7Var != null) {
                t7Var.setVisibility(8);
            }
            r6 r6Var = yx1Var.k0;
            if (r6Var != null) {
                r6Var.e(0);
            }
            rv2 rv2Var = yx1Var.j0;
            if (rv2Var != null) {
                rv2Var.b(true);
            }
        }
    }

    @Override
    public final void N0(View view, CharSequence charSequence, boolean z) {
        yx1 yx1Var = this.b;
        yx1Var.Gc(view, charSequence, z);
        t7 t7Var = yx1Var.n0;
        if (t7Var != null && t7Var.getVisibility() != 0) {
            yx1Var.n0.setVisibility(0);
            r6 r6Var = yx1Var.k0;
            if (r6Var != null) {
                r6Var.e(8);
            }
            rv2 rv2Var = yx1Var.j0;
            if (rv2Var != null) {
                rv2Var.b(false);
            }
        }
    }

    @Override
    public final void W0(CharSequence charSequence) {
        this.b.Bb(charSequence, true);
    }

    @Override
    public final boolean Y0() {
        hi7 hi7Var;
        ji7 ji7Var = this.b.B5;
        if (ji7Var != null && (hi7Var = ji7Var.b) != null && !hi7Var.e.isEmpty()) {
            return true;
        }
        return false;
    }

    @Override
    public final void a() {
        this.b.rd();
    }

    @Override
    public final boolean a0() {
        int i;
        yx1 yx1Var = this.b;
        if ((!yx1Var.getMessagesController().y2(yx1Var.a()) || yx1Var.B4) && (i = yx1Var.k4) != 9 && yx1Var.l4 > 0) {
            if (i != 0) {
                if (i == 3 && yx1Var.l7() == yx1Var.getUserConfig().e()) {
                    return true;
                }
                return false;
            }
            return true;
        }
        return false;
    }

    @Override
    public final void a1() {
        int i;
        long j;
        long j2;
        yx1 yx1Var = this.b;
        i = ((e) yx1Var).currentAccount;
        vs0 b = vs0.b(i);
        long j3 = yx1Var.p6;
        long c = (int) yx1Var.c();
        n4a n4aVar = b.a;
        LongSparseArray U = n4aVar.U(j3, c);
        if (U != null && U.size() > 0) {
            int size = U.size();
            qs0 qs0Var = null;
            int i2 = 0;
            long j4 = 0;
            while (true) {
                if (i2 < size) {
                    j4 = U.keyAt(i2);
                    qs0Var = (qs0) U.valueAt(i2);
                    j = 0;
                    if (!qs0Var.e) {
                        break;
                    }
                    i2++;
                } else {
                    j = 0;
                    break;
                }
            }
            qs0 qs0Var2 = qs0Var;
            long j5 = j4;
            if (qs0Var2 != null && !qs0Var2.e) {
                Runnable runnable = qs0Var2.f;
                if (runnable != null) {
                    cn.r(runnable);
                }
                b.b.c0(j3, c, j5, new Object());
                if (qs0Var2.d) {
                    qs0Var2.e = true;
                    j2 = j5;
                } else {
                    n4aVar.e0(j3, c, j5);
                    j2 = j5;
                    j38 notificationCenter = b.getNotificationCenter();
                    rs0 rs0Var = new rs0(j3, qs0Var2.b, c);
                    c = c;
                    notificationCenter.k(j38.U5, rs0Var);
                }
                TLRPC.TL_sendMessageStopDraftAction tL_sendMessageStopDraftAction = new TLRPC.TL_sendMessageStopDraftAction();
                tL_sendMessageStopDraftAction.random_id = j2;
                TLMethod_messages_setTyping tLMethod_messages_setTyping = new TLMethod_messages_setTyping();
                tLMethod_messages_setTyping.peer = b.getMessagesController().m1(j3);
                tLMethod_messages_setTyping.action = tL_sendMessageStopDraftAction;
                if (c != j) {
                    tLMethod_messages_setTyping.flags |= 1;
                    tLMethod_messages_setTyping.top_msg_id = (int) c;
                }
                b.getConnectionsManager().sendRequestTyped(tLMethod_messages_setTyping, new os0((byte) 0));
            }
        }
        yx1Var.u5(true);
    }

    @Override
    public final void c() {
        izb izbVar = this.b.w1;
        if (izbVar != null) {
            izbVar.f();
        }
    }

    @Override
    public final boolean d() {
        return this.b.b5();
    }

    @Override
    public final int e() {
        return this.b.q1.J();
    }

    @Override
    public final void f0() {
        yx1 yx1Var = this.b;
        yx1Var.T9 = true;
        gw1 gw1Var = yx1Var.H0;
        if (gw1Var != null) {
            gw1Var.F(true);
        }
    }

    @Override
    public final TLRPC.Peer g() {
        return null;
    }

    @Override
    public final void h() {
        boolean z;
        yx1 yx1Var = this.b;
        if (yx1Var.F0 != null) {
            yx1Var.h0 = yx1Var.e0.getBackgroundTop();
        }
        du1 du1Var = yx1Var.b2;
        if (du1Var != null) {
            du1Var.getAdapter().j0 = true;
        }
        if (yx1Var.L5 != null) {
            cn.h3(new zq1(this, (byte) 10), 30L);
        }
        if (yx1Var.e0.Z0()) {
            yx1Var.e0.V1();
            z = true;
        } else {
            z = false;
        }
        yx1Var.e0.M1(true, true, z);
        if (yx1Var.K5 != 0) {
            yx1Var.getConnectionsManager().cancelRequest(yx1Var.K5, true);
            yx1Var.K5 = 0;
        }
        yx1Var.ud(0, true);
        yx1Var.bd(false);
        yx1Var.Ud(false);
    }

    @Override
    public final void h0() {
        this.b.Ga(0, false);
    }

    @Override
    public final void i(float f) {
        int i = (f > 0.0f ? 1 : (f == 0.0f ? 0 : -1));
        yx1 yx1Var = this.b;
        if (i != 0) {
            yx1Var.V4 = true;
        }
        yx1Var.T7();
        yx1Var.V7();
        yx1Var.Jd(false, false);
        yx1Var.q1.invalidate();
        w51 w51Var = w51.x;
        if (w51Var != null && yx1Var.md != null) {
            w51Var.l();
        }
    }

    @Override
    public final void i1() {
        int i;
        int i2;
        yx1 yx1Var = this.b;
        if (!yx1Var.h8() && (i = yx1Var.k4) != 6 && i != 8) {
            pq7 messagesController = yx1Var.getMessagesController();
            long j = yx1Var.p6;
            long j2 = yx1Var.w4;
            i2 = ((e) yx1Var).classGuid;
            messagesController.U4(0, i2, j, j2, null);
        }
    }

    @Override
    public final void k0() {
        yx1 yx1Var = this.b;
        eqa sendMessagesHelper = yx1Var.getSendMessagesHelper();
        long j = yx1Var.p6;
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
            yx1Var.l(i4, 0, true, 0, true, 0);
        }
    }

    @Override
    public final void l(boolean z) {
        int i;
        int i2;
        yx1 yx1Var = this.b;
        if (z) {
            Activity parentActivity = yx1Var.getParentActivity();
            i2 = ((e) yx1Var).classGuid;
            cn.k3(parentActivity, i2);
            yx1Var.fragmentView.requestLayout();
            return;
        }
        Activity parentActivity2 = yx1Var.getParentActivity();
        i = ((e) yx1Var).classGuid;
        cn.Z2(parentActivity2, i);
    }

    @Override
    public final void l1() {
        izb izbVar = this.b.w1;
        if (izbVar != null) {
            izbVar.e();
        }
    }

    @Override
    public final void m() {
        this.b.Kc(true, false);
    }

    @Override
    public final void m1(int i) {
        int i2;
        int currentActionBarHeight = a.getCurrentActionBarHeight() + cn.M(72.0f);
        yx1 yx1Var = this.b;
        if (i < currentActionBarHeight) {
            yx1Var.v5 = false;
            if (yx1Var.w1.getVisibility() == 0) {
                yx1Var.w1.setVisibility(4);
            }
        } else {
            yx1Var.v5 = true;
            if (yx1Var.w1.getVisibility() == 4 && !yx1Var.isInPreviewMode()) {
                yx1Var.w1.setVisibility(0);
            }
        }
        yx1Var.w5 = !yx1Var.e0.Z0();
        if (yx1Var.e0.Z0()) {
            i2 = 65536;
        } else {
            i2 = 0;
        }
        int i3 = i + i2;
        if (this.a != i3) {
            yx1Var.h0 = 0;
        }
        this.a = i3;
    }

    @Override
    public final void n() {
        izb izbVar = this.b.w1;
        if (izbVar != null) {
            izbVar.e();
        }
    }

    @Override
    public final void n1() {
        int indexOfChild;
        int i;
        yx1 yx1Var = this.b;
        if (yx1Var.getParentActivity() != null) {
            if ((yx1Var.e != null || yx1Var.y8 != null) && yx1Var.fragmentView != null) {
                ws5 ws5Var = yx1Var.y2;
                if ((ws5Var == null || !ws5Var.c0) && (indexOfChild = yx1Var.q1.indexOfChild(yx1Var.Y)) != -1) {
                    try {
                        yx1Var.fragmentView.performHapticFeedback(3, 2);
                    } catch (Exception e) {
                        tk4.g(e, true);
                    }
                    ws5 ws5Var2 = yx1Var.y2;
                    if (ws5Var2 == null) {
                        ws5Var2 = yx1Var.D4(310.0f, 3, indexOfChild + 1, false);
                        yx1Var.y2 = ws5Var2;
                    }
                    TLRPC.UserFull userFull = yx1Var.y8;
                    if (userFull != null && userFull.voice_messages_forbidden) {
                        if (yx1Var.e0.g1) {
                            i = 2131743040;
                        } else {
                            i = 2131742963;
                        }
                        ws5Var2.v(cn.W2(xo6.a0(null, null, i, yx1Var.f.first_name)));
                    } else if (!hh2.v(yx1Var.e) && !hh2.s(yx1Var.e)) {
                        if (!yx1Var.b5()) {
                            boolean z = yx1Var.e0.g1;
                            ws5 ws5Var3 = yx1Var.y2;
                            TLRPC.Chat chat = yx1Var.e;
                            if (z) {
                                ws5Var3.v(hh2.L(21, chat));
                            } else {
                                ws5Var3.v(hh2.L(20, chat));
                            }
                        } else {
                            return;
                        }
                    } else if (hh2.P(20, yx1Var.e)) {
                        yx1Var.y2.v(xo6.M0(2131749193, null));
                    } else if (hh2.P(21, yx1Var.e)) {
                        yx1Var.y2.v(xo6.M0(2131749196, null));
                    } else if (hh2.P(7, yx1Var.e)) {
                        yx1Var.y2.v(xo6.M0(2131749199, null));
                    } else {
                        TLRPC.TL_chatBannedRights tL_chatBannedRights = yx1Var.e.banned_rights;
                        if (tL_chatBannedRights != null) {
                            boolean F1 = cn.F1(tL_chatBannedRights);
                            ws5 ws5Var4 = yx1Var.y2;
                            if (F1) {
                                ws5Var4.v(xo6.M0(2131753908, null));
                            } else {
                                ws5Var4.v(xo6.a0("AttachMediaRestricted", null, 2131753909, xo6.v(yx1Var.e.banned_rights.until_date)));
                            }
                        } else {
                            return;
                        }
                    }
                    View sendButton = yx1Var.e0.getSendButton();
                    View audioVideoButtonContainer = yx1Var.e0.getAudioVideoButtonContainer();
                    if (sendButton.getAlpha() < audioVideoButtonContainer.getAlpha()) {
                        sendButton = audioVideoButtonContainer;
                    }
                    yx1Var.y2.A(sendButton, true);
                }
            }
        }
    }

    @Override
    public final void p(CharSequence charSequence, boolean z, int i, int i2, long j) {
        j74 j74Var;
        fi7 fi7Var;
        int i3;
        long i22;
        ji7 ji7Var;
        hi7 hi7Var;
        boolean z2;
        TLRPC.Message message;
        hi7 hi7Var2;
        yx1 yx1Var = this.b;
        ArrayList arrayList = yx1Var.Q6;
        if (yx1Var.F0 != null) {
            yx1Var.h0 = yx1Var.e0.getBackgroundTop();
        }
        du1 du1Var = yx1Var.b2;
        if (du1Var != null && du1Var.getAdapter() != null) {
            yx1Var.b2.getAdapter().x.a(charSequence);
        }
        if (i != 0) {
            int i4 = yx1Var.l4;
            if (i4 == -1) {
                yx1Var.l4 = 0;
                i4 = 0;
            }
            if (charSequence != null) {
                yx1Var.l4 = i4 + 1;
            }
            ji7 ji7Var2 = yx1Var.B5;
            if (ji7Var2 != null && (hi7Var2 = ji7Var2.b) != null && !hi7Var2.e.isEmpty()) {
                yx1Var.l4 = yx1Var.B5.b.e.size() + yx1Var.l4;
            }
            yx1Var.Ad(false);
        }
        if (!TextUtils.isEmpty(charSequence) && (ji7Var = yx1Var.B5) != null && (hi7Var = ji7Var.b) != null && !hi7Var.e.isEmpty() && yx1Var.B5.d == null && j <= 0) {
            ArrayList arrayList2 = new ArrayList();
            yx1Var.B5.b.b(arrayList2);
            if (arrayList2.size() > 0) {
                z2 = true;
            } else {
                z2 = false;
            }
            TLRPC.Peer B1 = yx1Var.getMessagesController().B1(yx1Var.p6);
            int i5 = 0;
            while (true) {
                if (i5 >= arrayList2.size()) {
                    break;
                }
                fi7 fi7Var2 = (fi7) arrayList2.get(i5);
                if (fi7Var2 != null && (message = fi7Var2.k) != null && !fi7.J5(message.peer_id, B1)) {
                    z2 = false;
                    break;
                }
                i5++;
            }
            if (z2) {
                w51 I = d61.b0(yx1Var).I(2131624064, xo6.M0(2131743752, null), xo6.M0(2131743751, null));
                yj9 yj9Var = ((t51) I.e).a;
                yj9Var.setScaleX(1.8f);
                yj9Var.setScaleY(1.8f);
                I.k(true);
            }
        }
        if (hh2.c0(yx1Var.e) && !yx1Var.B4 && (fi7Var = yx1Var.J5) != null) {
            TLRPC.TL_forumTopic tL_forumTopic = fi7Var.j1;
            if (tL_forumTopic == null) {
                i3 = ((e) yx1Var).currentAccount;
                i22 = fi7.i2(i3, yx1Var.J5.k, true, false);
            } else {
                i22 = tL_forumTopic.id;
            }
            long j2 = i22;
            if (j2 != 0) {
                yx1Var.getMediaDataController().G(yx1Var.p6, j2, false);
            }
        }
        yx1Var.mc(false, null, null, null, z, i, null, false, j, true);
        lu1 lu1Var = yx1Var.e0;
        if (lu1Var != null && lu1Var.getEmojiView() != null && (j74Var = yx1Var.e0.getEmojiView().X0) != null) {
            if (j74Var.e) {
                pq7.v1(j74Var.a).U4(2, 0, j74Var.b, j74Var.c, null);
            }
            j74Var.f = -1L;
        }
        if (!yx1Var.getMessagesController().R3() && yx1Var.getMessagesController().M3 <= 0 && yx1Var.getMessagesController().g4 < 2 && !yx1Var.getUserConfig().p() && !TextUtils.isEmpty(charSequence) && arrayList != null) {
            for (int i6 = 1; i6 < Math.min(5, arrayList.size()); i6++) {
                fi7 fi7Var3 = (fi7) arrayList.get(i6);
                if (fi7Var3 != null && !fi7Var3.a4() && ((fi7.d5(fi7Var3.k) || fi7Var3.s4()) && fi7Var3.k.media_unread)) {
                    rnc.z(fi7Var3, true);
                }
            }
        }
    }

    @Override
    public final TLRPC.TL_channels_sendAsPeers r() {
        return this.b.Pa;
    }

    @Override
    public final void t(float f, int i) {
        s sVar = this.b.u3;
        if (sVar != null) {
            sVar.n(f, i);
        }
    }

    @Override
    public final void v0(int i) {
        int i2;
        if (i == 0) {
            i2 = 8;
        } else {
            i2 = 0;
        }
        yx1 yx1Var = this.b;
        if (yx1Var.v3.getVisibility() != i2) {
            yx1Var.v3.setVisibility(i2);
        }
    }

    @Override
    public final void v1(boolean z) {
        yx1 yx1Var = this.b;
        View view = yx1Var.P2;
        if (view != null) {
            view.setVisibility(8);
        }
        yx1Var.x5 = !z;
    }

    @Override
    public final void w() {
        boolean z;
        yx1 yx1Var = this.b;
        lu1 lu1Var = yx1Var.e0;
        boolean z2 = lu1Var.r4;
        q12 q12Var = lu1Var.Y0;
        boolean z3 = false;
        if (q12Var != null && q12Var.getCurrentPage() == 0) {
            z = true;
        } else {
            z = false;
        }
        fp0 fp0Var = yx1Var.Nd;
        if (z2 && !z) {
            z3 = true;
        }
        fp0Var.a(z3, true);
    }

    @Override
    public final int w0() {
        return this.b.q1.getHeight();
    }

    @Override
    public final void w1(int i, int i2, int i3, long j, long j2, boolean z) {
        boolean z2;
        yx1 yx1Var = this.b;
        boolean z3 = false;
        if (yx1Var.u3 == null && CameraView.isCameraAllowed() && yx1Var.getParentActivity() != null) {
            Activity parentActivity = yx1Var.getParentActivity();
            wx1 wx1Var = yx1Var.Ma;
            int i4 = y36.e;
            s sVar = new s(parentActivity, yx1Var, wx1Var, true);
            yx1Var.u3 = sVar;
            sVar.setAnimationCallback(new ho1(yx1Var, (byte) 7));
            yx1Var.u3.setTrimCallback(new ho1(yx1Var, (byte) 8));
            yx1Var.u3.setRecordingUiFrameCallback(new ew6(yx1Var));
            yx1Var.u3.setClipToPadding(false);
            s sVar2 = yx1Var.u3;
            ko0 ko0Var = yx1Var.P;
            kt1 kt1Var = yx1Var.x;
            z1d z1dVar = sVar2.O1;
            h8c h8cVar = sVar2.h;
            if (h8cVar != null && h8cVar.a()) {
                z2 = true;
            } else {
                z2 = false;
            }
            tz tzVar = new tz(sVar2, kt1Var, z2, (byte) 5);
            io0 c = ko0Var.c(z1dVar, tzVar, false);
            sVar2.J2 = c;
            c.r(0);
            z1dVar.setGlass(sVar2.J2);
            View[] viewArr = {sVar2.M, sVar2.L, sVar2.U0};
            for (int i5 = 0; i5 < 3; i5++) {
                View view = viewArr[i5];
                io0 c2 = ko0Var.c(view, tzVar, false);
                c2.r(cn.M(3.0f));
                c2.s(cn.M(22.0f));
                view.setBackground(c2);
            }
            int indexOfChild = yx1Var.q1.indexOfChild(yx1Var.Y);
            if (indexOfChild < 0) {
                indexOfChild = yx1Var.q1.getChildCount();
            }
            yx1Var.q1.addView(yx1Var.u3, Math.min(indexOfChild + 1, yx1Var.q1.getChildCount()), mgf.e(-1, -1, 51));
        }
        s sVar3 = yx1Var.u3;
        if (sVar3 != null) {
            if (i == 0) {
                sVar3.L();
                yx1Var.E0.I0();
                yx1Var.H0.O();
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
        this.b.Kc(false, z);
    }

    @Override
    public final TL_stories.StoryItem y0() {
        return null;
    }

    @Override
    public final boolean z0(long j) {
        return false;
    }

    @Override
    public final void z1() {
        yx1 yx1Var = this.b;
        ws5 ws5Var = yx1Var.z2;
        if (ws5Var != null) {
            ws5Var.f(true);
        }
        ws5 ws5Var2 = yx1Var.B2;
        if (ws5Var2 != null) {
            ws5Var2.f(true);
        }
    }
}
