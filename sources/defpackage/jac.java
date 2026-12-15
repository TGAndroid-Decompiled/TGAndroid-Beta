package defpackage;

import j$.util.Objects;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
public final class jac implements umc {
    public final uac a;
    public final String b;
    public final long c;
    public final Boolean d;

    public jac(uac uacVar, String str, long j, Boolean bool) {
        this.a = uacVar;
        this.b = str;
        this.c = j;
        this.d = bool;
    }

    @Override
    public final void a(Object obj, Object obj2, Object obj3) {
        ArrayList arrayList = (ArrayList) obj;
        a9c a9cVar = (a9c) obj2;
        Integer num = (Integer) obj3;
        uac uacVar = this.a;
        ArrayList arrayList2 = uacVar.N;
        boolean z = false;
        uacVar.O = 0;
        if (this.b.equals(uacVar.M)) {
            if (this.c == uacVar.V) {
                if (Objects.equals(this.d, uacVar.W)) {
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
                    uacVar.Q = a9cVar;
                    if (a9cVar == null || !z2) {
                        z = true;
                    }
                    uacVar.R = z;
                    uacVar.n();
                }
            }
        }
    }
}
