package defpackage;

import android.net.ConnectivityManager;
import android.net.LinkProperties;
import android.net.Network;
public final class uvd extends ConnectivityManager.NetworkCallback {
    public final bwd a;

    public uvd(bwd bwdVar) {
        this.a = bwdVar;
    }

    @Override
    public final void onLinkPropertiesChanged(Network network, LinkProperties linkProperties) {
        this.a.a(network, linkProperties);
    }

    @Override
    public final void onLost(Network network) {
        bwd bwdVar = this.a;
        synchronized (bwdVar.h) {
            if (bwdVar.d != null && bwdVar.e != null) {
                bwd.j.b("the network is lost", new Object[0]);
                if (bwdVar.e.remove(network)) {
                    bwdVar.d.remove(network);
                }
                bwdVar.b();
            }
        }
    }

    @Override
    public final void onUnavailable() {
        bwd bwdVar = this.a;
        synchronized (bwdVar.h) {
            if (bwdVar.d != null && bwdVar.e != null) {
                bwd.j.b("all networks are unavailable.", new Object[0]);
                bwdVar.d.clear();
                bwdVar.e.clear();
                bwdVar.b();
            }
        }
    }

    @Override
    public final void onAvailable(Network network) {
    }
}
