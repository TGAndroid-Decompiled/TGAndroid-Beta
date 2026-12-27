package defpackage;

import android.view.View;
import java.util.ArrayList;
import org.telegram.messenger.camera.CameraView;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stories;
import org.telegram.ui.Components.s;
public final class am8 implements t12 {
    public final fn8 a;

    public am8(fn8 fn8Var) {
        this.a = fn8Var;
    }

    @Override
    public final void A0(CharSequence charSequence, boolean z, boolean z2) {
        fn8 fn8Var = this.a;
        if (fn8Var.H2 == null) {
            bm8 bm8Var = new bm8(fn8Var, fn8Var.getContext(), fn8Var.f1, fn8Var.n0.f, fn8Var.f0);
            fn8Var.H2 = bm8Var;
            bm8Var.p(new cm8(fn8Var));
            fn8Var.addView(fn8Var.H2, tzg.e(-1, -1, 83));
        }
        if (fn8Var.H2.getAdapter() != null) {
            fn8Var.H2.setDialogId(fn8Var.f1);
            boolean z3 = fn8Var.s1.f;
            bm8 bm8Var2 = fn8Var.H2;
            if (z3) {
                ue7 adapter = bm8Var2.getAdapter();
                if (adapter.n0 == 0 && adapter.y0 == 0 && adapter.x0 == 0 && adapter.I0 == 0) {
                    adapter.A0 = null;
                    adapter.J = null;
                    ArrayList arrayList = adapter.E0;
                    if (arrayList != null) {
                        arrayList.clear();
                    }
                    ArrayList arrayList2 = adapter.V;
                    if (arrayList2 != null) {
                        arrayList2.clear();
                    }
                    adapter.X = null;
                    adapter.Y = null;
                    ArrayList arrayList3 = adapter.y;
                    if (arrayList3 != null) {
                        arrayList3.clear();
                    }
                    ArrayList arrayList4 = adapter.M;
                    if (arrayList4 != null) {
                        arrayList4.clear();
                    }
                    ArrayList arrayList5 = adapter.N;
                    if (arrayList5 != null) {
                        arrayList5.clear();
                    }
                    ArrayList arrayList6 = adapter.Q;
                    if (arrayList6 != null) {
                        arrayList6.clear();
                    }
                    ArrayList arrayList7 = adapter.R;
                    if (arrayList7 != null) {
                        arrayList7.clear();
                    }
                    adapter.f();
                }
            } else {
                ue7 adapter2 = bm8Var2.getAdapter();
                kq7.w1(fn8Var.g2).b2(Long.valueOf(fn8Var.f1));
                TLRPC.Chat O0 = kq7.w1(fn8Var.g2).O0(Long.valueOf(-fn8Var.f1));
                adapter2.getClass();
                adapter2.p0 = O0;
                fn8Var.H2.getAdapter().U(charSequence, fn8Var.F1.getCursorPosition(), null, false, false);
            }
        }
        fn8Var.invalidate();
    }

    @Override
    public final void C0() {
        s sVar = this.a.n2;
        if (sVar != null) {
            sVar.Z();
        }
    }

    @Override
    public final gx1 D() {
        return null;
    }

    @Override
    public final boolean E0() {
        TLRPC.User b2;
        fn8 fn8Var = this.a;
        if (fn8Var.f1 >= 0 && (b2 = kq7.w1(fn8Var.g2).b2(Long.valueOf(fn8Var.f1))) != null && !zfe.D(b2) && !b2.bot) {
            return true;
        }
        return false;
    }

    @Override
    public final void F0() {
        this.a.B0();
    }

    @Override
    public final void H0() {
        this.a.requestLayout();
    }

    @Override
    public final boolean N() {
        return true;
    }

    @Override
    public final boolean V0() {
        return false;
    }

    @Override
    public final boolean d() {
        return false;
    }

    @Override
    public final int e() {
        return 0;
    }

    @Override
    public final TLRPC.Peer f() {
        ym6 ym6Var;
        boolean z;
        ewb ewbVar = this.a.n0;
        if (ewbVar != null && (ym6Var = ewbVar.E0) != null) {
            TLRPC.GroupCall groupCall = ym6Var.s;
            if (groupCall == null) {
                z = false;
            } else {
                z = !groupCall.messages_enabled;
            }
            if (!z) {
                return ym6Var.l();
            }
            return null;
        }
        return null;
    }

    @Override
    public final void n1() {
        String str;
        int i;
        fn8 fn8Var = this.a;
        if (fn8Var.i1) {
            fn8Var.S0();
            return;
        }
        if (fn8Var.A2 == null) {
            os5 os5Var = new os5(9, fn8Var.f0, fn8Var.getContext(), false);
            fn8Var.A2 = os5Var;
            os5Var.setVisibility(8);
            fn8Var.addView(fn8Var.A2, tzg.d(-2, -2.0f, 51, 10.0f, 0.0f, 10.0f, 0.0f));
        }
        int i2 = (fn8Var.f1 > 0L ? 1 : (fn8Var.f1 == 0L ? 0 : -1));
        int i3 = fn8Var.g2;
        if (i2 >= 0) {
            str = zfe.k(kq7.w1(i3).b2(Long.valueOf(fn8Var.f1)), true);
        } else {
            TLRPC.Chat O0 = kq7.w1(i3).O0(Long.valueOf(-fn8Var.f1));
            if (O0 != null) {
                str = O0.title;
            } else {
                str = "";
            }
        }
        os5 os5Var2 = fn8Var.A2;
        if (fn8Var.F1.g1) {
            i = 2131743043;
        } else {
            i = 2131742966;
        }
        os5Var2.setText(an.X2(qo6.a0(null, null, i, str)));
        fn8Var.A2.c(fn8Var.F1.getAudioVideoButtonContainer());
    }

