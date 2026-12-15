package defpackage;

import android.net.ConnectivityManager;
import android.net.LinkProperties;
import android.net.Network;
public final class b4e extends ConnectivityManager.NetworkCallback {
    public final i4e a;

    public b4e(i4e i4eVar) {
        this.a = i4eVar;
    }

    @Override
    public final void onLinkPropertiesChanged(Network network, LinkProperties linkProperties) {
        this.a.a(network, linkProperties);
    }

    @Override
    public final void onLost(Network network) {
        i4e i4eVar = this.a;
        synchronized (i4eVar.h) {
            if (i4eVar.d != null && i4eVar.e != null) {
                i4e.j.b("the network is lost", new Object[0]);
                if (i4eVar.e.remove(network)) {
                    i4eVar.d.remove(network);
                }
                i4eVar.b();
            }
        }
    }

    @Override
    public final void onUnavailable() {
        i4e i4eVar = this.a;
        synchronized (i4eVar.h) {
            if (i4eVar.d != null && i4eVar.e != null) {
                i4e.j.b("all networks are unavailable.", new Object[0]);
                i4eVar.d.clear();
                i4eVar.e.clear();
                i4eVar.b();
            }
        }
    }

    @Override
    public final void onAvailable(Network network) {
    }
}
