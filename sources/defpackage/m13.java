package defpackage;

import java.util.Arrays;
import java.util.Collection;
import java.util.Iterator;
import java.util.ServiceConfigurationError;
public abstract class m13 {
    public static final Collection a;

    static {
        try {
            Iterator it = Arrays.asList(new zk()).iterator();
            it.getClass();
            a = kpa.a(new hx2(new lpa(it, (byte) 1)));
        } catch (Throwable th) {
            throw new ServiceConfigurationError(th.getMessage(), th);
        }
    }
}
