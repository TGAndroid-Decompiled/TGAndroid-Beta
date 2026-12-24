package defpackage;

import java.util.concurrent.CancellationException;
public final class mdc extends CancellationException {
    public final transient ndc a;

    public mdc(String str, ndc ndcVar) {
        super(str);
        this.a = ndcVar;
    }
}
