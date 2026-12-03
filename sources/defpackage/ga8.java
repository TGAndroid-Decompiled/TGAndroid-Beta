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
public final class ga8 implements zz1 {
    public final nb8 a;

    public ga8(nb8 nb8Var) {
        this.a = nb8Var;
    }

    @Override
    public final int D0() {
        return this.a.getHeight();
    }

    @Override
    public final void D1() {
        String str;
        int i;
        nb8 nb8Var = this.a;
        if (nb8Var.y1) {
            nb8Var.a1();
            return;
        }
        if (nb8Var.Q2 == null) {
            fk5 fk5Var = new fk5(9, nb8Var.v0, nb8Var.getContext(), false);
            nb8Var.Q2 = fk5Var;
            fk5Var.setVisibility(8);
            nb8Var.addView(nb8Var.Q2, sye.d(-2, -2.0f, 51, 10.0f, 0.0f, 10.0f, 0.0f));
        }
        int i2 = (nb8Var.v1 > 0L ? 1 : (nb8Var.v1 == 0L ? 0 : -1));
        int i3 = nb8Var.w2;
        if (i2 >= 0) {
            str = lhc.k(yg7.s1(i3).X1(Long.valueOf(nb8Var.v1)), true);
        } else {
            TLRPC.Chat M0 = yg7.s1(i3).M0(Long.valueOf(-nb8Var.v1));
            if (M0 != null) {
                str = M0.title;
            } else {
                str = "";
            }
        }
        fk5 fk5Var2 = nb8Var.Q2;
        if (nb8Var.V1.d1) {
            i = 2131743235;
        } else {
            i = 2131743158;
        }
        fk5Var2.setText(ol.T2(of6.a0(null, null, i, str)));
        nb8Var.Q2.c(nb8Var.V1.getAudioVideoButtonContainer());
    }

    @Override
    public final TL_stories.StoryItem E0() {
        return this.a.I1.a;
    }

    @Override
    public final boolean F0(long j) {
        nb8 nb8Var = this.a;
        mb8 mb8Var = nb8Var.I1;
        TL_stories.StoryItem storyItem = mb8Var.a;
        if (storyItem != null && (storyItem.media instanceof TLRPC.TL_messageMediaVideoStream)) {
            TL_phone.saveDefaultSendAs savedefaultsendas = new TL_phone.saveDefaultSendAs();
            savedefaultsendas.call = ((TLRPC.TL_messageMediaVideoStream) mb8Var.a.media).call;
            savedefaultsendas.send_as = yg7.s1(nb8Var.w2).j1(j);
            ConnectionsManager.getInstance(nb8Var.w2).sendRequest(savedefaultsendas, null);
            wd6 wd6Var = nb8Var.D0.B0;
            if (wd6Var != null) {
                TLRPC.Peer y1 = yg7.s1(nb8Var.w2).y1(j);
                TLRPC.GroupCall groupCall = wd6Var.s;
                if (groupCall != null) {
                    groupCall.flags = TLObject.setFlag(groupCall.flags, 2097152, true);
                    wd6Var.s.default_send_as = y1;
                }
            }
            nb8Var.j0(true);
            nb8Var.V1.H2(true);
            nb8Var.V1.Q(true);
            nb8Var.e1(false);
        }
        return true;
    }

    @Override
    public final boolean H0() {
        ru9 ru9Var;
        r rVar = this.a.D2;
        if (rVar != null && (ru9Var = rVar.S) != null) {
            int i = ru9Var.a;
            if (i == 4 || i == 5 || i == 6) {
                return true;
            }
            return false;
        }
        return false;
    }

