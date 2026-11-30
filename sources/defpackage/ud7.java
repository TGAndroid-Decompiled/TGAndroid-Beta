package defpackage;

import j$.util.concurrent.ConcurrentHashMap;
import java.util.ArrayList;
import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public final class ud7 implements RequestDelegate {
    public final byte a = 0;
    public final long b;
    public final int c;
    public final Object d;
    public final Object e;
    public final Object f;

    public ud7(ef7 ef7Var, TLRPC.User user, long j, ngc ngcVar, int i) {
        this.d = ef7Var;
        this.e = user;
        this.b = j;
        this.f = ngcVar;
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
                ef7 ef7Var = (ef7) obj3;
                TLRPC.User user = (TLRPC.User) obj2;
                ngc ngcVar = (ngc) obj;
                ConcurrentHashMap concurrentHashMap = ef7Var.j1;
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
                    ef7Var.j4(tL_users_userFull.users, false);
                    ef7Var.c4(tL_users_userFull.chats, false);
                    TLRPC.UserFull userFull2 = tL_users_userFull.full_user;
                    userFull2.user = ef7Var.X1(Long.valueOf(userFull2.id));
                    ef7Var.getMessagesStorage().l2(userFull, false);
                    ef7Var.O1().p0(this.b, userFull.stories);
                    kf2 e = kf2.e(ef7Var.currentAccount);
                    TLRPC.UserFull userFull3 = tL_users_userFull.full_user;
                    e.p(userFull3.id, userFull3.wallpaper);
                    if (ngcVar != null) {
                        ngcVar.a(userFull);
                    }
                    hl.d3(new nr6(ef7Var, userFull, user, this.c, (byte) 1));
                    return;
                }
                hl.d3(new o97(ef7Var, user, (byte) 1));
                return;
            default:
                iw8 iw8Var = (iw8) obj3;
                iw8Var.getClass();
                hl.d3(new he(iw8Var, tLObject, (uh7) obj2, this.b, this.c, (ArrayList) obj));
                return;
        }
    }

    public ud7(iw8 iw8Var, uh7 uh7Var, long j, int i, ArrayList arrayList) {
        this.d = iw8Var;
        this.e = uh7Var;
        this.b = j;
        this.c = i;
        this.f = arrayList;
    }
}
