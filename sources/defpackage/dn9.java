package defpackage;

import java.util.ArrayList;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.TLRPC;
public final class dn9 {
    public final int a;
    public final TLRPC.InputPeer b;
    public final int c;
    public final byte[] d;
    public final d99 e;
    public final qhe f;
    public String g;
    public boolean h;
    public boolean i;
    public final ArrayList j = new ArrayList();

    public dn9(int i, TLRPC.InputPeer inputPeer, int i2, byte[] bArr, d99 d99Var, qhe qheVar) {
        this.a = i;
        this.b = inputPeer;
        this.c = i2;
        this.d = bArr;
        this.e = d99Var;
        this.f = qheVar;
    }

    public final void a() {
        int i;
        if (!this.h && !this.i) {
            this.i = true;
            ?? tLMethod = new TLMethod();
            String str = this.g;
            if (str != null) {
                i = 10;
            } else {
                i = 15;
            }
            tLMethod.limit = i;
            tLMethod.peer = this.b;
            tLMethod.id = this.c;
            tLMethod.option = this.d;
            tLMethod.offset = str;
            ConnectionsManager.getInstance(this.a).sendRequestTyped(tLMethod, new oc((byte) 0), new ym9(this, (byte) 1));
        }
    }
}
