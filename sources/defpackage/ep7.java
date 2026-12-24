package defpackage;

import j$.util.concurrent.ConcurrentHashMap;
import java.util.ArrayList;
import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public final class ep7 implements RequestDelegate {
    public final byte a = 1;
    public final long b;
    public final int c;
    public final Object d;
    public final Object e;
    public final Object f;

    public ep7(pq7 pq7Var, TLRPC.User user, long j, kyc kycVar, int i) {
        this.d = pq7Var;
        this.e = user;
        this.b = j;
        this.f = kycVar;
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
                pq7 pq7Var = (pq7) obj3;
                TLRPC.User user = (TLRPC.User) obj2;
                kyc kycVar = (kyc) obj;
                ConcurrentHashMap concurrentHashMap = pq7Var.o1;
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
                    pq7Var.o4(tL_users_userFull.users, false);
                    pq7Var.h4(tL_users_userFull.chats, false);
                    TLRPC.UserFull userFull2 = tL_users_userFull.full_user;
                    userFull2.user = pq7Var.a2(Long.valueOf(userFull2.id));
                    pq7Var.getMessagesStorage().p2(userFull, false);
                    pq7Var.R1().p0(this.b, userFull.stories);
                    oj2 e = oj2.e(pq7Var.currentAccount);
                    TLRPC.UserFull userFull3 = tL_users_userFull.full_user;
                    e.p(userFull3.id, userFull3.wallpaper);
                    if (kycVar != null) {
                        kycVar.a(userFull);
                    }
                    cn.g3(new u27(pq7Var, userFull, user, this.c, (byte) 1));
                    return;
                }
                cn.g3(new xk7(pq7Var, user, (byte) 1));
                return;
            default:
                ea9 ea9Var = (ea9) obj3;
                ea9Var.getClass();
                cn.g3(new dg(ea9Var, tLObject, (et7) obj2, this.b, this.c, (ArrayList) obj));
                return;
        }
    }

    public ep7(ea9 ea9Var, et7 et7Var, long j, int i, ArrayList arrayList) {
        this.d = ea9Var;
        this.e = et7Var;
        this.b = j;
        this.c = i;
        this.f = arrayList;
    }
}
