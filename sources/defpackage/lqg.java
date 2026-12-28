package defpackage;

import android.net.ConnectivityManager;
import android.net.LinkProperties;
import android.net.Network;
public final class lqg extends ConnectivityManager.NetworkCallback {
    public final sqg a;

    public lqg(sqg sqgVar) {
        this.a = sqgVar;
    }

    @Override
    public final void onLinkPropertiesChanged(Network network, LinkProperties linkProperties) {
        this.a.a(network, linkProperties);
    }

    @Override
    public final void onLost(Network network) {
        sqg sqgVar = this.a;
        synchronized (sqgVar.h) {
            if (sqgVar.d != null && sqgVar.e != null) {
                sqg.j.b("the network is lost", new Object[0]);
                if (sqgVar.e.remove(network)) {
                    sqgVar.d.remove(network);
                }
                sqgVar.b();
            }
        }
    }

    @Override
    public final void onUnavailable() {
        sqg sqgVar = this.a;
        synchronized (sqgVar.h) {
            if (sqgVar.d != null && sqgVar.e != null) {
                sqg.j.b("all networks are unavailable.", new Object[0]);
                sqgVar.d.clear();
                sqgVar.e.clear();
                sqgVar.b();
            }
        }
    }

    @Override
    public final void onAvailable(Network network) {
    }
}
