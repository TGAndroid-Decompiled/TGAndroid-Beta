package defpackage;

import java.util.ArrayList;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLMethod;
public final class am3 {
    public final int a;
    public final xl3 b;
    public boolean c;
    public boolean d;
    public boolean e;
    public long f;
    public String g;
    public final ArrayList h = new ArrayList();
    public boolean i = false;

    public am3(int i, xl3 xl3Var) {
        this.a = i;
        this.b = xl3Var;
    }

    public final void a() {
        if (!this.c && !this.e) {
            this.c = true;
            boolean z = this.d;
            int i = this.a;
            if (!z) {
                zl3 zl3Var = new zl3(this, (byte) 0);
                wi7 c0 = wi7.c0(i);
                c0.a.b(new ov2(this, c0, zl3Var, (byte) 6));
                return;
            }
            ?? tLMethod = new TLMethod();
            tLMethod.limit = 20;
            String str = this.g;
            if (str == null) {
                str = "";
            }
            tLMethod.offset = str;
            ConnectionsManager.getInstance(i).sendRequest(tLMethod, new hg(this, (byte) 18));
        }
    }
}
