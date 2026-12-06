package defpackage;

import j$.util.Objects;
import java.util.ArrayList;
public final class v7c implements hkc {
    public final f8c a;
    public final String b;
    public final long c;
    public final Boolean d;

    public v7c(f8c f8cVar, String str, long j, Boolean bool) {
        this.a = f8cVar;
        this.b = str;
        this.c = j;
        this.d = bool;
    }

    @Override
    public final void a(Object obj, Object obj2, Object obj3) {
        ArrayList arrayList = (ArrayList) obj;
        k6c k6cVar = (k6c) obj2;
        Integer num = (Integer) obj3;
        f8c f8cVar = this.a;
        ArrayList arrayList2 = f8cVar.N;
        boolean z = false;
        f8cVar.O = 0;
        if (this.b.equals(f8cVar.M)) {
            if (this.c == f8cVar.V) {
                if (Objects.equals(this.d, f8cVar.W)) {
                    arrayList2.addAll(arrayList);
                    f8cVar.Q = k6cVar;
                    f8cVar.R = (k6cVar == null || arrayList2.size() >= num.intValue()) ? true : true;
                    f8cVar.n();
                }
            }
        }
    }
}
