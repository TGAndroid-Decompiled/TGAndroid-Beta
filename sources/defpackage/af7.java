package defpackage;

import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_bots;
public final class af7 implements glc {
    public final byte a = 1;
    public final xi7 b;
    public final int c;
    public final Object d;
    public final Object e;
    public final TLObject f;
    public final Runnable g;

    public af7(xi7 xi7Var, TLRPC.TL_messages_invitedUsers tL_messages_invitedUsers, int[] iArr, int i, TLRPC.Chat chat, wd8 wd8Var) {
        this.b = xi7Var;
        this.d = tL_messages_invitedUsers;
        this.e = iArr;
        this.c = i;
        this.f = chat;
        this.g = wd8Var;
    }

    @Override
    public final void a(Object obj) {
        byte b = this.a;
        Runnable runnable = this.g;
        TLObject tLObject = this.f;
        int i = this.c;
        Object obj2 = this.e;
        Object obj3 = this.d;
        xi7 xi7Var = this.b;
        switch (b) {
            case 0:
                boolean[] zArr = (boolean[]) obj3;
                TL_bots.BotInfo[] botInfoArr = (TL_bots.BotInfo[]) obj2;
                TLRPC.User user = (TLRPC.User) tLObject;
                ze7 ze7Var = (ze7) runnable;
                TL_bots.BotInfo botInfo = (TL_bots.BotInfo) obj;
                if (!zArr[0]) {
                    botInfoArr[0] = botInfo;
                    if (botInfo == null) {
                        TLRPC.UserFull Y1 = xi7Var.Y1(user.id);
                        if (Y1 == null) {
                            if (!zArr[0]) {
                                xi7Var.f3(user, i, true, new cg7(zArr, botInfoArr, ze7Var, (byte) 0));
                                return;
                            }
                            return;
                        }
                        botInfoArr[0] = Y1.bot_info;
                        ze7Var.run();
                        return;
                    }
                    ze7Var.run();
                    return;
                }
                return;
            default:
                TLRPC.TL_messages_invitedUsers tL_messages_invitedUsers = (TLRPC.TL_messages_invitedUsers) obj3;
                int[] iArr = (int[]) obj2;
                TLRPC.Chat chat = (TLRPC.Chat) tLObject;
                wd8 wd8Var = (wd8) runnable;
                TLRPC.TL_messages_invitedUsers tL_messages_invitedUsers2 = (TLRPC.TL_messages_invitedUsers) obj;
                xi7Var.getClass();
                if (tL_messages_invitedUsers2 != null) {
                    tL_messages_invitedUsers.missing_invitees.addAll(tL_messages_invitedUsers2.missing_invitees);
                }
                int i2 = iArr[0] + 1;
                iArr[0] = i2;
                if (i2 >= i) {
                    if (!tL_messages_invitedUsers.missing_invitees.isEmpty()) {
                        bm.f3(new wx6(xi7Var, chat, tL_messages_invitedUsers, (byte) 2));
                    }
                    if (wd8Var != null) {
                        wd8Var.run();
                        return;
                    }
                    return;
                }
                return;
        }
    }

    public af7(xi7 xi7Var, boolean[] zArr, TL_bots.BotInfo[] botInfoArr, TLRPC.User user, int i, ze7 ze7Var) {
        this.b = xi7Var;
        this.d = zArr;
        this.e = botInfoArr;
        this.f = user;
        this.c = i;
        this.g = ze7Var;
    }
}
