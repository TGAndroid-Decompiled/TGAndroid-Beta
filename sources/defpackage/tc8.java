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
public final class tc8 implements e02 {
    public final zd8 a;

    public tc8(zd8 zd8Var) {
        this.a = zd8Var;
    }

    @Override
    public final int E0() {
        return this.a.getHeight();
    }

    @Override
    public final wv1 I() {
        return null;
    }

    @Override
    public final TL_stories.StoryItem L0() {
        return this.a.o1.a;
    }

    @Override
    public final boolean M0(long j) {
        zd8 zd8Var = this.a;
        yd8 yd8Var = zd8Var.o1;
        TL_stories.StoryItem storyItem = yd8Var.a;
        if (storyItem != null && (storyItem.media instanceof TLRPC.TL_messageMediaVideoStream)) {
            TL_phone.saveDefaultSendAs savedefaultsendas = new TL_phone.saveDefaultSendAs();
            savedefaultsendas.call = ((TLRPC.TL_messageMediaVideoStream) yd8Var.a.media).call;
            savedefaultsendas.send_as = li7.s1(zd8Var.c2).j1(j);
            ConnectionsManager.getInstance(zd8Var.c2).sendRequest(savedefaultsendas, null);
            rf6 rf6Var = zd8Var.j0.B0;
            if (rf6Var != null) {
                TLRPC.Peer y1 = li7.s1(zd8Var.c2).y1(j);
                TLRPC.GroupCall groupCall = rf6Var.s;
                if (groupCall != null) {
                    groupCall.flags = TLObject.setFlag(groupCall.flags, 2097152, true);
                    rf6Var.s.default_send_as = y1;
                }
            }
            zd8Var.b0(true);
            zd8Var.B1.G2(true);
            zd8Var.B1.Q(true);
            zd8Var.W0(false);
        }
        return true;
    }

    @Override
    public final void P1() {
        String str;
        int i;
        zd8 zd8Var = this.a;
        if (zd8Var.e1) {
            zd8Var.S0();
            return;
        }
        if (zd8Var.w2 == null) {
            yl5 yl5Var = new yl5(9, zd8Var.b0, zd8Var.getContext(), false);
            zd8Var.w2 = yl5Var;
            yl5Var.setVisibility(8);
            zd8Var.addView(zd8Var.w2, b1f.d(-2, -2.0f, 51, 10.0f, 0.0f, 10.0f, 0.0f));
        }
        int i2 = (zd8Var.b1 > 0L ? 1 : (zd8Var.b1 == 0L ? 0 : -1));
        int i3 = zd8Var.c2;
        if (i2 >= 0) {
            str = rjc.k(li7.s1(i3).X1(Long.valueOf(zd8Var.b1)), true);
        } else {
            TLRPC.Chat M0 = li7.s1(i3).M0(Long.valueOf(-zd8Var.b1));
            if (M0 != null) {
                str = M0.title;
            } else {
                str = "";
            }
        }
        yl5 yl5Var2 = zd8Var.w2;
        if (zd8Var.B1.d1) {
            i = 2131743168;
        } else {
            i = 2131743091;
        }
        yl5Var2.setText(am.V2(jh6.a0(null, null, i, str)));
        zd8Var.w2.c(zd8Var.B1.getAudioVideoButtonContainer());
    }

    @Override
    public final boolean R0() {
        vw9 vw9Var;
        r rVar = this.a.j2;
        if (rVar != null && (vw9Var = rVar.S) != null) {
            int i = vw9Var.a;
            if (i == 4 || i == 5 || i == 6) {
                return true;
            }
            return false;
        }
        return false;
    }

