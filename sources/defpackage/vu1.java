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
public final class vu1 implements i02 {
    public int a;
    public final kw1 b;

    public vu1(kw1 kw1Var) {
        this.b = kw1Var;
    }

    @Override
    public final void A() {
        boolean z;
        kw1 kw1Var = this.b;
        ys1 ys1Var = kw1Var.a0;
        boolean z2 = ys1Var.o4;
        xz1 xz1Var = ys1Var.V0;
        boolean z3 = false;
        if (xz1Var != null && xz1Var.getCurrentPage() == 0) {
            z = true;
        } else {
            z = false;
        }
        nn0 nn0Var = kw1Var.Cd;
        if (z2 && !z) {
            z3 = true;
        }
        nn0Var.a(z3, true);
    }

    @Override
    public final void A0(int i) {
        int i2;
        if (i == 0) {
            i2 = 8;
        } else {
            i2 = 0;
        }
        kw1 kw1Var = this.b;
        if (kw1Var.r3.getVisibility() != i2) {
            kw1Var.r3.setVisibility(i2);
        }
    }

    @Override
    public final void B(boolean z) {
        this.b.Ac(false, z);
    }

    @Override
    public final void D1() {
        nnb nnbVar = this.b.s1;
        if (nnbVar != null) {
            nnbVar.e();
        }
    }

    @Override
    public final int E0() {
        return this.b.m1.getHeight();
    }

    @Override
    public final TL_stories.StoryItem F0() {
        return null;
    }

    @Override
    public final void F1(int i) {
        int i2;
        int currentActionBarHeight = a.getCurrentActionBarHeight() + bm.M(72.0f);
        kw1 kw1Var = this.b;
        if (i < currentActionBarHeight) {
            kw1Var.r5 = false;
            if (kw1Var.s1.getVisibility() == 0) {
                kw1Var.s1.setVisibility(4);
            }
        } else {
            kw1Var.r5 = true;
            if (kw1Var.s1.getVisibility() == 4 && !kw1Var.isInPreviewMode()) {
                kw1Var.s1.setVisibility(0);
            }
        }
        kw1Var.s5 = !kw1Var.a0.T0();
        if (kw1Var.a0.T0()) {
            i2 = 65536;
        } else {
            i2 = 0;
        }
        int i3 = i + i2;
        if (this.a != i3) {
            kw1Var.d0 = 0;
        }
        this.a = i3;
    }

    @Override
    public final void H() {
        nnb nnbVar = this.b.s1;
        if (nnbVar != null) {
            nnbVar.f();
        }
    }

    @Override
    public final zv1 I() {
        return this.b.D5;
    }

