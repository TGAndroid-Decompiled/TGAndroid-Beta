package defpackage;

import j$.util.concurrent.ConcurrentHashMap;
import java.util.ArrayList;
import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public final class ej7 implements RequestDelegate {
    public final byte a = 1;
    public final long b;
    public final int c;
    public final Object d;
    public final Object e;
    public final Object f;

    public ej7(pk7 pk7Var, TLRPC.User user, long j, cqc cqcVar, int i) {
        this.d = pk7Var;
        this.e = user;
        this.b = j;
        this.f = cqcVar;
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
                pk7 pk7Var = (pk7) obj3;
                TLRPC.User user = (TLRPC.User) obj2;
                cqc cqcVar = (cqc) obj;
                ConcurrentHashMap concurrentHashMap = pk7Var.l1;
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
                    pk7Var.m4(tL_users_userFull.users, false);
                    pk7Var.f4(tL_users_userFull.chats, false);
                    TLRPC.UserFull userFull2 = tL_users_userFull.full_user;
                    userFull2.user = pk7Var.Z1(Long.valueOf(userFull2.id));
                    pk7Var.getMessagesStorage().p2(userFull, false);
                    pk7Var.Q1().p0(this.b, userFull.stories);
                    hh2 e = hh2.e(pk7Var.currentAccount);
                    TLRPC.UserFull userFull3 = tL_users_userFull.full_user;
                    e.p(userFull3.id, userFull3.wallpaper);
                    if (cqcVar != null) {
                        cqcVar.a(userFull);
                    }
                    bm.g3(new rw6(pk7Var, userFull, user, this.c, (byte) 1));
                    return;
                }
                bm.g3(new we7(pk7Var, user, (byte) 1));
                return;
            default:
                m39 m39Var = (m39) obj3;
                m39Var.getClass();
                bm.g3(new bf(m39Var, tLObject, (en7) obj2, this.b, this.c, (ArrayList) obj));
                return;
        }
    }

    public ej7(m39 m39Var, en7 en7Var, long j, int i, ArrayList arrayList) {
        this.d = m39Var;
        this.e = en7Var;
        this.b = j;
        this.c = i;
        this.f = arrayList;
    }
}
