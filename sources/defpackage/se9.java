package defpackage;

import android.view.View;
import org.telegram.ui.ProxyListActivity;
public final class se9 implements eo9, ve {
    public final ProxyListActivity a;

    public se9(ProxyListActivity proxyListActivity) {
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
    public final void o(df dfVar, int i) {
        this.a.n0();
    }
}
