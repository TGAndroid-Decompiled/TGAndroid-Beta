package defpackage;

import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLMethod;
public final class g4b {
    public boolean a;
    public String b;
    public long c;
    public ll1 d;
    public ll1 e;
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

    public g4b(String str, int i) {
        this.j = str;
        this.i = i;
    }

    public final void a(int i, int i2, int i3, qjf qjfVar) {
        if (!this.k) {
            this.k = true;
            ?? tLMethod = new TLMethod();
            tLMethod.token = this.f;
            ConnectionsManager.getInstance(i).bindRequestToGuid(ConnectionsManager.getInstance(i).sendRequest(tLMethod, new boa(this, qjfVar, (byte) 8), null, null, 0, i3, 1, true), i2);
        }
    }
}
