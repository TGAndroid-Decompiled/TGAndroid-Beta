package defpackage;

import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_phone;
import org.telegram.ui.Wallet.c;
public final class gg2 implements yjc {
    public final byte a;
    public final Object b;
    public final Object c;

    public gg2(c cVar, String str, fkc fkcVar) {
        this.a = (byte) 16;
        this.b = str;
        this.c = fkcVar;
    }

    private final void b(Object obj, Object obj2) {
        boolean z;
        kb8 kb8Var = (kb8) this.b;
        TL_phone.getGroupCallStars getgroupcallstars = (TL_phone.getGroupCallStars) this.c;
        TL_phone.groupCallStars groupcallstars = (TL_phone.groupCallStars) obj;
        TLRPC.TL_error tL_error = (TLRPC.TL_error) obj2;
        jd6 jd6Var = kb8Var.W;
        int i = kb8Var.O;
        boolean z2 = false;
        kb8Var.V = false;
        TLRPC.InputGroupCall inputGroupCall = kb8Var.P;
        if (inputGroupCall != null && inputGroupCall.id == getgroupcallstars.call.id) {
            if (groupcallstars != null) {
                kh7.s1(i).k4(groupcallstars.users, false);
                kh7.s1(i).d4(groupcallstars.chats, false);
                int i2 = 0;
                while (true) {
                    if (i2 >= groupcallstars.top_donors.size()) {
                        break;
                    } else if (groupcallstars.top_donors.get(i2).my) {
                        if (groupcallstars.top_donors.get(i2).stars > 0) {
                            z = true;
                        }
                    } else {
                        i2++;
                    }
                }
                z = false;
                long j = groupcallstars.total_stars;
                if (j != kb8Var.R || kb8Var.T != z) {
                    z2 = true;
                }
                kb8Var.R = j;
                kb8Var.U = groupcallstars.top_donors;
                kb8Var.T = z;
                if (z2) {
                    kb8Var.i();
                }
                kb8Var.s();
            }
            if (kb8Var.isAttachedToWindow()) {
                pl.r(jd6Var);
                pl.f3(jd6Var, 5000L);
            }
        }
    }

    private final void c(Object obj, Object obj2) {
        kh7 kh7Var = (kh7) this.b;
        yjc yjcVar = (yjc) this.c;
        TLRPC.messages_Chats messages_chats = (TLRPC.messages_Chats) obj;
        TLRPC.TL_error tL_error = (TLRPC.TL_error) obj2;
        if (messages_chats != null) {
            ArrayList arrayList = new ArrayList(messages_chats.chats.size());
            kh7Var.d4(messages_chats.chats, true);
            ArrayList<TLRPC.Chat> arrayList2 = messages_chats.chats;
            int size = arrayList2.size();
            int i = 0;
            while (i < size) {
                TLRPC.Chat chat = arrayList2.get(i);
                i++;
                TLRPC.Chat chat2 = chat;
                if (chat2.creator && !ne2.p0(chat2) && !ne2.Y(chat2)) {
                    arrayList.add(chat2);
                }
            }
            yjcVar.a(arrayList, null);
            return;
        }
        yjcVar.a(null, tL_error);
    }

    @Override
    public final void a(java.lang.Object r25, java.lang.Object r26) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.gg2.a(java.lang.Object, java.lang.Object):void");
    }

    public gg2(Object obj, Object obj2, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
    }
}
