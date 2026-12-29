package defpackage;

import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLMethod;
public final class fbb {
    public boolean a;
    public String b;
    public long c;
    public em1 d;
    public em1 e;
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

    public fbb(String str, int i) {
        this.j = str;
        this.i = i;
    }

    public final void a(int i, int i2, int i3, mbf mbfVar) {
        if (!this.k) {
            this.k = true;
            ?? tLMethod = new TLMethod();
            tLMethod.token = this.f;
            ConnectionsManager.getInstance(i).bindRequestToGuid(ConnectionsManager.getInstance(i).sendRequest(tLMethod, new sua(this, mbfVar, (byte) 8), null, null, 0, i3, 1, true), i2);
        }
    }
}
