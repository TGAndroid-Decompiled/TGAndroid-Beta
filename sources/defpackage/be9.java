package defpackage;

import android.content.SharedPreferences;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import org.telegram.tgnet.ConnectionsManager;
public final class be9 implements r28 {
    public static final be9 c;
    public static final List d;
    public boolean a;
    public s69 b;

    static {
        ?? obj = new Object();
        obj.b = new s69(obj, (byte) 11);
        c = obj;
        d = Arrays.asList(5, 10, 15, 30, 60);
    }

    public final void a() {
        this.a = false;
        if (xwa.W0) {
            ArrayList arrayList = new ArrayList(xwa.v1);
            Collections.sort(arrayList, new iv7((byte) 17));
            int size = arrayList.size();
            int i = 0;
            while (i < size) {
                Object obj = arrayList.get(i);
                i++;
                wwa wwaVar = (wwa) obj;
                if (wwaVar != xwa.x1 && !wwaVar.c && wwaVar.d) {
                    SharedPreferences.Editor edit = cq7.g1().edit();
                    edit.putBoolean("proxy_enabled", true);
                    wwaVar.a.i(edit);
                    edit.apply();
                    xwa.x1 = wwaVar;
                    v28.e().k(v28.J4, new Object[0]);
                    v28.e().k(v28.L4, new Object[0]);
                    ConnectionsManager.setProxySettings(true, xwa.x1.a);
                    return;
                }
            }
        }
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        s69 s69Var = this.b;
        if (i == v28.K4) {
            boolean z = xwa.a;
            if (cq7.g1().getBoolean("proxy_enabled", false) && xwa.x1 != null && xwa.W0 && xwa.v1.size() > 1 && this.a) {
                a();
            }
        } else if (i == v28.J4) {
            cn.r(s69Var);
        } else if (i == v28.V1 && i2 == yuc.w0) {
            boolean z2 = xwa.a;
            if (((cq7.g1().getBoolean("proxy_enabled", false) && xwa.x1 != null) || xwa.W0) && xwa.v1.size() > 1) {
                if (ConnectionsManager.getInstance(i2).getConnectionState() == 4) {
                    if (!this.a) {
                        cn.h3(s69Var, ((Integer) d.get(xwa.X0)).intValue() * 1000);
                        return;
                    }
                    return;
                }
                cn.r(s69Var);
            }
        }
    }
}
