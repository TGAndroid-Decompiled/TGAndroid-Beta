package defpackage;

import android.view.View;
import java.util.ArrayList;
import org.telegram.tgnet.tl.TL_stories;
import org.telegram.ui.PopupNotificationActivity;
public final class or8 implements yz1 {
    public final PopupNotificationActivity a;

    public or8(PopupNotificationActivity popupNotificationActivity) {
        this.a = popupNotificationActivity;
    }

    @Override
    public final pv1 D() {
        return null;
    }

    @Override
    public final boolean I0() {
        return false;
    }

    @Override
    public final void K0() {
        PopupNotificationActivity popupNotificationActivity = this.a;
        xa7 xa7Var = popupNotificationActivity.U;
        if (xa7Var != null) {
            gj7.w1(xa7Var.K1).W4(0, popupNotificationActivity.O, xa7.E0(popupNotificationActivity.U.k), 0L, null);
        }
    }

    @Override
    public final boolean M() {
        return true;
    }

    @Override
    public final boolean d() {
        return false;
    }

    @Override
    public final int f() {
        return 0;
    }

    @Override
    public final cic g() {
        return null;
    }

    @Override
    public final int g0() {
        return 0;
    }

    @Override
    public final TL_stories.StoryItem j0() {
        return null;
    }

    @Override
    public final boolean l0(long j) {
        return false;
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
        gj7.w1(popupNotificationActivity.U.K1).w3(xa7.E0(popupNotificationActivity.U.k), popupNotificationActivity.U.j1(), Math.max(0, popupNotificationActivity.U.j1()), popupNotificationActivity.U.k.date, true, 0L, 0, true, 0);
        popupNotificationActivity.U = null;
        popupNotificationActivity.f();
    }

    @Override
    public final boolean o0() {
        return false;
    }

    @Override
    public final o6d q() {
        return null;
    }

    @Override
    public final boolean u0() {
        return false;
    }

    @Override
    public final void A0() {
    }

    @Override
    public final void B() {
    }

    @Override
    public final void B0() {
    }

    @Override
    public final void G() {
    }

    @Override
    public final void J0() {
    }

    @Override
    public final void N0() {
    }

    @Override
    public final void Q0() {
    }

    @Override
    public final void S() {
    }

    @Override
    public final void U() {
    }

    @Override
    public final void V() {
    }

    @Override
    public final void a() {
    }

    @Override
    public final void b() {
    }

    @Override
    public final void h() {
    }

    @Override
    public final void l() {
    }

    @Override
    public final void l1() {
    }

    @Override
    public final void m() {
    }

    @Override
    public final void q0() {
    }

    @Override
    public final void r1() {
    }

    @Override
    public final void u1() {
    }

    @Override
    public final void x() {
    }

    @Override
    public final void z0() {
    }

    @Override
    public final void F0(CharSequence charSequence) {
    }

    @Override
    public final void O0(int i) {
    }

    @Override
    public final void R0(boolean z) {
    }

    @Override
    public final void a0(int i) {
    }

    @Override
    public final void i(float f) {
    }

    @Override
    public final void k(boolean z) {
    }

    @Override
    public final void y(boolean z) {
    }

    @Override
    public final void v(float f, int i) {
    }

    @Override
    public final void D0(View view, CharSequence charSequence, boolean z) {
    }

    @Override
    public final void p0(CharSequence charSequence, boolean z, boolean z2) {
    }

    @Override
    public final void h1(int i, int i2, int i3, long j, long j2, boolean z) {
    }
}
