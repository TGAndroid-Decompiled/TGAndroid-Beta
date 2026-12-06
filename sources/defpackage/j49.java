package defpackage;

import android.content.SharedPreferences;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import org.telegram.tgnet.ConnectionsManager;
public final class j49 implements ut7 {
    public static final j49 c;
    public static final List d;
    public boolean a;
    public dk8 b;

    static {
        ?? obj = new Object();
        obj.b = new dk8(obj, (byte) 28);
        c = obj;
        d = Arrays.asList(5, 10, 15, 30, 60);
    }

    public final void a() {
        this.a = false;
        if (fma.V0) {
            ArrayList arrayList = new ArrayList(fma.u1);
            Collections.sort(arrayList, new ir7((byte) 13));
            int size = arrayList.size();
            int i = 0;
            while (i < size) {
                Object obj = arrayList.get(i);
                i++;
                ema emaVar = (ema) obj;
                if (emaVar != fma.w1 && !emaVar.c && emaVar.d) {
                    SharedPreferences.Editor edit = qh7.e1().edit();
                    edit.putBoolean("proxy_enabled", true);
                    emaVar.a.i(edit);
                    edit.apply();
                    fma.w1 = emaVar;
                    yt7.e().k(yt7.F4, new Object[0]);
                    yt7.e().k(yt7.H4, new Object[0]);
                    ConnectionsManager.setProxySettings(true, fma.w1.a);
                    return;
                }
            }
        }
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        dk8 dk8Var = this.b;
        if (i == yt7.G4) {
            boolean z = fma.a;
            if (qh7.e1().getBoolean("proxy_enabled", false) && fma.w1 != null && fma.V0 && fma.u1.size() > 1 && this.a) {
                a();
            }
        } else if (i == yt7.F4) {
            ul.r(dk8Var);
        } else if (i == yt7.V1 && i2 == uic.t0) {
            boolean z2 = fma.a;
            if (((qh7.e1().getBoolean("proxy_enabled", false) && fma.w1 != null) || fma.V0) && fma.u1.size() > 1) {
                if (ConnectionsManager.getInstance(i2).getConnectionState() == 4) {
                    if (!this.a) {
                        ul.f3(dk8Var, ((Integer) d.get(fma.W0)).intValue() * 1000);
                        return;
                    }
                    return;
                }
                ul.r(dk8Var);
            }
        }
    }
}
