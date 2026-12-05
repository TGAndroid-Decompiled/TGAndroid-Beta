package defpackage;

import java.util.Arrays;
import java.util.Collection;
import java.util.Iterator;
import java.util.ServiceConfigurationError;
public abstract class nz2 {
    public static final Collection a;

    static {
        try {
            Iterator it = Arrays.asList(new mk()).iterator();
            it.getClass();
            a = efa.a(new hv2(new ffa(it, (byte) 1)));
        } catch (Throwable th) {
            throw new ServiceConfigurationError(th.getMessage(), th);
        }
    }
}
