package defpackage;

import android.content.SharedPreferences;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import org.telegram.tgnet.ConnectionsManager;
public final class q69 implements qv7 {
    public static final q69 c;
    public static final List d;
    public boolean a;
    public j49 b;

    static {
        ?? obj = new Object();
        obj.b = new j49(obj, (byte) 4);
        c = obj;
        d = Arrays.asList(5, 10, 15, 30, 60);
    }

    public final void a() {
        this.a = false;
        if (joa.W0) {
            ArrayList arrayList = new ArrayList(joa.v1);
            Collections.sort(arrayList, new qs7((byte) 14));
            int size = arrayList.size();
            int i = 0;
            while (i < size) {
                Object obj = arrayList.get(i);
                i++;
                ioa ioaVar = (ioa) obj;
                if (ioaVar != joa.x1 && !ioaVar.c && ioaVar.d) {
                    SharedPreferences.Editor edit = oj7.e1().edit();
                    edit.putBoolean("proxy_enabled", true);
                    ioaVar.a.i(edit);
                    edit.apply();
                    joa.x1 = ioaVar;
                    uv7.e().k(uv7.F4, new Object[0]);
                    uv7.e().k(uv7.H4, new Object[0]);
                    ConnectionsManager.setProxySettings(true, joa.x1.a);
                    return;
                }
            }
        }
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        j49 j49Var = this.b;
        if (i == uv7.G4) {
            boolean z = joa.a;
            if (oj7.e1().getBoolean("proxy_enabled", false) && joa.x1 != null && joa.W0 && joa.v1.size() > 1 && this.a) {
                a();
            }
        } else if (i == uv7.F4) {
            bm.r(j49Var);
        } else if (i == uv7.V1 && i2 == ilc.t0) {
            boolean z2 = joa.a;
            if (((oj7.e1().getBoolean("proxy_enabled", false) && joa.x1 != null) || joa.W0) && joa.v1.size() > 1) {
                if (ConnectionsManager.getInstance(i2).getConnectionState() == 4) {
                    if (!this.a) {
                        bm.g3(j49Var, ((Integer) d.get(joa.X0)).intValue() * 1000);
                        return;
                    }
                    return;
                }
                bm.r(j49Var);
            }
        }
    }
}
