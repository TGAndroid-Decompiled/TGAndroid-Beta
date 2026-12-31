package defpackage;

import android.net.ConnectivityManager;
import android.net.LinkProperties;
import android.net.Network;
public final class u1h extends ConnectivityManager.NetworkCallback {
    public final b2h a;

    public u1h(b2h b2hVar) {
        this.a = b2hVar;
    }

    @Override
    public final void onLinkPropertiesChanged(Network network, LinkProperties linkProperties) {
        this.a.a(network, linkProperties);
    }

    @Override
    public final void onLost(Network network) {
        b2h b2hVar = this.a;
        synchronized (b2hVar.h) {
            if (b2hVar.d != null && b2hVar.e != null) {
                b2h.j.b("the network is lost", new Object[0]);
                if (b2hVar.e.remove(network)) {
                    b2hVar.d.remove(network);
                }
                b2hVar.b();
            }
        }
    }

    @Override
    public final void onUnavailable() {
        b2h b2hVar = this.a;
        synchronized (b2hVar.h) {
            if (b2hVar.d != null && b2hVar.e != null) {
                b2h.j.b("all networks are unavailable.", new Object[0]);
                b2hVar.d.clear();
                b2hVar.e.clear();
                b2hVar.b();
            }
        }
    }

    @Override
    public final void onAvailable(Network network) {
    }
}