    @Override
    public final void I1() {
        int indexOfChild;
        int i;
        kw1 kw1Var = this.b;
        if (kw1Var.getParentActivity() != null) {
            if ((kw1Var.e != null || kw1Var.t8 != null) && kw1Var.fragmentView != null) {
                yl5 yl5Var = kw1Var.u2;
                if ((yl5Var == null || !yl5Var.W) && (indexOfChild = kw1Var.m1.indexOfChild(kw1Var.U)) != -1) {
                    try {
                        kw1Var.fragmentView.performHapticFeedback(3, 2);
                    } catch (Exception e) {
                        mf4.g(e, true);
                    }
                    yl5 yl5Var2 = kw1Var.u2;
                    if (yl5Var2 == null) {
                        yl5Var2 = kw1Var.x4(310.0f, 3, indexOfChild + 1, false);
                        kw1Var.u2 = yl5Var2;
                    }
                    TLRPC.UserFull userFull = kw1Var.t8;
                    if (userFull != null && userFull.voice_messages_forbidden) {
                        if (kw1Var.a0.d1) {
                            i = 2131743182;
                        } else {
                            i = 2131743105;
                        }
                        yl5Var2.u(bm.V2(kh6.a0(null, null, i, kw1Var.f.first_name)));
                    } else if (!we2.v(kw1Var.e) && !we2.s(kw1Var.e)) {
                        if (!kw1Var.V4()) {
                            boolean z = kw1Var.a0.d1;
                            yl5 yl5Var3 = kw1Var.u2;
                            TLRPC.Chat chat = kw1Var.e;
                            if (z) {
                                yl5Var3.u(we2.L(21, chat));
                            } else {
                                yl5Var3.u(we2.L(20, chat));
                            }
                        } else {
                            return;
                        }
                    } else if (we2.P(20, kw1Var.e)) {
                        kw1Var.u2.u(kh6.M0(2131749292, null));
                    } else if (we2.P(21, kw1Var.e)) {
                        kw1Var.u2.u(kh6.M0(2131749295, null));
                    } else if (we2.P(7, kw1Var.e)) {
                        kw1Var.u2.u(kh6.M0(2131749298, null));
                    } else {
                        TLRPC.TL_chatBannedRights tL_chatBannedRights = kw1Var.e.banned_rights;
                        if (tL_chatBannedRights != null) {
                            boolean E1 = bm.E1(tL_chatBannedRights);
                            yl5 yl5Var4 = kw1Var.u2;
                            if (E1) {
                                yl5Var4.u(kh6.M0(2131753940, null));
                            } else {
                                yl5Var4.u(kh6.a0("AttachMediaRestricted", null, 2131753941, kh6.v(kw1Var.e.banned_rights.until_date)));
                            }
                        } else {
                            return;
                        }
                    }
                    View sendButton = kw1Var.a0.getSendButton();
                    View audioVideoButtonContainer = kw1Var.a0.getAudioVideoButtonContainer();
                    if (sendButton.getAlpha() < audioVideoButtonContainer.getAlpha()) {
                        sendButton = audioVideoButtonContainer;
                    }
                    kw1Var.u2.y(sendButton, true);
                }
            }
        }
    }

    @Override
    public final void K() {
        a aVar;
        kw1 kw1Var = this.b;
        aVar = ((e) kw1Var).actionBar;
        if (!aVar.o0 && !kw1Var.f8() && TextUtils.isEmpty(kw1Var.a0.getSlowModeTimer())) {
            t7 t7Var = kw1Var.j0;
            if (t7Var != null) {
                t7Var.setVisibility(8);
            }
            r6 r6Var = kw1Var.g0;
            if (r6Var != null) {
                r6Var.e(0);
            }
            ys2 ys2Var = kw1Var.f0;
            if (ys2Var != null) {
                ys2Var.b(true);
            }
        }
    }

    @Override
    public final boolean L0(long j) {
        return false;
    }

    @Override
    public final void P1(boolean z) {
        kw1 kw1Var = this.b;
        View view = kw1Var.L2;
        if (view != null) {
            view.setVisibility(8);
        }
        kw1Var.t5 = !z;
    }

    @Override
    public final boolean Q0() {
        ex9 ex9Var;
        r rVar = this.b.q3;
        if (rVar != null && (ex9Var = rVar.S) != null) {
            int i = ex9Var.a;
            if (i == 4 || i == 5 || i == 6) {
                return true;
            }
            return false;
        }
        return false;
    }

