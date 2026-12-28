package defpackage;

import java.util.Arrays;
import java.util.Collection;
import java.util.Iterator;
import java.util.ServiceConfigurationError;
public abstract class lz2 {
    public static final Collection a;

    static {
        try {
            Iterator it = Arrays.asList(new kl()).iterator();
            it.getClass();
            a = qga.a(new kv2(new rga(it, (byte) 1)));
        } catch (Throwable th) {
            throw new ServiceConfigurationError(th.getMessage(), th);
        }
    }
}
