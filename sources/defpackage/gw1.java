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
public final class gw1 implements y12 {
    public int a;
    public final wx1 b;

    public gw1(wx1 wx1Var) {
        this.b = wx1Var;
    }

    @Override
    public final boolean A0() {
        s sVar = this.b.u3;
        if (sVar != null && sVar.z()) {
            return true;
        }
        return false;
    }

    @Override
    public final void A1() {
        wx1 wx1Var = this.b;
        d71 d71Var = wx1Var.c2;
        if (d71Var != null) {
            d71Var.U0(0, null);
        }
        wx1Var.ua();
    }

    @Override
    public final void C() {
        cyb cybVar = this.b.w1;
        if (cybVar != null) {
            cybVar.f();
        }
    }

    @Override
    public final void C0(CharSequence charSequence, boolean z, boolean z2) {
        boolean z3;
        CharSequence charSequence2;
        long j;
        ss5 ss5Var;
        TLRPC.ChatFull chatFull;
        MediaController x = MediaController.x();
        boolean isEmpty = TextUtils.isEmpty(charSequence);
        boolean z4 = false;
        wx1 wx1Var = this.b;
        if (isEmpty && !wx1Var.e0.Y0()) {
            z3 = false;
        } else {
            z3 = true;
        }
        x.Q = z3;
        bu1 bu1Var = wx1Var.b2;
        if (bu1Var != null && bu1Var.getAdapter() != null) {
            charSequence2 = charSequence;
            wx1Var.b2.getAdapter().U(charSequence2, wx1Var.e0.getCursorPosition(), wx1Var.Q6, false, false);
        } else {
            charSequence2 = charSequence;
        }
        d25 d25Var = wx1Var.f6;
        if (d25Var != null) {
            cn.r(d25Var);
            wx1Var.f6 = null;
        }
        TLRPC.Chat chat = wx1Var.e;
        if (chat == null || fh2.m(chat)) {
            ju1 ju1Var = wx1Var.e0;
            if (ju1Var.Q3 && (!ju1Var.Y0() || !wx1Var.e0.S2)) {
                if (z) {
                    wx1Var.Cb(charSequence2, true);
                } else {
                    wx1Var.e5(charSequence2);
                    d25 d25Var2 = new d25((Object) this, (Object) charSequence2, false, (byte) 4);
                    wx1Var.f6 = d25Var2;
                    if (cn.S == null) {
                        j = 3000;
                    } else {
                        j = 1000;
                    }
                    cn.h3(d25Var2, j);
                }
            }
        }
        tu1 tu1Var = wx1Var.fb;
        if (tu1Var != null) {
            ArrayList arrayList = tu1Var.J;
            for (int i = 0; i < arrayList.size(); i++) {
                ((v24) arrayList.get(i)).n = true;
            }
        }
        ll9 ll9Var = ll9.B;
        if (ll9Var != null) {
            ll9Var.l = true;
        }
        ll9 ll9Var2 = ll9.C;
        if (ll9Var2 != null) {
            ll9Var2.l = true;
        }
        if (!z2) {
            ss5 ss5Var2 = wx1Var.z2;
            if ((ss5Var2 != null && ss5Var2.c0) || ((ss5Var = wx1Var.B2) != null && ss5Var.c0)) {
                if (ss5Var2 != null) {
                    ss5Var2.f(true);
                }
                ss5 ss5Var3 = wx1Var.B2;
                if (ss5Var3 != null) {
                    ss5Var3.f(true);
                    return;
                }
                return;
            }
            vo1 vo1Var = wx1Var.wb;
            if (lvc.D(wx1Var.f) || ((chatFull = wx1Var.x8) != null && chatFull.slowmode_next_send_date > 0 && wx1Var.k4 == 0)) {
                z4 = true;
            }
            if (!wx1Var.C2 && !wx1Var.A2 && !z4 && xwa.K < 3 && !wx1Var.e0.Y0()) {
                cn.r(vo1Var);
                cn.h3(vo1Var, 4000L);
            }
        }
    }

