package defpackage;

import j$.util.concurrent.ConcurrentHashMap;
import java.util.ArrayList;
import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public final class od7 implements RequestDelegate {
    public final byte a = 1;
    public final long b;
    public final int c;
    public final Object d;
    public final Object e;
    public final Object f;

    public od7(ye7 ye7Var, TLRPC.User user, long j, rfc rfcVar, int i) {
        this.d = ye7Var;
        this.e = user;
        this.b = j;
        this.f = rfcVar;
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
                ye7 ye7Var = (ye7) obj3;
                TLRPC.User user = (TLRPC.User) obj2;
                rfc rfcVar = (rfc) obj;
                ConcurrentHashMap concurrentHashMap = ye7Var.j1;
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
                    ye7Var.k4(tL_users_userFull.users, false);
                    ye7Var.d4(tL_users_userFull.chats, false);
                    TLRPC.UserFull userFull2 = tL_users_userFull.full_user;
                    userFull2.user = ye7Var.Y1(Long.valueOf(userFull2.id));
                    ye7Var.getMessagesStorage().l2(userFull, false);
                    ye7Var.P1().p0(this.b, userFull.stories);
                    gg2 e = gg2.e(ye7Var.currentAccount);
                    TLRPC.UserFull userFull3 = tL_users_userFull.full_user;
                    e.p(userFull3.id, userFull3.wallpaper);
                    if (rfcVar != null) {
                        rfcVar.a(userFull);
                    }
                    hm.c3(new er6(ye7Var, userFull, user, this.c, (byte) 1));
                    return;
                }
                hm.c3(new i97(ye7Var, user, (byte) 1));
                return;
            default:
                iv8 iv8Var = (iv8) obj3;
                iv8Var.getClass();
                hm.c3(new hf(iv8Var, tLObject, (nh7) obj2, this.b, this.c, (ArrayList) obj));
                return;
        }
    }

    public od7(iv8 iv8Var, nh7 nh7Var, long j, int i, ArrayList arrayList) {
        this.d = iv8Var;
        this.e = nh7Var;
        this.b = j;
        this.c = i;
        this.f = arrayList;
    }
}
