package defpackage;

import android.content.SharedPreferences;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import org.telegram.tgnet.ConnectionsManager;
public final class id9 implements r18 {
    public static final id9 c;
    public static final List d;
    public boolean a;
    public bb9 b;

    static {
        ?? obj = new Object();
        obj.b = new bb9(obj, (byte) 4);
        c = obj;
        d = Arrays.asList(5, 10, 15, 30, 60);
    }

    public final void a() {
        this.a = false;
        if (hwa.W0) {
            ArrayList arrayList = new ArrayList(hwa.v1);
            Collections.sort(arrayList, new ku7((byte) 15));
            int size = arrayList.size();
            int i = 0;
            while (i < size) {
                Object obj = arrayList.get(i);
                i++;
                gwa gwaVar = (gwa) obj;
                if (gwaVar != hwa.x1 && !gwaVar.c && gwaVar.d) {
                    SharedPreferences.Editor edit = ep7.e1().edit();
                    edit.putBoolean("proxy_enabled", true);
                    gwaVar.a.i(edit);
                    edit.apply();
                    hwa.x1 = gwaVar;
                    v18.e().k(v18.F4, new Object[0]);
                    v18.e().k(v18.H4, new Object[0]);
                    ConnectionsManager.setProxySettings(true, hwa.x1.a);
                    return;
                }
            }
        }
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        bb9 bb9Var = this.b;
        if (i == v18.G4) {
            boolean z = hwa.a;
            if (ep7.e1().getBoolean("proxy_enabled", false) && hwa.x1 != null && hwa.W0 && hwa.v1.size() > 1 && this.a) {
                a();
            }
        } else if (i == v18.F4) {
            cm.r(bb9Var);
        } else if (i == v18.V1 && i2 == ztc.w0) {
            boolean z2 = hwa.a;
            if (((ep7.e1().getBoolean("proxy_enabled", false) && hwa.x1 != null) || hwa.W0) && hwa.v1.size() > 1) {
                if (ConnectionsManager.getInstance(i2).getConnectionState() == 4) {
                    if (!this.a) {
                        cm.g3(bb9Var, ((Integer) d.get(hwa.X0)).intValue() * 1000);
                        return;
                    }
                    return;
                }
                cm.r(bb9Var);
            }
        }
    }
}
