package defpackage;

import j$.util.concurrent.ConcurrentHashMap;
import java.util.ArrayList;
import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public final class ai7 implements RequestDelegate {
    public final byte a = 0;
    public final long b;
    public final int c;
    public final Object d;
    public final Object e;
    public final Object f;

    public ai7(mj7 mj7Var, TLRPC.User user, long j, zmc zmcVar, int i) {
        this.d = mj7Var;
        this.e = user;
        this.b = j;
        this.f = zmcVar;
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
                mj7 mj7Var = (mj7) obj3;
                TLRPC.User user = (TLRPC.User) obj2;
                zmc zmcVar = (zmc) obj;
                ConcurrentHashMap concurrentHashMap = mj7Var.l1;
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
                    mj7Var.k4(tL_users_userFull.users, false);
                    mj7Var.d4(tL_users_userFull.chats, false);
                    TLRPC.UserFull userFull2 = tL_users_userFull.full_user;
                    userFull2.user = mj7Var.X1(Long.valueOf(userFull2.id));
                    mj7Var.getMessagesStorage().p2(userFull, false);
                    mj7Var.O1().p0(this.b, userFull.stories);
                    hh2 e = hh2.e(mj7Var.currentAccount);
                    TLRPC.UserFull userFull3 = tL_users_userFull.full_user;
                    e.p(userFull3.id, userFull3.wallpaper);
                    if (zmcVar != null) {
                        zmcVar.a(userFull);
                    }
                    bm.f3(new nv6(mj7Var, userFull, user, this.c, (byte) 1));
                    return;
                }
                bm.f3(new vd7(mj7Var, user, (byte) 1));
                return;
            default:
                z19 z19Var = (z19) obj3;
                z19Var.getClass();
                bm.f3(new bf(z19Var, tLObject, (am7) obj2, this.b, this.c, (ArrayList) obj));
                return;
        }
    }

    public ai7(z19 z19Var, am7 am7Var, long j, int i, ArrayList arrayList) {
        this.d = z19Var;
        this.e = am7Var;
        this.b = j;
        this.c = i;
        this.f = arrayList;
    }
}
