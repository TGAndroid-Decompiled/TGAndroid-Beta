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
public final class q78 implements xz1 {
    public final x88 a;

    public q78(x88 x88Var) {
        this.a = x88Var;
    }

    @Override
    public final void D1() {
        String str;
        int i;
        x88 x88Var = this.a;
        if (x88Var.u1) {
            x88Var.Y0();
            return;
        }
        if (x88Var.M2 == null) {
            fi5 fi5Var = new fi5(9, x88Var.r0, x88Var.getContext(), false);
            x88Var.M2 = fi5Var;
            fi5Var.setVisibility(8);
            x88Var.addView(x88Var.M2, dve.d(-2, -2.0f, 51, 10.0f, 0.0f, 10.0f, 0.0f));
        }
        int i2 = (x88Var.r1 > 0L ? 1 : (x88Var.r1 == 0L ? 0 : -1));
        int i3 = x88Var.s2;
        if (i2 >= 0) {
            str = nec.k(ye7.t1(i3).Y1(Long.valueOf(x88Var.r1)), true);
        } else {
            TLRPC.Chat N0 = ye7.t1(i3).N0(Long.valueOf(-x88Var.r1));
            if (N0 != null) {
                str = N0.title;
            } else {
                str = "";
            }
        }
        fi5 fi5Var2 = x88Var.M2;
        if (x88Var.R1.d1) {
            i = 2131743217;
        } else {
            i = 2131743140;
        }
        fi5Var2.setText(hm.S2(nd6.a0(null, null, i, str)));
        x88Var.M2.c(x88Var.R1.getAudioVideoButtonContainer());
    }

    @Override
    public final TL_stories.StoryItem E0() {
        return this.a.E1.a;
    }

    @Override
    public final boolean F0(long j) {
        x88 x88Var = this.a;
        w88 w88Var = x88Var.E1;
        TL_stories.StoryItem storyItem = w88Var.a;
        if (storyItem != null && (storyItem.media instanceof TLRPC.TL_messageMediaVideoStream)) {
            TL_phone.saveDefaultSendAs savedefaultsendas = new TL_phone.saveDefaultSendAs();
            savedefaultsendas.call = ((TLRPC.TL_messageMediaVideoStream) w88Var.a.media).call;
            savedefaultsendas.send_as = ye7.t1(x88Var.s2).k1(j);
            ConnectionsManager.getInstance(x88Var.s2).sendRequest(savedefaultsendas, null);
            wb6 wb6Var = x88Var.z0.B0;
            if (wb6Var != null) {
                TLRPC.Peer z1 = ye7.t1(x88Var.s2).z1(j);
                TLRPC.GroupCall groupCall = wb6Var.s;
                if (groupCall != null) {
                    groupCall.flags = TLObject.setFlag(groupCall.flags, 2097152, true);
                    wb6Var.s.default_send_as = z1;
                }
            }
            x88Var.h0(true);
            x88Var.R1.M2(true);
            x88Var.R1.P(true);
            x88Var.c1(false);
        }
        return true;
    }

    @Override
    public final boolean H0() {
        as9 as9Var;
        r rVar = this.a.z2;
        if (rVar != null && (as9Var = rVar.S) != null) {
            int i = as9Var.a;
            if (i == 4 || i == 5 || i == 6) {
                return true;
            }
            return false;
        }
        return false;
    }

