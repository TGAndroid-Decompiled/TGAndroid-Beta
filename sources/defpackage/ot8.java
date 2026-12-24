package defpackage;

import android.view.View;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stories;
import org.telegram.ui.PopupNotificationActivity;
public final class ot8 implements xz1 {
    public final PopupNotificationActivity a;

    public ot8(PopupNotificationActivity popupNotificationActivity) {
        this.a = popupNotificationActivity;
    }

    @Override
    public final boolean C0() {
        return false;
    }

    @Override
    public final boolean F0() {
        return false;
    }

    @Override
    public final ov1 I() {
        return null;
    }

    @Override
    public final boolean M() {
        return true;
    }

    @Override
    public final boolean W0() {
        return false;
    }

    @Override
    public final boolean f() {
        return false;
    }

    @Override
    public final int g() {
        return 0;
    }

    @Override
    public final TLRPC.Peer h() {
        return null;
    }

    @Override
    public final void h1() {
        PopupNotificationActivity popupNotificationActivity = this.a;
        fc7 fc7Var = popupNotificationActivity.R;
        if (fc7Var != null) {
            pk7.u1(fc7Var.K1).S4(0, popupNotificationActivity.L, fc7.E0(popupNotificationActivity.R.k), 0L, null);
        }
    }

    @Override
    public final int m0() {
        return 0;
    }

    @Override
    public final TL_stories.StoryItem o0() {
        return null;
    }

    @Override
    public final void u(CharSequence charSequence, boolean z, int i, int i2, long j) {
        PopupNotificationActivity popupNotificationActivity = this.a;
        ArrayList arrayList = popupNotificationActivity.b0;
        if (popupNotificationActivity.R == null) {
            return;
        }
        int i3 = popupNotificationActivity.T;
        if (i3 >= 0 && i3 < arrayList.size()) {
            arrayList.remove(popupNotificationActivity.T);
        }
        pk7.u1(popupNotificationActivity.R.K1).t3(fc7.E0(popupNotificationActivity.R.k), popupNotificationActivity.R.i1(), Math.max(0, popupNotificationActivity.R.i1()), popupNotificationActivity.R.k.date, true, 0L, 0, true, 0);
        popupNotificationActivity.R = null;
        popupNotificationActivity.f();
    }

    @Override
    public final boolean u0(long j) {
        return false;
    }

    @Override
    public final TLRPC.TL_channels_sendAsPeers v() {
        return null;
    }

    @Override
    public final void E0() {
    }

    @Override
    public final void F() {
    }

    @Override
    public final void H1() {
    }

    @Override
    public final void I0() {
    }

    @Override
    public final void J() {
    }

    @Override
    public final void K0() {
    }

    @Override
    public final void M0() {
    }

    @Override
    public final void Q() {
    }

    @Override
    public final void R() {
    }

    @Override
    public final void T() {
    }

    @Override
    public final void c() {
    }

    @Override
    public final void d() {
    }

    @Override
    public final void d1() {
    }

    @Override
    public final void k1() {
    }

    @Override
    public final void l() {
    }

    @Override
    public final void m1() {
    }

    @Override
    public final void p() {
    }

    @Override
    public final void s() {
    }

    @Override
    public final void w1() {
    }

    @Override
    public final void y() {
    }

    @Override
    public final void z1() {
    }

    @Override
    public final void A(boolean z) {
    }

    @Override
    public final void O0(CharSequence charSequence) {
    }

    @Override
    public final void j0(int i) {
    }

    @Override
    public final void l1(int i) {
    }

    @Override
    public final void m(float f) {
    }

    @Override
    public final void n(boolean z) {
    }

    @Override
    public final void n1(boolean z) {
    }

    @Override
    public final void x(float f, int i) {
    }

    @Override
    public final void D0(CharSequence charSequence, boolean z, boolean z2) {
    }

    @Override
    public final void N0(View view, CharSequence charSequence, boolean z) {
    }

    @Override
    public final void u1(int i, int i2, int i3, long j, long j2, boolean z) {
    }
}
