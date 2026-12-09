package defpackage;

import j$.util.Objects;
import java.util.ArrayList;
public final class p8c implements blc {
    public final z8c a;
    public final String b;
    public final long c;
    public final Boolean d;

    public p8c(z8c z8cVar, String str, long j, Boolean bool) {
        this.a = z8cVar;
        this.b = str;
        this.c = j;
        this.d = bool;
    }

    @Override
    public final void a(Object obj, Object obj2, Object obj3) {
        ArrayList arrayList = (ArrayList) obj;
        e7c e7cVar = (e7c) obj2;
        Integer num = (Integer) obj3;
        z8c z8cVar = this.a;
        ArrayList arrayList2 = z8cVar.N;
        boolean z = false;
        z8cVar.O = 0;
        if (this.b.equals(z8cVar.M)) {
            if (this.c == z8cVar.V) {
                if (Objects.equals(this.d, z8cVar.W)) {
                    arrayList2.addAll(arrayList);
                    z8cVar.Q = e7cVar;
                    z8cVar.R = (e7cVar == null || arrayList2.size() >= num.intValue()) ? true : true;
                    z8cVar.n();
                }
            }
        }
    }
}
