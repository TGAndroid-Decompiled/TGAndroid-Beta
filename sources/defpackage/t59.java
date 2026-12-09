package defpackage;

import android.content.SharedPreferences;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import org.telegram.tgnet.ConnectionsManager;
public final class t59 implements zu7 {
    public static final t59 c;
    public static final List d;
    public boolean a;
    public o39 b;

    static {
        ?? obj = new Object();
        obj.b = new o39(obj, (byte) 3);
        c = obj;
        d = Arrays.asList(5, 10, 15, 30, 60);
    }

    public final void a() {
        this.a = false;
        if (bna.V0) {
            ArrayList arrayList = new ArrayList(bna.u1);
            Collections.sort(arrayList, new bs7((byte) 14));
            int size = arrayList.size();
            int i = 0;
            while (i < size) {
                Object obj = arrayList.get(i);
                i++;
                ana anaVar = (ana) obj;
                if (anaVar != bna.w1 && !anaVar.c && anaVar.d) {
                    SharedPreferences.Editor edit = xi7.e1().edit();
                    edit.putBoolean("proxy_enabled", true);
                    anaVar.a.i(edit);
                    edit.apply();
                    bna.w1 = anaVar;
                    dv7.e().k(dv7.F4, new Object[0]);
                    dv7.e().k(dv7.H4, new Object[0]);
                    ConnectionsManager.setProxySettings(true, bna.w1.a);
                    return;
                }
            }
        }
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        o39 o39Var = this.b;
        if (i == dv7.G4) {
            boolean z = bna.a;
            if (xi7.e1().getBoolean("proxy_enabled", false) && bna.w1 != null && bna.V0 && bna.u1.size() > 1 && this.a) {
                a();
            }
        } else if (i == dv7.F4) {
            bm.r(o39Var);
        } else if (i == dv7.V1 && i2 == njc.t0) {
            boolean z2 = bna.a;
            if (((xi7.e1().getBoolean("proxy_enabled", false) && bna.w1 != null) || bna.V0) && bna.u1.size() > 1) {
                if (ConnectionsManager.getInstance(i2).getConnectionState() == 4) {
                    if (!this.a) {
                        bm.g3(o39Var, ((Integer) d.get(bna.W0)).intValue() * 1000);
                        return;
                    }
                    return;
                }
                bm.r(o39Var);
            }
        }
    }
}
