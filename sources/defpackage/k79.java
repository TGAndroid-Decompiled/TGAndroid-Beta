package defpackage;

import android.view.View;
import org.telegram.ui.ProxyListActivity;
public final class k79 implements sg9, re {
    public final ProxyListActivity a;

    public k79(ProxyListActivity proxyListActivity) {
        this.a = proxyListActivity;
    }

    @Override
    public final boolean f(int i, View view) {
        ProxyListActivity proxyListActivity = this.a;
        if (i >= proxyListActivity.n && i < proxyListActivity.r) {
            proxyListActivity.a.b0(i);
            return true;
        }
        return false;
    }

    @Override
    public final void u(ze zeVar, int i) {
        this.a.n0();
    }
}
