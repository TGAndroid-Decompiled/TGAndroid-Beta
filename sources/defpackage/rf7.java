package defpackage;

import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_bots;
public final class rf7 implements cnc {
    public final byte a = 1;
    public final oj7 b;
    public final int c;
    public final Object d;
    public final Object e;
    public final TLObject f;
    public final Runnable g;

    public rf7(oj7 oj7Var, TLRPC.TL_messages_invitedUsers tL_messages_invitedUsers, int[] iArr, int i, TLRPC.Chat chat, xa8 xa8Var) {
        this.b = oj7Var;
        this.d = tL_messages_invitedUsers;
        this.e = iArr;
        this.c = i;
        this.f = chat;
        this.g = xa8Var;
    }

    @Override
    public final void a(Object obj) {
        byte b = this.a;
        Runnable runnable = this.g;
        TLObject tLObject = this.f;
        int i = this.c;
        Object obj2 = this.e;
        Object obj3 = this.d;
        oj7 oj7Var = this.b;
        switch (b) {
            case 0:
                boolean[] zArr = (boolean[]) obj3;
                TL_bots.BotInfo[] botInfoArr = (TL_bots.BotInfo[]) obj2;
                TLRPC.User user = (TLRPC.User) tLObject;
                qf7 qf7Var = (qf7) runnable;
                TL_bots.BotInfo botInfo = (TL_bots.BotInfo) obj;
                if (!zArr[0]) {
                    botInfoArr[0] = botInfo;
                    if (botInfo == null) {
                        TLRPC.UserFull Y1 = oj7Var.Y1(user.id);
                        if (Y1 == null) {
                            if (!zArr[0]) {
                                oj7Var.f3(user, i, true, new rd(zArr, botInfoArr, qf7Var, (byte) 29));
                                return;
                            }
                            return;
                        }
                        botInfoArr[0] = Y1.bot_info;
                        qf7Var.run();
                        return;
                    }
                    qf7Var.run();
                    return;
                }
                return;
            default:
                TLRPC.TL_messages_invitedUsers tL_messages_invitedUsers = (TLRPC.TL_messages_invitedUsers) obj3;
                int[] iArr = (int[]) obj2;
                TLRPC.Chat chat = (TLRPC.Chat) tLObject;
                xa8 xa8Var = (xa8) runnable;
                TLRPC.TL_messages_invitedUsers tL_messages_invitedUsers2 = (TLRPC.TL_messages_invitedUsers) obj;
                oj7Var.getClass();
                if (tL_messages_invitedUsers2 != null) {
                    tL_messages_invitedUsers.missing_invitees.addAll(tL_messages_invitedUsers2.missing_invitees);
                }
                int i2 = iArr[0] + 1;
                iArr[0] = i2;
                if (i2 >= i) {
                    if (!tL_messages_invitedUsers.missing_invitees.isEmpty()) {
                        bm.f3(new ly6(oj7Var, chat, tL_messages_invitedUsers, (byte) 2));
                    }
                    if (xa8Var != null) {
                        xa8Var.run();
                        return;
                    }
                    return;
                }
                return;
        }
    }

    public rf7(oj7 oj7Var, boolean[] zArr, TL_bots.BotInfo[] botInfoArr, TLRPC.User user, int i, qf7 qf7Var) {
        this.b = oj7Var;
        this.d = zArr;
        this.e = botInfoArr;
        this.f = user;
        this.c = i;
        this.g = qf7Var;
    }
}
