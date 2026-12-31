package defpackage;

import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.TLObject;
public final class bba {
    public String a;
    public String b;
    public boolean c;
    public String d;
    public boolean e;
    public r6c f;
    public bmf g;

    public final void a(int i, k1c k1cVar, Runnable runnable) {
        ?? tLMethod = new TLMethod();
        tLMethod.peer = new TLObject();
        v2c v2cVar = new v2c();
        tLMethod.media = v2cVar;
        v2cVar.file = k1cVar;
        v2cVar.mime_type = this.d;
        ConnectionsManager.getInstance(i).sendRequest(tLMethod, new aba(this, runnable), 2);
    }
}
