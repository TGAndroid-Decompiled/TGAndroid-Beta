package defpackage;

import android.view.View;
import org.telegram.ui.ProxyListActivity;
public final class s19 implements gb9, ed {
    public final ProxyListActivity a;

    public s19(ProxyListActivity proxyListActivity) {
        this.a = proxyListActivity;
    }

    @Override
    public final boolean c(int i, View view) {
        ProxyListActivity proxyListActivity = this.a;
        if (i >= proxyListActivity.n && i < proxyListActivity.r) {
            proxyListActivity.a.P(i);
            return true;
        }
        return false;
    }

    @Override
    public final void r(hd hdVar, int i) {
        this.a.e0();
    }
}
