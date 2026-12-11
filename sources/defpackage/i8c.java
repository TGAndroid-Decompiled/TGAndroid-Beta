package defpackage;

import j$.util.Objects;
import java.util.ArrayList;
public final class i8c implements skc {
    public final s8c a;
    public final String b;
    public final long c;
    public final Boolean d;

    public i8c(s8c s8cVar, String str, long j, Boolean bool) {
        this.a = s8cVar;
        this.b = str;
        this.c = j;
        this.d = bool;
    }

    @Override
    public final void a(Object obj, Object obj2, Object obj3) {
        ArrayList arrayList = (ArrayList) obj;
        y6c y6cVar = (y6c) obj2;
        Integer num = (Integer) obj3;
        s8c s8cVar = this.a;
        ArrayList arrayList2 = s8cVar.N;
        boolean z = false;
        s8cVar.O = 0;
        if (this.b.equals(s8cVar.M)) {
            if (this.c == s8cVar.V) {
                if (Objects.equals(this.d, s8cVar.W)) {
                    arrayList2.addAll(arrayList);
                    s8cVar.Q = y6cVar;
                    s8cVar.R = (y6cVar == null || arrayList2.size() >= num.intValue()) ? true : true;
                    s8cVar.n();
                }
            }
        }
    }
}
