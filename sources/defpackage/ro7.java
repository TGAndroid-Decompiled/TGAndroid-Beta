package defpackage;

import j$.util.concurrent.ConcurrentHashMap;
import java.util.ArrayList;
import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public final class ro7 implements RequestDelegate {
    public final byte a = 0;
    public final long b;
    public final int c;
    public final Object d;
    public final Object e;
    public final Object f;

    public ro7(cq7 cq7Var, TLRPC.User user, long j, cxc cxcVar, int i) {
        this.d = cq7Var;
        this.e = user;
        this.b = j;
        this.f = cxcVar;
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
                cq7 cq7Var = (cq7) obj3;
                TLRPC.User user = (TLRPC.User) obj2;
                cxc cxcVar = (cxc) obj;
                ConcurrentHashMap concurrentHashMap = cq7Var.o1;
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
                    cq7Var.p4(tL_users_userFull.users, false);
                    cq7Var.i4(tL_users_userFull.chats, false);
                    TLRPC.UserFull userFull2 = tL_users_userFull.full_user;
                    userFull2.user = cq7Var.b2(Long.valueOf(userFull2.id));
                    cq7Var.getMessagesStorage().p2(userFull, false);
                    cq7Var.S1().p0(this.b, userFull.stories);
                    mj2 e = mj2.e(cq7Var.currentAccount);
                    TLRPC.UserFull userFull3 = tL_users_userFull.full_user;
                    e.p(userFull3.id, userFull3.wallpaper);
                    if (cxcVar != null) {
                        cxcVar.a(userFull);
                    }
                    cn.g3(new g27(cq7Var, userFull, user, this.c, (byte) 1));
                    return;
                }
                cn.g3(new ik7(cq7Var, user, (byte) 1));
                return;
            default:
                f99 f99Var = (f99) obj3;
                f99Var.getClass();
                cn.g3(new dg(f99Var, tLObject, (qs7) obj2, this.b, this.c, (ArrayList) obj));
                return;
        }
    }

    public ro7(f99 f99Var, qs7 qs7Var, long j, int i, ArrayList arrayList) {
        this.d = f99Var;
        this.e = qs7Var;
        this.b = j;
        this.c = i;
        this.f = arrayList;
    }
}
