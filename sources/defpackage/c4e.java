package defpackage;

import j$.util.Objects;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
public final class c4e implements lhe {
    public final n4e a;
    public final String b;
    public final long c;
    public final Boolean d;

    public c4e(n4e n4eVar, String str, long j, Boolean bool) {
        this.a = n4eVar;
        this.b = str;
        this.c = j;
        this.d = bool;
    }

    @Override
    public final void a(Object obj, Object obj2, Object obj3) {
        ArrayList arrayList = (ArrayList) obj;
        t2e t2eVar = (t2e) obj2;
        Integer num = (Integer) obj3;
        n4e n4eVar = this.a;
        ArrayList arrayList2 = n4eVar.Q;
        boolean z = false;
        n4eVar.R = 0;
        if (this.b.equals(n4eVar.P)) {
            if (this.c == n4eVar.b0) {
                if (Objects.equals(this.d, n4eVar.c0)) {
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
                    n4eVar.T = t2eVar;
                    if (t2eVar == null || !z2) {
                        z = true;
                    }
                    n4eVar.U = z;
                    n4eVar.n();
                }
            }
        }
    }
}
