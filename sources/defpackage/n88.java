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
public final class n88 implements az1 {
    public final t98 a;

    public n88(t98 t98Var) {
        this.a = t98Var;
    }

    @Override
    public final void B(float f, int i) {
        r rVar = this.a.z2;
        if (rVar != null) {
            rVar.h(f, i);
        }
    }

    @Override
    public final void D1() {
        String str;
        int i;
        t98 t98Var = this.a;
        if (t98Var.u1) {
            t98Var.Y0();
            return;
        }
        if (t98Var.M2 == null) {
            oi5 oi5Var = new oi5(9, t98Var.r0, t98Var.getContext(), false);
            t98Var.M2 = oi5Var;
            oi5Var.setVisibility(8);
            t98Var.addView(t98Var.M2, rwe.d(-2, -2.0f, 51, 10.0f, 0.0f, 10.0f, 0.0f));
        }
        int i2 = (t98Var.r1 > 0L ? 1 : (t98Var.r1 == 0L ? 0 : -1));
        int i3 = t98Var.s2;
        if (i2 >= 0) {
            str = jfc.k(ef7.s1(i3).X1(Long.valueOf(t98Var.r1)), true);
        } else {
            TLRPC.Chat M0 = ef7.s1(i3).M0(Long.valueOf(-t98Var.r1));
            if (M0 != null) {
                str = M0.title;
            } else {
                str = "";
            }
        }
        oi5 oi5Var2 = t98Var.M2;
        if (t98Var.R1.d1) {
            i = 2131743241;
        } else {
            i = 2131743164;
        }
        oi5Var2.setText(hl.T2(xd6.a0(null, null, i, str)));
        t98Var.M2.c(t98Var.R1.getAudioVideoButtonContainer());
    }

    @Override
    public final int E0() {
        return this.a.getHeight();
    }

    @Override
    public final TL_stories.StoryItem F0() {
        return this.a.E1.a;
    }

    @Override
    public final boolean H0(long j) {
        t98 t98Var = this.a;
        s98 s98Var = t98Var.E1;
        TL_stories.StoryItem storyItem = s98Var.a;
        if (storyItem != null && (storyItem.media instanceof TLRPC.TL_messageMediaVideoStream)) {
            TL_phone.saveDefaultSendAs savedefaultsendas = new TL_phone.saveDefaultSendAs();
            savedefaultsendas.call = ((TLRPC.TL_messageMediaVideoStream) s98Var.a.media).call;
            savedefaultsendas.send_as = ef7.s1(t98Var.s2).j1(j);
            ConnectionsManager.getInstance(t98Var.s2).sendRequest(savedefaultsendas, null);
            fc6 fc6Var = t98Var.z0.B0;
            if (fc6Var != null) {
                TLRPC.Peer y1 = ef7.s1(t98Var.s2).y1(j);
                TLRPC.GroupCall groupCall = fc6Var.s;
                if (groupCall != null) {
                    groupCall.flags = TLObject.setFlag(groupCall.flags, 2097152, true);
                    fc6Var.s.default_send_as = y1;
                }
            }
            t98Var.h0(true);
            t98Var.R1.I2(true);
            t98Var.R1.P(true);
            t98Var.c1(false);
        }
        return true;
    }

    @Override
    public final void H1(int i, int i2, int i3, long j, long j2, boolean z) {
        t98 t98Var = this.a;
        boolean z2 = false;
        if (t98Var.z2 == null && CameraView.isCameraAllowed()) {
            t98Var.z2 = new r(t98Var.getContext(), new v88(t98Var), t98Var.r0, false);
            t98Var.addView(t98Var.z2, Math.min(t98Var.indexOfChild(t98Var.R1.getRecordCircle()), t98Var.indexOfChild(t98Var.R1.D2)), rwe.e(-1, -1, 51));
        }
        r rVar = t98Var.z2;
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
        zs9 zs9Var;
        r rVar = this.a.z2;
        if (rVar != null && (zs9Var = rVar.S) != null) {
            int i = zs9Var.a;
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
        t98 t98Var = this.a;
        if (t98Var.T2 == null) {
            o88 o88Var = new o88(t98Var, t98Var.getContext(), t98Var.r1, t98Var.z0.f, t98Var.r0);
            t98Var.T2 = o88Var;
            o88Var.p(new p88(t98Var));
            t98Var.addView(t98Var.T2, rwe.e(-1, -1, 83));
        }
        if (t98Var.T2.getAdapter() != null) {
            t98Var.T2.setDialogId(t98Var.r1);
            boolean z3 = t98Var.E1.f;
            o88 o88Var2 = t98Var.T2;
            if (z3) {
                x37 adapter = o88Var2.getAdapter();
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
                x37 adapter2 = o88Var2.getAdapter();
                ef7.s1(t98Var.s2).X1(Long.valueOf(t98Var.r1));
                TLRPC.Chat M0 = ef7.s1(t98Var.s2).M0(Long.valueOf(-t98Var.r1));
                adapter2.getClass();
                adapter2.m0 = M0;
                t98Var.T2.getAdapter().U(charSequence, t98Var.R1.getCursorPosition(), null, false, false);
            }
        }
        t98Var.invalidate();
    }

    @Override
    public final void S0() {
        r rVar = this.a.z2;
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
        t98 t98Var = this.a;
        if (t98Var.r1 >= 0 && (X1 = ef7.s1(t98Var.s2).X1(Long.valueOf(t98Var.r1))) != null && !jfc.D(X1) && !X1.bot) {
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
    public final TLRPC.Peer l() {
        fc6 fc6Var;
        boolean z;
        jgb jgbVar = this.a.z0;
        if (jgbVar != null && (fc6Var = jgbVar.B0) != null) {
            TLRPC.GroupCall groupCall = fc6Var.s;
            if (groupCall == null) {
                z = false;
            } else {
                z = !groupCall.messages_enabled;
            }
            if (!z) {
                return fc6Var.l();
            }
            return null;
        }
        return null;
    }

    @Override
    public final void x(CharSequence charSequence, boolean z, int i, int i2, long j) {
        boolean z2;
        t98 t98Var = this.a;
        if (t98Var.w2) {
            hl.e3(new jt(this, j, (byte) 23), 200L);
            return;
        }
        if (j <= 0) {
            z2 = true;
        } else {
            z2 = false;
        }
        t98Var.a0(z2);
    }

    @Override
    public final TLRPC.TL_channels_sendAsPeers y() {
        fc6 fc6Var;
        boolean z;
        t98 t98Var = this.a;
        if (t98Var.E1.f) {
            jgb jgbVar = t98Var.z0;
            if (jgbVar != null && (fc6Var = jgbVar.B0) != null) {
                TLRPC.GroupCall groupCall = fc6Var.s;
                if (groupCall == null) {
                    z = false;
                } else {
                    z = !groupCall.messages_enabled;
                }
                if (z) {
                    return null;
                }
            }
            return t98Var.D3;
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
    public final void C1(int i) {
    }

    @Override
    public final void D(boolean z) {
    }

    @Override
    public final void E1(boolean z) {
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
    public final void d1(CharSequence charSequence) {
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
    public final void m0() {
    }

    @Override
    public final void n() {
    }

    @Override
    public final void o(float f) {
    }

    @Override
    public final void o1() {
    }

    @Override
    public final void p(boolean z) {
    }

    @Override
    public final void s() {
    }

    @Override
    public final void w() {
    }

    @Override
    public final void z0(int i) {
    }

    @Override
    public final void b1(View view, CharSequence charSequence, boolean z) {
    }
}
