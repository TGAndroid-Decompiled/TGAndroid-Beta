package defpackage;

import android.view.View;
import org.telegram.ui.ProxyListActivity;
public final class jz8 implements b99, ed {
    public final ProxyListActivity a;

    public jz8(ProxyListActivity proxyListActivity) {
        this.a = proxyListActivity;
    }

    @Override
    public final boolean e(int i, View view) {
        ProxyListActivity proxyListActivity = this.a;
        if (i >= proxyListActivity.n && i < proxyListActivity.r) {
            proxyListActivity.a.P(i);
            return true;
        }
        return false;
    }

    @Override
    public final void w(hd hdVar, int i) {
        this.a.d0();
    }
}