    @Override
    public final void S1(int i, int i2, int i3, long j, long j2, boolean z) {
        zd8 zd8Var = this.a;
        boolean z2 = false;
        if (zd8Var.j2 == null && CameraView.isCameraAllowed()) {
            zd8Var.j2 = new r(zd8Var.getContext(), new bd8(zd8Var), zd8Var.b0, false);
            zd8Var.addView(zd8Var.j2, Math.min(zd8Var.indexOfChild(zd8Var.B1.getRecordCircle()), zd8Var.indexOfChild(zd8Var.B1.D2)), b1f.e(-1, -1, 51));
        }
        r rVar = zd8Var.j2;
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
    public final void U0(CharSequence charSequence, boolean z, boolean z2) {
        zd8 zd8Var = this.a;
        if (zd8Var.D2 == null) {
            uc8 uc8Var = new uc8(zd8Var, zd8Var.getContext(), zd8Var.b1, zd8Var.j0.f, zd8Var.b0);
            zd8Var.D2 = uc8Var;
            uc8Var.p(new vc8(zd8Var));
            zd8Var.addView(zd8Var.D2, b1f.e(-1, -1, 83));
        }
        if (zd8Var.D2.getAdapter() != null) {
            zd8Var.D2.setDialogId(zd8Var.b1);
            boolean z3 = zd8Var.o1.f;
            uc8 uc8Var2 = zd8Var.D2;
            if (z3) {
                y67 adapter = uc8Var2.getAdapter();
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
                y67 adapter2 = uc8Var2.getAdapter();
                li7.s1(zd8Var.c2).X1(Long.valueOf(zd8Var.b1));
                TLRPC.Chat M0 = li7.s1(zd8Var.c2).M0(Long.valueOf(-zd8Var.b1));
                adapter2.getClass();
                adapter2.m0 = M0;
                zd8Var.D2.getAdapter().U(charSequence, zd8Var.B1.getCursorPosition(), null, false, false);
            }
        }
        zd8Var.invalidate();
    }

    @Override
    public final void V0() {
        r rVar = this.a.j2;
        if (rVar != null) {
            rVar.y();
        }
    }

    @Override
    public final boolean W0() {
        TLRPC.User X1;
        zd8 zd8Var = this.a;
        if (zd8Var.b1 >= 0 && (X1 = li7.s1(zd8Var.c2).X1(Long.valueOf(zd8Var.b1))) != null && !rjc.D(X1) && !X1.bot) {
            return true;
        }
        return false;
    }

    @Override
    public final void Z0() {
        this.a.B0();
    }

    @Override
    public final boolean a0() {
        return true;
    }

    @Override
    public final void c1() {
        this.a.requestLayout();
    }

    @Override
    public final void c2() {
        this.a.D0();
    }

    @Override
    public final boolean e() {
        return false;
    }

    @Override
    public final boolean h1() {
        return false;
    }

    @Override
    public final int i() {
        return 0;
    }

    @Override
    public final TLRPC.Peer j() {
        rf6 rf6Var;
        boolean z;
        ukb ukbVar = this.a.j0;
        if (ukbVar != null && (rf6Var = ukbVar.B0) != null) {
            TLRPC.GroupCall groupCall = rf6Var.s;
            if (groupCall == null) {
                z = false;
            } else {
                z = !groupCall.messages_enabled;
            }
            if (!z) {
                return rf6Var.l();
            }
            return null;
        }
        return null;
    }

    @Override
    public final void v(CharSequence charSequence, boolean z, int i, int i2, long j) {
        boolean z2;
        zd8 zd8Var = this.a;
        if (zd8Var.g2) {
            am.g3(new gu(this, j, (byte) 23), 200L);
            return;
        }
        if (j <= 0) {
            z2 = true;
        } else {
            z2 = false;
        }
        zd8Var.U(z2);
    }

    @Override
    public final TLRPC.TL_channels_sendAsPeers w() {
        rf6 rf6Var;
        boolean z;
        zd8 zd8Var = this.a;
        if (zd8Var.o1.f) {
            ukb ukbVar = zd8Var.j0;
            if (ukbVar != null && (rf6Var = ukbVar.B0) != null) {
                TLRPC.GroupCall groupCall = rf6Var.s;
                if (groupCall == null) {
                    z = false;
                } else {
                    z = !groupCall.messages_enabled;
                }
                if (z) {
                    return null;
                }
            }
            return zd8Var.n3;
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
    public final void B(boolean z) {
    }

    @Override
    public final void C() {
    }

    @Override
    public final void D0(int i) {
    }

    @Override
    public final void E1() {
    }

    @Override
    public final void K() {
    }

    @Override
    public final void O1(int i) {
    }

    @Override
    public final void Q1(boolean z) {
    }

    @Override
    public final void X1() {
    }

    @Override
    public final void Z1() {
    }

    @Override
    public final void a1() {
    }

    @Override
    public final void c() {
    }

    @Override
    public final void d() {
    }

    @Override
    public final void g1(CharSequence charSequence) {
    }

    @Override
    public final void h0() {
    }

    @Override
    public final void l() {
    }

    @Override
    public final void l1() {
    }

    @Override
    public final void m(float f) {
    }

    @Override
    public final void o(boolean z) {
    }

    @Override
    public final void o0() {
    }

    @Override
    public final void p() {
    }

    @Override
    public final void s() {
    }

    @Override
    public final void t1() {
    }

    @Override
    public final void y0() {
    }

    @Override
    public final void e1(View view, CharSequence charSequence, boolean z) {
    }
}
