package defpackage;

import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.FragmentContextView;
public final class oy4 implements Runnable {
    public final FragmentContextView a;

    public oy4(FragmentContextView fragmentContextView) {
        this.a = fragmentContextView;
    }

    @Override
    public final void run() {
        String k0;
        FragmentContextView fragmentContextView = this.a;
        e eVar = fragmentContextView.h;
        if (fragmentContextView.j0 != null && (eVar instanceof yx1)) {
            fh2 groupCall = fragmentContextView.n.getGroupCall();
            if (groupCall != null && groupCall.k()) {
                int currentTime = groupCall.b.schedule_date - eVar.getConnectionsManager().getCurrentTime();
                if (currentTime >= 86400) {
                    k0 = xo6.G(Math.round(currentTime / 86400.0f), "Days", new Object[0]);
                } else {
                    k0 = cn.k0(currentTime);
                }
                jp jpVar = fragmentContextView.m0;
                if (!fragmentContextView.l0) {
                    k0 = xo6.M0(2131742882, null);
                }
                jpVar.t(k0, true, true);
                cn.h3(fragmentContextView.p0, 1000L);
                fragmentContextView.r.invalidate();
                return;
            }
            fragmentContextView.k0 = false;
            fragmentContextView.o0 = false;
            return;
        }
        fragmentContextView.o0 = false;
    }
}
