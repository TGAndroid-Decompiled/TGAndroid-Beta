package defpackage;

import android.view.View;
import org.telegram.ui.ProxyListActivity;
public final class n29 implements cc9, md {
    public final ProxyListActivity a;

    public n29(ProxyListActivity proxyListActivity) {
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
    public final void n(pd pdVar, int i) {
        this.a.f0();
    }
}
