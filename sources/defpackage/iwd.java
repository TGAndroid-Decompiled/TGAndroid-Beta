package defpackage;

import android.net.ConnectivityManager;
import android.net.LinkProperties;
import android.net.Network;
public final class iwd extends ConnectivityManager.NetworkCallback {
    public final pwd a;

    public iwd(pwd pwdVar) {
        this.a = pwdVar;
    }

    @Override
    public final void onLinkPropertiesChanged(Network network, LinkProperties linkProperties) {
        this.a.a(network, linkProperties);
    }

    @Override
    public final void onLost(Network network) {
        pwd pwdVar = this.a;
        synchronized (pwdVar.h) {
            if (pwdVar.d != null && pwdVar.e != null) {
                pwd.j.b("the network is lost", new Object[0]);
                if (pwdVar.e.remove(network)) {
                    pwdVar.d.remove(network);
                }
                pwdVar.b();
            }
        }
    }

    @Override
    public final void onUnavailable() {
        pwd pwdVar = this.a;
        synchronized (pwdVar.h) {
            if (pwdVar.d != null && pwdVar.e != null) {
                pwd.j.b("all networks are unavailable.", new Object[0]);
                pwdVar.d.clear();
                pwdVar.e.clear();
                pwdVar.b();
            }
        }
    }

    @Override
    public final void onAvailable(Network network) {
    }
}
