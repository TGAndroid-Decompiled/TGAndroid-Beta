package defpackage;

import java.util.ArrayList;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.tl.TL_bots;
public final class rm3 {
    public final int a;
    public final nm3 b;
    public boolean c;
    public boolean d;
    public boolean e;
    public long f;
    public String g;
    public final ArrayList h = new ArrayList();
    public boolean i = false;

    public rm3(int i, nm3 nm3Var) {
        this.a = i;
        this.b = nm3Var;
    }

    public final void a() {
        if (!this.c && !this.e) {
            this.c = true;
            boolean z = this.d;
            int i = this.a;
            if (!z) {
                qm3 qm3Var = new qm3(this, (byte) 0);
                zk7 a0 = zk7.a0(i);
                a0.a.b(new d13(this, a0, qm3Var, (byte) 5));
                return;
            }
            TL_bots.getPopularAppBots getpopularappbots = new TL_bots.getPopularAppBots();
            getpopularappbots.limit = 20;
            String str = this.g;
            if (str == null) {
                str = "";
            }
            getpopularappbots.offset = str;
            ConnectionsManager.getInstance(i).sendRequest(getpopularappbots, new sf(this, (byte) 18));
        }
    }
}
