package defpackage;

import android.view.View;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stories;
import org.telegram.ui.PopupNotificationActivity;
public final class sr8 implements e02 {
    public final PopupNotificationActivity a;

    public sr8(PopupNotificationActivity popupNotificationActivity) {
        this.a = popupNotificationActivity;
    }

    @Override
    public final vv1 A() {
        return null;
    }

    @Override
    public final boolean E0() {
        return false;
    }

    @Override
    public final boolean I() {
        return true;
    }

    @Override
    public final boolean U0() {
        return false;
    }

    @Override
    public final void Y0() {
        PopupNotificationActivity popupNotificationActivity = this.a;
        xa7 xa7Var = popupNotificationActivity.R;
        if (xa7Var != null) {
            ij7.s1(xa7Var.K1).Q4(0, popupNotificationActivity.L, xa7.B0(popupNotificationActivity.R.k), 0L, null);
        }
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
        return null;
    }

    @Override
    public final void p(CharSequence charSequence, boolean z, int i, int i2, long j) {
        PopupNotificationActivity popupNotificationActivity = this.a;
        ArrayList arrayList = popupNotificationActivity.b0;
        if (popupNotificationActivity.R == null) {
            return;
        }
        int i3 = popupNotificationActivity.T;
        if (i3 >= 0 && i3 < arrayList.size()) {
            arrayList.remove(popupNotificationActivity.T);
        }
        ij7.s1(popupNotificationActivity.R.K1).r3(xa7.B0(popupNotificationActivity.R.k), popupNotificationActivity.R.f1(), Math.max(0, popupNotificationActivity.R.f1()), popupNotificationActivity.R.k.date, true, 0L, 0, true, 0);
        popupNotificationActivity.R = null;
        popupNotificationActivity.f();
    }

    @Override
    public final int p0() {
        return 0;
    }

    @Override
    public final TL_stories.StoryItem q0() {
        return null;
    }

    @Override
    public final TLRPC.TL_channels_sendAsPeers s() {
        return null;
    }

    @Override
    public final boolean s0(long j) {
        return false;
    }

    @Override
    public final boolean v0() {
        return false;
    }

    @Override
    public final void B0() {
    }

    @Override
    public final void C1() {
    }

    @Override
    public final void F() {
    }

    @Override
    public final void L() {
    }

    @Override
    public final void L0() {
    }

    @Override
    public final void O0() {
    }

    @Override
    public final void P0() {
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
    public final void m1() {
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
    public final void v(float f, int i) {
    }

    @Override
    public final void S0(View view, CharSequence charSequence, boolean z) {
    }

    @Override
    public final void w0(CharSequence charSequence, boolean z, boolean z2) {
    }

    @Override
    public final void r1(int i, int i2, int i3, long j, long j2, boolean z) {
    }
}
