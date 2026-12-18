package defpackage;

import android.view.View;
import java.util.ArrayList;
import org.telegram.messenger.camera.CameraView;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_phone;
import org.telegram.tgnet.tl.TL_stories;
import org.telegram.ui.Components.s;
public final class sk8 implements c12 {
    public final xl8 a;

    public sk8(xl8 xl8Var) {
        this.a = xl8Var;
    }

    @Override
    public final boolean A0() {
        s sVar = this.a.n2;
        if (sVar != null && sVar.y()) {
            return true;
        }
        return false;
    }

    @Override
    public final void B1() {
        this.a.D0();
    }

    @Override
    public final void C0(CharSequence charSequence, boolean z, boolean z2) {
        xl8 xl8Var = this.a;
        if (xl8Var.H2 == null) {
            tk8 tk8Var = new tk8(xl8Var, xl8Var.getContext(), xl8Var.f1, xl8Var.n0.f, xl8Var.f0);
            xl8Var.H2 = tk8Var;
            tk8Var.p(new uk8(xl8Var));
            xl8Var.addView(xl8Var.H2, zdf.e(-1, -1, 83));
        }
        if (xl8Var.H2.getAdapter() != null) {
            xl8Var.H2.setDialogId(xl8Var.f1);
            boolean z3 = xl8Var.s1.f;
            tk8 tk8Var2 = xl8Var.H2;
            if (z3) {
                pd7 adapter = tk8Var2.getAdapter();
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
                pd7 adapter2 = tk8Var2.getAdapter();
                ep7.s1(xl8Var.g2).X1(Long.valueOf(xl8Var.f1));
                TLRPC.Chat M0 = ep7.s1(xl8Var.g2).M0(Long.valueOf(-xl8Var.f1));
                adapter2.getClass();
                adapter2.p0 = M0;
                xl8Var.H2.getAdapter().U(charSequence, xl8Var.F1.getCursorPosition(), null, false, false);
            }
        }
        xl8Var.invalidate();
    }

    @Override
    public final void E0() {
        s sVar = this.a.n2;
        if (sVar != null) {
            sVar.W();
        }
    }

    @Override
    public final ow1 F() {
        return null;
    }

    @Override
    public final boolean F0() {
        TLRPC.User X1;
        xl8 xl8Var = this.a;
        if (xl8Var.f1 >= 0 && (X1 = ep7.s1(xl8Var.g2).X1(Long.valueOf(xl8Var.f1))) != null && !muc.D(X1) && !X1.bot) {
            return true;
        }
        return false;
    }

    @Override
    public final void G0() {
        this.a.B0();
    }

    @Override
    public final void K0() {
        this.a.requestLayout();
    }

    @Override
    public final boolean N() {
        return true;
    }

