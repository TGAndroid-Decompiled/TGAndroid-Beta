package defpackage;

import java.util.ArrayList;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.tl.TL_account;
public final class k41 {
    public static volatile k41[] g = new k41[4];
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

    public k41(int i) {
        this.a = i;
    }

    public static k41 a(int i) {
        k41 k41Var;
        k41 k41Var2 = g[i];
        if (k41Var2 == null) {
            synchronized (h[i]) {
                k41Var = g[i];
                if (k41Var == null) {
                    k41[] k41VarArr = g;
                    k41 k41Var3 = new k41(i);
                    k41VarArr[i] = k41Var3;
                    k41Var = k41Var3;
                }
            }
            return k41Var;
        }
        return k41Var2;
    }

    public final void b() {
        this.f = false;
        c(null);
    }

    public final void c(vhc vhcVar) {
        boolean z;
        if (vhcVar != null) {
            this.d.add(vhcVar);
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
            ConnectionsManager.getInstance(this.a).sendRequest(new TL_account.getConnectedBots(), new xe(this, (byte) 8));
        }
    }

    public final void d() {
        int i = 0;
        while (true) {
            ArrayList arrayList = this.d;
            if (i < arrayList.size()) {
                if (arrayList.get(i) != null) {
                    ((vhc) arrayList.get(i)).a(this.c);
                }
                i++;
            } else {
                arrayList.clear();
                or7.f(this.a).k(or7.b4, new Object[0]);
                return;
            }
        }
    }
}
