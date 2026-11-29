package defpackage;

import android.view.View;
import org.telegram.ui.ProxyListActivity;
public final class sz8 implements k99, fe {
    public final ProxyListActivity a;

    public sz8(ProxyListActivity proxyListActivity) {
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
    public final void v(ie ieVar, int i) {
        this.a.f0();
    }
}
