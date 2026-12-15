package defpackage;

import android.net.ConnectivityManager;
import android.net.LinkProperties;
import android.net.Network;
public final class p3e extends ConnectivityManager.NetworkCallback {
    public final w3e a;

    public p3e(w3e w3eVar) {
        this.a = w3eVar;
    }

    @Override
    public final void onLinkPropertiesChanged(Network network, LinkProperties linkProperties) {
        this.a.a(network, linkProperties);
    }

    @Override
    public final void onLost(Network network) {
        w3e w3eVar = this.a;
        synchronized (w3eVar.h) {
            if (w3eVar.d != null && w3eVar.e != null) {
                w3e.j.b("the network is lost", new Object[0]);
                if (w3eVar.e.remove(network)) {
                    w3eVar.d.remove(network);
                }
                w3eVar.b();
            }
        }
    }

    @Override
    public final void onUnavailable() {
        w3e w3eVar = this.a;
        synchronized (w3eVar.h) {
            if (w3eVar.d != null && w3eVar.e != null) {
                w3e.j.b("all networks are unavailable.", new Object[0]);
                w3eVar.d.clear();
                w3eVar.e.clear();
                w3eVar.b();
            }
        }
    }

    @Override
    public final void onAvailable(Network network) {
    }
}
