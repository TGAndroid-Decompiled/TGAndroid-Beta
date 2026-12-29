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
public final class of8 implements zz1 {
    public final tg8 a;

    public of8(tg8 tg8Var) {
        this.a = tg8Var;
    }

    @Override
    public final void A0() {
        this.a.B0();
    }

    @Override
    public final pv1 D() {
        return null;
    }

    @Override
    public final void D0() {
        this.a.requestLayout();
    }

    @Override
    public final boolean J0() {
        return false;
    }

    @Override
    public final boolean M() {
        return true;
    }

    @Override
    public final void R0() {
        String str;
        int i;
        tg8 tg8Var = this.a;
        if (tg8Var.i1) {
            tg8Var.S0();
            return;
        }
        if (tg8Var.A2 == null) {
            bn5 bn5Var = new bn5(9, tg8Var.f0, tg8Var.getContext(), false);
            tg8Var.A2 = bn5Var;
            bn5Var.setVisibility(8);
            tg8Var.addView(tg8Var.A2, euh.d(-2, -2.0f, 51, 10.0f, 0.0f, 10.0f, 0.0f));
        }
        int i2 = (tg8Var.f1 > 0L ? 1 : (tg8Var.f1 == 0L ? 0 : -1));
        int i3 = tg8Var.g2;
        if (i2 >= 0) {
            str = faf.k(mk7.w1(i3).b2(Long.valueOf(tg8Var.f1)), true);
        } else {
            bxb O0 = mk7.w1(i3).O0(Long.valueOf(-tg8Var.f1));
            if (O0 != null) {
                str = O0.title;
            } else {
                str = "";
            }
        }
        bn5 bn5Var2 = tg8Var.A2;
        if (tg8Var.F1.g1) {
            i = 2131743009;
        } else {
            i = 2131742931;
        }
        bn5Var2.setText(nm.X2(fj6.a0(null, null, i, str)));
        tg8Var.A2.c(tg8Var.F1.getAudioVideoButtonContainer());
    }

    @Override
    public final boolean d() {
        return false;
    }

    @Override
    public final int f() {
        return 0;
    }

    @Override
    public final ukc g() {
        wg6 wg6Var;
        boolean z;
        lmb lmbVar = this.a.n0;
        if (lmbVar != null && (wg6Var = lmbVar.E0) != null) {
            r3c r3cVar = wg6Var.s;
            if (r3cVar == null) {
                z = false;
            } else {
                z = !r3cVar.messages_enabled;
            }
            if (!z) {
                return wg6Var.l();
            }
            return null;
        }
        return null;
    }

    @Override
    public final int i0() {
        return this.a.getHeight();
    }

