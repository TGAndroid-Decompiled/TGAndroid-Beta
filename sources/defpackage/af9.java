package defpackage;

import android.content.SharedPreferences;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import org.telegram.tgnet.ConnectionsManager;
public final class af9 implements f38 {
    public static final af9 c;
    public static final List d;
    public boolean a;
    public h99 b;

    static {
        ?? obj = new Object();
        obj.b = new h99(obj, (byte) 9);
        c = obj;
        d = Arrays.asList(5, 10, 15, 30, 60);
    }

    public final void a() {
        this.a = false;
        if (yxa.W0) {
            ArrayList arrayList = new ArrayList(yxa.v1);
            Collections.sort(arrayList, new wv7((byte) 17));
            int size = arrayList.size();
            int i = 0;
            while (i < size) {
                Object obj = arrayList.get(i);
                i++;
                xxa xxaVar = (xxa) obj;
                if (xxaVar != yxa.x1 && !xxaVar.c && xxaVar.d) {
                    SharedPreferences.Editor edit = pq7.f1().edit();
                    edit.putBoolean("proxy_enabled", true);
                    xxaVar.a.i(edit);
                    edit.apply();
                    yxa.x1 = xxaVar;
                    j38.e().k(j38.J4, new Object[0]);
                    j38.e().k(j38.L4, new Object[0]);
                    ConnectionsManager.setProxySettings(true, yxa.x1.a);
                    return;
                }
            }
        }
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        h99 h99Var = this.b;
        if (i == j38.K4) {
            boolean z = yxa.a;
            if (pq7.f1().getBoolean("proxy_enabled", false) && yxa.x1 != null && yxa.W0 && yxa.v1.size() > 1 && this.a) {
                a();
            }
        } else if (i == j38.J4) {
            cn.r(h99Var);
        } else if (i == j38.V1 && i2 == hwc.w0) {
            boolean z2 = yxa.a;
            if (((pq7.f1().getBoolean("proxy_enabled", false) && yxa.x1 != null) || yxa.W0) && yxa.v1.size() > 1) {
                if (ConnectionsManager.getInstance(i2).getConnectionState() == 4) {
                    if (!this.a) {
                        cn.h3(h99Var, ((Integer) d.get(yxa.X0)).intValue() * 1000);
                        return;
                    }
                    return;
                }
                cn.r(h99Var);
            }
        }
    }
}
