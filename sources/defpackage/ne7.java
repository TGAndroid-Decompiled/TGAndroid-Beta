package defpackage;

import org.telegram.tgnet.TLObject;
public final class ne7 {
    public final uk a;
    public final long b;

    public ne7(uk ukVar, long j) {
        this.a = ukVar;
        this.b = j;
    }

    public static ne7 a() {
        return new ne7(uk.h(0L, vk.a), 0L);
    }

    public static ne7 b(zuc zucVar) {
        if (zucVar == null) {
            return a();
        }
        return new ne7(uk.m(zucVar.price), zucVar.schedule_date);
    }

    public final zuc c() {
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