    @Override
    public final void i1(int i, int i2, int i3, long j, long j2, boolean z) {
        tg8 tg8Var = this.a;
        boolean z2 = false;
        if (tg8Var.n2 == null && CameraView.isCameraAllowed()) {
            tg8Var.n2 = new s(tg8Var.getContext(), new wf8(tg8Var), tg8Var.f0, false);
            tg8Var.addView(tg8Var.n2, Math.min(tg8Var.indexOfChild(tg8Var.F1.getRecordCircle()), tg8Var.indexOfChild(tg8Var.F1.G2)), euh.e(-1, -1, 51));
        }
        s sVar = tg8Var.n2;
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
    public final TL_stories.StoryItem k0() {
        return this.a.s1.a;
    }

    @Override
    public final boolean m0(long j) {
        tg8 tg8Var = this.a;
        sg8 sg8Var = tg8Var.s1;
        TL_stories.StoryItem storyItem = sg8Var.a;
        if (storyItem != null && (storyItem.media instanceof TLRPC.TL_messageMediaVideoStream)) {
            ?? tLMethod = new TLMethod();
            tLMethod.call = ((TLRPC.TL_messageMediaVideoStream) sg8Var.a.media).call;
            tLMethod.send_as = mk7.w1(tg8Var.g2).n1(j);
            ConnectionsManager.getInstance(tg8Var.g2).sendRequest(tLMethod, null);
            wg6 wg6Var = tg8Var.n0.E0;
            if (wg6Var != null) {
                ukc C1 = mk7.w1(tg8Var.g2).C1(j);
                r3c r3cVar = wg6Var.s;
                if (r3cVar != null) {
                    r3cVar.flags = TLObject.setFlag(r3cVar.flags, 2097152, true);
                    wg6Var.s.default_send_as = C1;
                }
            }
            tg8Var.b0(true);
            tg8Var.F1.O2(true);
            tg8Var.F1.Q(true);
            tg8Var.W0(false);
        }
        return true;
    }

    @Override
    public final boolean n0() {
        s sVar = this.a.n2;
        if (sVar != null && sVar.z()) {
            return true;
        }
        return false;
    }

    @Override
    public final void o(CharSequence charSequence, boolean z, int i, int i2, long j) {
        boolean z2;
        tg8 tg8Var = this.a;
        if (tg8Var.k2) {
            nm.i3(new tu(this, j, (byte) 24), 200L);
            return;
        }
        if (j <= 0) {
            z2 = true;
        } else {
            z2 = false;
        }
        tg8Var.U(z2);
    }

    @Override
    public final void o0(CharSequence charSequence, boolean z, boolean z2) {
        tg8 tg8Var = this.a;
        if (tg8Var.H2 == null) {
            pf8 pf8Var = new pf8(tg8Var, tg8Var.getContext(), tg8Var.f1, tg8Var.n0.f, tg8Var.f0);
            tg8Var.H2 = pf8Var;
            pf8Var.p(new qf8(tg8Var));
            tg8Var.addView(tg8Var.H2, euh.e(-1, -1, 83));
        }
        if (tg8Var.H2.getAdapter() != null) {
            tg8Var.H2.setDialogId(tg8Var.f1);
            boolean z3 = tg8Var.s1.f;
            pf8 pf8Var2 = tg8Var.H2;
            if (z3) {
                d97 adapter = pf8Var2.getAdapter();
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
                d97 adapter2 = pf8Var2.getAdapter();
                mk7.w1(tg8Var.g2).b2(Long.valueOf(tg8Var.f1));
                bxb O0 = mk7.w1(tg8Var.g2).O0(Long.valueOf(-tg8Var.f1));
                adapter2.getClass();
                adapter2.p0 = O0;
                tg8Var.H2.getAdapter().U(charSequence, tg8Var.F1.getCursorPosition(), null, false, false);
            }
        }
        tg8Var.invalidate();
    }

    @Override
    public final void p0() {
        s sVar = this.a.n2;
        if (sVar != null) {
            sVar.Z();
        }
    }

    @Override
    public final i9d q() {
        wg6 wg6Var;
        boolean z;
        tg8 tg8Var = this.a;
        if (tg8Var.s1.f) {
            lmb lmbVar = tg8Var.n0;
            if (lmbVar != null && (wg6Var = lmbVar.E0) != null) {
                r3c r3cVar = wg6Var.s;
                if (r3cVar == null) {
                    z = false;
                } else {
                    z = !r3cVar.messages_enabled;
                }
                if (z) {
                    return null;
                }
            }
            return tg8Var.r3;
        }
        return null;
    }

    @Override
    public final boolean t0() {
        k2d b2;
        tg8 tg8Var = this.a;
        if (tg8Var.f1 >= 0 && (b2 = mk7.w1(tg8Var.g2).b2(Long.valueOf(tg8Var.f1))) != null && !faf.D(b2) && !b2.bot) {
            return true;
        }
        return false;
    }

    @Override
    public final void v(float f, int i) {
        s sVar = this.a.n2;
        if (sVar != null) {
            sVar.n(f, i);
        }
    }

    @Override
    public final void v1() {
        this.a.D0();
    }

    @Override
    public final void B() {
    }

    @Override
    public final void B0() {
    }

    @Override
    public final void G() {
    }

    @Override
    public final void K0() {
    }

    @Override
    public final void L0() {
    }

    @Override
    public final void O0() {
    }

    @Override
    public final void T() {
    }

    @Override
    public final void U() {
    }

    @Override
    public final void V() {
    }

    @Override
    public final void a() {
    }

    @Override
    public final void b() {
    }

    @Override
    public final void h() {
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
    public final void u1() {
    }

    @Override
    public final void x() {
    }

    @Override
    public final void I0(CharSequence charSequence) {
    }

    @Override
    public final void Q0(int i) {
    }

    @Override
    public final void X0(boolean z) {
    }

    @Override
    public final void f0(int i) {
    }

    @Override
    public final void i(float f) {
    }

    @Override
    public final void k(boolean z) {
    }

    @Override
    public final void y(boolean z) {
    }

    @Override
    public final void E0(View view, CharSequence charSequence, boolean z) {
    }
}
