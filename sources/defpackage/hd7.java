package defpackage;

import org.telegram.tgnet.TLObject;
public final class hd7 {
    public final uk a;
    public final long b;

    public hd7(uk ukVar, long j) {
        this.a = ukVar;
        this.b = j;
    }

    public static hd7 a() {
        return new hd7(uk.h(0L, vk.a), 0L);
    }

    public static hd7 b(gsc gscVar) {
        if (gscVar == null) {
            return a();
        }
        return new hd7(uk.m(gscVar.price), gscVar.schedule_date);
    }

    public final gsc c() {
        ?? tLObject = new TLObject();
        uk ukVar = this.a;
        if (ukVar != null && !ukVar.l()) {
            tLObject.price = ukVar.q();
        }
        long j = this.b;
        if (j > 0) {
            tLObject.schedule_date = (int) j;
            tLObject.flags |= 1;
        }
        return tLObject;
    }
}
