package defpackage;

import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_bots;
public final class um7 implements kyc {
    public final byte a = 2;
    public final Object b;
    public final int c;
    public final Object d;
    public final Object e;
    public final TLObject f;
    public final Object g;

    public um7(int i, String str, boolean[] zArr, we5 we5Var, TLRPC.User user, String str2) {
        this.c = i;
        this.b = str;
        this.d = zArr;
        this.e = we5Var;
        this.f = user;
        this.g = str2;
    }

    @Override
    public final void a(Object obj) {
        switch (this.a) {
            case 0:
                pq7 pq7Var = (pq7) this.b;
                boolean[] zArr = (boolean[]) this.d;
                TL_bots.BotInfo[] botInfoArr = (TL_bots.BotInfo[]) this.e;
                TLRPC.User user = (TLRPC.User) this.f;
                int i = this.c;
                tm7 tm7Var = (tm7) this.g;
                TL_bots.BotInfo botInfo = (TL_bots.BotInfo) obj;
                if (!zArr[0]) {
                    botInfoArr[0] = botInfo;
                    if (botInfo == null) {
                        TLRPC.UserFull b2 = pq7Var.b2(user.id);
                        if (b2 == null) {
                            if (!zArr[0]) {
                                pq7Var.j3(user, i, true, new se(zArr, botInfoArr, tm7Var, (byte) 29));
                                return;
                            }
                            return;
                        }
                        botInfoArr[0] = b2.bot_info;
                        tm7Var.run();
                        return;
                    }
                    tm7Var.run();
                    return;
                }
                return;
            case 1:
                pq7 pq7Var2 = (pq7) this.b;
                TLRPC.TL_messages_invitedUsers tL_messages_invitedUsers = (TLRPC.TL_messages_invitedUsers) this.d;
                int[] iArr = (int[]) this.e;
                int i2 = this.c;
                TLRPC.Chat chat = (TLRPC.Chat) this.f;
                r98 r98Var = (r98) this.g;
                TLRPC.TL_messages_invitedUsers tL_messages_invitedUsers2 = (TLRPC.TL_messages_invitedUsers) obj;
                pq7Var2.getClass();
                if (tL_messages_invitedUsers2 != null) {
                    tL_messages_invitedUsers.missing_invitees.addAll(tL_messages_invitedUsers2.missing_invitees);
                }
                int i3 = iArr[0] + 1;
                iArr[0] = i3;
                if (i3 >= i2) {
                    if (!tL_messages_invitedUsers.missing_invitees.isEmpty()) {
                        cn.g3(new o57(pq7Var2, chat, tL_messages_invitedUsers, (byte) 2));
                    }
                    if (r98Var != null) {
                        r98Var.run();
                        return;
                    }
                    return;
                }
                return;
            default:
                int i4 = this.c;
                String str = (String) this.b;
                boolean[] zArr2 = (boolean[]) this.d;
                we5 we5Var = (we5) this.e;
                TLRPC.User user2 = (TLRPC.User) this.f;
                String str2 = (String) this.g;
                if (((Boolean) obj).booleanValue()) {
                    oxc.g().edit().putBoolean(oxc.d(i4, str).concat("_accepted"), true).apply();
                    return;
                } else if (!zArr2[0] && we5Var.m) {
                    oxc.h(i4, str, user2.id);
                    nxc.j(nxc.k(), "WALLET_SEND_UNCERTAIN");
                    return;
                } else {
                    oxc.a(i4, str);
                    y50.w(xo6.a0(null, null, 2131750425, str2), nxc.k(), 2131624012, 36);
                    return;
                }
        }
    }

    public um7(pq7 pq7Var, TLRPC.TL_messages_invitedUsers tL_messages_invitedUsers, int[] iArr, int i, TLRPC.Chat chat, r98 r98Var) {
        this.b = pq7Var;
        this.d = tL_messages_invitedUsers;
        this.e = iArr;
        this.c = i;
        this.f = chat;
        this.g = r98Var;
    }

    public um7(pq7 pq7Var, boolean[] zArr, TL_bots.BotInfo[] botInfoArr, TLRPC.User user, int i, tm7 tm7Var) {
        this.b = pq7Var;
        this.d = zArr;
        this.e = botInfoArr;
        this.f = user;
        this.c = i;
        this.g = tm7Var;
    }
}
