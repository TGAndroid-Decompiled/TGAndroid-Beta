package defpackage;

import java.util.ArrayList;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.tl.TL_bots;
public final class vk3 {
    public final int a;
    public final rk3 b;
    public boolean c;
    public boolean d;
    public boolean e;
    public long f;
    public String g;
    public final ArrayList h = new ArrayList();
    public boolean i = false;

    public vk3(int i, rk3 rk3Var) {
        this.a = i;
        this.b = rk3Var;
    }

    public final void a() {
        if (!this.c && !this.e) {
            this.c = true;
            boolean z = this.d;
            int i = this.a;
            if (!z) {
                uk3 uk3Var = new uk3(this, (byte) 0);
                rg7 a0 = rg7.a0(i);
                a0.a.c(new lv2(this, a0, uk3Var, (byte) 7));
                return;
            }
            TL_bots.getPopularAppBots getpopularappbots = new TL_bots.getPopularAppBots();
            getpopularappbots.limit = 20;
            String str = this.g;
            if (str == null) {
                str = "";
            }
            getpopularappbots.offset = str;
            ConnectionsManager.getInstance(i).sendRequest(getpopularappbots, new xe(this, (byte) 18));
        }
    }
}
