package defpackage;

import j$.util.concurrent.ConcurrentHashMap;
import java.util.ArrayList;
import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public final class ap7 implements RequestDelegate {
    public final byte a = 1;
    public final long b;
    public final int c;
    public final Object d;
    public final Object e;
    public final Object f;

    public ap7(kq7 kq7Var, TLRPC.User user, long j, qhe qheVar, int i) {
        this.d = kq7Var;
        this.e = user;
        this.b = j;
        this.f = qheVar;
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
                kq7 kq7Var = (kq7) obj3;
                TLRPC.User user = (TLRPC.User) obj2;
                qhe qheVar = (qhe) obj;
                ConcurrentHashMap concurrentHashMap = kq7Var.o1;
                if (tL_error == null) {
                    mqc mqcVar = (mqc) tLObject;
                    TLRPC.UserFull userFull = mqcVar.full_user;
                    int size = mqcVar.users.size();
                    int i = 0;
                    while (true) {
                        if (i < size) {
                            TLRPC.User user2 = mqcVar.users.get(i);
                            if (user2 != null) {
                                long j = user2.id;
                                if (j == user.id && user2.bot && !user2.min) {
                                    Integer num = (Integer) concurrentHashMap.get(Long.valueOf(j));
                                    if (num == null || user2.bot_info_version > num.intValue()) {
                                        concurrentHashMap.put(Long.valueOf(user2.id), Integer.valueOf(user2.bot_info_version));
                                    }
                                }
                            }
                            i++;
                        }
                    }
                    kq7Var.q4(mqcVar.users, false);
                    kq7Var.j4(mqcVar.chats, false);
                    TLRPC.UserFull userFull2 = mqcVar.full_user;
                    userFull2.user = kq7Var.b2(Long.valueOf(userFull2.id));
                    kq7Var.getMessagesStorage().q2(userFull, false);
                    kq7Var.S1().p0(this.b, userFull.stories);
                    fj2 e = fj2.e(kq7Var.currentAccount);
                    TLRPC.UserFull userFull3 = mqcVar.full_user;
                    e.p(userFull3.id, userFull3.wallpaper);
                    if (qheVar != null) {
                        qheVar.a(userFull);
                    }
                    an.h3(new n27(kq7Var, userFull, user, this.c, (byte) 1));
                    return;
                }
                an.h3(new mk7(kq7Var, user, (byte) 1));
                return;
            default:
                aa9 aa9Var = (aa9) obj3;
                aa9Var.getClass();
                an.h3(new cg(aa9Var, tLObject, (at7) obj2, this.b, this.c, (ArrayList) obj));
                return;
        }
    }

    public ap7(aa9 aa9Var, at7 at7Var, long j, int i, ArrayList arrayList) {
        this.d = aa9Var;
        this.e = at7Var;
        this.b = j;
        this.c = i;
        this.f = arrayList;
    }
}
