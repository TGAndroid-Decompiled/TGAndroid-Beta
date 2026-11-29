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
        String j0;
        FragmentContextView fragmentContextView = this.a;
        e eVar = fragmentContextView.h;
        if (fragmentContextView.g0 != null && (eVar instanceof zv1)) {
            be2 groupCall = fragmentContextView.n.getGroupCall();
            if (groupCall != null && groupCall.k()) {
                int currentTime = groupCall.b.schedule_date - eVar.getConnectionsManager().getCurrentTime();
                if (currentTime >= 86400) {
                    j0 = nd6.G(Math.round(currentTime / 86400.0f), "Days", new Object[0]);
                } else {
                    j0 = hm.j0(currentTime);
                }
                io ioVar = fragmentContextView.j0;
                if (!fragmentContextView.i0) {
                    j0 = nd6.M0(2131743060, null);
                }
                ioVar.t(j0, true, true);
                hm.d3(fragmentContextView.m0, 1000L);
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
