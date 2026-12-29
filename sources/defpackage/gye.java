package defpackage;

import j$.util.Objects;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
public final class gye implements pbf {
    public final rye a;
    public final String b;
    public final long c;
    public final Boolean d;

    public gye(rye ryeVar, String str, long j, Boolean bool) {
        this.a = ryeVar;
        this.b = str;
        this.c = j;
        this.d = bool;
    }

    @Override
    public final void a(Object obj, Object obj2, Object obj3) {
        ArrayList arrayList = (ArrayList) obj;
        vwe vweVar = (vwe) obj2;
        Integer num = (Integer) obj3;
        rye ryeVar = this.a;
        ArrayList arrayList2 = ryeVar.Q;
        boolean z = false;
        ryeVar.R = 0;
        if (this.b.equals(ryeVar.P)) {
            if (this.c == ryeVar.b0) {
                if (Objects.equals(this.d, ryeVar.c0)) {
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
                    ryeVar.T = vweVar;
                    if (vweVar == null || !z2) {
                        z = true;
                    }
                    ryeVar.U = z;
                    ryeVar.n();
                }
            }
        }
    }
}
