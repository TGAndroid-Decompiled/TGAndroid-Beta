package defpackage;

import j$.util.concurrent.ConcurrentHashMap;
import java.util.ArrayList;
import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public final class qf7 implements RequestDelegate {
    public final byte a = 0;
    public final long b;
    public final int c;
    public final Object d;
    public final Object e;
    public final Object f;

    public qf7(ah7 ah7Var, TLRPC.User user, long j, qic qicVar, int i) {
        this.d = ah7Var;
        this.e = user;
        this.b = j;
        this.f = qicVar;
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
                ah7 ah7Var = (ah7) obj3;
                TLRPC.User user = (TLRPC.User) obj2;
                qic qicVar = (qic) obj;
                ConcurrentHashMap concurrentHashMap = ah7Var.l1;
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
                    ah7Var.k4(tL_users_userFull.users, false);
                    ah7Var.d4(tL_users_userFull.chats, false);
                    TLRPC.UserFull userFull2 = tL_users_userFull.full_user;
                    userFull2.user = ah7Var.X1(Long.valueOf(userFull2.id));
                    ah7Var.getMessagesStorage().m2(userFull, false);
                    ah7Var.O1().p0(this.b, userFull.stories);
                    rg2 e = rg2.e(ah7Var.currentAccount);
                    TLRPC.UserFull userFull3 = tL_users_userFull.full_user;
                    e.p(userFull3.id, userFull3.wallpaper);
                    if (qicVar != null) {
                        qicVar.a(userFull);
                    }
                    pl.e3(new ft6(ah7Var, userFull, user, this.c, (byte) 1));
                    return;
                }
                pl.e3(new ib7(ah7Var, user, (byte) 1));
                return;
            default:
                ey8 ey8Var = (ey8) obj3;
                ey8Var.getClass();
                pl.e3(new pe(ey8Var, tLObject, (pj7) obj2, this.b, this.c, (ArrayList) obj));
                return;
        }
    }

    public qf7(ey8 ey8Var, pj7 pj7Var, long j, int i, ArrayList arrayList) {
        this.d = ey8Var;
        this.e = pj7Var;
        this.b = j;
        this.c = i;
        this.f = arrayList;
    }
}
