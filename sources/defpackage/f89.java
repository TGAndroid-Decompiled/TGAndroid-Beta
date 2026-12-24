package defpackage;

import android.view.View;
import org.telegram.ui.ProxyListActivity;
public final class f89 implements rh9, vd {
    public final ProxyListActivity a;

    public f89(ProxyListActivity proxyListActivity) {
        this.a = proxyListActivity;
    }

    @Override
    public final boolean e(int i, View view) {
        ProxyListActivity proxyListActivity = this.a;
        if (i >= proxyListActivity.n && i < proxyListActivity.r) {
            proxyListActivity.a.N(i);
            return true;
        }
        return false;
    }

    @Override
    public final void u(de deVar, int i) {
        this.a.f0();
    }
}
