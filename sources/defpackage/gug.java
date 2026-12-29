package defpackage;

import android.net.ConnectivityManager;
import android.net.LinkProperties;
import android.net.Network;
public final class gug extends ConnectivityManager.NetworkCallback {
    public final nug a;

    public gug(nug nugVar) {
        this.a = nugVar;
    }

    @Override
    public final void onLinkPropertiesChanged(Network network, LinkProperties linkProperties) {
        this.a.a(network, linkProperties);
    }

    @Override
    public final void onLost(Network network) {
        nug nugVar = this.a;
        synchronized (nugVar.h) {
            if (nugVar.d != null && nugVar.e != null) {
                nug.j.b("the network is lost", new Object[0]);
                if (nugVar.e.remove(network)) {
                    nugVar.d.remove(network);
                }
                nugVar.b();
            }
        }
    }

    @Override
    public final void onUnavailable() {
        nug nugVar = this.a;
        synchronized (nugVar.h) {
            if (nugVar.d != null && nugVar.e != null) {
                nug.j.b("all networks are unavailable.", new Object[0]);
                nugVar.d.clear();
                nugVar.e.clear();
                nugVar.b();
            }
        }
    }

    @Override
    public final void onAvailable(Network network) {
    }
}
