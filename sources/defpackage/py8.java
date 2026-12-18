package defpackage;

import android.view.View;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stories;
import org.telegram.ui.PopupNotificationActivity;
public final class py8 implements c12 {
    public final PopupNotificationActivity a;

    public py8(PopupNotificationActivity popupNotificationActivity) {
        this.a = popupNotificationActivity;
    }

    @Override
    public final boolean A0() {
        return false;
    }

    @Override
    public final ow1 F() {
        return null;
    }

    @Override
    public final boolean F0() {
        return false;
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
    public final void c1() {
        PopupNotificationActivity popupNotificationActivity = this.a;
        ug7 ug7Var = popupNotificationActivity.U;
        if (ug7Var != null) {
            ep7.s1(ug7Var.K1).Q4(0, popupNotificationActivity.O, ug7.B0(popupNotificationActivity.U.k), 0L, null);
        }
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
        return null;
    }

    @Override
    public final void o(CharSequence charSequence, boolean z, int i, int i2, long j) {
        PopupNotificationActivity popupNotificationActivity = this.a;
        ArrayList arrayList = popupNotificationActivity.e0;
        if (popupNotificationActivity.U == null) {
            return;
        }
        int i3 = popupNotificationActivity.W;
        if (i3 >= 0 && i3 < arrayList.size()) {
            arrayList.remove(popupNotificationActivity.W);
        }
        ep7.s1(popupNotificationActivity.U.K1).r3(ug7.B0(popupNotificationActivity.U.k), popupNotificationActivity.U.f1(), Math.max(0, popupNotificationActivity.U.f1()), popupNotificationActivity.U.k.date, true, 0L, 0, true, 0);
        popupNotificationActivity.U = null;
        popupNotificationActivity.f();
    }

    @Override
    public final TLRPC.TL_channels_sendAsPeers q() {
        return null;
    }

    @Override
    public final int w0() {
        return 0;
    }

    @Override
    public final TL_stories.StoryItem x0() {
        return null;
    }

    @Override
    public final boolean z0(long j) {
        return false;
    }

    @Override
    public final void A1() {
    }

    @Override
    public final void B1() {
    }

    @Override
    public final void C() {
    }

    @Override
    public final void E0() {
    }

    @Override
    public final void G0() {
    }

    @Override
    public final void J0() {
    }

    @Override
    public final void K0() {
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
    public final void n1() {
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
    public final void s(float f, int i) {
    }

    @Override
    public final void C0(CharSequence charSequence, boolean z, boolean z2) {
    }

    @Override
    public final void N0(View view, CharSequence charSequence, boolean z) {
    }

    @Override
    public final void w1(int i, int i2, int i3, long j, long j2, boolean z) {
    }
}
