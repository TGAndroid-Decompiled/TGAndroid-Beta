package defpackage;

import j$.util.Objects;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
public final class hac implements smc {
    public final sac a;
    public final String b;
    public final long c;
    public final Boolean d;

    public hac(sac sacVar, String str, long j, Boolean bool) {
        this.a = sacVar;
        this.b = str;
        this.c = j;
        this.d = bool;
    }

    @Override
    public final void a(Object obj, Object obj2, Object obj3) {
        ArrayList arrayList = (ArrayList) obj;
        y8c y8cVar = (y8c) obj2;
        Integer num = (Integer) obj3;
        sac sacVar = this.a;
        ArrayList arrayList2 = sacVar.N;
        boolean z = false;
        sacVar.O = 0;
        if (this.b.equals(sacVar.M)) {
            if (this.c == sacVar.V) {
                if (Objects.equals(this.d, sacVar.W)) {
                    int size = arrayList.size();
                    boolean z2 = false;
                    int i = 0;
                    while (i < size) {
                        Object obj4 = arrayList.get(i);
                        i++;
                        TLRPC.TL_forumTopic tL_forumTopic = (TLRPC.TL_forumTopic) obj4;
                        int size2 = arrayList2.size();
                        int i2 = 0;
                        while (true) {
                            if (i2 < size2) {
                                Object obj5 = arrayList2.get(i2);
                                i2++;
                                if (((TLRPC.TL_forumTopic) obj5).id == tL_forumTopic.id) {
                                    break;
                                }
                            } else {
                                arrayList2.add(tL_forumTopic);
                                z2 = true;
                                break;
                            }
                        }
                    }
                    sacVar.Q = y8cVar;
                    if (y8cVar == null || !z2) {
                        z = true;
                    }
                    sacVar.R = z;
                    sacVar.n();
                }
            }
        }
    }
}
