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
public final class r98 implements mz1 {
    public final ya8 a;

    public r98(ya8 ya8Var) {
        this.a = ya8Var;
    }

    @Override
    public final void A1() {
        String str;
        int i;
        ya8 ya8Var = this.a;
        if (ya8Var.u1) {
            ya8Var.Y0();
            return;
        }
        if (ya8Var.M2 == null) {
            lj5 lj5Var = new lj5(9, ya8Var.r0, ya8Var.getContext(), false);
            ya8Var.M2 = lj5Var;
            lj5Var.setVisibility(8);
            ya8Var.addView(ya8Var.M2, vxe.d(-2, -2.0f, 51, 10.0f, 0.0f, 10.0f, 0.0f));
        }
        int i2 = (ya8Var.r1 > 0L ? 1 : (ya8Var.r1 == 0L ? 0 : -1));
        int i3 = ya8Var.s2;
        if (i2 >= 0) {
            str = rgc.k(fg7.s1(i3).X1(Long.valueOf(ya8Var.r1)), true);
        } else {
            TLRPC.Chat M0 = fg7.s1(i3).M0(Long.valueOf(-ya8Var.r1));
            if (M0 != null) {
                str = M0.title;
            } else {
                str = "";
            }
        }
        lj5 lj5Var2 = ya8Var.M2;
        if (ya8Var.R1.d1) {
            i = 2131743236;
        } else {
            i = 2131743159;
        }
        lj5Var2.setText(gl.T2(ue6.a0(null, null, i, str)));
        ya8Var.M2.c(ya8Var.R1.getAudioVideoButtonContainer());
    }

    @Override
    public final int B0() {
        return this.a.getHeight();
    }

    @Override
    public final TL_stories.StoryItem C0() {
        return this.a.E1.a;
    }

    @Override
    public final boolean E0(long j) {
        ya8 ya8Var = this.a;
        xa8 xa8Var = ya8Var.E1;
        TL_stories.StoryItem storyItem = xa8Var.a;
        if (storyItem != null && (storyItem.media instanceof TLRPC.TL_messageMediaVideoStream)) {
            TL_phone.saveDefaultSendAs savedefaultsendas = new TL_phone.saveDefaultSendAs();
            savedefaultsendas.call = ((TLRPC.TL_messageMediaVideoStream) xa8Var.a.media).call;
            savedefaultsendas.send_as = fg7.s1(ya8Var.s2).j1(j);
            ConnectionsManager.getInstance(ya8Var.s2).sendRequest(savedefaultsendas, null);
            cd6 cd6Var = ya8Var.z0.B0;
            if (cd6Var != null) {
                TLRPC.Peer y1 = fg7.s1(ya8Var.s2).y1(j);
                TLRPC.GroupCall groupCall = cd6Var.s;
                if (groupCall != null) {
                    groupCall.flags = TLObject.setFlag(groupCall.flags, 2097152, true);
                    cd6Var.s.default_send_as = y1;
                }
            }
            ya8Var.h0(true);
            ya8Var.R1.I2(true);
            ya8Var.R1.Q(true);
            ya8Var.c1(false);
        }
        return true;
    }

