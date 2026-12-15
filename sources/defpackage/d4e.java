package defpackage;

import android.net.ConnectivityManager;
import android.net.LinkProperties;
import android.net.Network;
public final class d4e extends ConnectivityManager.NetworkCallback {
    public final k4e a;

    public d4e(k4e k4eVar) {
        this.a = k4eVar;
    }

    @Override
    public final void onLinkPropertiesChanged(Network network, LinkProperties linkProperties) {
        this.a.a(network, linkProperties);
    }

    @Override
    public final void onLost(Network network) {
        k4e k4eVar = this.a;
        synchronized (k4eVar.h) {
            if (k4eVar.d != null && k4eVar.e != null) {
                k4e.j.b("the network is lost", new Object[0]);
                if (k4eVar.e.remove(network)) {
                    k4eVar.d.remove(network);
                }
                k4eVar.b();
            }
        }
    }

    @Override
    public final void onUnavailable() {
        k4e k4eVar = this.a;
        synchronized (k4eVar.h) {
            if (k4eVar.d != null && k4eVar.e != null) {
                k4e.j.b("all networks are unavailable.", new Object[0]);
                k4eVar.d.clear();
                k4eVar.e.clear();
                k4eVar.b();
            }
        }
    }

    @Override
    public final void onAvailable(Network network) {
    }
}
