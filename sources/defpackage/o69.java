package defpackage;

import android.content.SharedPreferences;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import org.telegram.tgnet.ConnectionsManager;
public final class o69 implements ov7 {
    public static final o69 c;
    public static final List d;
    public boolean a;
    public j49 b;

    static {
        ?? obj = new Object();
        obj.b = new j49(obj, (byte) 3);
        c = obj;
        d = Arrays.asList(5, 10, 15, 30, 60);
    }

    public final void a() {
        this.a = false;
        if (hoa.W0) {
            ArrayList arrayList = new ArrayList(hoa.v1);
            Collections.sort(arrayList, new os7((byte) 14));
            int size = arrayList.size();
            int i = 0;
            while (i < size) {
                Object obj = arrayList.get(i);
                i++;
                goa goaVar = (goa) obj;
                if (goaVar != hoa.x1 && !goaVar.c && goaVar.d) {
                    SharedPreferences.Editor edit = mj7.e1().edit();
                    edit.putBoolean("proxy_enabled", true);
                    goaVar.a.i(edit);
                    edit.apply();
                    hoa.x1 = goaVar;
                    sv7.e().k(sv7.F4, new Object[0]);
                    sv7.e().k(sv7.H4, new Object[0]);
                    ConnectionsManager.setProxySettings(true, hoa.x1.a);
                    return;
                }
            }
        }
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        j49 j49Var = this.b;
        if (i == sv7.G4) {
            boolean z = hoa.a;
            if (mj7.e1().getBoolean("proxy_enabled", false) && hoa.x1 != null && hoa.W0 && hoa.v1.size() > 1 && this.a) {
                a();
            }
        } else if (i == sv7.F4) {
            bm.r(j49Var);
        } else if (i == sv7.V1 && i2 == glc.t0) {
            boolean z2 = hoa.a;
            if (((mj7.e1().getBoolean("proxy_enabled", false) && hoa.x1 != null) || hoa.W0) && hoa.v1.size() > 1) {
                if (ConnectionsManager.getInstance(i2).getConnectionState() == 4) {
                    if (!this.a) {
                        bm.g3(j49Var, ((Integer) d.get(hoa.X0)).intValue() * 1000);
                        return;
                    }
                    return;
                }
                bm.r(j49Var);
            }
        }
    }
}
