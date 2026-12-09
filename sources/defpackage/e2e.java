package defpackage;

import android.net.ConnectivityManager;
import android.net.LinkProperties;
import android.net.Network;
public final class e2e extends ConnectivityManager.NetworkCallback {
    public final l2e a;

    public e2e(l2e l2eVar) {
        this.a = l2eVar;
    }

    @Override
    public final void onLinkPropertiesChanged(Network network, LinkProperties linkProperties) {
        this.a.a(network, linkProperties);
    }

    @Override
    public final void onLost(Network network) {
        l2e l2eVar = this.a;
        synchronized (l2eVar.h) {
            if (l2eVar.d != null && l2eVar.e != null) {
                l2e.j.b("the network is lost", new Object[0]);
                if (l2eVar.e.remove(network)) {
                    l2eVar.d.remove(network);
                }
                l2eVar.b();
            }
        }
    }

    @Override
    public final void onUnavailable() {
        l2e l2eVar = this.a;
        synchronized (l2eVar.h) {
            if (l2eVar.d != null && l2eVar.e != null) {
                l2e.j.b("all networks are unavailable.", new Object[0]);
                l2eVar.d.clear();
                l2eVar.e.clear();
                l2eVar.b();
            }
        }
    }

    @Override
    public final void onAvailable(Network network) {
    }
}
