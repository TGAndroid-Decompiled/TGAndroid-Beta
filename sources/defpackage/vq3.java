package defpackage;

import java.util.ArrayList;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tlgen.TLMethod_bots_getPopularAppBots;
public final class vq3 {
    public final int a;
    public final sq3 b;
    public boolean c;
    public boolean d;
    public boolean e;
    public long f;
    public String g;
    public final ArrayList h = new ArrayList();
    public boolean i = false;

    public vq3(int i, sq3 sq3Var) {
        this.a = i;
        this.b = sq3Var;
    }

    public final void a() {
        if (!this.c && !this.e) {
            this.c = true;
            boolean z = this.d;
            int i = this.a;
            if (!z) {
                uq3 uq3Var = new uq3(this, (byte) 0);
                qs7 a0 = qs7.a0(i);
                a0.a.b(new v33(this, a0, uq3Var, (byte) 5));
                return;
            }
            TLMethod_bots_getPopularAppBots tLMethod_bots_getPopularAppBots = new TLMethod_bots_getPopularAppBots();
            tLMethod_bots_getPopularAppBots.limit = 20;
            String str = this.g;
            if (str == null) {
                str = "";
            }
            tLMethod_bots_getPopularAppBots.offset = str;
            ConnectionsManager.getInstance(i).sendRequest(tLMethod_bots_getPopularAppBots, new ug(this, (byte) 18));
        }
    }
}
