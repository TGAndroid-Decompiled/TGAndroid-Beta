package defpackage;

import j$.util.Objects;
import java.util.ArrayList;
public final class b4c implements igc {
    public final l4c a;
    public final String b;
    public final long c;
    public final Boolean d;

    public b4c(l4c l4cVar, String str, long j, Boolean bool) {
        this.a = l4cVar;
        this.b = str;
        this.c = j;
        this.d = bool;
    }

    @Override
    public final void a(Object obj, Object obj2, Object obj3) {
        ArrayList arrayList = (ArrayList) obj;
        o2c o2cVar = (o2c) obj2;
        Integer num = (Integer) obj3;
        l4c l4cVar = this.a;
        ArrayList arrayList2 = l4cVar.N;
        boolean z = false;
        l4cVar.O = 0;
        if (this.b.equals(l4cVar.M)) {
            if (this.c == l4cVar.V) {
                if (Objects.equals(this.d, l4cVar.W)) {
                    arrayList2.addAll(arrayList);
                    l4cVar.Q = o2cVar;
                    l4cVar.R = (o2cVar == null || arrayList2.size() >= num.intValue()) ? true : true;
                    l4cVar.n();
                }
            }
        }
    }
}
