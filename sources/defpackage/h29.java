package defpackage;

import android.content.SharedPreferences;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import org.telegram.tgnet.ConnectionsManager;
public final class h29 implements ss7 {
    public static final h29 c;
    public static final List d;
    public boolean a;
    public nv8 b;

    static {
        ?? obj = new Object();
        obj.b = new nv8(obj, (byte) 11);
        c = obj;
        d = Arrays.asList(5, 10, 15, 30, 60);
    }

    public final void a() {
        this.a = false;
        if (oia.W0) {
            ArrayList arrayList = new ArrayList(oia.v1);
            Collections.sort(arrayList, new eh7((byte) 21));
            int size = arrayList.size();
            int i = 0;
            while (i < size) {
                Object obj = arrayList.get(i);
                i++;
                nia niaVar = (nia) obj;
                if (niaVar != oia.x1 && !niaVar.c && niaVar.d) {
                    SharedPreferences.Editor edit = gg7.g1().edit();
                    edit.putBoolean("proxy_enabled", true);
                    niaVar.a.i(edit);
                    edit.apply();
                    oia.x1 = niaVar;
                    ws7.e().k(ws7.J4, new Object[0]);
                    ws7.e().k(ws7.L4, new Object[0]);
                    ConnectionsManager.setProxySettings(true, oia.x1.a);
                    return;
                }
            }
        }
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        nv8 nv8Var = this.b;
        if (i == ws7.K4) {
            boolean z = oia.a;
            if (gg7.g1().getBoolean("proxy_enabled", false) && oia.x1 != null && oia.W0 && oia.v1.size() > 1 && this.a) {
                a();
            }
        } else if (i == ws7.J4) {
            pm.r(nv8Var);
        } else if (i == ws7.V1 && i2 == zhf.w0) {
            boolean z2 = oia.a;
            if (((gg7.g1().getBoolean("proxy_enabled", false) && oia.x1 != null) || oia.W0) && oia.v1.size() > 1) {
                if (ConnectionsManager.getInstance(i2).getConnectionState() == 4) {
                    if (!this.a) {
                        pm.i3(nv8Var, ((Integer) d.get(oia.X0)).intValue() * 1000);
                        return;
                    }
                    return;
                }
                pm.r(nv8Var);
            }
        }
    }
}
