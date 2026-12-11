package defpackage;

import android.view.View;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stories;
import org.telegram.ui.PopupNotificationActivity;
public final class sq8 implements e02 {
    public final PopupNotificationActivity a;

    public sq8(PopupNotificationActivity popupNotificationActivity) {
        this.a = popupNotificationActivity;
    }

    @Override
    public final int E0() {
        return 0;
    }

    @Override
    public final wv1 I() {
        return null;
    }

    @Override
    public final TL_stories.StoryItem L0() {
        return null;
    }

    @Override
    public final boolean M0(long j) {
        return false;
    }

    @Override
    public final boolean R0() {
        return false;
    }

    @Override
    public final boolean W0() {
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
    public final boolean h1() {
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
    public final void t1() {
        PopupNotificationActivity popupNotificationActivity = this.a;
        ca7 ca7Var = popupNotificationActivity.R;
        if (ca7Var != null) {
            li7.s1(ca7Var.K1).Q4(0, popupNotificationActivity.L, ca7.B0(popupNotificationActivity.R.k), 0L, null);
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
        li7.s1(popupNotificationActivity.R.K1).r3(ca7.B0(popupNotificationActivity.R.k), popupNotificationActivity.R.f1(), Math.max(0, popupNotificationActivity.R.f1()), popupNotificationActivity.R.k.date, true, 0L, 0, true, 0);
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
    public final void P1() {
    }

    @Override
    public final void Q1(boolean z) {
    }

    @Override
    public final void V0() {
    }

    @Override
    public final void X1() {
    }

    @Override
    public final void Z0() {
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
    public final void c1() {
    }

    @Override
    public final void c2() {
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
    public final void y0() {
    }

    @Override
    public final void x(float f, int i) {
    }

    @Override
    public final void U0(CharSequence charSequence, boolean z, boolean z2) {
    }

    @Override
    public final void e1(View view, CharSequence charSequence, boolean z) {
    }

    @Override
    public final void S1(int i, int i2, int i3, long j, long j2, boolean z) {
    }
}
