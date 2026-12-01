package defpackage;

import android.content.SharedPreferences;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import org.telegram.tgnet.ConnectionsManager;
public final class a29 implements jr7 {
    public static final a29 c;
    public static final List d;
    public boolean a;
    public dl8 b;

    static {
        ?? obj = new Object();
        obj.b = new dl8(obj, (byte) 22);
        c = obj;
        d = Arrays.asList(5, 10, 15, 30, 60);
    }

    public final void a() {
        this.a = false;
        if (vja.W0) {
            ArrayList arrayList = new ArrayList(vja.v1);
            Collections.sort(arrayList, new yp7((byte) 12));
            int size = arrayList.size();
            int i = 0;
            while (i < size) {
                Object obj = arrayList.get(i);
                i++;
                uja ujaVar = (uja) obj;
                if (ujaVar != vja.x1 && !ujaVar.c && ujaVar.d) {
                    SharedPreferences.Editor edit = fg7.e1().edit();
                    edit.putBoolean("proxy_enabled", true);
                    ujaVar.a.i(edit);
                    edit.apply();
                    vja.x1 = ujaVar;
                    nr7.e().k(nr7.D4, new Object[0]);
                    nr7.e().k(nr7.F4, new Object[0]);
                    ConnectionsManager.setProxySettings(true, vja.x1.a);
                    return;
                }
            }
        }
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        dl8 dl8Var = this.b;
        if (i == nr7.E4) {
            boolean z = vja.a;
            if (fg7.e1().getBoolean("proxy_enabled", false) && vja.x1 != null && vja.W0 && vja.v1.size() > 1 && this.a) {
                a();
            }
        } else if (i == nr7.D4) {
            gl.r(dl8Var);
        } else if (i == nr7.T1 && i2 == bgc.t0) {
            boolean z2 = vja.a;
            if (((fg7.e1().getBoolean("proxy_enabled", false) && vja.x1 != null) || vja.W0) && vja.v1.size() > 1) {
                if (ConnectionsManager.getInstance(i2).getConnectionState() == 4) {
                    if (!this.a) {
                        gl.e3(dl8Var, ((Integer) d.get(vja.X0)).intValue() * 1000);
                        return;
                    }
                    return;
                }
                gl.r(dl8Var);
            }
        }
    }
}
