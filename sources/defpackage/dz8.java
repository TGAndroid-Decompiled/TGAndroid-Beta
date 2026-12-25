package defpackage;

import android.view.View;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stories;
import org.telegram.ui.PopupNotificationActivity;
public final class dz8 implements y12 {
    public final PopupNotificationActivity a;

    public dz8(PopupNotificationActivity popupNotificationActivity) {
        this.a = popupNotificationActivity;
    }

    @Override
    public final boolean A0() {
        return false;
    }

    @Override
    public final boolean E0() {
        return false;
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
        return null;
    }

    @Override
    public final void h1() {
        PopupNotificationActivity popupNotificationActivity = this.a;
        qh7 qh7Var = popupNotificationActivity.U;
        if (qh7Var != null) {
            cq7.w1(qh7Var.K1).V4(0, popupNotificationActivity.O, qh7.E0(popupNotificationActivity.U.k), 0L, null);
        }
    }

    @Override
    public final void p(CharSequence charSequence, boolean z, int i, int i2, long j) {
        PopupNotificationActivity popupNotificationActivity = this.a;
        ArrayList arrayList = popupNotificationActivity.e0;
        if (popupNotificationActivity.U == null) {
            return;
        }
        int i3 = popupNotificationActivity.W;
        if (i3 >= 0 && i3 < arrayList.size()) {
            arrayList.remove(popupNotificationActivity.W);
        }
        cq7.w1(popupNotificationActivity.U.K1).w3(qh7.E0(popupNotificationActivity.U.k), popupNotificationActivity.U.i1(), Math.max(0, popupNotificationActivity.U.i1()), popupNotificationActivity.U.k.date, true, 0L, 0, true, 0);
        popupNotificationActivity.U = null;
        popupNotificationActivity.f();
    }

    @Override
    public final TLRPC.TL_channels_sendAsPeers r() {
        return null;
    }

    @Override
    public final int v0() {
        return 0;
    }

    @Override
    public final TL_stories.StoryItem x0() {
        return null;
    }

    @Override
    public final boolean y0(long j) {
        return false;
    }

    @Override
    public final void A1() {
    }

    @Override
    public final void C() {
    }

    @Override
    public final void D0() {
    }

    @Override
    public final void G0() {
    }

    @Override
    public final void I0() {
    }

    @Override
    public final void J0() {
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
    public final void j0() {
    }

    @Override
    public final void k1() {
    }

    @Override
    public final void m() {
    }

    @Override
    public final void m1() {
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
    public final void t(float f, int i) {
    }

    @Override
    public final void C0(CharSequence charSequence, boolean z, boolean z2) {
    }

    @Override
    public final void M0(View view, CharSequence charSequence, boolean z) {
    }

    @Override
    public final void v1(int i, int i2, int i3, long j, long j2, boolean z) {
    }
}
