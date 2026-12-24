package defpackage;

import java.util.ArrayList;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.tl.TL_payments;
import org.telegram.tlgen.TLMethod_payments_getConnectedStarRefBots;
public final class dw0 {
    public final int a;
    public final long b;
    public int c;
    public boolean d;
    public final ArrayList e = new ArrayList();
    public long f;
    public boolean g;
    public boolean h;
    public int i;

    public dw0(int i, long j) {
        this.g = false;
        this.h = false;
        this.a = i;
        this.b = j;
        if (System.currentTimeMillis() - this.f > 900000) {
            this.c = 0;
            this.h = false;
            this.d = false;
            if (this.i != 0) {
                ConnectionsManager.getInstance(i).cancelRequest(this.i, true);
                this.i = 0;
            }
            this.g = false;
            a();
        }
    }

    public final void a() {
        if (!this.g && !this.h && !this.d) {
            this.f = System.currentTimeMillis();
            this.g = true;
            TLMethod_payments_getConnectedStarRefBots tLMethod_payments_getConnectedStarRefBots = new TLMethod_payments_getConnectedStarRefBots();
            int i = this.a;
            tLMethod_payments_getConnectedStarRefBots.peer = pq7.v1(i).m1(this.b);
            tLMethod_payments_getConnectedStarRefBots.limit = 20;
            ArrayList arrayList = this.e;
            if (!arrayList.isEmpty()) {
                TL_payments.connectedBotStarRef connectedbotstarref = (TL_payments.connectedBotStarRef) y50.g(1, arrayList);
                tLMethod_payments_getConnectedStarRefBots.flags |= 4;
                tLMethod_payments_getConnectedStarRefBots.offset_date = connectedbotstarref.date;
                tLMethod_payments_getConnectedStarRefBots.offset_link = connectedbotstarref.url;
            }
            this.i = ConnectionsManager.getInstance(i).sendRequest(tLMethod_payments_getConnectedStarRefBots, new ug(this, (byte) 6));
        }
    }
}
