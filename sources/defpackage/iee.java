package defpackage;

import android.net.ConnectivityManager;
import android.net.LinkProperties;
import android.net.Network;
public final class iee extends ConnectivityManager.NetworkCallback {
    public final pee a;

    public iee(pee peeVar) {
        this.a = peeVar;
    }

    @Override
    public final void onLinkPropertiesChanged(Network network, LinkProperties linkProperties) {
        this.a.a(network, linkProperties);
    }

    @Override
    public final void onLost(Network network) {
        pee peeVar = this.a;
        synchronized (peeVar.h) {
            if (peeVar.d != null && peeVar.e != null) {
                pee.j.b("the network is lost", new Object[0]);
                if (peeVar.e.remove(network)) {
                    peeVar.d.remove(network);
                }
                peeVar.b();
            }
        }
    }

    @Override
    public final void onUnavailable() {
        pee peeVar = this.a;
        synchronized (peeVar.h) {
            if (peeVar.d != null && peeVar.e != null) {
                pee.j.b("all networks are unavailable.", new Object[0]);
                peeVar.d.clear();
                peeVar.e.clear();
                peeVar.b();
            }
        }
    }

    @Override
    public final void onAvailable(Network network) {
    }
}
