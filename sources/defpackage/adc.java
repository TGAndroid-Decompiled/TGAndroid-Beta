package defpackage;

import j$.util.Objects;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
public final class adc implements xpc {
    public final ldc a;
    public final String b;
    public final long c;
    public final Boolean d;

    public adc(ldc ldcVar, String str, long j, Boolean bool) {
        this.a = ldcVar;
        this.b = str;
        this.c = j;
        this.d = bool;
    }

    @Override
    public final void a(Object obj, Object obj2, Object obj3) {
        ArrayList arrayList = (ArrayList) obj;
        rbc rbcVar = (rbc) obj2;
        Integer num = (Integer) obj3;
        ldc ldcVar = this.a;
        ArrayList arrayList2 = ldcVar.N;
        boolean z = false;
        ldcVar.O = 0;
        if (this.b.equals(ldcVar.M)) {
            if (this.c == ldcVar.V) {
                if (Objects.equals(this.d, ldcVar.W)) {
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
                    ldcVar.Q = rbcVar;
                    if (rbcVar == null || !z2) {
                        z = true;
                    }
                    ldcVar.R = z;
                    ldcVar.n();
                }
            }
        }
    }
}