    @Override
    public final void H1(int i, int i2, int i3, long j, long j2, boolean z) {
        x88 x88Var = this.a;
        boolean z2 = false;
        if (x88Var.z2 == null && CameraView.isCameraAllowed()) {
            x88Var.z2 = new r(x88Var.getContext(), new y78(x88Var), x88Var.r0, false);
            x88Var.addView(x88Var.z2, Math.min(x88Var.indexOfChild(x88Var.R1.getRecordCircle()), x88Var.indexOfChild(x88Var.R1.D2)), dve.e(-1, -1, 51));
        }
        r rVar = x88Var.z2;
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
    public final ov1 J() {
        return null;
    }

    @Override
    public final void L0(CharSequence charSequence, boolean z, boolean z2) {
        x88 x88Var = this.a;
        if (x88Var.T2 == null) {
            r78 r78Var = new r78(x88Var, x88Var.getContext(), x88Var.r1, x88Var.z0.f, x88Var.r0);
            x88Var.T2 = r78Var;
            r78Var.p(new s78(x88Var));
            x88Var.addView(x88Var.T2, dve.e(-1, -1, 83));
        }
        if (x88Var.T2.getAdapter() != null) {
            x88Var.T2.setDialogId(x88Var.r1);
            boolean z3 = x88Var.E1.f;
            r78 r78Var2 = x88Var.T2;
            if (z3) {
                p37 adapter = r78Var2.getAdapter();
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
                p37 adapter2 = r78Var2.getAdapter();
                ye7.t1(x88Var.s2).Y1(Long.valueOf(x88Var.r1));
                TLRPC.Chat N0 = ye7.t1(x88Var.s2).N0(Long.valueOf(-x88Var.r1));
                adapter2.getClass();
                adapter2.m0 = N0;
                x88Var.T2.getAdapter().U(charSequence, x88Var.R1.getCursorPosition(), null, false, false);
            }
        }
        x88Var.invalidate();
    }

    @Override
    public final void R0() {
        r rVar = this.a.z2;
        if (rVar != null) {
            rVar.y();
        }
    }

    @Override
    public final boolean S0() {
        TLRPC.User Y1;
        x88 x88Var = this.a;
        if (x88Var.r1 >= 0 && (Y1 = ye7.t1(x88Var.s2).Y1(Long.valueOf(x88Var.r1))) != null && !nec.D(Y1) && !Y1.bot) {
            return true;
        }
        return false;
    }

    @Override
    public final void S1() {
        this.a.J0();
    }

    @Override
    public final boolean V() {
        return true;
    }

    @Override
    public final void V0() {
        this.a.H0();
    }

    @Override
    public final void Y0() {
        this.a.requestLayout();
    }

    @Override
    public final boolean d1() {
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
        wb6 wb6Var;
        boolean z;
        lfb lfbVar = this.a.z0;
        if (lfbVar != null && (wb6Var = lfbVar.B0) != null) {
            TLRPC.GroupCall groupCall = wb6Var.s;
            if (groupCall == null) {
                z = false;
            } else {
                z = !groupCall.messages_enabled;
            }
            if (!z) {
                return wb6Var.l();
            }
            return null;
        }
        return null;
    }

    @Override
    public final void w(CharSequence charSequence, boolean z, int i, int i2, long j) {
        boolean z2;
        x88 x88Var = this.a;
        if (x88Var.w2) {
            hm.d3(new ju(this, j, (byte) 23), 200L);
            return;
        }
        if (j <= 0) {
            z2 = true;
        } else {
            z2 = false;
        }
        x88Var.a0(z2);
    }

    @Override
    public final TLRPC.TL_channels_sendAsPeers x() {
        wb6 wb6Var;
        boolean z;
        x88 x88Var = this.a;
        if (x88Var.E1.f) {
            lfb lfbVar = x88Var.z0;
            if (lfbVar != null && (wb6Var = lfbVar.B0) != null) {
                TLRPC.GroupCall groupCall = wb6Var.s;
                if (groupCall == null) {
                    z = false;
                } else {
                    z = !groupCall.messages_enabled;
                }
                if (z) {
                    return null;
                }
            }
            return x88Var.D3;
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
    public final int z0() {
        return this.a.getHeight();
    }

    @Override
    public final void B() {
    }

    @Override
    public final void B1() {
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
    public final void m0() {
    }

    @Override
    public final void n() {
    }

    @Override
    public final void o1() {
    }

    @Override
    public final void r() {
    }

    @Override
    public final void v() {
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
    public final void c1(CharSequence charSequence) {
    }

    @Override
    public final void o(float f) {
    }

    @Override
    public final void p(boolean z) {
    }

    @Override
    public final void v0(int i) {
    }

    @Override
    public final void a1(View view, CharSequence charSequence, boolean z) {
    }
}
