package defpackage;

import android.net.ConnectivityManager;
import android.net.LinkProperties;
import android.net.Network;
public final class l1e extends ConnectivityManager.NetworkCallback {
    public final s1e a;

    public l1e(s1e s1eVar) {
        this.a = s1eVar;
    }

    @Override
    public final void onLinkPropertiesChanged(Network network, LinkProperties linkProperties) {
        this.a.a(network, linkProperties);
    }

    @Override
    public final void onLost(Network network) {
        s1e s1eVar = this.a;
        synchronized (s1eVar.h) {
            if (s1eVar.d != null && s1eVar.e != null) {
                s1e.j.b("the network is lost", new Object[0]);
                if (s1eVar.e.remove(network)) {
                    s1eVar.d.remove(network);
                }
                s1eVar.b();
            }
        }
    }

    @Override
    public final void onUnavailable() {
        s1e s1eVar = this.a;
        synchronized (s1eVar.h) {
            if (s1eVar.d != null && s1eVar.e != null) {
                s1e.j.b("all networks are unavailable.", new Object[0]);
                s1eVar.d.clear();
                s1eVar.e.clear();
                s1eVar.b();
            }
        }
    }

    @Override
    public final void onAvailable(Network network) {
    }
}
