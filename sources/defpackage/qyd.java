package defpackage;

import android.net.ConnectivityManager;
import android.net.LinkProperties;
import android.net.Network;
public final class qyd extends ConnectivityManager.NetworkCallback {
    public final xyd a;

    public qyd(xyd xydVar) {
        this.a = xydVar;
    }

    @Override
    public final void onLinkPropertiesChanged(Network network, LinkProperties linkProperties) {
        this.a.a(network, linkProperties);
    }

    @Override
    public final void onLost(Network network) {
        xyd xydVar = this.a;
        synchronized (xydVar.h) {
            if (xydVar.d != null && xydVar.e != null) {
                xyd.j.b("the network is lost", new Object[0]);
                if (xydVar.e.remove(network)) {
                    xydVar.d.remove(network);
                }
                xydVar.b();
            }
        }
    }

    @Override
    public final void onUnavailable() {
        xyd xydVar = this.a;
        synchronized (xydVar.h) {
            if (xydVar.d != null && xydVar.e != null) {
                xyd.j.b("all networks are unavailable.", new Object[0]);
                xydVar.d.clear();
                xydVar.e.clear();
                xydVar.b();
            }
        }
    }

    @Override
    public final void onAvailable(Network network) {
    }
}
