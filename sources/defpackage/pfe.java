package defpackage;

import android.net.ConnectivityManager;
import android.net.LinkProperties;
import android.net.Network;
public final class pfe extends ConnectivityManager.NetworkCallback {
    public final wfe a;

    public pfe(wfe wfeVar) {
        this.a = wfeVar;
    }

    @Override
    public final void onLinkPropertiesChanged(Network network, LinkProperties linkProperties) {
        this.a.a(network, linkProperties);
    }

    @Override
    public final void onLost(Network network) {
        wfe wfeVar = this.a;
        synchronized (wfeVar.h) {
            if (wfeVar.d != null && wfeVar.e != null) {
                wfe.j.b("the network is lost", new Object[0]);
                if (wfeVar.e.remove(network)) {
                    wfeVar.d.remove(network);
                }
                wfeVar.b();
            }
        }
    }

    @Override
    public final void onUnavailable() {
        wfe wfeVar = this.a;
        synchronized (wfeVar.h) {
            if (wfeVar.d != null && wfeVar.e != null) {
                wfe.j.b("all networks are unavailable.", new Object[0]);
                wfeVar.d.clear();
                wfeVar.e.clear();
                wfeVar.b();
            }
        }
    }

    @Override
    public final void onAvailable(Network network) {
    }
}
