package defpackage;

import j$.util.Objects;
import java.util.ArrayList;
public final class r6f implements tjf {
    public final b7f a;
    public final String b;
    public final long c;
    public final Boolean d;

    public r6f(b7f b7fVar, String str, long j, Boolean bool) {
        this.a = b7fVar;
        this.b = str;
        this.c = j;
        this.d = bool;
    }

    @Override
    public final void a(Object obj, Object obj2, Object obj3) {
        ArrayList arrayList = (ArrayList) obj;
        q5f q5fVar = (q5f) obj2;
        Integer num = (Integer) obj3;
        b7f b7fVar = this.a;
        ArrayList arrayList2 = b7fVar.Q;
        boolean z = false;
        b7fVar.R = 0;
        if (this.b.equals(b7fVar.P)) {
            if (this.c == b7fVar.b0) {
                if (Objects.equals(this.d, b7fVar.c0)) {
                    int size = arrayList.size();
                    boolean z2 = false;
                    int i = 0;
                    while (i < size) {
                        Object obj4 = arrayList.get(i);
                        i++;
                        fyb fybVar = (fyb) obj4;
                        int size2 = arrayList2.size();
                        int i2 = 0;
                        while (true) {
                            if (i2 < size2) {
                                Object obj5 = arrayList2.get(i2);
                                i2++;
                                if (((fyb) obj5).id == fybVar.id) {
                                    break;
                                }
                            } else {
                                arrayList2.add(fybVar);
                                z2 = true;
                                break;
                            }
                        }
                    }
                    b7fVar.T = q5fVar;
                    if (q5fVar == null || !z2) {
                        z = true;
                    }
                    b7fVar.U = z;
                    b7fVar.n();
                }
            }
        }
    }
}
