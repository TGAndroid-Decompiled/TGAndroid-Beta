package defpackage;

import android.net.ConnectivityManager;
import android.net.LinkProperties;
import android.net.Network;
public final class oxd extends ConnectivityManager.NetworkCallback {
    public final vxd a;

    public oxd(vxd vxdVar) {
        this.a = vxdVar;
    }

    @Override
    public final void onLinkPropertiesChanged(Network network, LinkProperties linkProperties) {
        this.a.a(network, linkProperties);
    }

    @Override
    public final void onLost(Network network) {
        vxd vxdVar = this.a;
        synchronized (vxdVar.h) {
            if (vxdVar.d != null && vxdVar.e != null) {
                vxd.j.b("the network is lost", new Object[0]);
                if (vxdVar.e.remove(network)) {
                    vxdVar.d.remove(network);
                }
                vxdVar.b();
            }
        }
    }

    @Override
    public final void onUnavailable() {
        vxd vxdVar = this.a;
        synchronized (vxdVar.h) {
            if (vxdVar.d != null && vxdVar.e != null) {
                vxd.j.b("all networks are unavailable.", new Object[0]);
                vxdVar.d.clear();
                vxdVar.e.clear();
                vxdVar.b();
            }
        }
    }

    @Override
    public final void onAvailable(Network network) {
    }
}
