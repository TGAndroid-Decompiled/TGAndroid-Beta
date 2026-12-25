package defpackage;

import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_bots;
public final class fm7 implements cxc {
    public final byte a = 2;
    public final Object b;
    public final int c;
    public final Object d;
    public final Object e;
    public final TLObject f;
    public final Object g;

    public fm7(int i, String str, boolean[] zArr, se5 se5Var, TLRPC.User user, String str2) {
        this.c = i;
        this.b = str;
        this.d = zArr;
        this.e = se5Var;
        this.f = user;
        this.g = str2;
    }

    @Override
    public final void a(Object obj) {
        switch (this.a) {
            case 0:
                cq7 cq7Var = (cq7) this.b;
                boolean[] zArr = (boolean[]) this.d;
                TL_bots.BotInfo[] botInfoArr = (TL_bots.BotInfo[]) this.e;
                TLRPC.User user = (TLRPC.User) this.f;
                int i = this.c;
                em7 em7Var = (em7) this.g;
                TL_bots.BotInfo botInfo = (TL_bots.BotInfo) obj;
                if (!zArr[0]) {
                    botInfoArr[0] = botInfo;
                    if (botInfo == null) {
                        TLRPC.UserFull c2 = cq7Var.c2(user.id);
                        if (c2 == null) {
                            if (!zArr[0]) {
                                cq7Var.k3(user, i, true, new se(zArr, botInfoArr, em7Var, (byte) 29));
                                return;
                            }
                            return;
                        }
                        botInfoArr[0] = c2.bot_info;
                        em7Var.run();
                        return;
                    }
                    em7Var.run();
                    return;
                }
                return;
            case 1:
                cq7 cq7Var2 = (cq7) this.b;
                TLRPC.TL_messages_invitedUsers tL_messages_invitedUsers = (TLRPC.TL_messages_invitedUsers) this.d;
                int[] iArr = (int[]) this.e;
                int i2 = this.c;
                TLRPC.Chat chat = (TLRPC.Chat) this.f;
                m98 m98Var = (m98) this.g;
                TLRPC.TL_messages_invitedUsers tL_messages_invitedUsers2 = (TLRPC.TL_messages_invitedUsers) obj;
                cq7Var2.getClass();
                if (tL_messages_invitedUsers2 != null) {
                    tL_messages_invitedUsers.missing_invitees.addAll(tL_messages_invitedUsers2.missing_invitees);
                }
                int i3 = iArr[0] + 1;
                iArr[0] = i3;
                if (i3 >= i2) {
                    if (!tL_messages_invitedUsers.missing_invitees.isEmpty()) {
                        cn.g3(new z47((Object) cq7Var2, (Object) chat, (Object) tL_messages_invitedUsers, (byte) 2));
                    }
                    if (m98Var != null) {
                        m98Var.run();
                        return;
                    }
                    return;
                }
                return;
            default:
                int i4 = this.c;
                String str = (String) this.b;
                boolean[] zArr2 = (boolean[]) this.d;
                se5 se5Var = (se5) this.e;
                TLRPC.User user2 = (TLRPC.User) this.f;
                String str2 = (String) this.g;
                if (((Boolean) obj).booleanValue()) {
                    gwc.g().edit().putBoolean(gwc.d(i4, str).concat("_accepted"), true).apply();
                    return;
                } else if (!zArr2[0] && se5Var.m) {
                    gwc.h(i4, str, user2.id);
                    fwc.j(fwc.k(), "WALLET_SEND_UNCERTAIN");
                    return;
                } else {
                    gwc.a(i4, str);
                    y50.w(uo6.a0(null, null, 2131750425, str2), fwc.k(), 2131624012, 36);
                    return;
                }
        }
    }

    public fm7(cq7 cq7Var, TLRPC.TL_messages_invitedUsers tL_messages_invitedUsers, int[] iArr, int i, TLRPC.Chat chat, m98 m98Var) {
        this.b = cq7Var;
        this.d = tL_messages_invitedUsers;
        this.e = iArr;
        this.c = i;
        this.f = chat;
        this.g = m98Var;
    }

    public fm7(cq7 cq7Var, boolean[] zArr, TL_bots.BotInfo[] botInfoArr, TLRPC.User user, int i, em7 em7Var) {
        this.b = cq7Var;
        this.d = zArr;
        this.e = botInfoArr;
        this.f = user;
        this.c = i;
        this.g = em7Var;
    }
}
