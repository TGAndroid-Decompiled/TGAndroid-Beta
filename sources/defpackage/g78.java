package defpackage;

import android.view.View;
import java.util.ArrayList;
import org.telegram.messenger.camera.CameraView;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_phone;
import org.telegram.tgnet.tl.TL_stories;
import org.telegram.ui.Components.r;
public final class g78 implements az1 {
    public final m88 a;

    public g78(m88 m88Var) {
        this.a = m88Var;
    }

    @Override
    public final void B(float f, int i) {
        r rVar = this.a.t2;
        if (rVar != null) {
            rVar.h(f, i);
        }
    }

    @Override
    public final void D1() {
        String str;
        int i;
        m88 m88Var = this.a;
        if (m88Var.o1) {
            m88Var.Y0();
            return;
        }
        if (m88Var.G2 == null) {
            kh5 kh5Var = new kh5(9, m88Var.l0, m88Var.getContext(), false);
            m88Var.G2 = kh5Var;
            kh5Var.setVisibility(8);
            m88Var.addView(m88Var.G2, que.d(-2, -2.0f, 51, 10.0f, 0.0f, 10.0f, 0.0f));
        }
        int i2 = (m88Var.l1 > 0L ? 1 : (m88Var.l1 == 0L ? 0 : -1));
        int i3 = m88Var.m2;
        if (i2 >= 0) {
            str = cec.k(ce7.s1(i3).X1(Long.valueOf(m88Var.l1)), true);
        } else {
            TLRPC.Chat M0 = ce7.s1(i3).M0(Long.valueOf(-m88Var.l1));
            if (M0 != null) {
                str = M0.title;
            } else {
                str = "";
            }
        }
        kh5 kh5Var2 = m88Var.G2;
        if (m88Var.L1.d1) {
            i = 2131743241;
        } else {
            i = 2131743164;
        }
        kh5Var2.setText(gl.T2(sc6.a0(null, null, i, str)));
        m88Var.G2.c(m88Var.L1.getAudioVideoButtonContainer());
    }

    @Override
    public final int E0() {
        return this.a.getHeight();
    }

    @Override
    public final TL_stories.StoryItem F0() {
        return this.a.y1.a;
    }

    @Override
    public final boolean H0(long j) {
        m88 m88Var = this.a;
        l88 l88Var = m88Var.y1;
        TL_stories.StoryItem storyItem = l88Var.a;
        if (storyItem != null && (storyItem.media instanceof TLRPC.TL_messageMediaVideoStream)) {
            TL_phone.saveDefaultSendAs savedefaultsendas = new TL_phone.saveDefaultSendAs();
            savedefaultsendas.call = ((TLRPC.TL_messageMediaVideoStream) l88Var.a.media).call;
            savedefaultsendas.send_as = ce7.s1(m88Var.m2).j1(j);
            ConnectionsManager.getInstance(m88Var.m2).sendRequest(savedefaultsendas, null);
            ab6 ab6Var = m88Var.t0.B0;
            if (ab6Var != null) {
                TLRPC.Peer y1 = ce7.s1(m88Var.m2).y1(j);
                TLRPC.GroupCall groupCall = ab6Var.s;
                if (groupCall != null) {
                    groupCall.flags = TLObject.setFlag(groupCall.flags, 2097152, true);
                    ab6Var.s.default_send_as = y1;
                }
            }
            m88Var.h0(true);
            m88Var.L1.I2(true);
            m88Var.L1.P(true);
            m88Var.c1(false);
        }
        return true;
    }