    @Override
    public final void D0() {
        s sVar = this.b.u3;
        if (sVar != null) {
            sVar.Z();
        }
    }

    @Override
    public final boolean E0() {
        wx1 wx1Var = this.b;
        TLRPC.User user = wx1Var.f;
        if (user != null && !lvc.D(user) && !wx1Var.f.bot && wx1Var.h == null && wx1Var.k4 == 0) {
            return true;
        }
        return false;
    }

    @Override
    public final void G0() {
        int i;
        wx1 wx1Var = this.b;
        Activity parentActivity = wx1Var.getParentActivity();
        i = ((e) wx1Var).currentAccount;
        long j = wx1Var.p6;
        fk7 fk7Var = wx1Var.C5;
        if (fk7Var == null) {
            fk7Var = fk7.a();
        }
        new ek7(parentActivity, i, j, fk7Var, wx1Var, wx1Var.getResourceProvider(), 0, new go1(wx1Var, (byte) 10)).show();
    }

    @Override
    public final void I0() {
        this.b.Y4();
    }

    @Override
    public final void J0() {
        boolean z;
        boolean z2;
        int i;
        float f;
        int i2;
        wx1 wx1Var = this.b;
        wx1Var.o5();
        ju1 ju1Var = wx1Var.e0;
        boolean z3 = ju1Var.r4;
        o12 o12Var = ju1Var.Y0;
        if (o12Var != null && o12Var.getCurrentPage() == 0) {
            z = true;
        } else {
            z = false;
        }
        ep0 ep0Var = wx1Var.Nd;
        if (z3 && !z) {
            z2 = true;
        } else {
            z2 = false;
        }
        ep0Var.a(z2, true);
        if (z3) {
            Activity parentActivity = wx1Var.getParentActivity();
            i2 = ((e) wx1Var).classGuid;
            cn.k3(parentActivity, i2);
            u51 u51Var = u51.x;
            if (u51Var != null && u51Var.m) {
                u51Var.b();
            }
        } else {
            Activity parentActivity2 = wx1Var.getParentActivity();
            i = ((e) wx1Var).classGuid;
            cn.Z2(parentActivity2, i);
        }
        bu1 bu1Var = wx1Var.b2;
        float f2 = 0.0f;
        if (bu1Var != null) {
            ViewPropertyAnimator animate = bu1Var.animate();
            if (!z3 && !wx1Var.isInPreviewMode()) {
                f = 1.0f;
            } else {
                f = 0.0f;
            }
            animate.alpha(f).setInterpolator(k93.f).start();
        }
        cyb cybVar = wx1Var.w1;
        if (cybVar != null) {
            cybVar.setVisibility(0);
            ViewPropertyAnimator animate2 = wx1Var.w1.animate();
            if (!z3 && !wx1Var.isInPreviewMode()) {
                f2 = 1.0f;
            }
            animate2.alpha(f2).setInterpolator(k93.f).withEndAction(new xuc((byte) 9, this, z3)).start();
        }
    }

    @Override
    public final lx1 K() {
        return this.b.H5;
    }

    @Override
    public final void M() {
        a aVar;
        wx1 wx1Var = this.b;
        aVar = ((e) wx1Var).actionBar;
        if (!aVar.r0 && !wx1Var.n8() && TextUtils.isEmpty(wx1Var.e0.getSlowModeTimer())) {
            t7 t7Var = wx1Var.n0;
            if (t7Var != null) {
                t7Var.setVisibility(8);
            }
            r6 r6Var = wx1Var.k0;
            if (r6Var != null) {
                r6Var.e(0);
            }
            pv2 pv2Var = wx1Var.j0;
            if (pv2Var != null) {
                pv2Var.b(true);
            }
        }
    }

    @Override
    public final void M0(View view, CharSequence charSequence, boolean z) {
        wx1 wx1Var = this.b;
        wx1Var.Hc(view, charSequence, z);
        t7 t7Var = wx1Var.n0;
        if (t7Var != null && t7Var.getVisibility() != 0) {
            wx1Var.n0.setVisibility(0);
            r6 r6Var = wx1Var.k0;
            if (r6Var != null) {
                r6Var.e(8);
            }
            pv2 pv2Var = wx1Var.j0;
            if (pv2Var != null) {
                pv2Var.b(false);
            }
        }
    }