    @Override
    public final void o(CharSequence charSequence, boolean z, int i, int i2, long j) {
        boolean z2;
        fn8 fn8Var = this.a;
        if (fn8Var.k2) {
            an.i3(new hv(this, j, (byte) 24), 200L);
            return;
        }
        if (j <= 0) {
            z2 = true;
        } else {
            z2 = false;
        }
        fn8Var.U(z2);
    }

    @Override
    public final TLRPC.TL_channels_sendAsPeers p() {
        ym6 ym6Var;
        boolean z;
        fn8 fn8Var = this.a;
        if (fn8Var.s1.f) {
            ewb ewbVar = fn8Var.n0;
            if (ewbVar != null && (ym6Var = ewbVar.E0) != null) {
                TLRPC.GroupCall groupCall = ym6Var.s;
                if (groupCall == null) {
                    z = false;
                } else {
                    z = !groupCall.messages_enabled;
                }
                if (z) {
                    return null;
                }
            }
            return fn8Var.r3;
        }
        return null;
    }

    @Override
    public final void p1(int i, int i2, int i3, long j, long j2, boolean z) {
        fn8 fn8Var = this.a;
        boolean z2 = false;
        if (fn8Var.n2 == null && CameraView.isCameraAllowed()) {
            fn8Var.n2 = new s(fn8Var.getContext(), new im8(fn8Var), fn8Var.f0, false);
            fn8Var.addView(fn8Var.n2, Math.min(fn8Var.indexOfChild(fn8Var.F1.getRecordCircle()), fn8Var.indexOfChild(fn8Var.F1.G2)), tzg.e(-1, -1, 51));
        }
        s sVar = fn8Var.n2;
        if (sVar != null) {
            if (i == 0) {
                sVar.O();
            } else if (i != 1 && i != 3 && i != 4) {
                if (i != 2) {
                    if (i != 5) {
                        return;
                    }
                } else {
                    z2 = true;
                }
                sVar.l(z2);
            } else {
                sVar.K(i, i2, i3, j, j2, z);
            }
        }
    }

    @Override
    public final void s(float f, int i) {
        s sVar = this.a.n2;
        if (sVar != null) {
            sVar.n(f, i);
        }
    }

    @Override
    public final int s0() {
        return this.a.getHeight();
    }

    @Override
    public final TL_stories.StoryItem w0() {
        return this.a.s1.a;
    }

    @Override
    public final boolean x0(long j) {
        fn8 fn8Var = this.a;
        en8 en8Var = fn8Var.s1;
        TL_stories.StoryItem storyItem = en8Var.a;
        if (storyItem != null && (storyItem.media instanceof TLRPC.TL_messageMediaVideoStream)) {
            ?? tLMethod = new TLMethod();
            tLMethod.call = ((TLRPC.TL_messageMediaVideoStream) en8Var.a.media).call;
            tLMethod.send_as = kq7.w1(fn8Var.g2).n1(j);
            ConnectionsManager.getInstance(fn8Var.g2).sendRequest(tLMethod, null);
            ym6 ym6Var = fn8Var.n0.E0;
            if (ym6Var != null) {
                TLRPC.Peer C1 = kq7.w1(fn8Var.g2).C1(j);
                TLRPC.GroupCall groupCall = ym6Var.s;
                if (groupCall != null) {
                    groupCall.flags = TLObject.setFlag(groupCall.flags, 2097152, true);
                    ym6Var.s.default_send_as = C1;
                }
            }
            fn8Var.b0(true);
            fn8Var.F1.O2(true);
            fn8Var.F1.R(true);
            fn8Var.W0(false);
        }
        return true;
    }

    @Override
    public final boolean z0() {
        s sVar = this.a.n2;
        if (sVar != null && sVar.z()) {
            return true;
        }
        return false;
    }

    @Override
    public final void z1() {
        this.a.D0();
    }

    @Override
    public final void G0() {
    }

    @Override
    public final void I() {
    }

    @Override
    public final void S() {
    }

    @Override
    public final void X0() {
    }

    @Override
    public final void Y() {
    }

    @Override
    public final void a() {
    }

    @Override
    public final void a1() {
    }

    @Override
    public final void c() {
    }

    @Override
    public final void c0() {
    }

    @Override
    public final void d1() {
    }

    @Override
    public final void g() {
    }

    @Override
    public final void l() {
    }

    @Override
    public final void m() {
    }

    @Override
    public final void q1() {
    }

    @Override
    public final void t1() {
    }

    @Override
    public final void v() {
    }

    @Override
    public final void z() {
    }

    @Override
    public final void K0(CharSequence charSequence) {
    }

    @Override
    public final void e1(int i) {
    }

    @Override
    public final void h(float f) {
    }

    @Override
    public final void k(boolean z) {
    }

    @Override
    public final void m0(int i) {
    }

    @Override
    public final void o1(boolean z) {
    }

    @Override
    public final void x(boolean z) {
    }

    @Override
    public final void J0(View view, CharSequence charSequence, boolean z) {
    }
}
