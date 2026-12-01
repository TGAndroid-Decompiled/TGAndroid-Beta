package defpackage;

import j$.util.Objects;
import java.util.ArrayList;
public final class i5c implements qhc {
    public final s5c a;
    public final String b;
    public final long c;
    public final Boolean d;

    public i5c(s5c s5cVar, String str, long j, Boolean bool) {
        this.a = s5cVar;
        this.b = str;
        this.c = j;
        this.d = bool;
    }

    @Override
    public final void a(Object obj, Object obj2, Object obj3) {
        ArrayList arrayList = (ArrayList) obj;
        w3c w3cVar = (w3c) obj2;
        Integer num = (Integer) obj3;
        s5c s5cVar = this.a;
        ArrayList arrayList2 = s5cVar.N;
        boolean z = false;
        s5cVar.O = 0;
        if (this.b.equals(s5cVar.M)) {
            if (this.c == s5cVar.V) {
                if (Objects.equals(this.d, s5cVar.W)) {
                    arrayList2.addAll(arrayList);
                    s5cVar.Q = w3cVar;
                    s5cVar.R = (w3cVar == null || arrayList2.size() >= num.intValue()) ? true : true;
                    s5cVar.n();
                }
            }
        }
    }
}
