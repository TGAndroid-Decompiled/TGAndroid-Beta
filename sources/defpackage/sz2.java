package defpackage;

import java.util.Arrays;
import java.util.Collection;
import java.util.Iterator;
import java.util.ServiceConfigurationError;
public abstract class sz2 {
    public static final Collection a;

    static {
        try {
            Iterator it = Arrays.asList(new sk()).iterator();
            it.getClass();
            a = pfa.a(new lv2(new qfa(it, (byte) 1)));
        } catch (Throwable th) {
            throw new ServiceConfigurationError(th.getMessage(), th);
        }
    }
}
