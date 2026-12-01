package defpackage;

import j$.util.concurrent.ConcurrentHashMap;
import java.util.ArrayList;
import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public final class ve7 implements RequestDelegate {
    public final byte a = 0;
    public final long b;
    public final int c;
    public final Object d;
    public final Object e;
    public final Object f;

    public ve7(fg7 fg7Var, TLRPC.User user, long j, shc shcVar, int i) {
        this.d = fg7Var;
        this.e = user;
        this.b = j;
        this.f = shcVar;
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
                fg7 fg7Var = (fg7) obj3;
                TLRPC.User user = (TLRPC.User) obj2;
                shc shcVar = (shc) obj;
                ConcurrentHashMap concurrentHashMap = fg7Var.j1;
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
                    fg7Var.j4(tL_users_userFull.users, false);
                    fg7Var.c4(tL_users_userFull.chats, false);
                    TLRPC.UserFull userFull2 = tL_users_userFull.full_user;
                    userFull2.user = fg7Var.X1(Long.valueOf(userFull2.id));
                    fg7Var.getMessagesStorage().l2(userFull, false);
                    fg7Var.O1().p0(this.b, userFull.stories);
                    dg2 e = dg2.e(fg7Var.currentAccount);
                    TLRPC.UserFull userFull3 = tL_users_userFull.full_user;
                    e.p(userFull3.id, userFull3.wallpaper);
                    if (shcVar != null) {
                        shcVar.a(userFull);
                    }
                    gl.d3(new ls6(fg7Var, userFull, user, this.c, (byte) 1));
                    return;
                }
                gl.d3(new pa7(fg7Var, user, (byte) 1));
                return;
            default:
                lx8 lx8Var = (lx8) obj3;
                lx8Var.getClass();
                gl.d3(new ge(lx8Var, tLObject, (vi7) obj2, this.b, this.c, (ArrayList) obj));
                return;
        }
    }

    public ve7(lx8 lx8Var, vi7 vi7Var, long j, int i, ArrayList arrayList) {
        this.d = lx8Var;
        this.e = vi7Var;
        this.b = j;
        this.c = i;
        this.f = arrayList;
    }
}
