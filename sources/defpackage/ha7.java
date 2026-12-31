package defpackage;

import org.telegram.tgnet.TLObject;
public final class ha7 {
    public final wk a;
    public final long b;

    public ha7(wk wkVar, long j) {
        this.a = wkVar;
        this.b = j;
    }

    public static ha7 a() {
        return new ha7(wk.h(0L, xk.a), 0L);
    }

    public static ha7 b(b1d b1dVar) {
        if (b1dVar == null) {
            return a();
        }
        return new ha7(wk.m(b1dVar.price), b1dVar.schedule_date);
    }

    public final b1d c() {
        ?? tLObject = new TLObject();
        wk wkVar = this.a;
        if (wkVar != null && !wkVar.l()) {
            tLObject.price = wkVar.q();
        }
        long j = this.b;
        if (j > 0) {
            tLObject.schedule_date = (int) j;
            tLObject.flags |= 1;
        }
        return tLObject;
    }
}