    @Override
    public final void H1(int i, int i2, int i3, long j, long j2, boolean z) {
        m88 m88Var = this.a;
        boolean z2 = false;
        if (m88Var.t2 == null && CameraView.isCameraAllowed()) {
            m88Var.t2 = new r(m88Var.getContext(), new o78(m88Var), m88Var.l0, false);
            m88Var.addView(m88Var.t2, Math.min(m88Var.indexOfChild(m88Var.L1.getRecordCircle()), m88Var.indexOfChild(m88Var.L1.D2)), que.e(-1, -1, 51));
        }
        r rVar = m88Var.t2;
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
    public final boolean L0() {
        sr9 sr9Var;
        r rVar = this.a.t2;
        if (rVar != null && (sr9Var = rVar.S) != null) {
            int i = sr9Var.a;
            if (i == 4 || i == 5 || i == 6) {
                return true;
            }
            return false;
        }
        return false;
    }

    @Override
    public final ru1 R() {
        return null;
    }

    @Override
    public final void R0(CharSequence charSequence, boolean z, boolean z2) {
        m88 m88Var = this.a;
        if (m88Var.N2 == null) {
            h78 h78Var = new h78(m88Var, m88Var.getContext(), m88Var.l1, m88Var.t0.f, m88Var.l0);
            m88Var.N2 = h78Var;
            h78Var.p(new i78(m88Var));
            m88Var.addView(m88Var.N2, que.e(-1, -1, 83));
        }
        if (m88Var.N2.getAdapter() != null) {
            m88Var.N2.setDialogId(m88Var.l1);
            boolean z3 = m88Var.y1.f;
            h78 h78Var2 = m88Var.N2;
            if (z3) {
                v27 adapter = h78Var2.getAdapter();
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
                v27 adapter2 = h78Var2.getAdapter();
                ce7.s1(m88Var.m2).X1(Long.valueOf(m88Var.l1));
                TLRPC.Chat M0 = ce7.s1(m88Var.m2).M0(Long.valueOf(-m88Var.l1));
                adapter2.getClass();
                adapter2.m0 = M0;
                m88Var.N2.getAdapter().U(charSequence, m88Var.L1.getCursorPosition(), null, false, false);
            }
        }
        m88Var.invalidate();
    }

    @Override
    public final void S0() {
        r rVar = this.a.t2;
        if (rVar != null) {
            rVar.y();
        }
    }

    @Override
    public final void S1() {
        this.a.J0();
    }

    @Override
    public final boolean T0() {
        TLRPC.User X1;
        m88 m88Var = this.a;
        if (m88Var.l1 >= 0 && (X1 = ce7.s1(m88Var.m2).X1(Long.valueOf(m88Var.l1))) != null && !cec.D(X1) && !X1.bot) {
            return true;
        }
        return false;
    }

    @Override
    public final void W0() {
        this.a.H0();
    }

    @Override
    public final void Z0() {
        this.a.requestLayout();
    }

    @Override
    public final boolean e0() {
        return true;
    }

    @Override
    public final boolean e1() {
        return false;
    }

    @Override
    public final boolean g() {
        return false;
    }

    @Override
    public final int j() {
        return 0;
    }

    @Override
    public final TLRPC.Peer k() {
        ab6 ab6Var;
        boolean z;
        cfb cfbVar = this.a.t0;
        if (cfbVar != null && (ab6Var = cfbVar.B0) != null) {
            TLRPC.GroupCall groupCall = ab6Var.s;
            if (groupCall == null) {
                z = false;
            } else {
                z = !groupCall.messages_enabled;
            }
            if (!z) {
                return ab6Var.l();
            }
            return null;
        }
        return null;
    }

    @Override
    public final void x(CharSequence charSequence, boolean z, int i, int i2, long j) {
        boolean z2;
        m88 m88Var = this.a;
        if (m88Var.q2) {
            gl.e3(new jt(this, j, (byte) 23), 200L);
            return;
        }
        if (j <= 0) {
            z2 = true;
        } else {
            z2 = false;
        }
        m88Var.a0(z2);
    }

    @Override
    public final TLRPC.TL_channels_sendAsPeers y() {
        ab6 ab6Var;
        boolean z;
        m88 m88Var = this.a;
        if (m88Var.y1.f) {
            cfb cfbVar = m88Var.t0;
            if (cfbVar != null && (ab6Var = cfbVar.B0) != null) {
                TLRPC.GroupCall groupCall = ab6Var.s;
                if (groupCall == null) {
                    z = false;
                } else {
                    z = !groupCall.messages_enabled;
                }
                if (z) {
                    return null;
                }
            }
            return m88Var.x3;
        }
        return null;
    }

    @Override
    public final void B1() {
    }

    @Override
    public final void C() {
    }

    @Override
    public final void J() {
    }

    @Override
    public final void O1() {
    }

    @Override
    public final void P1() {
    }

    @Override
    public final void V() {
    }

    @Override
    public final void X0() {
    }

    @Override
    public final void a() {
    }

    @Override
    public final void e() {
    }

    @Override
    public final void f0() {
    }

    @Override
    public final void g1() {
    }

    @Override
    public final void i0() {
    }

    @Override
    public final void n() {
    }

    @Override
    public final void p1() {
    }

    @Override
    public final void s() {
    }

    @Override
    public final void t0() {
    }

    @Override
    public final void w() {
    }

    @Override
    public final void C1(int i) {
    }

    @Override
    public final void D(boolean z) {
    }

    @Override
    public final void E1(boolean z) {
    }

    @Override
    public final void d1(CharSequence charSequence) {
    }

    @Override
    public final void o(float f) {
    }

    @Override
    public final void p(boolean z) {
    }

    @Override
    public final void z0(int i) {
    }

    @Override
    public final void b1(View view, CharSequence charSequence, boolean z) {
    }
}
