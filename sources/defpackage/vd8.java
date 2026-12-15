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
public final class vd8 implements e02 {
    public final bf8 a;

    public vd8(bf8 bf8Var) {
        this.a = bf8Var;
    }

    @Override
    public final vv1 A() {
        return null;
    }

    @Override
    public final void B0() {
        r rVar = this.a.k2;
        if (rVar != null) {
            rVar.y();
        }
    }

    @Override
    public final void C1() {
        this.a.D0();
    }

    @Override
    public final boolean E0() {
        TLRPC.User X1;
        bf8 bf8Var = this.a;
        if (bf8Var.c1 >= 0 && (X1 = ij7.s1(bf8Var.d2).X1(Long.valueOf(bf8Var.c1))) != null && !klc.D(X1) && !X1.bot) {
            return true;
        }
        return false;
    }

    @Override
    public final boolean I() {
        return true;
    }

    @Override
    public final void L0() {
        this.a.B0();
    }

    @Override
    public final void P0() {
        this.a.requestLayout();
    }

    @Override
    public final boolean U0() {
        return false;
    }

    @Override
    public final boolean e() {
        return false;
    }

    @Override
    public final int f() {
        return 0;
    }

    @Override
    public final TLRPC.Peer g() {
        ng6 ng6Var;
        boolean z;
        gmb gmbVar = this.a.k0;
        if (gmbVar != null && (ng6Var = gmbVar.B0) != null) {
            TLRPC.GroupCall groupCall = ng6Var.s;
            if (groupCall == null) {
                z = false;
            } else {
                z = !groupCall.messages_enabled;
            }
            if (!z) {
                return ng6Var.l();
            }
            return null;
        }
        return null;
    }

    @Override
    public final void m1() {
        String str;
        int i;
        bf8 bf8Var = this.a;
        if (bf8Var.f1) {
            bf8Var.S0();
            return;
        }
        if (bf8Var.x2 == null) {
            tm5 tm5Var = new tm5(9, bf8Var.c0, bf8Var.getContext(), false);
            bf8Var.x2 = tm5Var;
            tm5Var.setVisibility(8);
            bf8Var.addView(bf8Var.x2, x2f.d(-2, -2.0f, 51, 10.0f, 0.0f, 10.0f, 0.0f));
        }
        int i2 = (bf8Var.c1 > 0L ? 1 : (bf8Var.c1 == 0L ? 0 : -1));
        int i3 = bf8Var.d2;
        if (i2 >= 0) {
            str = klc.k(ij7.s1(i3).X1(Long.valueOf(bf8Var.c1)), true);
        } else {
            TLRPC.Chat M0 = ij7.s1(i3).M0(Long.valueOf(-bf8Var.c1));
            if (M0 != null) {
                str = M0.title;
            } else {
                str = "";
            }
        }
        tm5 tm5Var2 = bf8Var.x2;
        if (bf8Var.C1.d1) {
            i = 2131743152;
        } else {
            i = 2131743075;
        }
        tm5Var2.setText(bm.V2(fi6.a0(null, null, i, str)));
        bf8Var.x2.c(bf8Var.C1.getAudioVideoButtonContainer());
    }

    @Override
    public final void p(CharSequence charSequence, boolean z, int i, int i2, long j) {
        boolean z2;
        bf8 bf8Var = this.a;
        if (bf8Var.h2) {
            bm.g3(new hu(this, j, (byte) 23), 200L);
            return;
        }
        if (j <= 0) {
            z2 = true;
        } else {
            z2 = false;
        }
        bf8Var.U(z2);
    }

    @Override
    public final int p0() {
        return this.a.getHeight();
    }

    @Override
    public final TL_stories.StoryItem q0() {
        return this.a.p1.a;
    }

