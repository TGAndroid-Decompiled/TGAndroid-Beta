package defpackage;

import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_phone;
import org.telegram.ui.Wallet.c;
public final class af2 implements ggc {
    public final byte a;
    public final Object b;
    public final Object c;

    public af2(c cVar, String str, ngc ngcVar) {
        this.a = (byte) 16;
        this.b = str;
        this.c = ngcVar;
    }

    private final void b(Object obj, Object obj2) {
        boolean z;
        h88 h88Var = (h88) this.b;
        TL_phone.getGroupCallStars getgroupcallstars = (TL_phone.getGroupCallStars) this.c;
        TL_phone.groupCallStars groupcallstars = (TL_phone.groupCallStars) obj;
        TLRPC.TL_error tL_error = (TLRPC.TL_error) obj2;
        gb6 gb6Var = h88Var.W;
        int i = h88Var.O;
        boolean z2 = false;
        h88Var.V = false;
        TLRPC.InputGroupCall inputGroupCall = h88Var.P;
        if (inputGroupCall != null && inputGroupCall.id == getgroupcallstars.call.id) {
            if (groupcallstars != null) {
                ef7.s1(i).j4(groupcallstars.users, false);
                ef7.s1(i).c4(groupcallstars.chats, false);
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
                if (j != h88Var.R || h88Var.T != z) {
                    z2 = true;
                }
                h88Var.R = j;
                h88Var.U = groupcallstars.top_donors;
                h88Var.T = z;
                if (z2) {
                    h88Var.i();
                }
                h88Var.s();
            }
            if (h88Var.isAttachedToWindow()) {
                hl.r(gb6Var);
                hl.e3(gb6Var, 5000L);
            }
        }
    }

    private final void c(Object obj, Object obj2) {
        ef7 ef7Var = (ef7) this.b;
        ggc ggcVar = (ggc) this.c;
        TLRPC.messages_Chats messages_chats = (TLRPC.messages_Chats) obj;
        TLRPC.TL_error tL_error = (TLRPC.TL_error) obj2;
        if (messages_chats != null) {
            ArrayList arrayList = new ArrayList(messages_chats.chats.size());
            ef7Var.c4(messages_chats.chats, true);
            ArrayList<TLRPC.Chat> arrayList2 = messages_chats.chats;
            int size = arrayList2.size();
            int i = 0;
            while (i < size) {
                TLRPC.Chat chat = arrayList2.get(i);
                i++;
                TLRPC.Chat chat2 = chat;
                if (chat2.creator && !gd2.p0(chat2) && !gd2.Y(chat2)) {
                    arrayList.add(chat2);
                }
            }
            ggcVar.a(arrayList, null);
            return;
        }
        ggcVar.a(null, tL_error);
    }

    @Override
    public final void a(java.lang.Object r24, java.lang.Object r25) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.af2.a(java.lang.Object, java.lang.Object):void");
    }

    public af2(Object obj, Object obj2, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
    }
}