    @Override
    public final void H1(int i, int i2, int i3, long j, long j2, boolean z) {
        nb8 nb8Var = this.a;
        boolean z2 = false;
        if (nb8Var.D2 == null && CameraView.isCameraAllowed()) {
            nb8Var.D2 = new r(nb8Var.getContext(), new oa8(nb8Var), nb8Var.v0, false);
            nb8Var.addView(nb8Var.D2, Math.min(nb8Var.indexOfChild(nb8Var.V1.getRecordCircle()), nb8Var.indexOfChild(nb8Var.V1.D2)), sye.e(-1, -1, 51));
        }
        r rVar = nb8Var.D2;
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
    public final qv1 J() {
        return null;
    }

    @Override
    public final void L0(CharSequence charSequence, boolean z, boolean z2) {
        nb8 nb8Var = this.a;
        if (nb8Var.X2 == null) {
            ha8 ha8Var = new ha8(nb8Var, nb8Var.getContext(), nb8Var.v1, nb8Var.D0.f, nb8Var.v0);
            nb8Var.X2 = ha8Var;
            ha8Var.p(new ia8(nb8Var));
            nb8Var.addView(nb8Var.X2, sye.e(-1, -1, 83));
        }
        if (nb8Var.X2.getAdapter() != null) {
            nb8Var.X2.setDialogId(nb8Var.v1);
            boolean z3 = nb8Var.I1.f;
            ha8 ha8Var2 = nb8Var.X2;
            if (z3) {
                o57 adapter = ha8Var2.getAdapter();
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
                o57 adapter2 = ha8Var2.getAdapter();
                yg7.s1(nb8Var.w2).X1(Long.valueOf(nb8Var.v1));
                TLRPC.Chat M0 = yg7.s1(nb8Var.w2).M0(Long.valueOf(-nb8Var.v1));
                adapter2.getClass();
                adapter2.m0 = M0;
                nb8Var.X2.getAdapter().U(charSequence, nb8Var.V1.getCursorPosition(), null, false, false);
            }
        }
        nb8Var.invalidate();
    }

    @Override
    public final void R0() {
        r rVar = this.a.D2;
        if (rVar != null) {
            rVar.y();
        }
    }

    @Override
    public final boolean S0() {
        TLRPC.User X1;
        nb8 nb8Var = this.a;
        if (nb8Var.v1 >= 0 && (X1 = yg7.s1(nb8Var.w2).X1(Long.valueOf(nb8Var.v1))) != null && !lhc.D(X1) && !X1.bot) {
            return true;
        }
        return false;
    }

    @Override
    public final void S1() {
        this.a.L0();
    }

    @Override
    public final void V0() {
        this.a.J0();
    }

    @Override
    public final void Y0() {
        this.a.requestLayout();
    }

    @Override
    public final boolean b0() {
        return true;
    }

    @Override
    public final boolean d1() {
        return false;
    }

    @Override
    public final boolean f() {
        return false;
    }

    @Override
    public final int j() {
        return 0;
    }

    @Override
    public final TLRPC.Peer k() {
        wd6 wd6Var;
        boolean z;
        gib gibVar = this.a.D0;
        if (gibVar != null && (wd6Var = gibVar.B0) != null) {
            TLRPC.GroupCall groupCall = wd6Var.s;
            if (groupCall == null) {
                z = false;
            } else {
                z = !groupCall.messages_enabled;
            }
            if (!z) {
                return wd6Var.l();
            }
            return null;
        }
        return null;
    }

    @Override
    public final void w(CharSequence charSequence, boolean z, int i, int i2, long j) {
        boolean z2;
        nb8 nb8Var = this.a;
        if (nb8Var.A2) {
            ol.e3(new vt(this, j, (byte) 23), 200L);
            return;
        }
        if (j <= 0) {
            z2 = true;
        } else {
            z2 = false;
        }
        nb8Var.c0(z2);
    }

    @Override
    public final TLRPC.TL_channels_sendAsPeers x() {
        wd6 wd6Var;
        boolean z;
        nb8 nb8Var = this.a;
        if (nb8Var.I1.f) {
            gib gibVar = nb8Var.D0;
            if (gibVar != null && (wd6Var = gibVar.B0) != null) {
                TLRPC.GroupCall groupCall = wd6Var.s;
                if (groupCall == null) {
                    z = false;
                } else {
                    z = !groupCall.messages_enabled;
                }
                if (z) {
                    return null;
                }
            }
            return nb8Var.H3;
        }
        return null;
    }

    @Override
    public final void y(float f, int i) {
        r rVar = this.a.D2;
        if (rVar != null) {
            rVar.h(f, i);
        }
    }

    @Override
    public final void B() {
    }

    @Override
    public final void B1() {
    }

    @Override
    public final void C(boolean z) {
    }

    @Override
    public final void C1(int i) {
    }

    @Override
    public final void E1(boolean z) {
    }

    @Override
    public final void I() {
    }

    @Override
    public final void O1() {
    }

    @Override
    public final void P1() {
    }

    @Override
    public final void R() {
    }

    @Override
    public final void W0() {
    }

    @Override
    public final void a() {
    }

    @Override
    public final void c1(CharSequence charSequence) {
    }

    @Override
    public final void e() {
    }

    @Override
    public final void e0() {
    }

    @Override
    public final void e1() {
    }

    @Override
    public final void f0() {
    }

    @Override
    public final void m() {
    }

    @Override
    public final void n(float f) {
    }

    @Override
    public final void o(boolean z) {
    }

    @Override
    public final void o1() {
    }

    @Override
    public final void p0() {
    }

    @Override
    public final void q() {
    }

    @Override
    public final void t() {
    }

    @Override
    public final void z0(int i) {
    }

    @Override
    public final void a1(View view, CharSequence charSequence, boolean z) {
    }
}
