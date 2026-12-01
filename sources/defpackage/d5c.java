package defpackage;

import j$.util.Objects;
import java.util.ArrayList;
public final class d5c implements khc {
    public final n5c a;
    public final String b;
    public final long c;
    public final Boolean d;

    public d5c(n5c n5cVar, String str, long j, Boolean bool) {
        this.a = n5cVar;
        this.b = str;
        this.c = j;
        this.d = bool;
    }

    @Override
    public final void a(Object obj, Object obj2, Object obj3) {
        ArrayList arrayList = (ArrayList) obj;
        r3c r3cVar = (r3c) obj2;
        Integer num = (Integer) obj3;
        n5c n5cVar = this.a;
        ArrayList arrayList2 = n5cVar.N;
        boolean z = false;
        n5cVar.O = 0;
        if (this.b.equals(n5cVar.M)) {
            if (this.c == n5cVar.V) {
                if (Objects.equals(this.d, n5cVar.W)) {
                    arrayList2.addAll(arrayList);
                    n5cVar.Q = r3cVar;
                    n5cVar.R = (r3cVar == null || arrayList2.size() >= num.intValue()) ? true : true;
                    n5cVar.n();
                }
            }
        }
    }
}
