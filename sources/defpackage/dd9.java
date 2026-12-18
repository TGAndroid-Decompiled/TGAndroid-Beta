package defpackage;

import android.view.View;
import org.telegram.ui.ProxyListActivity;
public final class dd9 implements rm9, wd {
    public final ProxyListActivity a;

    public dd9(ProxyListActivity proxyListActivity) {
        this.a = proxyListActivity;
    }

    @Override
    public final boolean d(int i, View view) {
        ProxyListActivity proxyListActivity = this.a;
        if (i >= proxyListActivity.n && i < proxyListActivity.r) {
            proxyListActivity.a.N(i);
            return true;
        }
        return false;
    }

    @Override
    public final void p(ee eeVar, int i) {
        this.a.m0();
    }
}
