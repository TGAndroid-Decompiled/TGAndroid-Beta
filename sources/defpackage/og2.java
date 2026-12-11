package defpackage;

import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_phone;
import org.telegram.ui.Wallet.c;
public final class og2 implements qkc {
    public final byte a;
    public final Object b;
    public final Object c;

    public og2(c cVar, String str, xkc xkcVar) {
        this.a = (byte) 16;
        this.b = str;
        this.c = xkcVar;
    }

    private final void b(Object obj, Object obj2) {
        boolean z;
        nc8 nc8Var = (nc8) this.b;
        TL_phone.getGroupCallStars getgroupcallstars = (TL_phone.getGroupCallStars) this.c;
        TL_phone.groupCallStars groupcallstars = (TL_phone.groupCallStars) obj;
        TLRPC.TL_error tL_error = (TLRPC.TL_error) obj2;
        se6 se6Var = nc8Var.W;
        int i = nc8Var.O;
        boolean z2 = false;
        nc8Var.V = false;
        TLRPC.InputGroupCall inputGroupCall = nc8Var.P;
        if (inputGroupCall != null && inputGroupCall.id == getgroupcallstars.call.id) {
            if (groupcallstars != null) {
                li7.s1(i).k4(groupcallstars.users, false);
                li7.s1(i).d4(groupcallstars.chats, false);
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
                if (j != nc8Var.R || nc8Var.T != z) {
                    z2 = true;
                }
                nc8Var.R = j;
                nc8Var.U = groupcallstars.top_donors;
                nc8Var.T = z;
                if (z2) {
                    nc8Var.i();
                }
                nc8Var.s();
            }
            if (nc8Var.isAttachedToWindow()) {
                am.r(se6Var);
                am.g3(se6Var, 5000L);
            }
        }
    }

    private final void c(Object obj, Object obj2) {
        li7 li7Var = (li7) this.b;
        qkc qkcVar = (qkc) this.c;
        TLRPC.messages_Chats messages_chats = (TLRPC.messages_Chats) obj;
        TLRPC.TL_error tL_error = (TLRPC.TL_error) obj2;
        if (messages_chats != null) {
            ArrayList arrayList = new ArrayList(messages_chats.chats.size());
            li7Var.d4(messages_chats.chats, true);
            ArrayList<TLRPC.Chat> arrayList2 = messages_chats.chats;
            int size = arrayList2.size();
            int i = 0;
            while (i < size) {
                TLRPC.Chat chat = arrayList2.get(i);
                i++;
                TLRPC.Chat chat2 = chat;
                if (chat2.creator && !ve2.p0(chat2) && !ve2.Y(chat2)) {
                    arrayList.add(chat2);
                }
            }
            qkcVar.a(arrayList, null);
            return;
        }
        qkcVar.a(null, tL_error);
    }

    @Override
    public final void a(java.lang.Object r25, java.lang.Object r26) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.og2.a(java.lang.Object, java.lang.Object):void");
    }

    public og2(Object obj, Object obj2, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
    }
}
