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
public final class cd8 implements i02 {
    public final ie8 a;

    public cd8(ie8 ie8Var) {
        this.a = ie8Var;
    }

    @Override
    public final int E0() {
        return this.a.getHeight();
    }

    @Override
    public final TL_stories.StoryItem F0() {
        return this.a.o1.a;
    }

    @Override
    public final zv1 I() {
        return null;
    }

    @Override
    public final void I1() {
        String str;
        int i;
        ie8 ie8Var = this.a;
        if (ie8Var.e1) {
            ie8Var.S0();
            return;
        }
        if (ie8Var.w2 == null) {
            zl5 zl5Var = new zl5(9, ie8Var.b0, ie8Var.getContext(), false);
            ie8Var.w2 = zl5Var;
            zl5Var.setVisibility(8);
            ie8Var.addView(ie8Var.w2, k1f.d(-2, -2.0f, 51, 10.0f, 0.0f, 10.0f, 0.0f));
        }
        int i2 = (ie8Var.b1 > 0L ? 1 : (ie8Var.b1 == 0L ? 0 : -1));
        int i3 = ie8Var.c2;
        if (i2 >= 0) {
            str = bkc.k(xi7.s1(i3).X1(Long.valueOf(ie8Var.b1)), true);
        } else {
            TLRPC.Chat M0 = xi7.s1(i3).M0(Long.valueOf(-ie8Var.b1));
            if (M0 != null) {
                str = M0.title;
            } else {
                str = "";
            }
        }
        zl5 zl5Var2 = ie8Var.w2;
        if (ie8Var.B1.d1) {
            i = 2131743182;
        } else {
            i = 2131743105;
        }
        zl5Var2.setText(bm.V2(kh6.a0(null, null, i, str)));
        ie8Var.w2.c(ie8Var.B1.getAudioVideoButtonContainer());
    }

    @Override
    public final boolean L0(long j) {
        ie8 ie8Var = this.a;
        he8 he8Var = ie8Var.o1;
        TL_stories.StoryItem storyItem = he8Var.a;
        if (storyItem != null && (storyItem.media instanceof TLRPC.TL_messageMediaVideoStream)) {
            TL_phone.saveDefaultSendAs savedefaultsendas = new TL_phone.saveDefaultSendAs();
            savedefaultsendas.call = ((TLRPC.TL_messageMediaVideoStream) he8Var.a.media).call;
            savedefaultsendas.send_as = xi7.s1(ie8Var.c2).j1(j);
            ConnectionsManager.getInstance(ie8Var.c2).sendRequest(savedefaultsendas, null);
            sf6 sf6Var = ie8Var.j0.B0;
            if (sf6Var != null) {
                TLRPC.Peer y1 = xi7.s1(ie8Var.c2).y1(j);
                TLRPC.GroupCall groupCall = sf6Var.s;
                if (groupCall != null) {
                    groupCall.flags = TLObject.setFlag(groupCall.flags, 2097152, true);
                    sf6Var.s.default_send_as = y1;
                }
            }
            ie8Var.b0(true);
            ie8Var.B1.F2(true);
            ie8Var.B1.Q(true);
            ie8Var.W0(false);
        }
        return true;
    }

    @Override
    public final boolean Q0() {
        ex9 ex9Var;
        r rVar = this.a.j2;
        if (rVar != null && (ex9Var = rVar.S) != null) {
            int i = ex9Var.a;
            if (i == 4 || i == 5 || i == 6) {
                return true;
            }
            return false;
        }
        return false;
    }

