package defpackage;

import java.util.Arrays;
import java.util.Collection;
import java.util.Iterator;
import java.util.ServiceConfigurationError;
public abstract class e03 {
    public static final Collection a;

    static {
        try {
            Iterator it = Arrays.asList(new yk()).iterator();
            it.getClass();
            a = jja.a(new zv2(new kja(it, (byte) 1)));
        } catch (Throwable th) {
            throw new ServiceConfigurationError(th.getMessage(), th);
        }
    }
}
