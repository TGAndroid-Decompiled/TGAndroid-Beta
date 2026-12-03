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
public final class ha8 implements a02 {
    public final ob8 a;

    public ha8(ob8 ob8Var) {
        this.a = ob8Var;
    }

    @Override
    public final int D0() {
        return this.a.getHeight();
    }

    @Override
    public final void D1() {
        String str;
        int i;
        ob8 ob8Var = this.a;
        if (ob8Var.y1) {
            ob8Var.a1();
            return;
        }
        if (ob8Var.Q2 == null) {
            hk5 hk5Var = new hk5(9, ob8Var.v0, ob8Var.getContext(), false);
            ob8Var.Q2 = hk5Var;
            hk5Var.setVisibility(8);
            ob8Var.addView(ob8Var.Q2, sye.d(-2, -2.0f, 51, 10.0f, 0.0f, 10.0f, 0.0f));
        }
        int i2 = (ob8Var.v1 > 0L ? 1 : (ob8Var.v1 == 0L ? 0 : -1));
        int i3 = ob8Var.w2;
        if (i2 >= 0) {
            str = mhc.k(ah7.s1(i3).X1(Long.valueOf(ob8Var.v1)), true);
        } else {
            TLRPC.Chat M0 = ah7.s1(i3).M0(Long.valueOf(-ob8Var.v1));
            if (M0 != null) {
                str = M0.title;
            } else {
                str = "";
            }
        }
        hk5 hk5Var2 = ob8Var.Q2;
        if (ob8Var.V1.d1) {
            i = 2131743233;
        } else {
            i = 2131743156;
        }
        hk5Var2.setText(pl.U2(qf6.a0(null, null, i, str)));
        ob8Var.Q2.c(ob8Var.V1.getAudioVideoButtonContainer());
    }

    @Override
    public final TL_stories.StoryItem E0() {
        return this.a.I1.a;
    }

    @Override
    public final boolean F0(long j) {
        ob8 ob8Var = this.a;
        nb8 nb8Var = ob8Var.I1;
        TL_stories.StoryItem storyItem = nb8Var.a;
        if (storyItem != null && (storyItem.media instanceof TLRPC.TL_messageMediaVideoStream)) {
            TL_phone.saveDefaultSendAs savedefaultsendas = new TL_phone.saveDefaultSendAs();
            savedefaultsendas.call = ((TLRPC.TL_messageMediaVideoStream) nb8Var.a.media).call;
            savedefaultsendas.send_as = ah7.s1(ob8Var.w2).j1(j);
            ConnectionsManager.getInstance(ob8Var.w2).sendRequest(savedefaultsendas, null);
            yd6 yd6Var = ob8Var.D0.B0;
            if (yd6Var != null) {
                TLRPC.Peer y1 = ah7.s1(ob8Var.w2).y1(j);
                TLRPC.GroupCall groupCall = yd6Var.s;
                if (groupCall != null) {
                    groupCall.flags = TLObject.setFlag(groupCall.flags, 2097152, true);
                    yd6Var.s.default_send_as = y1;
                }
            }
            ob8Var.j0(true);
            ob8Var.V1.G2(true);
            ob8Var.V1.Q(true);
            ob8Var.e1(false);
        }
        return true;
    }

    @Override
    public final boolean H0() {
        su9 su9Var;
        r rVar = this.a.D2;
        if (rVar != null && (su9Var = rVar.S) != null) {
            int i = su9Var.a;
            if (i == 4 || i == 5 || i == 6) {
                return true;
            }
            return false;
        }
        return false;
    }

    @Override
    public final void H1(int i, int i2, int i3, long j, long j2, boolean z) {
        ob8 ob8Var = this.a;
        boolean z2 = false;
        if (ob8Var.D2 == null && CameraView.isCameraAllowed()) {
            ob8Var.D2 = new r(ob8Var.getContext(), new pa8(ob8Var), ob8Var.v0, false);
            ob8Var.addView(ob8Var.D2, Math.min(ob8Var.indexOfChild(ob8Var.V1.getRecordCircle()), ob8Var.indexOfChild(ob8Var.V1.D2)), sye.e(-1, -1, 51));
        }
        r rVar = ob8Var.D2;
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
    public final rv1 J() {
        return null;
    }

    @Override
    public final void L0(CharSequence charSequence, boolean z, boolean z2) {
        ob8 ob8Var = this.a;
        if (ob8Var.X2 == null) {
            ia8 ia8Var = new ia8(ob8Var, ob8Var.getContext(), ob8Var.v1, ob8Var.D0.f, ob8Var.v0);
            ob8Var.X2 = ia8Var;
            ia8Var.p(new ja8(ob8Var));
            ob8Var.addView(ob8Var.X2, sye.e(-1, -1, 83));
        }
        if (ob8Var.X2.getAdapter() != null) {
            ob8Var.X2.setDialogId(ob8Var.v1);
            boolean z3 = ob8Var.I1.f;
            ia8 ia8Var2 = ob8Var.X2;
            if (z3) {
                q57 adapter = ia8Var2.getAdapter();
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
                q57 adapter2 = ia8Var2.getAdapter();
                ah7.s1(ob8Var.w2).X1(Long.valueOf(ob8Var.v1));
                TLRPC.Chat M0 = ah7.s1(ob8Var.w2).M0(Long.valueOf(-ob8Var.v1));
                adapter2.getClass();
                adapter2.m0 = M0;
                ob8Var.X2.getAdapter().U(charSequence, ob8Var.V1.getCursorPosition(), null, false, false);
            }
        }
        ob8Var.invalidate();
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
        ob8 ob8Var = this.a;
        if (ob8Var.v1 >= 0 && (X1 = ah7.s1(ob8Var.w2).X1(Long.valueOf(ob8Var.v1))) != null && !mhc.D(X1) && !X1.bot) {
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
        yd6 yd6Var;
        boolean z;
        hib hibVar = this.a.D0;
        if (hibVar != null && (yd6Var = hibVar.B0) != null) {
            TLRPC.GroupCall groupCall = yd6Var.s;
            if (groupCall == null) {
                z = false;
            } else {
                z = !groupCall.messages_enabled;
            }
            if (!z) {
                return yd6Var.l();
            }
            return null;
        }
        return null;
    }

    @Override
    public final void w(CharSequence charSequence, boolean z, int i, int i2, long j) {
        boolean z2;
        ob8 ob8Var = this.a;
        if (ob8Var.A2) {
            pl.f3(new wt(this, j, (byte) 23), 200L);
            return;
        }
        if (j <= 0) {
            z2 = true;
        } else {
            z2 = false;
        }
        ob8Var.c0(z2);
    }

    @Override
    public final TLRPC.TL_channels_sendAsPeers x() {
        yd6 yd6Var;
        boolean z;
        ob8 ob8Var = this.a;
        if (ob8Var.I1.f) {
            hib hibVar = ob8Var.D0;
            if (hibVar != null && (yd6Var = hibVar.B0) != null) {
                TLRPC.GroupCall groupCall = yd6Var.s;
                if (groupCall == null) {
                    z = false;
                } else {
                    z = !groupCall.messages_enabled;
                }
                if (z) {
                    return null;
                }
            }
            return ob8Var.H3;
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
