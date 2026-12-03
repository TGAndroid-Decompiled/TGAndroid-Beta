package defpackage;

import j$.util.concurrent.ConcurrentHashMap;
import java.util.ArrayList;
import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public final class of7 implements RequestDelegate {
    public final byte a = 1;
    public final long b;
    public final int c;
    public final Object d;
    public final Object e;
    public final Object f;

    public of7(yg7 yg7Var, TLRPC.User user, long j, pic picVar, int i) {
        this.d = yg7Var;
        this.e = user;
        this.b = j;
        this.f = picVar;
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
                yg7 yg7Var = (yg7) obj3;
                TLRPC.User user = (TLRPC.User) obj2;
                pic picVar = (pic) obj;
                ConcurrentHashMap concurrentHashMap = yg7Var.j1;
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
                    yg7Var.i4(tL_users_userFull.users, false);
                    yg7Var.b4(tL_users_userFull.chats, false);
                    TLRPC.UserFull userFull2 = tL_users_userFull.full_user;
                    userFull2.user = yg7Var.X1(Long.valueOf(userFull2.id));
                    yg7Var.getMessagesStorage().l2(userFull, false);
                    yg7Var.O1().p0(this.b, userFull.stories);
                    qg2 e = qg2.e(yg7Var.currentAccount);
                    TLRPC.UserFull userFull3 = tL_users_userFull.full_user;
                    e.p(userFull3.id, userFull3.wallpaper);
                    if (picVar != null) {
                        picVar.a(userFull);
                    }
                    ol.d3(new dt6(yg7Var, userFull, user, this.c, (byte) 1));
                    return;
                }
                ol.d3(new hb7(yg7Var, user, (byte) 1));
                return;
            default:
                cy8 cy8Var = (cy8) obj3;
                cy8Var.getClass();
                ol.d3(new oe(cy8Var, tLObject, (oj7) obj2, this.b, this.c, (ArrayList) obj));
                return;
        }
    }

    public of7(cy8 cy8Var, oj7 oj7Var, long j, int i, ArrayList arrayList) {
        this.d = cy8Var;
        this.e = oj7Var;
        this.b = j;
        this.c = i;
        this.f = arrayList;
    }
}
