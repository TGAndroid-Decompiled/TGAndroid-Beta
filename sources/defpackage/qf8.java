package defpackage;

import android.view.View;
import java.util.ArrayList;
import org.telegram.messenger.camera.CameraView;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stories;
import org.telegram.tlgen.TLMethod_phone_saveDefaultSendAs;
import org.telegram.ui.Components.r;
public final class qf8 implements xz1 {
    public final vg8 a;

    public qf8(vg8 vg8Var) {
        this.a = vg8Var;
    }

    @Override
    public final boolean C0() {
        b0a b0aVar;
        r rVar = this.a.k2;
        if (rVar != null && (b0aVar = rVar.S) != null) {
            int i = b0aVar.a;
            if (i == 4 || i == 5 || i == 6) {
                return true;
            }
            return false;
        }
        return false;
    }

    @Override
    public final void D0(CharSequence charSequence, boolean z, boolean z2) {
        vg8 vg8Var = this.a;
        if (vg8Var.E2 == null) {
            rf8 rf8Var = new rf8(vg8Var, vg8Var.getContext(), vg8Var.c1, vg8Var.k0.f, vg8Var.c0);
            vg8Var.E2 = rf8Var;
            rf8Var.p(new sf8(vg8Var));
            vg8Var.addView(vg8Var.E2, n6f.e(-1, -1, 83));
        }
        if (vg8Var.E2.getAdapter() != null) {
            vg8Var.E2.setDialogId(vg8Var.c1);
            boolean z3 = vg8Var.p1.f;
            rf8 rf8Var2 = vg8Var.E2;
            if (z3) {
                b97 adapter = rf8Var2.getAdapter();
                if (adapter.k0 == 0 && adapter.v0 == 0 && adapter.u0 == 0 && adapter.F0 == 0) {
                    adapter.x0 = null;
                    adapter.G = null;
                    ArrayList arrayList = adapter.B0;
                    if (arrayList != null) {
                        arrayList.clear();
                    }
                    ArrayList arrayList2 = adapter.S;
                    if (arrayList2 != null) {
                        arrayList2.clear();
                    }
                    adapter.U = null;
                    adapter.V = null;
                    ArrayList arrayList3 = adapter.y;
                    if (arrayList3 != null) {
                        arrayList3.clear();
                    }
                    ArrayList arrayList4 = adapter.J;
                    if (arrayList4 != null) {
                        arrayList4.clear();
                    }
                    ArrayList arrayList5 = adapter.K;
                    if (arrayList5 != null) {
                        arrayList5.clear();
                    }
                    ArrayList arrayList6 = adapter.N;
                    if (arrayList6 != null) {
                        arrayList6.clear();
                    }
                    ArrayList arrayList7 = adapter.O;
                    if (arrayList7 != null) {
                        arrayList7.clear();
                    }
                    adapter.f();
                }
            } else {
                b97 adapter2 = rf8Var2.getAdapter();
                pk7.u1(vg8Var.d2).Z1(Long.valueOf(vg8Var.c1));
                TLRPC.Chat M0 = pk7.u1(vg8Var.d2).M0(Long.valueOf(-vg8Var.c1));
                adapter2.getClass();
                adapter2.m0 = M0;
                vg8Var.E2.getAdapter().U(charSequence, vg8Var.C1.getCursorPosition(), null, false, false);
            }
        }
        vg8Var.invalidate();
    }

    @Override
    public final void E0() {
        r rVar = this.a.k2;
        if (rVar != null) {
            rVar.y();
        }
    }

    @Override
    public final boolean F0() {
        TLRPC.User Z1;
        vg8 vg8Var = this.a;
        if (vg8Var.c1 >= 0 && (Z1 = pk7.u1(vg8Var.d2).Z1(Long.valueOf(vg8Var.c1))) != null && !moc.D(Z1) && !Z1.bot) {
            return true;
        }
        return false;
    }

    @Override
    public final void H1() {
        this.a.D0();
    }

    @Override
    public final ov1 I() {
        return null;
    }

    @Override
    public final void I0() {
        this.a.B0();
    }

    @Override
    public final boolean M() {
        return true;
    }

    @Override
    public final void M0() {
        this.a.requestLayout();
    }

    @Override
    public final boolean W0() {
        return false;
    }

    @Override
    public final boolean f() {
        return false;
    }

    @Override
    public final int g() {
        return 0;
    }

    @Override
    public final TLRPC.Peer h() {
        eh6 eh6Var;
        boolean z;
        qob qobVar = this.a.k0;
        if (qobVar != null && (eh6Var = qobVar.B0) != null) {
            TLRPC.GroupCall groupCall = eh6Var.s;
            if (groupCall == null) {
                z = false;
            } else {
                z = !groupCall.messages_enabled;
            }
            if (!z) {
                return eh6Var.l();
            }
            return null;
        }
        return null;
    }

    @Override
    public final int m0() {
        return this.a.getHeight();
    }

    @Override
    public final void m1() {
        String str;
        int i;
        vg8 vg8Var = this.a;
        if (vg8Var.f1) {
            vg8Var.S0();
            return;
        }
        if (vg8Var.x2 == null) {
            jn5 jn5Var = new jn5(9, vg8Var.c0, vg8Var.getContext(), false);
            vg8Var.x2 = jn5Var;
            jn5Var.setVisibility(8);
            vg8Var.addView(vg8Var.x2, n6f.d(-2, -2.0f, 51, 10.0f, 0.0f, 10.0f, 0.0f));
        }
        int i2 = (vg8Var.c1 > 0L ? 1 : (vg8Var.c1 == 0L ? 0 : -1));
        int i3 = vg8Var.d2;
        if (i2 >= 0) {
            str = moc.k(pk7.u1(i3).Z1(Long.valueOf(vg8Var.c1)), true);
        } else {
            TLRPC.Chat M0 = pk7.u1(i3).M0(Long.valueOf(-vg8Var.c1));
            if (M0 != null) {
                str = M0.title;
            } else {
                str = "";
            }
        }
        jn5 jn5Var2 = vg8Var.x2;
        if (vg8Var.C1.d1) {
            i = 2131743071;
        } else {
            i = 2131742994;
        }
        jn5Var2.setText(bm.W2(wi6.a0(null, null, i, str)));
        vg8Var.x2.c(vg8Var.C1.getAudioVideoButtonContainer());
    }

