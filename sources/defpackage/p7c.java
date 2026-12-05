package defpackage;

import j$.util.Objects;
import java.util.ArrayList;
public final class p7c implements akc {
    public final z7c a;
    public final String b;
    public final long c;
    public final Boolean d;

    public p7c(z7c z7cVar, String str, long j, Boolean bool) {
        this.a = z7cVar;
        this.b = str;
        this.c = j;
        this.d = bool;
    }

    @Override
    public final void a(Object obj, Object obj2, Object obj3) {
        ArrayList arrayList = (ArrayList) obj;
        d6c d6cVar = (d6c) obj2;
        Integer num = (Integer) obj3;
        z7c z7cVar = this.a;
        ArrayList arrayList2 = z7cVar.N;
        boolean z = false;
        z7cVar.O = 0;
        if (this.b.equals(z7cVar.M)) {
            if (this.c == z7cVar.V) {
                if (Objects.equals(this.d, z7cVar.W)) {
                    arrayList2.addAll(arrayList);
                    z7cVar.Q = d6cVar;
                    z7cVar.R = (d6cVar == null || arrayList2.size() >= num.intValue()) ? true : true;
                    z7cVar.n();
                }
            }
        }
    }
}
