package defpackage;

import android.content.SharedPreferences;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import org.telegram.tgnet.ConnectionsManager;
public final class k89 implements tw7 {
    public static final k89 c;
    public static final List d;
    public boolean a;
    public j69 b;

    static {
        ?? obj = new Object();
        obj.b = new j69(obj, (byte) 2);
        c = obj;
        d = Arrays.asList(5, 10, 15, 30, 60);
    }

    public final void a() {
        this.a = false;
        if (hqa.X0) {
            ArrayList arrayList = new ArrayList(hqa.w1);
            Collections.sort(arrayList, new wt7((byte) 16));
            int size = arrayList.size();
            int i = 0;
            while (i < size) {
                Object obj = arrayList.get(i);
                i++;
                gqa gqaVar = (gqa) obj;
                if (gqaVar != hqa.y1 && !gqaVar.c && gqaVar.d) {
                    SharedPreferences.Editor edit = pk7.e1().edit();
                    edit.putBoolean("proxy_enabled", true);
                    gqaVar.a.i(edit);
                    edit.apply();
                    hqa.y1 = gqaVar;
                    xw7.e().k(xw7.I4, new Object[0]);
                    xw7.e().k(xw7.K4, new Object[0]);
                    ConnectionsManager.setProxySettings(true, hqa.y1.a);
                    return;
                }
            }
        }
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        j69 j69Var = this.b;
        if (i == xw7.J4) {
            boolean z = hqa.a;
            if (pk7.e1().getBoolean("proxy_enabled", false) && hqa.y1 != null && hqa.X0 && hqa.w1.size() > 1 && this.a) {
                a();
            }
        } else if (i == xw7.I4) {
            bm.r(j69Var);
        } else if (i == xw7.V1 && i2 == znc.t0) {
            boolean z2 = hqa.a;
            if (((pk7.e1().getBoolean("proxy_enabled", false) && hqa.y1 != null) || hqa.X0) && hqa.w1.size() > 1) {
                if (ConnectionsManager.getInstance(i2).getConnectionState() == 4) {
                    if (!this.a) {
                        bm.h3(j69Var, ((Integer) d.get(hqa.Y0)).intValue() * 1000);
                        return;
                    }
                    return;
                }
                bm.r(j69Var);
            }
        }
    }
}
