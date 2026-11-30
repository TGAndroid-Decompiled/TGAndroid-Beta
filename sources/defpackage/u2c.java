package defpackage;

import j$.util.Objects;
import java.util.ArrayList;
public final class u2c implements bfc {
    public final e3c a;
    public final String b;
    public final long c;
    public final Boolean d;

    public u2c(e3c e3cVar, String str, long j, Boolean bool) {
        this.a = e3cVar;
        this.b = str;
        this.c = j;
        this.d = bool;
    }

    @Override
    public final void a(Object obj, Object obj2, Object obj3) {
        ArrayList arrayList = (ArrayList) obj;
        g1c g1cVar = (g1c) obj2;
        Integer num = (Integer) obj3;
        e3c e3cVar = this.a;
        ArrayList arrayList2 = e3cVar.N;
        boolean z = false;
        e3cVar.O = 0;
        if (this.b.equals(e3cVar.M)) {
            if (this.c == e3cVar.V) {
                if (Objects.equals(this.d, e3cVar.W)) {
                    arrayList2.addAll(arrayList);
                    e3cVar.Q = g1cVar;
                    e3cVar.R = (g1cVar == null || arrayList2.size() >= num.intValue()) ? true : true;
                    e3cVar.n();
                }
            }
        }
    }
}
