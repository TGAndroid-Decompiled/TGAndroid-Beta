package defpackage;

import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_bots;
public final class mm7 implements qhe {
    public final byte a = 2;
    public final Object b;
    public final int c;
    public final Object d;
    public final Object e;
    public final TLObject f;
    public final Object g;

    public mm7(int i, String str, boolean[] zArr, pe5 pe5Var, TLRPC.User user, String str2) {
        this.c = i;
        this.b = str;
        this.d = zArr;
        this.e = pe5Var;
        this.f = user;
        this.g = str2;
    }

    @Override
    public final void a(Object obj) {
        switch (this.a) {
            case 0:
                kq7 kq7Var = (kq7) this.b;
                boolean[] zArr = (boolean[]) this.d;
                TL_bots.BotInfo[] botInfoArr = (TL_bots.BotInfo[]) this.e;
                TLRPC.User user = (TLRPC.User) this.f;
                int i = this.c;
                lm7 lm7Var = (lm7) this.g;
                TL_bots.BotInfo botInfo = (TL_bots.BotInfo) obj;
                if (!zArr[0]) {
                    botInfoArr[0] = botInfo;
                    if (botInfo == null) {
                        TLRPC.UserFull c2 = kq7Var.c2(user.id);
                        if (c2 == null) {
                            if (!zArr[0]) {
                                kq7Var.k3(user, i, true, new mn7(zArr, botInfoArr, lm7Var, (byte) 0));
                                return;
                            }
                            return;
                        }
                        botInfoArr[0] = c2.bot_info;
                        lm7Var.run();
                        return;
                    }
                    lm7Var.run();
                    return;
                }
                return;
            case 1:
                kq7 kq7Var2 = (kq7) this.b;
                kmc kmcVar = (kmc) this.d;
                int[] iArr = (int[]) this.e;
                int i2 = this.c;
                TLRPC.Chat chat = (TLRPC.Chat) this.f;
                m98 m98Var = (m98) this.g;
                kmc kmcVar2 = (kmc) obj;
                kq7Var2.getClass();
                if (kmcVar2 != null) {
                    kmcVar.missing_invitees.addAll(kmcVar2.missing_invitees);
                }
                int i3 = iArr[0] + 1;
                iArr[0] = i3;
                if (i3 >= i2) {
                    if (!kmcVar.missing_invitees.isEmpty()) {
                        an.h3(new h57(kq7Var2, chat, kmcVar, (byte) 2));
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
                pe5 pe5Var = (pe5) this.e;
                TLRPC.User user2 = (TLRPC.User) this.f;
                String str2 = (String) this.g;
                if (((Boolean) obj).booleanValue()) {
                    uge.g().edit().putBoolean(uge.d(i4, str).concat("_accepted"), true).apply();
                    return;
                } else if (!zArr2[0] && pe5Var.m) {
                    uge.h(i4, str, user2.id);
                    tge.j(tge.k(), "WALLET_SEND_UNCERTAIN");
                    return;
                } else {
                    uge.a(i4, str);
                    w50.w(qo6.a0(null, null, 2131750425, str2), tge.k(), 2131624012, 36);
                    return;
                }
        }
    }

    public mm7(kq7 kq7Var, kmc kmcVar, int[] iArr, int i, TLRPC.Chat chat, m98 m98Var) {
        this.b = kq7Var;
        this.d = kmcVar;
        this.e = iArr;
        this.c = i;
        this.f = chat;
        this.g = m98Var;
    }

    public mm7(kq7 kq7Var, boolean[] zArr, TL_bots.BotInfo[] botInfoArr, TLRPC.User user, int i, lm7 lm7Var) {
        this.b = kq7Var;
        this.d = zArr;
        this.e = botInfoArr;
        this.f = user;
        this.c = i;
        this.g = lm7Var;
    }
}
