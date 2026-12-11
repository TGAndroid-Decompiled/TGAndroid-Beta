package defpackage;

import android.view.View;
import org.telegram.ui.ProxyListActivity;
public final class e59 implements oe9, ud {
    public final ProxyListActivity a;

    public e59(ProxyListActivity proxyListActivity) {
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
    public final void p(ce ceVar, int i) {
        this.a.g0();
    }
}
