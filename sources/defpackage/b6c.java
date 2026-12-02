package defpackage;

import j$.util.Objects;
import java.util.ArrayList;
public final class b6c implements lic {
    public final l6c a;
    public final String b;
    public final long c;
    public final Boolean d;

    public b6c(l6c l6cVar, String str, long j, Boolean bool) {
        this.a = l6cVar;
        this.b = str;
        this.c = j;
        this.d = bool;
    }

    @Override
    public final void a(Object obj, Object obj2, Object obj3) {
        ArrayList arrayList = (ArrayList) obj;
        p4c p4cVar = (p4c) obj2;
        Integer num = (Integer) obj3;
        l6c l6cVar = this.a;
        ArrayList arrayList2 = l6cVar.N;
        boolean z = false;
        l6cVar.O = 0;
        if (this.b.equals(l6cVar.M)) {
            if (this.c == l6cVar.V) {
                if (Objects.equals(this.d, l6cVar.W)) {
                    arrayList2.addAll(arrayList);
                    l6cVar.Q = p4cVar;
                    l6cVar.R = (p4cVar == null || arrayList2.size() >= num.intValue()) ? true : true;
                    l6cVar.n();
                }
            }
        }
    }
}