    @Override
    public final void r1(int i, int i2, int i3, long j, long j2, boolean z) {
        bf8 bf8Var = this.a;
        boolean z2 = false;
        if (bf8Var.k2 == null && CameraView.isCameraAllowed()) {
            bf8Var.k2 = new r(bf8Var.getContext(), new de8(bf8Var), bf8Var.c0, false);
            bf8Var.addView(bf8Var.k2, Math.min(bf8Var.indexOfChild(bf8Var.C1.getRecordCircle()), bf8Var.indexOfChild(bf8Var.C1.D2)), x2f.e(-1, -1, 51));
        }
        r rVar = bf8Var.k2;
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
    public final TLRPC.TL_channels_sendAsPeers s() {
        ng6 ng6Var;
        boolean z;
        bf8 bf8Var = this.a;
        if (bf8Var.p1.f) {
            gmb gmbVar = bf8Var.k0;
            if (gmbVar != null && (ng6Var = gmbVar.B0) != null) {
                TLRPC.GroupCall groupCall = ng6Var.s;
                if (groupCall == null) {
                    z = false;
                } else {
                    z = !groupCall.messages_enabled;
                }
                if (z) {
                    return null;
                }
            }
            return bf8Var.o3;
        }
        return null;
    }

    @Override
    public final boolean s0(long j) {
        bf8 bf8Var = this.a;
        af8 af8Var = bf8Var.p1;
        TL_stories.StoryItem storyItem = af8Var.a;
        if (storyItem != null && (storyItem.media instanceof TLRPC.TL_messageMediaVideoStream)) {
            TL_phone.saveDefaultSendAs savedefaultsendas = new TL_phone.saveDefaultSendAs();
            savedefaultsendas.call = ((TLRPC.TL_messageMediaVideoStream) af8Var.a.media).call;
            savedefaultsendas.send_as = ij7.s1(bf8Var.d2).j1(j);
            ConnectionsManager.getInstance(bf8Var.d2).sendRequest(savedefaultsendas, null);
            ng6 ng6Var = bf8Var.k0.B0;
            if (ng6Var != null) {
                TLRPC.Peer y1 = ij7.s1(bf8Var.d2).y1(j);
                TLRPC.GroupCall groupCall = ng6Var.s;
                if (groupCall != null) {
                    groupCall.flags = TLObject.setFlag(groupCall.flags, 2097152, true);
                    ng6Var.s.default_send_as = y1;
                }
            }
            bf8Var.b0(true);
            bf8Var.C1.F2(true);
            bf8Var.C1.Q(true);
            bf8Var.W0(false);
        }
        return true;
    }

    @Override
    public final void v(float f, int i) {
        r rVar = this.a.k2;
        if (rVar != null) {
            rVar.h(f, i);
        }
    }

    @Override
    public final boolean v0() {
        by9 by9Var;
        r rVar = this.a.k2;
        if (rVar != null && (by9Var = rVar.S) != null) {
            int i = by9Var.a;
            if (i == 4 || i == 5 || i == 6) {
                return true;
            }
            return false;
        }
        return false;
    }

    @Override
    public final void w0(CharSequence charSequence, boolean z, boolean z2) {
        bf8 bf8Var = this.a;
        if (bf8Var.E2 == null) {
            wd8 wd8Var = new wd8(bf8Var, bf8Var.getContext(), bf8Var.c1, bf8Var.k0.f, bf8Var.c0);
            bf8Var.E2 = wd8Var;
            wd8Var.p(new xd8(bf8Var));
            bf8Var.addView(bf8Var.E2, x2f.e(-1, -1, 83));
        }
        if (bf8Var.E2.getAdapter() != null) {
            bf8Var.E2.setDialogId(bf8Var.c1);
            boolean z3 = bf8Var.p1.f;
            wd8 wd8Var2 = bf8Var.E2;
            if (z3) {
                t77 adapter = wd8Var2.getAdapter();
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
                t77 adapter2 = wd8Var2.getAdapter();
                ij7.s1(bf8Var.d2).X1(Long.valueOf(bf8Var.c1));
                TLRPC.Chat M0 = ij7.s1(bf8Var.d2).M0(Long.valueOf(-bf8Var.c1));
                adapter2.getClass();
                adapter2.m0 = M0;
                bf8Var.E2.getAdapter().U(charSequence, bf8Var.C1.getCursorPosition(), null, false, false);
            }
        }
        bf8Var.invalidate();
    }

    @Override
    public final void F() {
    }

    @Override
    public final void L() {
    }

    @Override
    public final void O0() {
    }

    @Override
    public final void S() {
    }

    @Override
    public final void T0(CharSequence charSequence) {
    }

    @Override
    public final void V() {
    }

    @Override
    public final void V0() {
    }

    @Override
    public final void Y0() {
    }

    @Override
    public final void c() {
    }

    @Override
    public final void d() {
    }

    @Override
    public final void h() {
    }

    @Override
    public final void i1() {
    }

    @Override
    public final void j(float f) {
    }

    @Override
    public final void k(boolean z) {
    }

    @Override
    public final void l() {
    }

    @Override
    public final void l1(int i) {
    }

    @Override
    public final void m0(int i) {
    }

    @Override
    public final void o() {
    }

    @Override
    public final void q1(boolean z) {
    }

    @Override
    public final void u1() {
    }

    @Override
    public final void w() {
    }

    @Override
    public final void x1() {
    }

    @Override
    public final void y(boolean z) {
    }

    @Override
    public final void z() {
    }

    @Override
    public final void S0(View view, CharSequence charSequence, boolean z) {
    }
}
