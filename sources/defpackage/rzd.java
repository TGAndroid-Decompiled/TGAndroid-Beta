package defpackage;

import android.net.ConnectivityManager;
import android.net.LinkProperties;
import android.net.Network;
public final class rzd extends ConnectivityManager.NetworkCallback {
    public final yzd a;

    public rzd(yzd yzdVar) {
        this.a = yzdVar;
    }

    @Override
    public final void onLinkPropertiesChanged(Network network, LinkProperties linkProperties) {
        this.a.a(network, linkProperties);
    }

    @Override
    public final void onLost(Network network) {
        yzd yzdVar = this.a;
        synchronized (yzdVar.h) {
            if (yzdVar.d != null && yzdVar.e != null) {
                yzd.j.b("the network is lost", new Object[0]);
                if (yzdVar.e.remove(network)) {
                    yzdVar.d.remove(network);
                }
                yzdVar.b();
            }
        }
    }

    @Override
    public final void onUnavailable() {
        yzd yzdVar = this.a;
        synchronized (yzdVar.h) {
            if (yzdVar.d != null && yzdVar.e != null) {
                yzd.j.b("all networks are unavailable.", new Object[0]);
                yzdVar.d.clear();
                yzdVar.e.clear();
                yzdVar.b();
            }
        }
    }

    @Override
    public final void onAvailable(Network network) {
    }
}
