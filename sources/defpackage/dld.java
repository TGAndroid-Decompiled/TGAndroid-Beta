package defpackage;

import org.telegram.tgnet.RequestTimeDelegate;
public final class dld implements RequestTimeDelegate {
    public final fld a;
    public final eld b;

    public dld(fld fldVar, eld eldVar) {
        this.a = fldVar;
        this.b = eldVar;
    }

    @Override
    public final void run(long j) {
        cn.g3(new wxa(this.a, this.b, j, (byte) 20));
    }
}
