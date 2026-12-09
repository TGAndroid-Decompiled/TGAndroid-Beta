package defpackage;

import java.util.ArrayList;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.tl.TL_account;
public final class h51 {
    public static volatile h51[] g = new h51[4];
    public static final Object[] h = new Object[4];
    public final int a;
    public long b;
    public TL_account.connectedBots c;
    public final ArrayList d = new ArrayList();
    public boolean e;
    public boolean f;

    static {
        for (int i = 0; i < 4; i++) {
            h[i] = new Object();
        }
    }

    public h51(int i) {
        this.a = i;
    }

    public static h51 a(int i) {
        h51 h51Var;
        h51 h51Var2 = g[i];
        if (h51Var2 == null) {
            synchronized (h[i]) {
                h51Var = g[i];
                if (h51Var == null) {
                    h51[] h51VarArr = g;
                    h51 h51Var3 = new h51(i);
                    h51VarArr[i] = h51Var3;
                    h51Var = h51Var3;
                }
            }
            return h51Var;
        }
        return h51Var2;
    }

    public final void b() {
        this.f = false;
        c(null);
    }

    public final void c(glc glcVar) {
        boolean z;
        if (glcVar != null) {
            this.d.add(glcVar);
        }
        if (!this.e) {
            if (System.currentTimeMillis() - this.b <= 60000 && (z = this.f)) {
                if (z) {
                    d();
                    return;
                }
                return;
            }
            this.e = true;
            ConnectionsManager.getInstance(this.a).sendRequest(new TL_account.getConnectedBots(), new tf(this, (byte) 8));
        }
    }

    public final void d() {
        int i = 0;
        while (true) {
            ArrayList arrayList = this.d;
            if (i < arrayList.size()) {
                if (arrayList.get(i) != null) {
                    ((glc) arrayList.get(i)).a(this.c);
                }
                i++;
            } else {
                arrayList.clear();
                dv7.f(this.a).k(dv7.d4, new Object[0]);
                return;
            }
        }
    }
}