    @Override
    public final void Q1(int i, int i2, int i3, long j, long j2, boolean z) {
        kw1 kw1Var = this.b;
        boolean z2 = false;
        if (kw1Var.q3 == null && CameraView.isCameraAllowed() && kw1Var.getParentActivity() != null) {
            Activity parentActivity = kw1Var.getParentActivity();
            iw1 iw1Var = kw1Var.Da;
            int i4 = pw5.e;
            r rVar = new r(parentActivity, kw1Var, iw1Var, true);
            kw1Var.q3 = rVar;
            rVar.setAnimationCallback(new sm1(kw1Var, (byte) 7));
            kw1Var.q3.setTrimCallback(new sm1(kw1Var, (byte) 8));
            kw1Var.q3.setRecordingUiFrameCallback(new a55(kw1Var, (byte) 15));
            kw1Var.q3.setClipToPadding(false);
            r rVar2 = kw1Var.q3;
            sm0 sm0Var = kw1Var.L;
            wr1 wr1Var = kw1Var.x;
            View view = rVar2.G;
            qm0 c = sm0Var.c(view, wr1Var, false);
            c.r(bm.M(6.0f));
            c.s(bm.M(21.0f));
            view.setBackground(c);
            int indexOfChild = kw1Var.m1.indexOfChild(kw1Var.U);
            if (indexOfChild < 0) {
                indexOfChild = kw1Var.m1.getChildCount();
            }
            kw1Var.m1.addView(kw1Var.q3, Math.min(indexOfChild + 1, kw1Var.m1.getChildCount()), k1f.e(-1, -1, 51));
        }
        r rVar3 = kw1Var.q3;
        if (rVar3 != null) {
            if (i == 0) {
                rVar3.v();
                kw1Var.A0.G0();
                kw1Var.D0.O();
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
    public final void R1() {
        kw1 kw1Var = this.b;
        yl5 yl5Var = kw1Var.v2;
        if (yl5Var != null) {
            yl5Var.f(true);
        }
        yl5 yl5Var2 = kw1Var.x2;
        if (yl5Var2 != null) {
            yl5Var2.f(true);
        }
    }

    @Override
    public final void T0(CharSequence charSequence, boolean z, boolean z2) {
        boolean z3;
        CharSequence charSequence2;
        long j;
        yl5 yl5Var;
        TLRPC.ChatFull chatFull;
        MediaController z4 = MediaController.z();
        boolean isEmpty = TextUtils.isEmpty(charSequence);
        boolean z5 = false;
        kw1 kw1Var = this.b;
        if (isEmpty && !kw1Var.a0.S0()) {
            z3 = false;
        } else {
            z3 = true;
        }
        z4.N = z3;
        qs1 qs1Var = kw1Var.X1;
        if (qs1Var != null && qs1Var.getAdapter() != null) {
            charSequence2 = charSequence;
            kw1Var.X1.getAdapter().U(charSequence2, kw1Var.a0.getCursorPosition(), kw1Var.M6, false, false);
        } else {
            charSequence2 = charSequence;
        }
        iw4 iw4Var = kw1Var.b6;
        if (iw4Var != null) {
            bm.r(iw4Var);
            kw1Var.b6 = null;
        }
        TLRPC.Chat chat = kw1Var.e;
        if (chat == null || we2.m(chat)) {
            ys1 ys1Var = kw1Var.a0;
            if (ys1Var.N3 && (!ys1Var.S0() || !kw1Var.a0.P2)) {
                if (z) {
                    kw1Var.ub(charSequence2, true);
                } else {
                    kw1Var.Y4(charSequence2);
                    iw4 iw4Var2 = new iw4(this, charSequence2, false, (byte) 4);
                    kw1Var.b6 = iw4Var2;
                    if (bm.S == null) {
                        j = 3000;
                    } else {
                        j = 1000;
                    }
                    bm.g3(iw4Var2, j);
                }
            }
        }
        jt1 jt1Var = kw1Var.Wa;
        if (jt1Var != null) {
            ArrayList arrayList = jt1Var.G;
            for (int i = 0; i < arrayList.size(); i++) {
                ((gy3) arrayList.get(i)).n = true;
            }
        }
        xc9 xc9Var = xc9.B;
        if (xc9Var != null) {
            xc9Var.l = true;
        }
        xc9 xc9Var2 = xc9.C;
        if (xc9Var2 != null) {
            xc9Var2.l = true;
        }
        if (!z2) {
            yl5 yl5Var2 = kw1Var.v2;
            if ((yl5Var2 != null && yl5Var2.W) || ((yl5Var = kw1Var.x2) != null && yl5Var.W)) {
                if (yl5Var2 != null) {
                    yl5Var2.f(true);
                }
                yl5 yl5Var3 = kw1Var.x2;
                if (yl5Var3 != null) {
                    yl5Var3.f(true);
                    return;
                }
                return;
            }
            sn1 sn1Var = kw1Var.nb;
            if (bkc.D(kw1Var.f) || ((chatFull = kw1Var.s8) != null && chatFull.slowmode_next_send_date > 0 && kw1Var.g4 == 0)) {
                z5 = true;
            }
            if (!kw1Var.y2 && !kw1Var.w2 && !z5 && bna.L < 3 && !kw1Var.a0.S0()) {
                bm.r(sn1Var);
                bm.g3(sn1Var, 4000L);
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
        kw1 kw1Var = this.b;
        TLRPC.User user = kw1Var.f;
        if (user != null && !bkc.D(user) && !kw1Var.f.bot && kw1Var.h == null && kw1Var.g4 == 0) {
            return true;
        }
        return false;
    }

    @Override
    public final void Y0() {
        int i;
        kw1 kw1Var = this.b;
        Activity parentActivity = kw1Var.getParentActivity();
        i = ((e) kw1Var).currentAccount;
        long j = kw1Var.l6;
        bd7 bd7Var = kw1Var.y5;
        if (bd7Var == null) {
            bd7Var = bd7.a();
        }
        new ad7(parentActivity, i, j, bd7Var, kw1Var, kw1Var.getResourceProvider(), 0, new tm1(kw1Var, (byte) 9)).show();
    }

    @Override
    public final void Y1() {
        a aVar;
        kw1 kw1Var = this.b;
        aVar = ((e) kw1Var).actionBar;
        if (!aVar.o0) {
            t7 t7Var = kw1Var.j0;
            if (t7Var != null) {
                t7Var.setVisibility(0);
            }
            r6 r6Var = kw1Var.g0;
            if (r6Var != null) {
                r6Var.e(8);
            }
            ys2 ys2Var = kw1Var.f0;
            if (ys2Var != null) {
                ys2Var.b(false);
            }
        }
    }

    @Override
    public final void Z0() {
        this.b.S4();
    }

    @Override
    public final boolean a0() {
        int i;
        kw1 kw1Var = this.b;
        if ((!kw1Var.getMessagesController().v2(kw1Var.a()) || kw1Var.x4) && (i = kw1Var.g4) != 9 && kw1Var.h4 > 0) {
            if (i != 0) {
                if (i == 3 && kw1Var.e7() == kw1Var.getUserConfig().e()) {
                    return true;
                }
                return false;
            }
            return true;
        }
        return false;
    }

    @Override
    public final void a2() {
        kw1 kw1Var = this.b;
        o51 o51Var = kw1Var.Y1;
        if (o51Var != null) {
            o51Var.U0(0, null);
        }
        kw1Var.ma();
    }

    @Override
    public final void b1() {
        boolean z;
        boolean z2;
        int i;
        float f;
        int i2;
        kw1 kw1Var = this.b;
        kw1Var.i5();
        ys1 ys1Var = kw1Var.a0;
        boolean z3 = ys1Var.o4;
        xz1 xz1Var = ys1Var.V0;
        if (xz1Var != null && xz1Var.getCurrentPage() == 0) {
            z = true;
        } else {
            z = false;
        }
        nn0 nn0Var = kw1Var.Cd;
        if (z3 && !z) {
            z2 = true;
        } else {
            z2 = false;
        }
        nn0Var.a(z2, true);
        if (z3) {
            Activity parentActivity = kw1Var.getParentActivity();
            i2 = ((e) kw1Var).classGuid;
            bm.j3(parentActivity, i2);
            e41 e41Var = e41.x;
            if (e41Var != null && e41Var.m) {
                e41Var.b();
            }
        } else {
            Activity parentActivity2 = kw1Var.getParentActivity();
            i = ((e) kw1Var).classGuid;
            bm.Y2(parentActivity2, i);
        }
        qs1 qs1Var = kw1Var.X1;
        float f2 = 0.0f;
        if (qs1Var != null) {
            ViewPropertyAnimator animate = qs1Var.animate();
            if (!z3 && !kw1Var.isInPreviewMode()) {
                f = 1.0f;
            } else {
                f = 0.0f;
            }
            animate.alpha(f).setInterpolator(t63.f).start();
        }
        nnb nnbVar = kw1Var.s1;
        if (nnbVar != null) {
            nnbVar.setVisibility(0);
            ViewPropertyAnimator animate2 = kw1Var.s1.animate();
            if (!z3 && !kw1Var.isInPreviewMode()) {
                f2 = 1.0f;
            }
            animate2.alpha(f2).setInterpolator(t63.f).withEndAction(new mjc((byte) 9, this, z3)).start();
        }
    }

    @Override
    public final void c() {
        this.b.fd();
    }

    @Override
    public final void d() {
        nnb nnbVar = this.b.s1;
        if (nnbVar != null) {
            nnbVar.f();
        }
    }

    @Override
    public final void d1(View view, CharSequence charSequence, boolean z) {
        kw1 kw1Var = this.b;
        kw1Var.wc(view, charSequence, z);
        t7 t7Var = kw1Var.j0;
        if (t7Var != null && t7Var.getVisibility() != 0) {
            kw1Var.j0.setVisibility(0);
            r6 r6Var = kw1Var.g0;
            if (r6Var != null) {
                r6Var.e(8);
            }
            ys2 ys2Var = kw1Var.f0;
            if (ys2Var != null) {
                ys2Var.b(false);
            }
        }
    }

    @Override
    public final boolean e() {
        return this.b.V4();
    }

    @Override
    public final void f1(CharSequence charSequence) {
        this.b.ub(charSequence, true);
    }

    @Override
    public final boolean g1() {
        ra7 ra7Var;
        ta7 ta7Var = this.b.x5;
        if (ta7Var != null && (ra7Var = ta7Var.b) != null && !ra7Var.e.isEmpty()) {
            return true;
        }
        return false;
    }

    @Override
    public final int i() {
        return this.b.m1.J();
    }

    @Override
    public final void i0() {
        kw1 kw1Var = this.b;
        kw1Var.N9 = true;
        tu1 tu1Var = kw1Var.D0;
        if (tu1Var != null) {
            tu1Var.F(true);
        }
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
        kw1 kw1Var = this.b;
        i = ((e) kw1Var).currentAccount;
        er0 b = er0.b(i);
        long j3 = kw1Var.l6;
        long c = (int) kw1Var.c();
        fid fidVar = b.a;
        LongSparseArray y = fidVar.y(j3, c);
        if (y != null && y.size() > 0) {
            int size = y.size();
            zq0 zq0Var = null;
            int i2 = 0;
            long j4 = 0;
            while (true) {
                if (i2 < size) {
                    j4 = y.keyAt(i2);
                    zq0Var = (zq0) y.valueAt(i2);
                    j = 0;
                    if (!zq0Var.e) {
                        break;
                    }
                    i2++;
                } else {
                    j = 0;
                    break;
                }
            }
            zq0 zq0Var2 = zq0Var;
            long j5 = j4;
            if (zq0Var2 != null && !zq0Var2.e) {
                Runnable runnable = zq0Var2.f;
                if (runnable != null) {
                    bm.r(runnable);
                }
                b.b.E(j3, c, j5, new Object());
                if (zq0Var2.d) {
                    zq0Var2.e = true;
                    j2 = j5;
                } else {
                    fidVar.F(j3, c, j5);
                    j2 = j5;
                    dv7 notificationCenter = b.getNotificationCenter();
                    ar0 ar0Var = new ar0(j3, zq0Var2.b, c);
                    c = c;
                    notificationCenter.k(dv7.Q5, ar0Var);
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
                b.getConnectionsManager().sendRequestTyped(tL_messages_setTyping, new xq0((byte) 0));
            }
        }
        kw1Var.o5(true);
    }

    @Override
    public final void l() {
        boolean z;
        kw1 kw1Var = this.b;
        if (kw1Var.B0 != null) {
            kw1Var.d0 = kw1Var.a0.getBackgroundTop();
        }
        qs1 qs1Var = kw1Var.X1;
        if (qs1Var != null) {
            qs1Var.getAdapter().g0 = true;
        }
        if (kw1Var.H5 != null) {
            bm.g3(new wj1(this, (byte) 11), 30L);
        }
        if (kw1Var.a0.T0()) {
            kw1Var.a0.O1();
            z = true;
        } else {
            z = false;
        }
        kw1Var.a0.F1(true, true, z);
        if (kw1Var.G5 != 0) {
            kw1Var.getConnectionsManager().cancelRequest(kw1Var.G5, true);
            kw1Var.G5 = 0;
        }
        kw1Var.id(0, true);
        kw1Var.Qc(false);
        kw1Var.Id(false);
    }

    @Override
    public final void m0() {
        this.b.za(0, false);
    }

    @Override
    public final void n(float f) {
        int i = (f > 0.0f ? 1 : (f == 0.0f ? 0 : -1));
        kw1 kw1Var = this.b;
        if (i != 0) {
            kw1Var.R4 = true;
        }
        kw1Var.N7();
        kw1Var.P7();
        kw1Var.xd(false, false);
        kw1Var.m1.invalidate();
        e41 e41Var = e41.x;
        if (e41Var != null && kw1Var.bd != null) {
            e41Var.l();
        }
    }

    @Override
    public final void o(boolean z) {
        int i;
        int i2;
        kw1 kw1Var = this.b;
        if (z) {
            Activity parentActivity = kw1Var.getParentActivity();
            i2 = ((e) kw1Var).classGuid;
            bm.j3(parentActivity, i2);
            kw1Var.fragmentView.requestLayout();
            return;
        }
        Activity parentActivity2 = kw1Var.getParentActivity();
        i = ((e) kw1Var).classGuid;
        bm.Y2(parentActivity2, i);
    }

    @Override
    public final void p() {
        this.b.Ac(true, false);
    }

    @Override
    public final void s() {
        nnb nnbVar = this.b.s1;
        if (nnbVar != null) {
            nnbVar.e();
        }
    }

    @Override
    public final void s1() {
        int i;
        int i2;
        kw1 kw1Var = this.b;
        if (!kw1Var.a8() && (i = kw1Var.g4) != 6 && i != 8) {
            xi7 messagesController = kw1Var.getMessagesController();
            long j = kw1Var.l6;
            long j2 = kw1Var.s4;
            i2 = ((e) kw1Var).classGuid;
            messagesController.Q4(0, i2, j, j2, null);
        }
    }

    @Override
    public final void v(CharSequence charSequence, boolean z, int i, int i2, long j) {
        t24 t24Var;
        pa7 pa7Var;
        int i3;
        long c2;
        ta7 ta7Var;
        ra7 ra7Var;
        boolean z2;
        TLRPC.Message message;
        ra7 ra7Var2;
        kw1 kw1Var = this.b;
        ArrayList arrayList = kw1Var.M6;
        if (kw1Var.B0 != null) {
            kw1Var.d0 = kw1Var.a0.getBackgroundTop();
        }
        qs1 qs1Var = kw1Var.X1;
        if (qs1Var != null && qs1Var.getAdapter() != null) {
            kw1Var.X1.getAdapter().x.a(charSequence);
        }
        if (i != 0) {
            int i4 = kw1Var.h4;
            if (i4 == -1) {
                kw1Var.h4 = 0;
                i4 = 0;
            }
            if (charSequence != null) {
                kw1Var.h4 = i4 + 1;
            }
            ta7 ta7Var2 = kw1Var.x5;
            if (ta7Var2 != null && (ra7Var2 = ta7Var2.b) != null && !ra7Var2.e.isEmpty()) {
                kw1Var.h4 = kw1Var.x5.b.e.size() + kw1Var.h4;
            }
            kw1Var.od(false);
        }
        if (!TextUtils.isEmpty(charSequence) && (ta7Var = kw1Var.x5) != null && (ra7Var = ta7Var.b) != null && !ra7Var.e.isEmpty() && kw1Var.x5.d == null && j <= 0) {
            ArrayList arrayList2 = new ArrayList();
            kw1Var.x5.b.b(arrayList2);
            if (arrayList2.size() > 0) {
                z2 = true;
            } else {
                z2 = false;
            }
            TLRPC.Peer y1 = kw1Var.getMessagesController().y1(kw1Var.l6);
            int i5 = 0;
            while (true) {
                if (i5 >= arrayList2.size()) {
                    break;
                }
                pa7 pa7Var2 = (pa7) arrayList2.get(i5);
                if (pa7Var2 != null && (message = pa7Var2.k) != null && !pa7.w5(message.peer_id, y1)) {
                    z2 = false;
                    break;
                }
                i5++;
            }
            if (z2) {
                e41 I = m41.b0(kw1Var).I(2131624049, kh6.M0(2131743892, null), kh6.M0(2131743891, null));
                la9 la9Var = ((b41) I.e).a;
                la9Var.setScaleX(1.8f);
                la9Var.setScaleY(1.8f);
                I.k(true);
            }
        }
        if (we2.c0(kw1Var.e) && !kw1Var.x4 && (pa7Var = kw1Var.F5) != null) {
            TLRPC.TL_forumTopic tL_forumTopic = pa7Var.j1;
            if (tL_forumTopic == null) {
                i3 = ((e) kw1Var).currentAccount;
                c2 = pa7.c2(i3, kw1Var.F5.k, true, false);
            } else {
                c2 = tL_forumTopic.id;
            }
            long j2 = c2;
            if (j2 != 0) {
                kw1Var.getMediaDataController().F(kw1Var.l6, j2, false);
            }
        }
        kw1Var.cc(false, null, null, null, null, z, i, null, false, j, null, true);
        ys1 ys1Var = kw1Var.a0;
        if (ys1Var != null && ys1Var.getEmojiView() != null && (t24Var = kw1Var.a0.getEmojiView().U0) != null) {
            if (t24Var.e) {
                xi7.s1(t24Var.a).Q4(2, 0, t24Var.b, t24Var.c, null);
            }
            t24Var.f = -1L;
        }
        if (!kw1Var.getMessagesController().N3() && kw1Var.getMessagesController().J3 <= 0 && kw1Var.getMessagesController().d4 < 2 && !kw1Var.getUserConfig().p() && !TextUtils.isEmpty(charSequence) && arrayList != null) {
            for (int i6 = 1; i6 < Math.min(5, arrayList.size()); i6++) {
                pa7 pa7Var3 = (pa7) arrayList.get(i6);
                if (pa7Var3 != null && !pa7Var3.P3() && ((pa7.R4(pa7Var3.k) || pa7Var3.h4()) && pa7Var3.k.media_unread)) {
                    gbc.z(pa7Var3, true);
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
    public final void x0() {
        kw1 kw1Var = this.b;
        qfa sendMessagesHelper = kw1Var.getSendMessagesHelper();
        long j = kw1Var.l6;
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
            kw1Var.k(i4, 0, true, 0, true, 0);
        }
    }
}
