package defpackage;

import j$.util.Objects;
import java.util.ArrayList;
public final class e3c implements mfc {
    public final o3c a;
    public final String b;
    public final long c;
    public final Boolean d;

    public e3c(o3c o3cVar, String str, long j, Boolean bool) {
        this.a = o3cVar;
        this.b = str;
        this.c = j;
        this.d = bool;
    }

    @Override
    public final void a(Object obj, Object obj2, Object obj3) {
        ArrayList arrayList = (ArrayList) obj;
        r1c r1cVar = (r1c) obj2;
        Integer num = (Integer) obj3;
        o3c o3cVar = this.a;
        ArrayList arrayList2 = o3cVar.N;
        boolean z = false;
        o3cVar.O = 0;
        if (this.b.equals(o3cVar.M)) {
            if (this.c == o3cVar.V) {
                if (Objects.equals(this.d, o3cVar.W)) {
                    arrayList2.addAll(arrayList);
                    o3cVar.Q = r1cVar;
                    o3cVar.R = (r1cVar == null || arrayList2.size() >= num.intValue()) ? true : true;
                    o3cVar.n();
                }
            }
        }
    }
}
