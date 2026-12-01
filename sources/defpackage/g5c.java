package defpackage;

import j$.util.Objects;
import java.util.ArrayList;
public final class g5c implements nhc {
    public final q5c a;
    public final String b;
    public final long c;
    public final Boolean d;

    public g5c(q5c q5cVar, String str, long j, Boolean bool) {
        this.a = q5cVar;
        this.b = str;
        this.c = j;
        this.d = bool;
    }

    @Override
    public final void a(Object obj, Object obj2, Object obj3) {
        ArrayList arrayList = (ArrayList) obj;
        u3c u3cVar = (u3c) obj2;
        Integer num = (Integer) obj3;
        q5c q5cVar = this.a;
        ArrayList arrayList2 = q5cVar.N;
        boolean z = false;
        q5cVar.O = 0;
        if (this.b.equals(q5cVar.M)) {
            if (this.c == q5cVar.V) {
                if (Objects.equals(this.d, q5cVar.W)) {
                    arrayList2.addAll(arrayList);
                    q5cVar.Q = u3cVar;
                    q5cVar.R = (u3cVar == null || arrayList2.size() >= num.intValue()) ? true : true;
                    q5cVar.n();
                }
            }
        }
    }
}
