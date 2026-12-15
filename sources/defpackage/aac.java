package defpackage;

import j$.util.Objects;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
public final class aac implements lmc {
    public final lac a;
    public final String b;
    public final long c;
    public final Boolean d;

    public aac(lac lacVar, String str, long j, Boolean bool) {
        this.a = lacVar;
        this.b = str;
        this.c = j;
        this.d = bool;
    }

    @Override
    public final void a(Object obj, Object obj2, Object obj3) {
        ArrayList arrayList = (ArrayList) obj;
        r8c r8cVar = (r8c) obj2;
        Integer num = (Integer) obj3;
        lac lacVar = this.a;
        ArrayList arrayList2 = lacVar.N;
        boolean z = false;
        lacVar.O = 0;
        if (this.b.equals(lacVar.M)) {
            if (this.c == lacVar.V) {
                if (Objects.equals(this.d, lacVar.W)) {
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
                    lacVar.Q = r8cVar;
                    if (r8cVar == null || !z2) {
                        z = true;
                    }
                    lacVar.R = z;
                    lacVar.n();
                }
            }
        }
    }
}