    @Override
    public final boolean X0() {
        return false;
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
    public final TLRPC.Peer f() {
        wl6 wl6Var;
        boolean z;
        kub kubVar = this.a.n0;
        if (kubVar != null && (wl6Var = kubVar.E0) != null) {
            TLRPC.GroupCall groupCall = wl6Var.s;
            if (groupCall == null) {
                z = false;
            } else {
                z = !groupCall.messages_enabled;
            }
            if (!z) {
                return wl6Var.l();
            }
            return null;
        }
        return null;
    }

    @Override
    public final void n1() {
        String str;
        int i;
        xl8 xl8Var = this.a;
        if (xl8Var.i1) {
            xl8Var.S0();
            return;
        }
        if (xl8Var.A2 == null) {
            qr5 qr5Var = new qr5(9, xl8Var.f0, xl8Var.getContext(), false);
            xl8Var.A2 = qr5Var;
            qr5Var.setVisibility(8);
            xl8Var.addView(xl8Var.A2, zdf.d(-2, -2.0f, 51, 10.0f, 0.0f, 10.0f, 0.0f));
        }
        int i2 = (xl8Var.f1 > 0L ? 1 : (xl8Var.f1 == 0L ? 0 : -1));
        int i3 = xl8Var.g2;
        if (i2 >= 0) {
            str = muc.k(ep7.s1(i3).X1(Long.valueOf(xl8Var.f1)), true);
        } else {
            TLRPC.Chat M0 = ep7.s1(i3).M0(Long.valueOf(-xl8Var.f1));
            if (M0 != null) {
                str = M0.title;
            } else {
                str = "";
            }
        }
        qr5 qr5Var2 = xl8Var.A2;
        if (xl8Var.F1.g1) {
            i = 2131743116;
        } else {
            i = 2131743039;
        }
        qr5Var2.setText(cm.V2(on6.a0(null, null, i, str)));
        xl8Var.A2.c(xl8Var.F1.getAudioVideoButtonContainer());
    }

    @Override
    public final void o(CharSequence charSequence, boolean z, int i, int i2, long j) {
        boolean z2;
        xl8 xl8Var = this.a;
        if (xl8Var.k2) {
            cm.g3(new ju(this, j, (byte) 25), 200L);
            return;
        }
        if (j <= 0) {
            z2 = true;
        } else {
            z2 = false;
        }
        xl8Var.U(z2);
    }

    @Override
    public final TLRPC.TL_channels_sendAsPeers q() {
        wl6 wl6Var;
        boolean z;
        xl8 xl8Var = this.a;
        if (xl8Var.s1.f) {
            kub kubVar = xl8Var.n0;
            if (kubVar != null && (wl6Var = kubVar.E0) != null) {
                TLRPC.GroupCall groupCall = wl6Var.s;
                if (groupCall == null) {
                    z = false;
                } else {
                    z = !groupCall.messages_enabled;
                }
                if (z) {
                    return null;
                }
            }
            return xl8Var.r3;
        }
        return null;
    }

    @Override
    public final void s(float f, int i) {
        s sVar = this.a.n2;
        if (sVar != null) {
            sVar.n(f, i);
        }
    }

    @Override
    public final int w0() {
        return this.a.getHeight();
    }

    @Override
    public final void w1(int i, int i2, int i3, long j, long j2, boolean z) {
        xl8 xl8Var = this.a;
        boolean z2 = false;
        if (xl8Var.n2 == null && CameraView.isCameraAllowed()) {
            xl8Var.n2 = new s(xl8Var.getContext(), new al8(xl8Var), xl8Var.f0, false);
            xl8Var.addView(xl8Var.n2, Math.min(xl8Var.indexOfChild(xl8Var.F1.getRecordCircle()), xl8Var.indexOfChild(xl8Var.F1.G2)), zdf.e(-1, -1, 51));
        }
        s sVar = xl8Var.n2;
        if (sVar != null) {
            if (i == 0) {
                sVar.L();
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
                sVar.H(i, i2, i3, j, j2, z);
            }
        }
    }

    @Override
    public final TL_stories.StoryItem x0() {
        return this.a.s1.a;
    }

    @Override
    public final boolean z0(long j) {
        xl8 xl8Var = this.a;
        wl8 wl8Var = xl8Var.s1;
        TL_stories.StoryItem storyItem = wl8Var.a;
        if (storyItem != null && (storyItem.media instanceof TLRPC.TL_messageMediaVideoStream)) {
            TL_phone.saveDefaultSendAs savedefaultsendas = new TL_phone.saveDefaultSendAs();
            savedefaultsendas.call = ((TLRPC.TL_messageMediaVideoStream) wl8Var.a.media).call;
            savedefaultsendas.send_as = ep7.s1(xl8Var.g2).j1(j);
            ConnectionsManager.getInstance(xl8Var.g2).sendRequest(savedefaultsendas, null);
            wl6 wl6Var = xl8Var.n0.E0;
            if (wl6Var != null) {
                TLRPC.Peer y1 = ep7.s1(xl8Var.g2).y1(j);
                TLRPC.GroupCall groupCall = wl6Var.s;
                if (groupCall != null) {
                    groupCall.flags = TLObject.setFlag(groupCall.flags, 2097152, true);
                    wl6Var.s.default_send_as = y1;
                }
            }
            xl8Var.b0(true);
            xl8Var.F1.I2(true);
            xl8Var.F1.P(true);
            xl8Var.W0(false);
        }
        return true;
    }

    @Override
    public final void A1() {
    }

    @Override
    public final void C() {
    }

    @Override
    public final void J0() {
    }

    @Override
    public final void M() {
    }

    @Override
    public final void O() {
    }

    @Override
    public final void Z0() {
    }

    @Override
    public final void a() {
    }

    @Override
    public final void b0() {
    }

    @Override
    public final void c() {
    }

    @Override
    public final void c1() {
    }

    @Override
    public final void d1() {
    }

    @Override
    public final void g() {
    }

    @Override
    public final void i0() {
    }

    @Override
    public final void l() {
    }

    @Override
    public final void n() {
    }

    @Override
    public final void w() {
    }

    @Override
    public final void x1() {
    }

    @Override
    public final void V0(CharSequence charSequence) {
    }

    @Override
    public final void h(float f) {
    }

    @Override
    public final void j(boolean z) {
    }

    @Override
    public final void m1(int i) {
    }

    @Override
    public final void o1(boolean z) {
    }

    @Override
    public final void s0(int i) {
    }

    @Override
    public final void x(boolean z) {
    }

    @Override
    public final void N0(View view, CharSequence charSequence, boolean z) {
    }
}
