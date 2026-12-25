package defpackage;

import java.util.Arrays;
import java.util.Collection;
import java.util.Iterator;
import java.util.ServiceConfigurationError;
public abstract class m23 {
    public static final Collection a;

    static {
        try {
            Iterator it = Arrays.asList(new zl()).iterator();
            it.getClass();
            a = bqa.a(new iy2(new cqa(it, (byte) 1)));
        } catch (Throwable th) {
            throw new ServiceConfigurationError(th.getMessage(), th);
        }
    }
}