    @Override
    public final TL_stories.StoryItem o0() {
        return this.a.p1.a;
    }

    @Override
    public final void u(CharSequence charSequence, boolean z, int i, int i2, long j) {
        boolean z2;
        vg8 vg8Var = this.a;
        if (vg8Var.h2) {
            bm.h3(new hu(this, j, (byte) 25), 200L);
            return;
        }
        if (j <= 0) {
            z2 = true;
        } else {
            z2 = false;
        }
        vg8Var.U(z2);
    }

    @Override
    public final boolean u0(long j) {
        vg8 vg8Var = this.a;
        ug8 ug8Var = vg8Var.p1;
        TL_stories.StoryItem storyItem = ug8Var.a;
        if (storyItem != null && (storyItem.media instanceof TLRPC.TL_messageMediaVideoStream)) {
            TLMethod_phone_saveDefaultSendAs tLMethod_phone_saveDefaultSendAs = new TLMethod_phone_saveDefaultSendAs();
            tLMethod_phone_saveDefaultSendAs.call = ((TLRPC.TL_messageMediaVideoStream) ug8Var.a.media).call;
            tLMethod_phone_saveDefaultSendAs.send_as = pk7.u1(vg8Var.d2).l1(j);
            ConnectionsManager.getInstance(vg8Var.d2).sendRequest(tLMethod_phone_saveDefaultSendAs, null);
            eh6 eh6Var = vg8Var.k0.B0;
            if (eh6Var != null) {
                TLRPC.Peer A1 = pk7.u1(vg8Var.d2).A1(j);
                TLRPC.GroupCall groupCall = eh6Var.s;
                if (groupCall != null) {
                    groupCall.flags = TLObject.setFlag(groupCall.flags, 2097152, true);
                    eh6Var.s.default_send_as = A1;
                }
            }
            vg8Var.b0(true);
            vg8Var.C1.G2(true);
            vg8Var.C1.Q(true);
            vg8Var.W0(false);
        }
        return true;
    }

    @Override
    public final void u1(int i, int i2, int i3, long j, long j2, boolean z) {
        vg8 vg8Var = this.a;
        boolean z2 = false;
        if (vg8Var.k2 == null && CameraView.isCameraAllowed()) {
            vg8Var.k2 = new r(vg8Var.getContext(), new yf8(vg8Var), vg8Var.c0, false);
            vg8Var.addView(vg8Var.k2, Math.min(vg8Var.indexOfChild(vg8Var.C1.getRecordCircle()), vg8Var.indexOfChild(vg8Var.C1.D2)), n6f.e(-1, -1, 51));
        }
        r rVar = vg8Var.k2;
        if (rVar != null) {
            if (i == 0) {
                rVar.v();
            } else if (i != 1 && i != 3 && i != 4) {
                if (i != 2) {
                    if (i != 5) {
                        return;
                    }
                } else {
                    z2 = true;
                }
                rVar.f(z2);
            } else {
                rVar.u(i, i2, i3, j, j2, z);
            }
        }
    }

    @Override
    public final TLRPC.TL_channels_sendAsPeers v() {
        eh6 eh6Var;
        boolean z;
        vg8 vg8Var = this.a;
        if (vg8Var.p1.f) {
            qob qobVar = vg8Var.k0;
            if (qobVar != null && (eh6Var = qobVar.B0) != null) {
                TLRPC.GroupCall groupCall = eh6Var.s;
                if (groupCall == null) {
                    z = false;
                } else {
                    z = !groupCall.messages_enabled;
                }
                if (z) {
                    return null;
                }
            }
            return vg8Var.o3;
        }
        return null;
    }

    @Override
    public final void x(float f, int i) {
        r rVar = this.a.k2;
        if (rVar != null) {
            rVar.h(f, i);
        }
    }

    @Override
    public final void F() {
    }

    @Override
    public final void J() {
    }

    @Override
    public final void K0() {
    }

    @Override
    public final void Q() {
    }

    @Override
    public final void R() {
    }

    @Override
    public final void T() {
    }

    @Override
    public final void c() {
    }

    @Override
    public final void d() {
    }

    @Override
    public final void d1() {
    }

    @Override
    public final void h1() {
    }

    @Override
    public final void k1() {
    }

    @Override
    public final void l() {
    }

    @Override
    public final void p() {
    }

    @Override
    public final void s() {
    }

    @Override
    public final void w1() {
    }

    @Override
    public final void y() {
    }

    @Override
    public final void z1() {
    }

    @Override
    public final void A(boolean z) {
    }

    @Override
    public final void O0(CharSequence charSequence) {
    }

    @Override
    public final void j0(int i) {
    }

    @Override
    public final void l1(int i) {
    }

    @Override
    public final void m(float f) {
    }

    @Override
    public final void n(boolean z) {
    }

    @Override
    public final void n1(boolean z) {
    }

    @Override
    public final void N0(View view, CharSequence charSequence, boolean z) {
    }
}
