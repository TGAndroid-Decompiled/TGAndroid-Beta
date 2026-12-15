package defpackage;

import android.content.SharedPreferences;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import org.telegram.tgnet.ConnectionsManager;
public final class n69 implements nv7 {
    public static final n69 c;
    public static final List d;
    public boolean a;
    public i49 b;

    static {
        ?? obj = new Object();
        obj.b = new i49(obj, (byte) 3);
        c = obj;
        d = Arrays.asList(5, 10, 15, 30, 60);
    }

    public final void a() {
        this.a = false;
        if (goa.W0) {
            ArrayList arrayList = new ArrayList(goa.v1);
            Collections.sort(arrayList, new ns7((byte) 14));
            int size = arrayList.size();
            int i = 0;
            while (i < size) {
                Object obj = arrayList.get(i);
                i++;
                foa foaVar = (foa) obj;
                if (foaVar != goa.x1 && !foaVar.c && foaVar.d) {
                    SharedPreferences.Editor edit = lj7.e1().edit();
                    edit.putBoolean("proxy_enabled", true);
                    foaVar.a.i(edit);
                    edit.apply();
                    goa.x1 = foaVar;
                    rv7.e().k(rv7.F4, new Object[0]);
                    rv7.e().k(rv7.H4, new Object[0]);
                    ConnectionsManager.setProxySettings(true, goa.x1.a);
                    return;
                }
            }
        }
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        i49 i49Var = this.b;
        if (i == rv7.G4) {
            boolean z = goa.a;
            if (lj7.e1().getBoolean("proxy_enabled", false) && goa.x1 != null && goa.W0 && goa.v1.size() > 1 && this.a) {
                a();
            }
        } else if (i == rv7.F4) {
            bm.r(i49Var);
        } else if (i == rv7.V1 && i2 == dlc.t0) {
            boolean z2 = goa.a;
            if (((lj7.e1().getBoolean("proxy_enabled", false) && goa.x1 != null) || goa.W0) && goa.v1.size() > 1) {
                if (ConnectionsManager.getInstance(i2).getConnectionState() == 4) {
                    if (!this.a) {
                        bm.g3(i49Var, ((Integer) d.get(goa.X0)).intValue() * 1000);
                        return;
                    }
                    return;
                }
                bm.r(i49Var);
            }
        }
    }
}
