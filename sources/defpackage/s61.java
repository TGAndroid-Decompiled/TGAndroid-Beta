package defpackage;

import java.util.ArrayList;
import org.telegram.tgnet.ConnectionsManager;
public final class s61 {
    public static volatile s61[] g = new s61[4];
    public static final Object[] h = new Object[4];
    public final int a;
    public long b;
    public zgc c;
    public final ArrayList d = new ArrayList();
    public boolean e;
    public boolean f;

    static {
        for (int i = 0; i < 4; i++) {
            h[i] = new Object();
        }
    }

    public s61(int i) {
        this.a = i;
    }

    public static s61 a(int i) {
        s61 s61Var;
        s61 s61Var2 = g[i];
        if (s61Var2 == null) {
            synchronized (h[i]) {
                s61Var = g[i];
                if (s61Var == null) {
                    s61[] s61VarArr = g;
                    s61 s61Var3 = new s61(i);
                    s61VarArr[i] = s61Var3;
                    s61Var = s61Var3;
                }
            }
            return s61Var;
        }
        return s61Var2;
    }

    public final void b() {
        this.f = false;
        c(null);
    }

    public final void c(qhe qheVar) {
        boolean z;
        if (qheVar != null) {
            this.d.add(qheVar);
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
            ConnectionsManager.getInstance(this.a).sendRequest(new asc((byte) 3), new sg(this, (byte) 8));
        }
    }

    public final void d() {
        int i = 0;
        while (true) {
            ArrayList arrayList = this.d;
            if (i < arrayList.size()) {
                if (arrayList.get(i) != null) {
                    ((qhe) arrayList.get(i)).a(this.c);
                }
                i++;
            } else {
                arrayList.clear();
                e38.f(this.a).k(e38.h4, new Object[0]);
                return;
            }
        }
    }
}
