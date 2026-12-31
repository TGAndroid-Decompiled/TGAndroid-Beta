package defpackage;

import java.util.ArrayList;
import org.telegram.tgnet.ConnectionsManager;
public final class e51 {
    public static volatile e51[] g = new e51[4];
    public static final Object[] h = new Object[4];
    public final int a;
    public long b;
    public aed c;
    public final ArrayList d = new ArrayList();
    public boolean e;
    public boolean f;

    static {
        for (int i = 0; i < 4; i++) {
            h[i] = new Object();
        }
    }

    public e51(int i) {
        this.a = i;
    }

    public static e51 a(int i) {
        e51 e51Var;
        e51 e51Var2 = g[i];
        if (e51Var2 == null) {
            synchronized (h[i]) {
                e51Var = g[i];
                if (e51Var == null) {
                    e51[] e51VarArr = g;
                    e51 e51Var3 = new e51(i);
                    e51VarArr[i] = e51Var3;
                    e51Var = e51Var3;
                }
            }
            return e51Var;
        }
        return e51Var2;
    }

    public final void b() {
        this.f = false;
        c(null);
    }

    public final void c(yjf yjfVar) {
        boolean z;
        if (yjfVar != null) {
            this.d.add(yjfVar);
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
            ConnectionsManager.getInstance(this.a).sendRequest(new ewd((byte) 5), new hg(this, (byte) 8));
        }
    }

    public final void d() {
        int i = 0;
        while (true) {
            ArrayList arrayList = this.d;
            if (i < arrayList.size()) {
                if (arrayList.get(i) != null) {
                    ((yjf) arrayList.get(i)).a(this.c);
                }
                i++;
            } else {
                arrayList.clear();
                ws7.f(this.a).k(ws7.h4, new Object[0]);
                return;
            }
        }
    }
}
