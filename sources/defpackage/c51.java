package defpackage;

import java.util.ArrayList;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.tl.TL_account;
public final class c51 {
    public static volatile c51[] g = new c51[4];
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

    public c51(int i) {
        this.a = i;
    }

    public static c51 a(int i) {
        c51 c51Var;
        c51 c51Var2 = g[i];
        if (c51Var2 == null) {
            synchronized (h[i]) {
                c51Var = g[i];
                if (c51Var == null) {
                    c51[] c51VarArr = g;
                    c51 c51Var3 = new c51(i);
                    c51VarArr[i] = c51Var3;
                    c51Var = c51Var3;
                }
            }
            return c51Var;
        }
        return c51Var2;
    }

    public final void b() {
        this.f = false;
        c(null);
    }

    public final void c(mkc mkcVar) {
        boolean z;
        if (mkcVar != null) {
            this.d.add(mkcVar);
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
            ConnectionsManager.getInstance(this.a).sendRequest(new TL_account.getConnectedBots(), new nf(this, (byte) 8));
        }
    }

    public final void d() {
        int i = 0;
        while (true) {
            ArrayList arrayList = this.d;
            if (i < arrayList.size()) {
                if (arrayList.get(i) != null) {
                    ((mkc) arrayList.get(i)).a(this.c);
                }
                i++;
            } else {
                arrayList.clear();
                yt7.f(this.a).k(yt7.d4, new Object[0]);
                return;
            }
        }
    }
}
