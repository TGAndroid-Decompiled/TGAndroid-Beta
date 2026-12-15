package defpackage;

import android.view.View;
import org.telegram.ui.ProxyListActivity;
public final class j69 implements uf9, vd {
    public final ProxyListActivity a;

    public j69(ProxyListActivity proxyListActivity) {
        this.a = proxyListActivity;
    }

    @Override
    public final boolean c(int i, View view) {
        ProxyListActivity proxyListActivity = this.a;
        if (i >= proxyListActivity.n && i < proxyListActivity.r) {
            proxyListActivity.a.N(i);
            return true;
        }
        return false;
    }

    @Override
    public final void o(de deVar, int i) {
        this.a.g0();
    }
}
