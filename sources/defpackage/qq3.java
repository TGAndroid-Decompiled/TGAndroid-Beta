package defpackage;

import java.util.ArrayList;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLMethod;
public final class qq3 {
    public final int a;
    public final nq3 b;
    public boolean c;
    public boolean d;
    public boolean e;
    public long f;
    public String g;
    public final ArrayList h = new ArrayList();
    public boolean i = false;

    public qq3(int i, nq3 nq3Var) {
        this.a = i;
        this.b = nq3Var;
    }

    public final void a() {
        if (!this.c && !this.e) {
            this.c = true;
            boolean z = this.d;
            int i = this.a;
            if (!z) {
                pq3 pq3Var = new pq3(this, (byte) 0);
                at7 b0 = at7.b0(i);
                b0.a.b(new p33(this, b0, pq3Var, (byte) 5));
                return;
            }
            ?? tLMethod = new TLMethod();
            tLMethod.limit = 20;
            String str = this.g;
            if (str == null) {
                str = "";
            }
            tLMethod.offset = str;
            ConnectionsManager.getInstance(i).sendRequest(tLMethod, new sg(this, (byte) 18));
        }
    }
}
