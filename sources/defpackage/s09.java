package defpackage;

import android.view.View;
import org.telegram.ui.ProxyListActivity;
public final class s09 implements ha9, fd {
    public final ProxyListActivity a;

    public s09(ProxyListActivity proxyListActivity) {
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
    public final void u(id idVar, int i) {
        this.a.e0();
    }
}
