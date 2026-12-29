package defpackage;

import android.content.SharedPreferences;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import org.telegram.tgnet.ConnectionsManager;
public final class q79 implements ax7 {
    public static final q79 c;
    public static final List d;
    public boolean a;
    public gz8 b;

    static {
        ?? obj = new Object();
        obj.b = new gz8(obj, (byte) 14);
        c = obj;
        d = Arrays.asList(5, 10, 15, 30, 60);
    }

    public final void a() {
        this.a = false;
        if (apa.W0) {
            ArrayList arrayList = new ArrayList(apa.v1);
            Collections.sort(arrayList, new il7((byte) 21));
            int size = arrayList.size();
            int i = 0;
            while (i < size) {
                Object obj = arrayList.get(i);
                i++;
                zoa zoaVar = (zoa) obj;
                if (zoaVar != apa.x1 && !zoaVar.c && zoaVar.d) {
                    SharedPreferences.Editor edit = mk7.g1().edit();
                    edit.putBoolean("proxy_enabled", true);
                    zoaVar.a.i(edit);
                    edit.apply();
                    apa.x1 = zoaVar;
                    ex7.e().k(ex7.J4, new Object[0]);
                    ex7.e().k(ex7.L4, new Object[0]);
                    ConnectionsManager.setProxySettings(true, apa.x1.a);
                    return;
                }
            }
        }
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        gz8 gz8Var = this.b;
        if (i == ex7.K4) {
            boolean z = apa.a;
            if (mk7.g1().getBoolean("proxy_enabled", false) && apa.x1 != null && apa.W0 && apa.v1.size() > 1 && this.a) {
                a();
            }
        } else if (i == ex7.J4) {
            nm.r(gz8Var);
        } else if (i == ex7.V1 && i2 == t9f.w0) {
            boolean z2 = apa.a;
            if (((mk7.g1().getBoolean("proxy_enabled", false) && apa.x1 != null) || apa.W0) && apa.v1.size() > 1) {
                if (ConnectionsManager.getInstance(i2).getConnectionState() == 4) {
                    if (!this.a) {
                        nm.i3(gz8Var, ((Integer) d.get(apa.X0)).intValue() * 1000);
                        return;
                    }
                    return;
                }
                nm.r(gz8Var);
            }
        }
    }
}
