package defpackage;

import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.FragmentContextView;
public final class tq4 implements Runnable {
    public final FragmentContextView a;

    public tq4(FragmentContextView fragmentContextView) {
        this.a = fragmentContextView;
    }

    @Override
    public final void run() {
        String k0;
        FragmentContextView fragmentContextView = this.a;
        e eVar = fragmentContextView.h;
        if (fragmentContextView.g0 != null && (eVar instanceof cv1)) {
            ed2 groupCall = fragmentContextView.n.getGroupCall();
            if (groupCall != null && groupCall.k()) {
                int currentTime = groupCall.b.schedule_date - eVar.getConnectionsManager().getCurrentTime();
                if (currentTime >= 86400) {
                    k0 = xd6.G(Math.round(currentTime / 86400.0f), "Days", new Object[0]);
                } else {
                    k0 = hl.k0(currentTime);
                }
                hn hnVar = fragmentContextView.j0;
                if (!fragmentContextView.i0) {
                    k0 = xd6.M0(2131743084, null);
                }
                hnVar.t(k0, true, true);
                hl.e3(fragmentContextView.m0, 1000L);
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
