package defpackage;

import android.view.View;
import java.util.ArrayList;
import org.telegram.messenger.camera.CameraView;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stories;
import org.telegram.tlgen.TLMethod_phone_saveDefaultSendAs;
import org.telegram.ui.Components.s;
public final class el8 implements y12 {
    public final jm8 a;

    public el8(jm8 jm8Var) {
        this.a = jm8Var;
    }

    @Override
    public final boolean A0() {
        s sVar = this.a.n2;
        if (sVar != null && sVar.z()) {
            return true;
        }
        return false;
    }

    @Override
    public final void A1() {
        this.a.D0();
    }

    @Override
    public final void C0(CharSequence charSequence, boolean z, boolean z2) {
        jm8 jm8Var = this.a;
        if (jm8Var.H2 == null) {
            fl8 fl8Var = new fl8(jm8Var, jm8Var.getContext(), jm8Var.f1, jm8Var.n0.f, jm8Var.f0);
            jm8Var.H2 = fl8Var;
            fl8Var.p(new gl8(jm8Var));
            jm8Var.addView(jm8Var.H2, eff.e(-1, -1, 83));
        }
        if (jm8Var.H2.getAdapter() != null) {
            jm8Var.H2.setDialogId(jm8Var.f1);
            boolean z3 = jm8Var.s1.f;
            fl8 fl8Var2 = jm8Var.H2;
            if (z3) {
                ne7 adapter = fl8Var2.getAdapter();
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
                ne7 adapter2 = fl8Var2.getAdapter();
                cq7.w1(jm8Var.g2).b2(Long.valueOf(jm8Var.f1));
                TLRPC.Chat O0 = cq7.w1(jm8Var.g2).O0(Long.valueOf(-jm8Var.f1));
                adapter2.getClass();
                adapter2.p0 = O0;
                jm8Var.H2.getAdapter().U(charSequence, jm8Var.F1.getCursorPosition(), null, false, false);
            }
        }
        jm8Var.invalidate();
    }

    @Override
    public final void D0() {
        s sVar = this.a.n2;
        if (sVar != null) {
            sVar.Z();
        }
    }

    @Override
    public final boolean E0() {
        TLRPC.User b2;
        jm8 jm8Var = this.a;
        if (jm8Var.f1 >= 0 && (b2 = cq7.w1(jm8Var.g2).b2(Long.valueOf(jm8Var.f1))) != null && !lvc.D(b2) && !b2.bot) {
            return true;
        }
        return false;
    }

    @Override
    public final void G0() {
        this.a.B0();
    }

    @Override
    public final void J0() {
        this.a.requestLayout();
    }

    @Override
    public final lx1 K() {
        return null;
    }

    @Override
    public final boolean X0() {
        return false;
    }

