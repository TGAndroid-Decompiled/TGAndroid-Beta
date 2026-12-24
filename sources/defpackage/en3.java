package defpackage;

import java.util.ArrayList;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tlgen.TLMethod_bots_getPopularAppBots;
public final class en3 {
    public final int a;
    public final bn3 b;
    public boolean c;
    public boolean d;
    public boolean e;
    public long f;
    public String g;
    public final ArrayList h = new ArrayList();
    public boolean i = false;

    public en3(int i, bn3 bn3Var) {
        this.a = i;
        this.b = bn3Var;
    }

    public final void a() {
        if (!this.c && !this.e) {
            this.c = true;
            boolean z = this.d;
            int i = this.a;
            if (!z) {
                dn3 dn3Var = new dn3(this, (byte) 0);
                en7 a0 = en7.a0(i);
                a0.a.b(new n13(this, a0, dn3Var, (byte) 5));
                return;
            }
            TLMethod_bots_getPopularAppBots tLMethod_bots_getPopularAppBots = new TLMethod_bots_getPopularAppBots();
            tLMethod_bots_getPopularAppBots.limit = 20;
            String str = this.g;
            if (str == null) {
                str = "";
            }
            tLMethod_bots_getPopularAppBots.offset = str;
            ConnectionsManager.getInstance(i).sendRequest(tLMethod_bots_getPopularAppBots, new tf(this, (byte) 18));
        }
    }
}
