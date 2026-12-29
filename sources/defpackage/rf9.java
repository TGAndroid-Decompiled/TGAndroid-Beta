package defpackage;

import java.util.ArrayList;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLMethod;
public final class rf9 {
    public final int a;
    public final g8c b;
    public final int c;
    public final byte[] d;
    public final gz8 e;
    public final ubf f;
    public String g;
    public boolean h;
    public boolean i;
    public final ArrayList j = new ArrayList();

    public rf9(int i, g8c g8cVar, int i2, byte[] bArr, gz8 gz8Var, ubf ubfVar) {
        this.a = i;
        this.b = g8cVar;
        this.c = i2;
        this.d = bArr;
        this.e = gz8Var;
        this.f = ubfVar;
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
            ConnectionsManager.getInstance(this.a).sendRequestTyped(tLMethod, new lc((byte) 0), new mf9(this, (byte) 1));
        }
    }
}
