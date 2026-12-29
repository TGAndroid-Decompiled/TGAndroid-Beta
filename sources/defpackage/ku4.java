package defpackage;

import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.FragmentContextView;
public final class ku4 implements Runnable {
    public final byte a;
    public final FragmentContextView b;

    public ku4(FragmentContextView fragmentContextView, byte b) {
        this.a = b;
        this.b = fragmentContextView;
    }

    @Override
    public final void run() {
        String k0;
        byte b = this.a;
        FragmentContextView fragmentContextView = this.b;
        switch (b) {
            case 0:
                e eVar = fragmentContextView.h;
                if (fragmentContextView.j0 != null && (eVar instanceof yv1)) {
                    oe2 groupCall = fragmentContextView.n.getGroupCall();
                    if (groupCall != null && groupCall.k()) {
                        int currentTime = groupCall.b.schedule_date - eVar.getConnectionsManager().getCurrentTime();
                        if (currentTime >= 86400) {
                            k0 = fj6.G(Math.round(currentTime / 86400.0f), "Days", new Object[0]);
                        } else {
                            k0 = nm.k0(currentTime);
                        }
                        uo uoVar = fragmentContextView.m0;
                        if (!fragmentContextView.l0) {
                            k0 = fj6.M0(2131742850, null);
                        }
                        uoVar.t(k0, true, true);
                        nm.i3(fragmentContextView.p0, 1000L);
                        fragmentContextView.r.invalidate();
                        return;
                    }
                    fragmentContextView.k0 = false;
                    fragmentContextView.o0 = false;
                    return;
                }
                fragmentContextView.o0 = false;
                return;
            default:
                float[] fArr = FragmentContextView.Z0;
                fragmentContextView.f();
                nm.i3(fragmentContextView.w0, 1000L);
                return;
        }
    }
}