    @Override
    public final void V0(CharSequence charSequence) {
        this.b.Cb(charSequence, true);
    }

    @Override
    public final boolean X0() {
        sh7 sh7Var;
        uh7 uh7Var = this.b.B5;
        if (uh7Var != null && (sh7Var = uh7Var.b) != null && !sh7Var.e.isEmpty()) {
            return true;
        }
        return false;
    }

    @Override
    public final boolean Z() {
        int i;
        wx1 wx1Var = this.b;
        if ((!wx1Var.getMessagesController().z2(wx1Var.a()) || wx1Var.B4) && (i = wx1Var.k4) != 9 && wx1Var.l4 > 0) {
            if (i != 0) {
                if (i == 3 && wx1Var.l7() == wx1Var.getUserConfig().e()) {
                    return true;
                }
                return false;
            }
            return true;
        }
        return false;
    }

    @Override
    public final void Z0() {
        int i;
        long j;
        long j2;
        wx1 wx1Var = this.b;
        i = ((e) wx1Var).currentAccount;
        us0 b = us0.b(i);
        long j3 = wx1Var.p6;
        long c = (int) wx1Var.c();
        m3a m3aVar = b.a;
        LongSparseArray U = m3aVar.U(j3, c);
        if (U != null && U.size() > 0) {
            int size = U.size();
            ps0 ps0Var = null;
            int i2 = 0;
            long j4 = 0;
            while (true) {
                if (i2 < size) {
                    j4 = U.keyAt(i2);
                    ps0Var = (ps0) U.valueAt(i2);
                    j = 0;
                    if (!ps0Var.e) {
                        break;
                    }
                    i2++;
                } else {
                    j = 0;
                    break;
                }
            }
            ps0 ps0Var2 = ps0Var;
            long j5 = j4;
            if (ps0Var2 != null && !ps0Var2.e) {
                Runnable runnable = ps0Var2.f;
                if (runnable != null) {
                    cn.r(runnable);
                }
                b.b.c0(j3, c, j5, new Object());
                if (ps0Var2.d) {
                    ps0Var2.e = true;
                    j2 = j5;
                } else {
                    m3aVar.f0(j3, c, j5);
                    j2 = j5;
                    v28 notificationCenter = b.getNotificationCenter();
                    qs0 qs0Var = new qs0(j3, ps0Var2.b, c);
                    c = c;
                    notificationCenter.k(v28.U5, qs0Var);
                }
                TLRPC.TL_sendMessageStopDraftAction tL_sendMessageStopDraftAction = new TLRPC.TL_sendMessageStopDraftAction();
                tL_sendMessageStopDraftAction.random_id = j2;
                TLMethod_messages_setTyping tLMethod_messages_setTyping = new TLMethod_messages_setTyping();
                tLMethod_messages_setTyping.peer = b.getMessagesController().n1(j3);
                tLMethod_messages_setTyping.action = tL_sendMessageStopDraftAction;
                if (c != j) {
                    tLMethod_messages_setTyping.flags |= 1;
                    tLMethod_messages_setTyping.top_msg_id = (int) c;
                }
                b.getConnectionsManager().sendRequestTyped(tLMethod_messages_setTyping, new ns0((byte) 0));
            }
        }
        wx1Var.u5(true);
    }

    @Override
    public final void a() {
        this.b.sd();
    }

