package defpackage;

import j$.util.concurrent.ConcurrentHashMap;
import java.util.ArrayList;
import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public final class sf7 implements RequestDelegate {
    public final byte a = 1;
    public final long b;
    public final int c;
    public final Object d;
    public final Object e;
    public final Object f;

    public sf7(gj7 gj7Var, qzc qzcVar, long j, d8f d8fVar, int i) {
        this.d = gj7Var;
        this.e = qzcVar;
        this.b = j;
        this.f = d8fVar;
        this.c = i;
    }

    @Override
    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
        byte b = this.a;
        Object obj = this.f;
        Object obj2 = this.e;
        Object obj3 = this.d;
        switch (b) {
            case 0:
                gj7 gj7Var = (gj7) obj3;
                qzc qzcVar = (qzc) obj2;
                d8f d8fVar = (d8f) obj;
                ConcurrentHashMap concurrentHashMap = gj7Var.o1;
                if (tL_error == null) {
                    vid vidVar = (vid) tLObject;
                    rzc rzcVar = vidVar.full_user;
                    int size = vidVar.users.size();
                    int i = 0;
                    while (true) {
                        if (i < size) {
                            qzc qzcVar2 = vidVar.users.get(i);
                            if (qzcVar2 != null) {
                                long j = qzcVar2.id;
                                if (j == qzcVar.id && qzcVar2.bot && !qzcVar2.min) {
                                    Integer num = (Integer) concurrentHashMap.get(Long.valueOf(j));
                                    if (num == null || qzcVar2.bot_info_version > num.intValue()) {
                                        concurrentHashMap.put(Long.valueOf(qzcVar2.id), Integer.valueOf(qzcVar2.bot_info_version));
                                    }
                                }
                            }
                            i++;
                        }
                    }
                    gj7Var.q4(vidVar.users, false);
                    gj7Var.j4(vidVar.chats, false);
                    rzc rzcVar2 = vidVar.full_user;
                    rzcVar2.user = gj7Var.b2(Long.valueOf(rzcVar2.id));
                    gj7Var.getMessagesStorage().q2(rzcVar, false);
                    gj7Var.S1().p0(this.b, rzcVar.stories);
                    sg2 e = sg2.e(gj7Var.currentAccount);
                    rzc rzcVar3 = vidVar.full_user;
                    e.p(rzcVar3.id, rzcVar3.wallpaper);
                    if (d8fVar != null) {
                        d8fVar.a(rzcVar);
                    }
                    nm.h3(new qv6(gj7Var, rzcVar, qzcVar, this.c, (byte) 1));
                    return;
                }
                nm.h3(new zd7(gj7Var, qzcVar, (byte) 0));
                return;
            default:
                g19 g19Var = (g19) obj3;
                g19Var.getClass();
                nm.h3(new tf(g19Var, tLObject, (xl7) obj2, this.b, this.c, (ArrayList) obj));
                return;
        }
    }

    public sf7(g19 g19Var, xl7 xl7Var, long j, int i, ArrayList arrayList) {
        this.d = g19Var;
        this.e = xl7Var;
        this.b = j;
        this.c = i;
        this.f = arrayList;
    }
}
