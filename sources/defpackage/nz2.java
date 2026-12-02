package defpackage;

import java.util.Arrays;
import java.util.Collection;
import java.util.Iterator;
import java.util.ServiceConfigurationError;
public abstract class nz2 {
    public static final Collection a;

    static {
        try {
            Iterator it = Arrays.asList(new lk()).iterator();
            it.getClass();
            a = xda.a(new hv2(new yda(it, (byte) 1)));
        } catch (Throwable th) {
            throw new ServiceConfigurationError(th.getMessage(), th);
        }
    }
}
