package defpackage;

import android.view.View;
import org.telegram.ui.ProxyListActivity;
public final class v39 implements jd9, nd {
    public final ProxyListActivity a;

    public v39(ProxyListActivity proxyListActivity) {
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
    public final void n(qd qdVar, int i) {
        this.a.f0();
    }
}
