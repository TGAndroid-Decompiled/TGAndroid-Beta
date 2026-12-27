package defpackage;

import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLMethod;
public final class rkb {
    public boolean a;
    public String b;
    public long c;
    public on1 d;
    public on1 e;
    public String f;
    public String g;
    public boolean h;
    public final byte i;
    public final String j;
    public boolean k;
    public boolean l;
    public boolean m;
    public boolean n;
    public boolean o;

    public rkb(String str, int i) {
        this.j = str;
        this.i = i;
    }

    public final void a(int i, int i2, int i3, ihe iheVar) {
        if (!this.k) {
            this.k = true;
            ?? tLMethod = new TLMethod();
            tLMethod.token = this.f;
            ConnectionsManager.getInstance(i).bindRequestToGuid(ConnectionsManager.getInstance(i).sendRequest(tLMethod, new x3b(this, iheVar, (byte) 8), null, null, 0, i3, 1, true), i2);
        }
    }
}
