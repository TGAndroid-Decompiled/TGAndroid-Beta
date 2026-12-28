package defpackage;

import java.util.ArrayList;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLMethod;
public final class qn3 {
    public final int a;
    public final nn3 b;
    public boolean c;
    public boolean d;
    public boolean e;
    public long f;
    public String g;
    public final ArrayList h = new ArrayList();
    public boolean i = false;

    public qn3(int i, nn3 nn3Var) {
        this.a = i;
        this.b = nn3Var;
    }

    public final void a() {
        if (!this.c && !this.e) {
            this.c = true;
            boolean z = this.d;
            int i = this.a;
            if (!z) {
                pn3 pn3Var = new pn3(this, (byte) 0);
                xl7 b0 = xl7.b0(i);
                b0.a.b(new u03(this, b0, pn3Var, (byte) 5));
                return;
            }
            ?? tLMethod = new TLMethod();
            tLMethod.limit = 20;
            String str = this.g;
            if (str == null) {
                str = "";
            }
            tLMethod.offset = str;
            ConnectionsManager.getInstance(i).sendRequest(tLMethod, new fg(this, (byte) 18));
        }
    }
}
