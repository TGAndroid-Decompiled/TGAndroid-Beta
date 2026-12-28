package defpackage;

import java.util.HashSet;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLMethod;
public final class aj7 {
    public final int a;
    public final HashSet b = new HashSet();
    public boolean c;
    public boolean d;

    public aj7(int i) {
        this.a = i;
        if (!this.c && !this.d) {
            this.c = true;
            ?? tLMethod = new TLMethod();
            tLMethod.hash = 0L;
            ConnectionsManager.getInstance(i).sendRequest(tLMethod, new wj5(this, (byte) 11));
        }
    }
}
