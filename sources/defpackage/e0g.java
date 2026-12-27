package defpackage;

import android.net.ConnectivityManager;
import android.net.LinkProperties;
import android.net.Network;
public final class e0g extends ConnectivityManager.NetworkCallback {
    public final l0g a;

    public e0g(l0g l0gVar) {
        this.a = l0gVar;
    }

    @Override
    public final void onLinkPropertiesChanged(Network network, LinkProperties linkProperties) {
        this.a.a(network, linkProperties);
    }

    @Override
    public final void onLost(Network network) {
        l0g l0gVar = this.a;
        synchronized (l0gVar.h) {
            if (l0gVar.d != null && l0gVar.e != null) {
                l0g.j.b("the network is lost", new Object[0]);
                if (l0gVar.e.remove(network)) {
                    l0gVar.d.remove(network);
                }
                l0gVar.b();
            }
        }
    }

    @Override
    public final void onUnavailable() {
        l0g l0gVar = this.a;
        synchronized (l0gVar.h) {
            if (l0gVar.d != null && l0gVar.e != null) {
                l0g.j.b("all networks are unavailable.", new Object[0]);
                l0gVar.d.clear();
                l0gVar.e.clear();
                l0gVar.b();
            }
        }
    }

    @Override
    public final void onAvailable(Network network) {
    }
}
