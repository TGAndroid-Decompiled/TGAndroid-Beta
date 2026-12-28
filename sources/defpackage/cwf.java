package defpackage;

import org.telegram.tgnet.RequestTimeDelegate;
public final class cwf implements RequestTimeDelegate {
    public final ewf a;
    public final dwf b;

    public cwf(ewf ewfVar, dwf dwfVar) {
        this.a = ewfVar;
        this.b = dwfVar;
    }

    @Override
    public final void run(long j) {
        nm.h3(new eoa(this.a, this.b, j, (byte) 20));
    }
}
