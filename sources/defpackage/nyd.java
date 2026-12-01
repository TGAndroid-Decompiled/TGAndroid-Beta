package defpackage;

import android.net.ConnectivityManager;
import android.net.LinkProperties;
import android.net.Network;
public final class nyd extends ConnectivityManager.NetworkCallback {
    public final uyd a;

    public nyd(uyd uydVar) {
        this.a = uydVar;
    }

    @Override
    public final void onLinkPropertiesChanged(Network network, LinkProperties linkProperties) {
        this.a.a(network, linkProperties);
    }

    @Override
    public final void onLost(Network network) {
        uyd uydVar = this.a;
        synchronized (uydVar.h) {
            if (uydVar.d != null && uydVar.e != null) {
                uyd.j.b("the network is lost", new Object[0]);
                if (uydVar.e.remove(network)) {
                    uydVar.d.remove(network);
                }
                uydVar.b();
            }
        }
    }

    @Override
    public final void onUnavailable() {
        uyd uydVar = this.a;
        synchronized (uydVar.h) {
            if (uydVar.d != null && uydVar.e != null) {
                uyd.j.b("all networks are unavailable.", new Object[0]);
                uydVar.d.clear();
                uydVar.e.clear();
                uydVar.b();
            }
        }
    }

    @Override
    public final void onAvailable(Network network) {
    }
}
