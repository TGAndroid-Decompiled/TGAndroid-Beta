package defpackage;

import android.net.ConnectivityManager;
import android.net.LinkProperties;
import android.net.Network;
public final class l7e extends ConnectivityManager.NetworkCallback {
    public final s7e a;

    public l7e(s7e s7eVar) {
        this.a = s7eVar;
    }

    @Override
    public final void onLinkPropertiesChanged(Network network, LinkProperties linkProperties) {
        this.a.a(network, linkProperties);
    }

    @Override
    public final void onLost(Network network) {
        s7e s7eVar = this.a;
        synchronized (s7eVar.h) {
            if (s7eVar.d != null && s7eVar.e != null) {
                s7e.j.b("the network is lost", new Object[0]);
                if (s7eVar.e.remove(network)) {
                    s7eVar.d.remove(network);
                }
                s7eVar.b();
            }
        }
    }

    @Override
    public final void onUnavailable() {
        s7e s7eVar = this.a;
        synchronized (s7eVar.h) {
            if (s7eVar.d != null && s7eVar.e != null) {
                s7e.j.b("all networks are unavailable.", new Object[0]);
                s7eVar.d.clear();
                s7eVar.e.clear();
                s7eVar.b();
            }
        }
    }

    @Override
    public final void onAvailable(Network network) {
    }
}
