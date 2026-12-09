package defpackage;

import j$.util.concurrent.ConcurrentHashMap;
import java.util.ArrayList;
import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public final class mh7 implements RequestDelegate {
    public final byte a = 1;
    public final long b;
    public final int c;
    public final Object d;
    public final Object e;
    public final Object f;

    public mh7(xi7 xi7Var, TLRPC.User user, long j, glc glcVar, int i) {
        this.d = xi7Var;
        this.e = user;
        this.b = j;
        this.f = glcVar;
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
                xi7 xi7Var = (xi7) obj3;
                TLRPC.User user = (TLRPC.User) obj2;
                glc glcVar = (glc) obj;
                ConcurrentHashMap concurrentHashMap = xi7Var.l1;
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
                    xi7Var.k4(tL_users_userFull.users, false);
                    xi7Var.d4(tL_users_userFull.chats, false);
                    TLRPC.UserFull userFull2 = tL_users_userFull.full_user;
                    userFull2.user = xi7Var.X1(Long.valueOf(userFull2.id));
                    xi7Var.getMessagesStorage().m2(userFull, false);
                    xi7Var.O1().p0(this.b, userFull.stories);
                    zg2 e = zg2.e(xi7Var.currentAccount);
                    TLRPC.UserFull userFull3 = tL_users_userFull.full_user;
                    e.p(userFull3.id, userFull3.wallpaper);
                    if (glcVar != null) {
                        glcVar.a(userFull);
                    }
                    bm.f3(new av6(xi7Var, userFull, user, this.c, (byte) 1));
                    return;
                }
                bm.f3(new gd7(xi7Var, user, (byte) 1));
                return;
            default:
                d19 d19Var = (d19) obj3;
                d19Var.getClass();
                bm.f3(new bf(d19Var, tLObject, (ml7) obj2, this.b, this.c, (ArrayList) obj));
                return;
        }
    }

    public mh7(d19 d19Var, ml7 ml7Var, long j, int i, ArrayList arrayList) {
        this.d = d19Var;
        this.e = ml7Var;
        this.b = j;
        this.c = i;
        this.f = arrayList;
    }
}
