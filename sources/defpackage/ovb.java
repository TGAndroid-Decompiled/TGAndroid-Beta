package defpackage;

import java.util.concurrent.CancellationException;
public final class ovb extends CancellationException {
    public final transient pvb a;

    public ovb(String str, pvb pvbVar) {
        super(str);
        this.a = pvbVar;
    }
}