    @Override
    public final boolean Z() {
        return true;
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
    public final TLRPC.Peer g() {
        cn6 cn6Var;
        boolean z;
        nvb nvbVar = this.a.n0;
        if (nvbVar != null && (cn6Var = nvbVar.E0) != null) {
            TLRPC.GroupCall groupCall = cn6Var.s;
            if (groupCall == null) {
                z = false;
            } else {
                z = !groupCall.messages_enabled;
            }
            if (!z) {
                return cn6Var.l();
            }
            return null;
        }
        return null;
    }

    @Override
    public final void m1() {
        String str;
        int i;
        jm8 jm8Var = this.a;
        if (jm8Var.i1) {
            jm8Var.S0();
            return;
        }
        if (jm8Var.A2 == null) {
            ts5 ts5Var = new ts5(9, jm8Var.f0, jm8Var.getContext(), false);
            jm8Var.A2 = ts5Var;
            ts5Var.setVisibility(8);
            jm8Var.addView(jm8Var.A2, eff.d(-2, -2.0f, 51, 10.0f, 0.0f, 10.0f, 0.0f));
        }
        int i2 = (jm8Var.f1 > 0L ? 1 : (jm8Var.f1 == 0L ? 0 : -1));
        int i3 = jm8Var.g2;
        if (i2 >= 0) {
            str = lvc.k(cq7.w1(i3).b2(Long.valueOf(jm8Var.f1)), true);
        } else {
            TLRPC.Chat O0 = cq7.w1(i3).O0(Long.valueOf(-jm8Var.f1));
            if (O0 != null) {
                str = O0.title;
            } else {
                str = "";
            }
        }
        ts5 ts5Var2 = jm8Var.A2;
        if (jm8Var.F1.g1) {
            i = 2131743043;
        } else {
            i = 2131742966;
        }
        ts5Var2.setText(cn.W2(uo6.a0(null, null, i, str)));
        jm8Var.A2.c(jm8Var.F1.getAudioVideoButtonContainer());
    }

    @Override
    public final void p(CharSequence charSequence, boolean z, int i, int i2, long j) {
        boolean z2;
        jm8 jm8Var = this.a;
        if (jm8Var.k2) {
            cn.h3(new jv(this, j, (byte) 24), 200L);
            return;
        }
        if (j <= 0) {
            z2 = true;
        } else {
            z2 = false;
        }
        jm8Var.U(z2);
    }

    @Override
    public final TLRPC.TL_channels_sendAsPeers r() {
        cn6 cn6Var;
        boolean z;
        jm8 jm8Var = this.a;
        if (jm8Var.s1.f) {
            nvb nvbVar = jm8Var.n0;
            if (nvbVar != null && (cn6Var = nvbVar.E0) != null) {
                TLRPC.GroupCall groupCall = cn6Var.s;
                if (groupCall == null) {
                    z = false;
                } else {
                    z = !groupCall.messages_enabled;
                }
                if (z) {
                    return null;
                }
            }
            return jm8Var.r3;
        }
        return null;
    }

    @Override
    public final void t(float f, int i) {
        s sVar = this.a.n2;
        if (sVar != null) {
            sVar.n(f, i);
        }
    }

    @Override
    public final int v0() {
        return this.a.getHeight();
    }

    @Override
    public final void v1(int i, int i2, int i3, long j, long j2, boolean z) {
        jm8 jm8Var = this.a;
        boolean z2 = false;
        if (jm8Var.n2 == null && CameraView.isCameraAllowed()) {
            jm8Var.n2 = new s(jm8Var.getContext(), new ml8(jm8Var), jm8Var.f0, false);
            jm8Var.addView(jm8Var.n2, Math.min(jm8Var.indexOfChild(jm8Var.F1.getRecordCircle()), jm8Var.indexOfChild(jm8Var.F1.G2)), eff.e(-1, -1, 51));
        }
        s sVar = jm8Var.n2;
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
    public final TL_stories.StoryItem x0() {
        return this.a.s1.a;
    }

    @Override
    public final boolean y0(long j) {
        jm8 jm8Var = this.a;
        im8 im8Var = jm8Var.s1;
        TL_stories.StoryItem storyItem = im8Var.a;
        if (storyItem != null && (storyItem.media instanceof TLRPC.TL_messageMediaVideoStream)) {
            TLMethod_phone_saveDefaultSendAs tLMethod_phone_saveDefaultSendAs = new TLMethod_phone_saveDefaultSendAs();
            tLMethod_phone_saveDefaultSendAs.call = ((TLRPC.TL_messageMediaVideoStream) im8Var.a.media).call;
            tLMethod_phone_saveDefaultSendAs.send_as = cq7.w1(jm8Var.g2).n1(j);
            ConnectionsManager.getInstance(jm8Var.g2).sendRequest(tLMethod_phone_saveDefaultSendAs, null);
            cn6 cn6Var = jm8Var.n0.E0;
            if (cn6Var != null) {
                TLRPC.Peer C1 = cq7.w1(jm8Var.g2).C1(j);
                TLRPC.GroupCall groupCall = cn6Var.s;
                if (groupCall != null) {
                    groupCall.flags = TLObject.setFlag(groupCall.flags, 2097152, true);
                    cn6Var.s.default_send_as = C1;
                }
            }
            jm8Var.b0(true);
            jm8Var.F1.P2(true);
            jm8Var.F1.R(true);
            jm8Var.W0(false);
        }
        return true;
    }

    @Override
    public final void C() {
    }

    @Override
    public final void I0() {
    }

    @Override
    public final void M() {
    }

    @Override
    public final void Z0() {
    }

    @Override
    public final void a() {
    }

    @Override
    public final void c() {
    }

    @Override
    public final void e0() {
    }

    @Override
    public final void g0() {
    }

    @Override
    public final void h() {
    }

    @Override
    public final void h1() {
    }

    @Override
    public final void j0() {
    }

    @Override
    public final void k1() {
    }

    @Override
    public final void m() {
    }

    @Override
    public final void n() {
    }

    @Override
    public final void w() {
    }

    @Override
    public final void y1() {
    }

    @Override
    public final void z1() {
    }

    @Override
    public final void V0(CharSequence charSequence) {
    }

    @Override
    public final void i(float f) {
    }

    @Override
    public final void l(boolean z) {
    }

    @Override
    public final void l1(int i) {
    }

    @Override
    public final void u0(int i) {
    }

    @Override
    public final void u1(boolean z) {
    }

    @Override
    public final void x(boolean z) {
    }

    @Override
    public final void M0(View view, CharSequence charSequence, boolean z) {
    }
}
