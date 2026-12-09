package defpackage;

import android.view.View;
import org.telegram.ui.ProxyListActivity;
public final class o59 implements xe9, vd {
    public final ProxyListActivity a;

    public o59(ProxyListActivity proxyListActivity) {
        this.a = proxyListActivity;
    }

    @Override
    public final boolean d(int i, View view) {
        ProxyListActivity proxyListActivity = this.a;
        if (i >= proxyListActivity.n && i < proxyListActivity.r) {
            proxyListActivity.a.P(i);
            return true;
        }
        return false;
    }

    @Override
    public final void m(de deVar, int i) {
        this.a.f0();
    }
}
