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
public final class n98 implements mz1 {
    public final ua8 a;

    public n98(ua8 ua8Var) {
        this.a = ua8Var;
    }

    @Override
    public final void A1() {
        String str;
        int i;
        ua8 ua8Var = this.a;
        if (ua8Var.u1) {
            ua8Var.Y0();
            return;
        }
        if (ua8Var.M2 == null) {
            lj5 lj5Var = new lj5(9, ua8Var.r0, ua8Var.getContext(), false);
            ua8Var.M2 = lj5Var;
            lj5Var.setVisibility(8);
            ua8Var.addView(ua8Var.M2, rxe.d(-2, -2.0f, 51, 10.0f, 0.0f, 10.0f, 0.0f));
        }
        int i2 = (ua8Var.r1 > 0L ? 1 : (ua8Var.r1 == 0L ? 0 : -1));
        int i3 = ua8Var.s2;
        if (i2 >= 0) {
            str = lgc.k(fg7.s1(i3).X1(Long.valueOf(ua8Var.r1)), true);
        } else {
            TLRPC.Chat M0 = fg7.s1(i3).M0(Long.valueOf(-ua8Var.r1));
            if (M0 != null) {
                str = M0.title;
            } else {
                str = "";
            }
        }
        lj5 lj5Var2 = ua8Var.M2;
        if (ua8Var.R1.d1) {
            i = 2131743241;
        } else {
            i = 2131743164;
        }
        lj5Var2.setText(gl.T2(ue6.a0(null, null, i, str)));
        ua8Var.M2.c(ua8Var.R1.getAudioVideoButtonContainer());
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
        ua8 ua8Var = this.a;
        ta8 ta8Var = ua8Var.E1;
        TL_stories.StoryItem storyItem = ta8Var.a;
        if (storyItem != null && (storyItem.media instanceof TLRPC.TL_messageMediaVideoStream)) {
            TL_phone.saveDefaultSendAs savedefaultsendas = new TL_phone.saveDefaultSendAs();
            savedefaultsendas.call = ((TLRPC.TL_messageMediaVideoStream) ta8Var.a.media).call;
            savedefaultsendas.send_as = fg7.s1(ua8Var.s2).j1(j);
            ConnectionsManager.getInstance(ua8Var.s2).sendRequest(savedefaultsendas, null);
            cd6 cd6Var = ua8Var.z0.B0;
            if (cd6Var != null) {
                TLRPC.Peer y1 = fg7.s1(ua8Var.s2).y1(j);
                TLRPC.GroupCall groupCall = cd6Var.s;
                if (groupCall != null) {
                    groupCall.flags = TLObject.setFlag(groupCall.flags, 2097152, true);
                    cd6Var.s.default_send_as = y1;
                }
            }
            ua8Var.h0(true);
            ua8Var.R1.H2(true);
            ua8Var.R1.Q(true);
            ua8Var.c1(false);
        }
        return true;
    }

    @Override
    public final void F1(int i, int i2, int i3, long j, long j2, boolean z) {
        ua8 ua8Var = this.a;
        boolean z2 = false;
        if (ua8Var.z2 == null && CameraView.isCameraAllowed()) {
            ua8Var.z2 = new r(ua8Var.getContext(), new v98(ua8Var), ua8Var.r0, false);
            ua8Var.addView(ua8Var.z2, Math.min(ua8Var.indexOfChild(ua8Var.R1.getRecordCircle()), ua8Var.indexOfChild(ua8Var.R1.D2)), rxe.e(-1, -1, 51));
        }
        r rVar = ua8Var.z2;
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
        yt9 yt9Var;
        r rVar = this.a.z2;
        if (rVar != null && (yt9Var = rVar.S) != null) {
            int i = yt9Var.a;
            if (i == 4 || i == 5 || i == 6) {
                return true;
            }
            return false;
        }
        return false;
    }

    @Override
    public final void H0(CharSequence charSequence, boolean z, boolean z2) {
        ua8 ua8Var = this.a;
        if (ua8Var.T2 == null) {
            o98 o98Var = new o98(ua8Var, ua8Var.getContext(), ua8Var.r1, ua8Var.z0.f, ua8Var.r0);
            ua8Var.T2 = o98Var;
            o98Var.p(new p98(ua8Var));
            ua8Var.addView(ua8Var.T2, rxe.e(-1, -1, 83));
        }
        if (ua8Var.T2.getAdapter() != null) {
            ua8Var.T2.setDialogId(ua8Var.r1);
            boolean z3 = ua8Var.E1.f;
            o98 o98Var2 = ua8Var.T2;
            if (z3) {
                v47 adapter = o98Var2.getAdapter();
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
                v47 adapter2 = o98Var2.getAdapter();
                fg7.s1(ua8Var.s2).X1(Long.valueOf(ua8Var.r1));
                TLRPC.Chat M0 = fg7.s1(ua8Var.s2).M0(Long.valueOf(-ua8Var.r1));
                adapter2.getClass();
                adapter2.m0 = M0;
                ua8Var.T2.getAdapter().U(charSequence, ua8Var.R1.getCursorPosition(), null, false, false);
            }
        }
        ua8Var.invalidate();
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
        ua8 ua8Var = this.a;
        if (ua8Var.r1 >= 0 && (X1 = fg7.s1(ua8Var.s2).X1(Long.valueOf(ua8Var.r1))) != null && !lgc.D(X1) && !X1.bot) {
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
        khb khbVar = this.a.z0;
        if (khbVar != null && (cd6Var = khbVar.B0) != null) {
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
        ua8 ua8Var = this.a;
        if (ua8Var.w2) {
            gl.e3(new ht(this, j, (byte) 23), 200L);
            return;
        }
        if (j <= 0) {
            z2 = true;
        } else {
            z2 = false;
        }
        ua8Var.a0(z2);
    }

    @Override
    public final TLRPC.TL_channels_sendAsPeers x() {
        cd6 cd6Var;
        boolean z;
        ua8 ua8Var = this.a;
        if (ua8Var.E1.f) {
            khb khbVar = ua8Var.z0;
            if (khbVar != null && (cd6Var = khbVar.B0) != null) {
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
            return ua8Var.D3;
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
