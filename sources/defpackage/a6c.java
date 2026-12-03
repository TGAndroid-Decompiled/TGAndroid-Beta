package defpackage;

import j$.util.Objects;
import java.util.ArrayList;
public final class a6c implements kic {
    public final k6c a;
    public final String b;
    public final long c;
    public final Boolean d;

    public a6c(k6c k6cVar, String str, long j, Boolean bool) {
        this.a = k6cVar;
        this.b = str;
        this.c = j;
        this.d = bool;
    }

    @Override
    public final void a(Object obj, Object obj2, Object obj3) {
        ArrayList arrayList = (ArrayList) obj;
        o4c o4cVar = (o4c) obj2;
        Integer num = (Integer) obj3;
        k6c k6cVar = this.a;
        ArrayList arrayList2 = k6cVar.N;
        boolean z = false;
        k6cVar.O = 0;
        if (this.b.equals(k6cVar.M)) {
            if (this.c == k6cVar.V) {
                if (Objects.equals(this.d, k6cVar.W)) {
                    arrayList2.addAll(arrayList);
                    k6cVar.Q = o4cVar;
                    k6cVar.R = (o4cVar == null || arrayList2.size() >= num.intValue()) ? true : true;
                    k6cVar.n();
                }
            }
        }
    }
}