    @Override
    public final void c() {
        cyb cybVar = this.b.w1;
        if (cybVar != null) {
            cybVar.f();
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
    public final void e0() {
        wx1 wx1Var = this.b;
        wx1Var.T9 = true;
        ew1 ew1Var = wx1Var.H0;
        if (ew1Var != null) {
            ew1Var.F(true);
        }
    }

    @Override
    public final TLRPC.Peer g() {
        return null;
    }

    @Override
    public final void g0() {
        this.b.Ha(0, false);
    }

    @Override
    public final void h() {
        boolean z;
        wx1 wx1Var = this.b;
        if (wx1Var.F0 != null) {
            wx1Var.h0 = wx1Var.e0.getBackgroundTop();
        }
        bu1 bu1Var = wx1Var.b2;
        if (bu1Var != null) {
            bu1Var.getAdapter().j0 = true;
        }
        if (wx1Var.L5 != null) {
            cn.h3(new xq1(this, (byte) 10), 30L);
        }
        if (wx1Var.e0.Z0()) {
            wx1Var.e0.V1();
            z = true;
        } else {
            z = false;
        }
        wx1Var.e0.M1(true, true, z);
        if (wx1Var.K5 != 0) {
            wx1Var.getConnectionsManager().cancelRequest(wx1Var.K5, true);
            wx1Var.K5 = 0;
        }
        wx1Var.vd(0, true);
        wx1Var.cd(false);
        wx1Var.Vd(false);
    }

    @Override
    public final void h1() {
        int i;
        int i2;
        wx1 wx1Var = this.b;
        if (!wx1Var.i8() && (i = wx1Var.k4) != 6 && i != 8) {
            cq7 messagesController = wx1Var.getMessagesController();
            long j = wx1Var.p6;
            long j2 = wx1Var.w4;
            i2 = ((e) wx1Var).classGuid;
            messagesController.V4(0, i2, j, j2, null);
        }
    }

    @Override
    public final void i(float f) {
        int i = (f > 0.0f ? 1 : (f == 0.0f ? 0 : -1));
        wx1 wx1Var = this.b;
        if (i != 0) {
            wx1Var.V4 = true;
        }
        wx1Var.T7();
        wx1Var.V7();
        wx1Var.Kd(false, false);
        wx1Var.q1.invalidate();
        u51 u51Var = u51.x;
        if (u51Var != null && wx1Var.md != null) {
            u51Var.l();
        }
    }

    @Override
    public final void j0() {
        wx1 wx1Var = this.b;
        epa sendMessagesHelper = wx1Var.getSendMessagesHelper();
        long j = wx1Var.p6;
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
            wx1Var.l(i4, 0, true, 0, true, 0);
        }
    }

    @Override
    public final void k1() {
        cyb cybVar = this.b.w1;
        if (cybVar != null) {
            cybVar.e();
        }
    }

    @Override
    public final void l(boolean z) {
        int i;
        int i2;
        wx1 wx1Var = this.b;
        if (z) {
            Activity parentActivity = wx1Var.getParentActivity();
            i2 = ((e) wx1Var).classGuid;
            cn.k3(parentActivity, i2);
            wx1Var.fragmentView.requestLayout();
            return;
        }
        Activity parentActivity2 = wx1Var.getParentActivity();
        i = ((e) wx1Var).classGuid;
        cn.Z2(parentActivity2, i);
    }

    @Override
    public final void l1(int i) {
        int i2;
        int currentActionBarHeight = a.getCurrentActionBarHeight() + cn.M(72.0f);
        wx1 wx1Var = this.b;
        if (i < currentActionBarHeight) {
            wx1Var.v5 = false;
            if (wx1Var.w1.getVisibility() == 0) {
                wx1Var.w1.setVisibility(4);
            }
        } else {
            wx1Var.v5 = true;
            if (wx1Var.w1.getVisibility() == 4 && !wx1Var.isInPreviewMode()) {
                wx1Var.w1.setVisibility(0);
            }
        }
        wx1Var.w5 = !wx1Var.e0.Z0();
        if (wx1Var.e0.Z0()) {
            i2 = 65536;
        } else {
            i2 = 0;
        }
        int i3 = i + i2;
        if (this.a != i3) {
            wx1Var.h0 = 0;
        }
        this.a = i3;
    }

    @Override
    public final void m() {
        this.b.Lc(true, false);
    }

    @Override
    public final void m1() {
        int indexOfChild;
        int i;
        wx1 wx1Var = this.b;
        if (wx1Var.getParentActivity() != null) {
            if ((wx1Var.e != null || wx1Var.y8 != null) && wx1Var.fragmentView != null) {
                ss5 ss5Var = wx1Var.y2;
                if ((ss5Var == null || !ss5Var.c0) && (indexOfChild = wx1Var.q1.indexOfChild(wx1Var.Y)) != -1) {
                    try {
                        wx1Var.fragmentView.performHapticFeedback(3, 2);
                    } catch (Exception e) {
                        rk4.g(e, true);
                    }
                    ss5 ss5Var2 = wx1Var.y2;
                    if (ss5Var2 == null) {
                        ss5Var2 = wx1Var.D4(310.0f, 3, indexOfChild + 1, false);
                        wx1Var.y2 = ss5Var2;
                    }
                    TLRPC.UserFull userFull = wx1Var.y8;
                    if (userFull != null && userFull.voice_messages_forbidden) {
                        if (wx1Var.e0.g1) {
                            i = 2131743043;
                        } else {
                            i = 2131742966;
                        }
                        ss5Var2.v(cn.W2(uo6.a0(null, null, i, wx1Var.f.first_name)));
                    } else if (!fh2.v(wx1Var.e) && !fh2.s(wx1Var.e)) {
                        if (!wx1Var.b5()) {
                            boolean z = wx1Var.e0.g1;
                            ss5 ss5Var3 = wx1Var.y2;
                            TLRPC.Chat chat = wx1Var.e;
                            if (z) {
                                ss5Var3.v(fh2.L(21, chat));
                            } else {
                                ss5Var3.v(fh2.L(20, chat));
                            }
                        } else {
                            return;
                        }
                    } else if (fh2.P(20, wx1Var.e)) {
                        wx1Var.y2.v(uo6.M0(2131749196, null));
                    } else if (fh2.P(21, wx1Var.e)) {
                        wx1Var.y2.v(uo6.M0(2131749199, null));
                    } else if (fh2.P(7, wx1Var.e)) {
                        wx1Var.y2.v(uo6.M0(2131749202, null));
                    } else {
                        TLRPC.TL_chatBannedRights tL_chatBannedRights = wx1Var.e.banned_rights;
                        if (tL_chatBannedRights != null) {
                            boolean F1 = cn.F1(tL_chatBannedRights);
                            ss5 ss5Var4 = wx1Var.y2;
                            if (F1) {
                                ss5Var4.v(uo6.M0(2131753908, null));
                            } else {
                                ss5Var4.v(uo6.a0("AttachMediaRestricted", null, 2131753909, uo6.v(wx1Var.e.banned_rights.until_date)));
                            }
                        } else {
                            return;
                        }
                    }
                    View sendButton = wx1Var.e0.getSendButton();
                    View audioVideoButtonContainer = wx1Var.e0.getAudioVideoButtonContainer();
                    if (sendButton.getAlpha() < audioVideoButtonContainer.getAlpha()) {
                        sendButton = audioVideoButtonContainer;
                    }
                    wx1Var.y2.A(sendButton, true);
                }
            }
        }
    }

    @Override
    public final void n() {
        cyb cybVar = this.b.w1;
        if (cybVar != null) {
            cybVar.e();
        }
    }

    @Override
    public final void p(CharSequence charSequence, boolean z, int i, int i2, long j) {
        h74 h74Var;
        qh7 qh7Var;
        int i3;
        long i22;
        uh7 uh7Var;
        sh7 sh7Var;
        boolean z2;
        TLRPC.Message message;
        sh7 sh7Var2;
        wx1 wx1Var = this.b;
        ArrayList arrayList = wx1Var.Q6;
        if (wx1Var.F0 != null) {
            wx1Var.h0 = wx1Var.e0.getBackgroundTop();
        }
        bu1 bu1Var = wx1Var.b2;
        if (bu1Var != null && bu1Var.getAdapter() != null) {
            wx1Var.b2.getAdapter().x.a(charSequence);
        }
        if (i != 0) {
            int i4 = wx1Var.l4;
            if (i4 == -1) {
                wx1Var.l4 = 0;
                i4 = 0;
            }
            if (charSequence != null) {
                wx1Var.l4 = i4 + 1;
            }
            uh7 uh7Var2 = wx1Var.B5;
            if (uh7Var2 != null && (sh7Var2 = uh7Var2.b) != null && !sh7Var2.e.isEmpty()) {
                wx1Var.l4 = wx1Var.B5.b.e.size() + wx1Var.l4;
            }
            wx1Var.Bd(false);
        }
        if (!TextUtils.isEmpty(charSequence) && (uh7Var = wx1Var.B5) != null && (sh7Var = uh7Var.b) != null && !sh7Var.e.isEmpty() && wx1Var.B5.d == null && j <= 0) {
            ArrayList arrayList2 = new ArrayList();
            wx1Var.B5.b.b(arrayList2);
            if (arrayList2.size() > 0) {
                z2 = true;
            } else {
                z2 = false;
            }
            TLRPC.Peer C1 = wx1Var.getMessagesController().C1(wx1Var.p6);
            int i5 = 0;
            while (true) {
                if (i5 >= arrayList2.size()) {
                    break;
                }
                qh7 qh7Var2 = (qh7) arrayList2.get(i5);
                if (qh7Var2 != null && (message = qh7Var2.k) != null && !qh7.J5(message.peer_id, C1)) {
                    z2 = false;
                    break;
                }
                i5++;
            }
            if (z2) {
                u51 I = b61.b0(wx1Var).I(2131624064, uo6.M0(2131743755, null), uo6.M0(2131743754, null));
                yi9 yi9Var = ((r51) I.e).a;
                yi9Var.setScaleX(1.8f);
                yi9Var.setScaleY(1.8f);
                I.k(true);
            }
        }
        if (fh2.c0(wx1Var.e) && !wx1Var.B4 && (qh7Var = wx1Var.J5) != null) {
            TLRPC.TL_forumTopic tL_forumTopic = qh7Var.j1;
            if (tL_forumTopic == null) {
                i3 = ((e) wx1Var).currentAccount;
                i22 = qh7.i2(i3, wx1Var.J5.k, true, false);
            } else {
                i22 = tL_forumTopic.id;
            }
            long j2 = i22;
            if (j2 != 0) {
                wx1Var.getMediaDataController().G(wx1Var.p6, j2, false);
            }
        }
        wx1Var.mc(false, null, null, null, null, z, i, null, false, j, null, true);
        ju1 ju1Var = wx1Var.e0;
        if (ju1Var != null && ju1Var.getEmojiView() != null && (h74Var = wx1Var.e0.getEmojiView().X0) != null) {
            if (h74Var.e) {
                cq7.w1(h74Var.a).V4(2, 0, h74Var.b, h74Var.c, null);
            }
            h74Var.f = -1L;
        }
        if (!wx1Var.getMessagesController().S3() && wx1Var.getMessagesController().M3 <= 0 && wx1Var.getMessagesController().g4 < 2 && !wx1Var.getUserConfig().p() && !TextUtils.isEmpty(charSequence) && arrayList != null) {
            for (int i6 = 1; i6 < Math.min(5, arrayList.size()); i6++) {
                qh7 qh7Var3 = (qh7) arrayList.get(i6);
                if (qh7Var3 != null && !qh7Var3.a4() && ((qh7.d5(qh7Var3.k) || qh7Var3.s4()) && qh7Var3.k.media_unread)) {
                    jmc.z(qh7Var3, true);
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
    public final void u0(int i) {
        int i2;
        if (i == 0) {
            i2 = 8;
        } else {
            i2 = 0;
        }
        wx1 wx1Var = this.b;
        if (wx1Var.v3.getVisibility() != i2) {
            wx1Var.v3.setVisibility(i2);
        }
    }

    @Override
    public final void u1(boolean z) {
        wx1 wx1Var = this.b;
        View view = wx1Var.P2;
        if (view != null) {
            view.setVisibility(8);
        }
        wx1Var.x5 = !z;
    }

    @Override
    public final int v0() {
        return this.b.q1.getHeight();
    }

    @Override
    public final void v1(int i, int i2, int i3, long j, long j2, boolean z) {
        boolean z2;
        wx1 wx1Var = this.b;
        boolean z3 = false;
        if (wx1Var.u3 == null && CameraView.isCameraAllowed() && wx1Var.getParentActivity() != null) {
            Activity parentActivity = wx1Var.getParentActivity();
            ux1 ux1Var = wx1Var.Ma;
            int i4 = v36.e;
            s sVar = new s(parentActivity, wx1Var, ux1Var, true);
            wx1Var.u3 = sVar;
            sVar.setAnimationCallback(new fo1(wx1Var, (byte) 7));
            wx1Var.u3.setTrimCallback(new fo1(wx1Var, (byte) 8));
            wx1Var.u3.setRecordingUiFrameCallback(new bw6(wx1Var));
            wx1Var.u3.setClipToPadding(false);
            s sVar2 = wx1Var.u3;
            jo0 jo0Var = wx1Var.P;
            it1 it1Var = wx1Var.x;
            n0d n0dVar = sVar2.R1;
            z6c z6cVar = sVar2.h;
            if (z6cVar != null && z6cVar.a()) {
                z2 = true;
            } else {
                z2 = false;
            }
            tz tzVar = new tz(sVar2, it1Var, z2, (byte) 5);
            ho0 c = jo0Var.c(n0dVar, tzVar, false);
            sVar2.P2 = c;
            c.r(0);
            n0dVar.setGlass(sVar2.P2);
            View[] viewArr = {sVar2.M, sVar2.L, sVar2.X0};
            for (int i5 = 0; i5 < 3; i5++) {
                View view = viewArr[i5];
                ho0 c2 = jo0Var.c(view, tzVar, false);
                c2.r(cn.M(3.0f));
                c2.s(cn.M(22.0f));
                view.setBackground(c2);
            }
            int indexOfChild = wx1Var.q1.indexOfChild(wx1Var.Y);
            if (indexOfChild < 0) {
                indexOfChild = wx1Var.q1.getChildCount();
            }
            wx1Var.q1.addView(wx1Var.u3, Math.min(indexOfChild + 1, wx1Var.q1.getChildCount()), eff.e(-1, -1, 51));
        }
        s sVar3 = wx1Var.u3;
        if (sVar3 != null) {
            if (i == 0) {
                sVar3.O();
                wx1Var.E0.I0();
                wx1Var.H0.O();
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
    public final void w() {
        boolean z;
        wx1 wx1Var = this.b;
        ju1 ju1Var = wx1Var.e0;
        boolean z2 = ju1Var.r4;
        o12 o12Var = ju1Var.Y0;
        boolean z3 = false;
        if (o12Var != null && o12Var.getCurrentPage() == 0) {
            z = true;
        } else {
            z = false;
        }
        ep0 ep0Var = wx1Var.Nd;
        if (z2 && !z) {
            z3 = true;
        }
        ep0Var.a(z3, true);
    }

    @Override
    public final void x(boolean z) {
        this.b.Lc(false, z);
    }

    @Override
    public final TL_stories.StoryItem x0() {
        return null;
    }

    @Override
    public final boolean y0(long j) {
        return false;
    }

    @Override
    public final void y1() {
        wx1 wx1Var = this.b;
        ss5 ss5Var = wx1Var.z2;
        if (ss5Var != null) {
            ss5Var.f(true);
        }
        ss5 ss5Var2 = wx1Var.B2;
        if (ss5Var2 != null) {
            ss5Var2.f(true);
        }
    }

    @Override
    public final void z1() {
        a aVar;
        wx1 wx1Var = this.b;
        aVar = ((e) wx1Var).actionBar;
        if (!aVar.r0) {
            t7 t7Var = wx1Var.n0;
            if (t7Var != null) {
                t7Var.setVisibility(0);
            }
            r6 r6Var = wx1Var.k0;
            if (r6Var != null) {
                r6Var.e(8);
            }
            pv2 pv2Var = wx1Var.j0;
            if (pv2Var != null) {
                pv2Var.b(false);
            }
        }
    }
}
