package defpackage;

import android.net.ConnectivityManager;
import android.net.LinkProperties;
import android.net.Network;
public final class qzd extends ConnectivityManager.NetworkCallback {
    public final xzd a;

    public qzd(xzd xzdVar) {
        this.a = xzdVar;
    }

    @Override
    public final void onLinkPropertiesChanged(Network network, LinkProperties linkProperties) {
        this.a.a(network, linkProperties);
    }

    @Override
    public final void onLost(Network network) {
        xzd xzdVar = this.a;
        synchronized (xzdVar.h) {
            if (xzdVar.d != null && xzdVar.e != null) {
                xzd.j.b("the network is lost", new Object[0]);
                if (xzdVar.e.remove(network)) {
                    xzdVar.d.remove(network);
                }
                xzdVar.b();
            }
        }
    }

    @Override
    public final void onUnavailable() {
        xzd xzdVar = this.a;
        synchronized (xzdVar.h) {
            if (xzdVar.d != null && xzdVar.e != null) {
                xzd.j.b("all networks are unavailable.", new Object[0]);
                xzdVar.d.clear();
                xzdVar.e.clear();
                xzdVar.b();
            }
        }
    }

    @Override
    public final void onAvailable(Network network) {
    }
}