    @Override
    public final void Q1(int i, int i2, int i3, long j, long j2, boolean z) {
        ie8 ie8Var = this.a;
        boolean z2 = false;
        if (ie8Var.j2 == null && CameraView.isCameraAllowed()) {
            ie8Var.j2 = new r(ie8Var.getContext(), new kd8(ie8Var), ie8Var.b0, false);
            ie8Var.addView(ie8Var.j2, Math.min(ie8Var.indexOfChild(ie8Var.B1.getRecordCircle()), ie8Var.indexOfChild(ie8Var.B1.D2)), k1f.e(-1, -1, 51));
        }
        r rVar = ie8Var.j2;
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
    public final void T0(CharSequence charSequence, boolean z, boolean z2) {
        ie8 ie8Var = this.a;
        if (ie8Var.D2 == null) {
            dd8 dd8Var = new dd8(ie8Var, ie8Var.getContext(), ie8Var.b1, ie8Var.j0.f, ie8Var.b0);
            ie8Var.D2 = dd8Var;
            dd8Var.p(new ed8(ie8Var));
            ie8Var.addView(ie8Var.D2, k1f.e(-1, -1, 83));
        }
        if (ie8Var.D2.getAdapter() != null) {
            ie8Var.D2.setDialogId(ie8Var.b1);
            boolean z3 = ie8Var.o1.f;
            dd8 dd8Var2 = ie8Var.D2;
            if (z3) {
                k77 adapter = dd8Var2.getAdapter();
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
                k77 adapter2 = dd8Var2.getAdapter();
                xi7.s1(ie8Var.c2).X1(Long.valueOf(ie8Var.b1));
                TLRPC.Chat M0 = xi7.s1(ie8Var.c2).M0(Long.valueOf(-ie8Var.b1));
                adapter2.getClass();
                adapter2.m0 = M0;
                ie8Var.D2.getAdapter().U(charSequence, ie8Var.B1.getCursorPosition(), null, false, false);
            }
        }
        ie8Var.invalidate();
    }

    @Override
    public final void U0() {
        r rVar = this.a.j2;
        if (rVar != null) {
            rVar.y();
        }
    }

    @Override
    public final boolean V0() {
        TLRPC.User X1;
        ie8 ie8Var = this.a;
        if (ie8Var.b1 >= 0 && (X1 = xi7.s1(ie8Var.c2).X1(Long.valueOf(ie8Var.b1))) != null && !bkc.D(X1) && !X1.bot) {
            return true;
        }
        return false;
    }

    @Override
    public final void Y0() {
        this.a.B0();
    }

    @Override
    public final boolean a0() {
        return true;
    }

    @Override
    public final void a2() {
        this.a.D0();
    }

    @Override
    public final void b1() {
        this.a.requestLayout();
    }

    @Override
    public final boolean e() {
        return false;
    }

    @Override
    public final boolean g1() {
        return false;
    }

    @Override
    public final int i() {
        return 0;
    }

    @Override
    public final TLRPC.Peer j() {
        sf6 sf6Var;
        boolean z;
        zkb zkbVar = this.a.j0;
        if (zkbVar != null && (sf6Var = zkbVar.B0) != null) {
            TLRPC.GroupCall groupCall = sf6Var.s;
            if (groupCall == null) {
                z = false;
            } else {
                z = !groupCall.messages_enabled;
            }
            if (!z) {
                return sf6Var.l();
            }
            return null;
        }
        return null;
    }

    @Override
    public final void v(CharSequence charSequence, boolean z, int i, int i2, long j) {
        boolean z2;
        ie8 ie8Var = this.a;
        if (ie8Var.g2) {
            bm.g3(new gu(this, j, (byte) 23), 200L);
            return;
        }
        if (j <= 0) {
            z2 = true;
        } else {
            z2 = false;
        }
        ie8Var.U(z2);
    }

    @Override
    public final TLRPC.TL_channels_sendAsPeers w() {
        sf6 sf6Var;
        boolean z;
        ie8 ie8Var = this.a;
        if (ie8Var.o1.f) {
            zkb zkbVar = ie8Var.j0;
            if (zkbVar != null && (sf6Var = zkbVar.B0) != null) {
                TLRPC.GroupCall groupCall = sf6Var.s;
                if (groupCall == null) {
                    z = false;
                } else {
                    z = !groupCall.messages_enabled;
                }
                if (z) {
                    return null;
                }
            }
            return ie8Var.n3;
        }
        return null;
    }

    @Override
    public final void x(float f, int i) {
        r rVar = this.a.j2;
        if (rVar != null) {
            rVar.h(f, i);
        }
    }

    @Override
    public final void A() {
    }

    @Override
    public final void A0(int i) {
    }

    @Override
    public final void B(boolean z) {
    }

    @Override
    public final void D1() {
    }

    @Override
    public final void F1(int i) {
    }

    @Override
    public final void H() {
    }

    @Override
    public final void K() {
    }

    @Override
    public final void P1(boolean z) {
    }

    @Override
    public final void R1() {
    }

    @Override
    public final void Y1() {
    }

    @Override
    public final void Z0() {
    }

    @Override
    public final void c() {
    }

    @Override
    public final void d() {
    }

    @Override
    public final void f1(CharSequence charSequence) {
    }

    @Override
    public final void i0() {
    }

    @Override
    public final void k1() {
    }

    @Override
    public final void l() {
    }

    @Override
    public final void m0() {
    }

    @Override
    public final void n(float f) {
    }

    @Override
    public final void o(boolean z) {
    }

    @Override
    public final void p() {
    }

    @Override
    public final void s() {
    }

    @Override
    public final void s1() {
    }

    @Override
    public final void x0() {
    }

    @Override
    public final void d1(View view, CharSequence charSequence, boolean z) {
    }
}
