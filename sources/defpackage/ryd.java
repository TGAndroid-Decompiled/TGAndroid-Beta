package defpackage;

import android.net.ConnectivityManager;
import android.net.LinkProperties;
import android.net.Network;
public final class ryd extends ConnectivityManager.NetworkCallback {
    public final yyd a;

    public ryd(yyd yydVar) {
        this.a = yydVar;
    }

    @Override
    public final void onLinkPropertiesChanged(Network network, LinkProperties linkProperties) {
        this.a.a(network, linkProperties);
    }

    @Override
    public final void onLost(Network network) {
        yyd yydVar = this.a;
        synchronized (yydVar.h) {
            if (yydVar.d != null && yydVar.e != null) {
                yyd.j.b("the network is lost", new Object[0]);
                if (yydVar.e.remove(network)) {
                    yydVar.d.remove(network);
                }
                yydVar.b();
            }
        }
    }

    @Override
    public final void onUnavailable() {
        yyd yydVar = this.a;
        synchronized (yydVar.h) {
            if (yydVar.d != null && yydVar.e != null) {
                yyd.j.b("all networks are unavailable.", new Object[0]);
                yydVar.d.clear();
                yydVar.e.clear();
                yydVar.b();
            }
        }
    }

    @Override
    public final void onAvailable(Network network) {
    }
}
