package defpackage;

import java.util.function.IntSupplier;
import org.telegram.tgnet.ConnectionsManager;
public final class rr implements IntSupplier {
    public final byte a;
    public final Object b;

    public rr(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override
    public final int getAsInt() {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                return ((tr) obj).v3.f() << 1;
            case 1:
                return ((tr) obj).x3.f() << 1;
            case 2:
                if (!ConnectionsManager.getInstance(((tr) obj).b).isTestBackend()) {
                    return 20;
                }
                return 5;
            case 3:
                if (!ConnectionsManager.getInstance(((tr) obj).b).isTestBackend()) {
                    return 20;
                }
                return 5;
            case 4:
                if (ConnectionsManager.getInstance(((tr) obj).b).isTestBackend()) {
                    return 5;
                }
                return 100;
            case 5:
                if (ConnectionsManager.getInstance(((tr) obj).b).isTestBackend()) {
                    return 10;
                }
                return 30;
            default:
                return mo2.f(((ow9) obj).U, -1290001879, 1375731712);
        }
    }
}
