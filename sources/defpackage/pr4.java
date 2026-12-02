package defpackage;

import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.FragmentContextView;
public final class pr4 implements Runnable {
    public final FragmentContextView a;

    public pr4(FragmentContextView fragmentContextView) {
        this.a = fragmentContextView;
    }

    @Override
    public final void run() {
        String k0;
        FragmentContextView fragmentContextView = this.a;
        e eVar = fragmentContextView.h;
        if (fragmentContextView.g0 != null && (eVar instanceof ov1)) {
            yd2 groupCall = fragmentContextView.n.getGroupCall();
            if (groupCall != null && groupCall.k()) {
                int currentTime = groupCall.b.schedule_date - eVar.getConnectionsManager().getCurrentTime();
                if (currentTime >= 86400) {
                    k0 = ue6.G(Math.round(currentTime / 86400.0f), "Days", new Object[0]);
                } else {
                    k0 = gl.k0(currentTime);
                }
                gn gnVar = fragmentContextView.j0;
                if (!fragmentContextView.i0) {
                    k0 = ue6.M0(2131743079, null);
                }
                gnVar.t(k0, true, true);
                gl.e3(fragmentContextView.m0, 1000L);
                fragmentContextView.r.invalidate();
                return;
            }
            fragmentContextView.h0 = false;
            fragmentContextView.l0 = false;
            return;
        }
        fragmentContextView.l0 = false;
    }
}
