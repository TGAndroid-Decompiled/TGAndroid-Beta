package defpackage;

import java.util.concurrent.CancellationException;
public final class a1c extends CancellationException {
    public final transient b1c a;

    public a1c(String str, b1c b1cVar) {
        super(str);
        this.a = b1cVar;
    }
}
