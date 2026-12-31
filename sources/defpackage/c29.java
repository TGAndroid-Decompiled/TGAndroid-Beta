package defpackage;

import android.view.View;
import org.telegram.ui.ProxyListActivity;
public final class c29 implements hb9, te {
    public final ProxyListActivity a;

    public c29(ProxyListActivity proxyListActivity) {
        this.a = proxyListActivity;
    }

    @Override
    public final boolean f(int i, View view) {
        ProxyListActivity proxyListActivity = this.a;
        if (i >= proxyListActivity.n && i < proxyListActivity.r) {
            proxyListActivity.a.i0(i);
            return true;
        }
        return false;
    }

    @Override
    public final void q(bf bfVar, int i) {
        this.a.m0();
    }
}
