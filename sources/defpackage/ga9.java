package defpackage;

import java.util.ArrayList;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLMethod;
public final class ga9 {
    public final int a;
    public final h4c b;
    public final int c;
    public final byte[] d;
    public final nv8 e;
    public final yjf f;
    public String g;
    public boolean h;
    public boolean i;
    public final ArrayList j = new ArrayList();

    public ga9(int i, h4c h4cVar, int i2, byte[] bArr, nv8 nv8Var, yjf yjfVar) {
        this.a = i;
        this.b = h4cVar;
        this.c = i2;
        this.d = bArr;
        this.e = nv8Var;
        this.f = yjfVar;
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
            ConnectionsManager.getInstance(this.a).sendRequestTyped(tLMethod, new mc((byte) 0), new ba9(this, (byte) 1));
        }
    }
}