    @Override
    public final void F1(int i, int i2, int i3, long j, long j2, boolean z) {
        ya8 ya8Var = this.a;
        boolean z2 = false;
        if (ya8Var.z2 == null && CameraView.isCameraAllowed()) {
            ya8Var.z2 = new r(ya8Var.getContext(), new z98(ya8Var), ya8Var.r0, false);
            ya8Var.addView(ya8Var.z2, Math.min(ya8Var.indexOfChild(ya8Var.R1.getRecordCircle()), ya8Var.indexOfChild(ya8Var.R1.D2)), vxe.e(-1, -1, 51));
        }
        r rVar = ya8Var.z2;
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
    public final boolean G0() {
        cu9 cu9Var;
        r rVar = this.a.z2;
        if (rVar != null && (cu9Var = rVar.S) != null) {
            int i = cu9Var.a;
            if (i == 4 || i == 5 || i == 6) {
                return true;
            }
            return false;
        }
        return false;
    }

    @Override
    public final void H0(CharSequence charSequence, boolean z, boolean z2) {
        ya8 ya8Var = this.a;
        if (ya8Var.T2 == null) {
            s98 s98Var = new s98(ya8Var, ya8Var.getContext(), ya8Var.r1, ya8Var.z0.f, ya8Var.r0);
            ya8Var.T2 = s98Var;
            s98Var.p(new t98(ya8Var));
            ya8Var.addView(ya8Var.T2, vxe.e(-1, -1, 83));
        }
        if (ya8Var.T2.getAdapter() != null) {
            ya8Var.T2.setDialogId(ya8Var.r1);
            boolean z3 = ya8Var.E1.f;
            s98 s98Var2 = ya8Var.T2;
            if (z3) {
                v47 adapter = s98Var2.getAdapter();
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
                v47 adapter2 = s98Var2.getAdapter();
                fg7.s1(ya8Var.s2).X1(Long.valueOf(ya8Var.r1));
                TLRPC.Chat M0 = fg7.s1(ya8Var.s2).M0(Long.valueOf(-ya8Var.r1));
                adapter2.getClass();
                adapter2.m0 = M0;
                ya8Var.T2.getAdapter().U(charSequence, ya8Var.R1.getCursorPosition(), null, false, false);
            }
        }
        ya8Var.invalidate();
    }

    @Override
    public final void I0() {
        r rVar = this.a.z2;
        if (rVar != null) {
            rVar.y();
        }
    }

    @Override
    public final dv1 J() {
        return null;
    }

    @Override
    public final boolean K0() {
        TLRPC.User X1;
        ya8 ya8Var = this.a;
        if (ya8Var.r1 >= 0 && (X1 = fg7.s1(ya8Var.s2).X1(Long.valueOf(ya8Var.r1))) != null && !rgc.D(X1) && !X1.bot) {
            return true;
        }
        return false;
    }

    @Override
    public final void O0() {
        this.a.H0();
    }

    @Override
    public final void R1() {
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
    public final boolean i() {
        return false;
    }

    @Override
    public final int j() {
        return 0;
    }

    @Override
    public final TLRPC.Peer k() {
        cd6 cd6Var;
        boolean z;
        ohb ohbVar = this.a.z0;
        if (ohbVar != null && (cd6Var = ohbVar.B0) != null) {
            TLRPC.GroupCall groupCall = cd6Var.s;
            if (groupCall == null) {
                z = false;
            } else {
                z = !groupCall.messages_enabled;
            }
            if (!z) {
                return cd6Var.l();
            }
            return null;
        }
        return null;
    }

    @Override
    public final void w(CharSequence charSequence, boolean z, int i, int i2, long j) {
        boolean z2;
        ya8 ya8Var = this.a;
        if (ya8Var.w2) {
            gl.e3(new ht(this, j, (byte) 23), 200L);
            return;
        }
        if (j <= 0) {
            z2 = true;
        } else {
            z2 = false;
        }
        ya8Var.a0(z2);
    }

    @Override
    public final TLRPC.TL_channels_sendAsPeers x() {
        cd6 cd6Var;
        boolean z;
        ya8 ya8Var = this.a;
        if (ya8Var.E1.f) {
            ohb ohbVar = ya8Var.z0;
            if (ohbVar != null && (cd6Var = ohbVar.B0) != null) {
                TLRPC.GroupCall groupCall = cd6Var.s;
                if (groupCall == null) {
                    z = false;
                } else {
                    z = !groupCall.messages_enabled;
                }
                if (z) {
                    return null;
                }
            }
            return ya8Var.D3;
        }
        return null;
    }

    @Override
    public final void y(float f, int i) {
        r rVar = this.a.z2;
        if (rVar != null) {
            rVar.h(f, i);
        }
    }

    @Override
    public final void B() {
    }

    @Override
    public final void G1() {
    }

    @Override
    public final void H1() {
    }

    @Override
    public final void I() {
    }

    @Override
    public final void L() {
    }

    @Override
    public final void W0() {
    }

    @Override
    public final void a() {
    }

    @Override
    public final void c0() {
    }

    @Override
    public final void e() {
    }

    @Override
    public final void e1() {
    }

    @Override
    public final void f0() {
    }

    @Override
    public final void j1() {
    }

    @Override
    public final void n() {
    }

    @Override
    public final void n0() {
    }

    @Override
    public final void r() {
    }

    @Override
    public final void s1() {
    }

    @Override
    public final void v() {
    }

    @Override
    public final void C(boolean z) {
    }

    @Override
    public final void E1(boolean z) {
    }

    @Override
    public final void c1(CharSequence charSequence) {
    }

    @Override
    public final void o(float f) {
    }

    @Override
    public final void p(boolean z) {
    }

    @Override
    public final void v1(int i) {
    }

    @Override
    public final void z0(int i) {
    }

    @Override
    public final void a1(View view, CharSequence charSequence, boolean z) {
    }
}
