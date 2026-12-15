package defpackage;

import java.util.concurrent.CancellationException;
public final class u2c extends CancellationException {
    public final transient v2c a;

    public u2c(String str, v2c v2cVar) {
        super(str);
        this.a = v2cVar;
    }
}
