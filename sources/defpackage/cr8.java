package defpackage;

import android.view.View;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stories;
import org.telegram.ui.PopupNotificationActivity;
public final class cr8 implements i02 {
    public final PopupNotificationActivity a;

    public cr8(PopupNotificationActivity popupNotificationActivity) {
        this.a = popupNotificationActivity;
    }

    @Override
    public final int E0() {
        return 0;
    }

    @Override
    public final TL_stories.StoryItem F0() {
        return null;
    }

    @Override
    public final zv1 I() {
        return null;
    }

    @Override
    public final boolean L0(long j) {
        return false;
    }

    @Override
    public final boolean Q0() {
        return false;
    }

    @Override
    public final boolean V0() {
        return false;
    }

    @Override
    public final boolean a0() {
        return true;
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
        return null;
    }

    @Override
    public final void s1() {
        PopupNotificationActivity popupNotificationActivity = this.a;
        pa7 pa7Var = popupNotificationActivity.R;
        if (pa7Var != null) {
            xi7.s1(pa7Var.K1).Q4(0, popupNotificationActivity.L, pa7.B0(popupNotificationActivity.R.k), 0L, null);
        }
    }

    @Override
    public final void v(CharSequence charSequence, boolean z, int i, int i2, long j) {
        PopupNotificationActivity popupNotificationActivity = this.a;
        ArrayList arrayList = popupNotificationActivity.b0;
        if (popupNotificationActivity.R == null) {
            return;
        }
        int i3 = popupNotificationActivity.T;
        if (i3 >= 0 && i3 < arrayList.size()) {
            arrayList.remove(popupNotificationActivity.T);
        }
        xi7.s1(popupNotificationActivity.R.K1).r3(pa7.B0(popupNotificationActivity.R.k), popupNotificationActivity.R.f1(), Math.max(0, popupNotificationActivity.R.f1()), popupNotificationActivity.R.k.date, true, 0L, 0, true, 0);
        popupNotificationActivity.R = null;
        popupNotificationActivity.f();
    }

    @Override
    public final TLRPC.TL_channels_sendAsPeers w() {
        return null;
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
    public final void I1() {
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
    public final void U0() {
    }

    @Override
    public final void Y0() {
    }

    @Override
    public final void Y1() {
    }

    @Override
    public final void Z0() {
    }

    @Override
    public final void a2() {
    }

    @Override
    public final void b1() {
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
    public final void x0() {
    }

    @Override
    public final void x(float f, int i) {
    }

    @Override
    public final void T0(CharSequence charSequence, boolean z, boolean z2) {
    }

    @Override
    public final void d1(View view, CharSequence charSequence, boolean z) {
    }

    @Override
    public final void Q1(int i, int i2, int i3, long j, long j2, boolean z) {
    }
}
