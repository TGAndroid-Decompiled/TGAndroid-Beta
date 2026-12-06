package defpackage;

import android.view.View;
import org.telegram.ui.ProxyListActivity;
public final class e49 implements sd9, td {
    public final ProxyListActivity a;

    public e49(ProxyListActivity proxyListActivity) {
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
    public final void r(wd wdVar, int i) {
        this.a.f0();
    }
}
