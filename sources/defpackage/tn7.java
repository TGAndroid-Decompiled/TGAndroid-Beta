package defpackage;

import j$.util.concurrent.ConcurrentHashMap;
import java.util.ArrayList;
import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public final class tn7 implements RequestDelegate {
    public final byte a = 0;
    public final long b;
    public final int c;
    public final Object d;
    public final Object e;
    public final Object f;

    public tn7(ep7 ep7Var, TLRPC.User user, long j, yvc yvcVar, int i) {
        this.d = ep7Var;
        this.e = user;
        this.b = j;
        this.f = yvcVar;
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
                ep7 ep7Var = (ep7) obj3;
                TLRPC.User user = (TLRPC.User) obj2;
                yvc yvcVar = (yvc) obj;
                ConcurrentHashMap concurrentHashMap = ep7Var.o1;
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
                    ep7Var.k4(tL_users_userFull.users, false);
                    ep7Var.d4(tL_users_userFull.chats, false);
                    TLRPC.UserFull userFull2 = tL_users_userFull.full_user;
                    userFull2.user = ep7Var.X1(Long.valueOf(userFull2.id));
                    ep7Var.getMessagesStorage().p2(userFull, false);
                    ep7Var.O1().p0(this.b, userFull.stories);
                    ki2 e = ki2.e(ep7Var.currentAccount);
                    TLRPC.UserFull userFull3 = tL_users_userFull.full_user;
                    e.p(userFull3.id, userFull3.wallpaper);
                    if (yvcVar != null) {
                        yvcVar.a(userFull);
                    }
                    cm.f3(new i17(ep7Var, userFull, user, this.c, (byte) 1));
                    return;
                }
                cm.f3(new nj7(ep7Var, user, (byte) 1));
                return;
            default:
                t89 t89Var = (t89) obj3;
                t89Var.getClass();
                cm.f3(new cf(t89Var, tLObject, (sr7) obj2, this.b, this.c, (ArrayList) obj));
                return;
        }
    }

    public tn7(t89 t89Var, sr7 sr7Var, long j, int i, ArrayList arrayList) {
        this.d = t89Var;
        this.e = sr7Var;
        this.b = j;
        this.c = i;
        this.f = arrayList;
    }
}
