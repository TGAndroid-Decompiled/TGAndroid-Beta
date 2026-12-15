package defpackage;

import j$.util.concurrent.ConcurrentHashMap;
import java.util.ArrayList;
import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public final class ci7 implements RequestDelegate {
    public final byte a = 1;
    public final long b;
    public final int c;
    public final Object d;
    public final Object e;
    public final Object f;

    public ci7(oj7 oj7Var, TLRPC.User user, long j, cnc cncVar, int i) {
        this.d = oj7Var;
        this.e = user;
        this.b = j;
        this.f = cncVar;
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
                oj7 oj7Var = (oj7) obj3;
                TLRPC.User user = (TLRPC.User) obj2;
                cnc cncVar = (cnc) obj;
                ConcurrentHashMap concurrentHashMap = oj7Var.l1;
                if (tL_error == null) {
                    TLRPC.TL_users_userFull tL_users_userFull = (TLRPC.TL_users_userFull) tLObject;
                    TLRPC.UserFull userFull = tL_users_userFull.full_user;
                    int size = tL_users_userFull.users.size();
                    int i = 0;
                    while (true) {
                        if (i < size) {
                            TLRPC.User user2 = tL_users_userFull.users.get(i);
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
                    oj7Var.k4(tL_users_userFull.users, false);
                    oj7Var.d4(tL_users_userFull.chats, false);
                    TLRPC.UserFull userFull2 = tL_users_userFull.full_user;
                    userFull2.user = oj7Var.X1(Long.valueOf(userFull2.id));
                    oj7Var.getMessagesStorage().p2(userFull, false);
                    oj7Var.O1().p0(this.b, userFull.stories);
                    hh2 e = hh2.e(oj7Var.currentAccount);
                    TLRPC.UserFull userFull3 = tL_users_userFull.full_user;
                    e.p(userFull3.id, userFull3.wallpaper);
                    if (cncVar != null) {
                        cncVar.a(userFull);
                    }
                    bm.f3(new pv6(oj7Var, userFull, user, this.c, (byte) 1));
                    return;
                }
                bm.f3(new xd7(oj7Var, user, (byte) 1));
                return;
            default:
                b29 b29Var = (b29) obj3;
                b29Var.getClass();
                bm.f3(new bf(b29Var, tLObject, (cm7) obj2, this.b, this.c, (ArrayList) obj));
                return;
        }
    }

    public ci7(b29 b29Var, cm7 cm7Var, long j, int i, ArrayList arrayList) {
        this.d = b29Var;
        this.e = cm7Var;
        this.b = j;
        this.c = i;
        this.f = arrayList;
    }
}
