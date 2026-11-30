package defpackage;

import android.content.SharedPreferences;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import org.telegram.tgnet.ConnectionsManager;
public final class oz8 implements ap7 {
    public static final oz8 c;
    public static final List d;
    public boolean a;
    public om8 b;

    static {
        ?? obj = new Object();
        obj.b = new om8(obj, (byte) 20);
        c = obj;
        d = Arrays.asList(5, 10, 15, 30, 60);
    }

    public final void a() {
        this.a = false;
        if (kha.W0) {
            ArrayList arrayList = new ArrayList(kha.v1);
            Collections.sort(arrayList, new sn7((byte) 12));
            int size = arrayList.size();
            int i = 0;
            while (i < size) {
                Object obj = arrayList.get(i);
                i++;
                jha jhaVar = (jha) obj;
                if (jhaVar != kha.x1 && !jhaVar.c && jhaVar.d) {
                    SharedPreferences.Editor edit = ce7.e1().edit();
                    edit.putBoolean("proxy_enabled", true);
                    jhaVar.a.i(edit);
                    edit.apply();
                    kha.x1 = jhaVar;
                    ep7.e().k(ep7.D4, new Object[0]);
                    ep7.e().k(ep7.F4, new Object[0]);
                    ConnectionsManager.setProxySettings(true, kha.x1.a);
                    return;
                }
            }
        }
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        om8 om8Var = this.b;
        if (i == ep7.E4) {
            boolean z = kha.a;
            if (ce7.e1().getBoolean("proxy_enabled", false) && kha.x1 != null && kha.W0 && kha.v1.size() > 1 && this.a) {
                a();
            }
        } else if (i == ep7.D4) {
            gl.r(om8Var);
        } else if (i == ep7.T1 && i2 == pdc.t0) {
            boolean z2 = kha.a;
            if (((ce7.e1().getBoolean("proxy_enabled", false) && kha.x1 != null) || kha.W0) && kha.v1.size() > 1) {
                if (ConnectionsManager.getInstance(i2).getConnectionState() == 4) {
                    if (!this.a) {
                        gl.e3(om8Var, ((Integer) d.get(kha.X0)).intValue() * 1000);
                        return;
                    }
                    return;
                }
                gl.r(om8Var);
            }
        }
    }
}
