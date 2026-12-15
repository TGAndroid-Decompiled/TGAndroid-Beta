package defpackage;

import android.view.View;
import org.telegram.ui.ProxyListActivity;
public final class l69 implements wf9, vd {
    public final ProxyListActivity a;

    public l69(ProxyListActivity proxyListActivity) {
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
