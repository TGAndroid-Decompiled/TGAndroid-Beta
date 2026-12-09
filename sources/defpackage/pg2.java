package defpackage;

import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_phone;
import org.telegram.ui.Wallet.c;
public final class pg2 implements zkc {
    public final byte a;
    public final Object b;
    public final Object c;

    public pg2(c cVar, String str, glc glcVar) {
        this.a = (byte) 16;
        this.b = str;
        this.c = glcVar;
    }

    private final void b(Object obj, Object obj2) {
        boolean z;
        wc8 wc8Var = (wc8) this.b;
        TL_phone.getGroupCallStars getgroupcallstars = (TL_phone.getGroupCallStars) this.c;
        TL_phone.groupCallStars groupcallstars = (TL_phone.groupCallStars) obj;
        TLRPC.TL_error tL_error = (TLRPC.TL_error) obj2;
        ue6 ue6Var = wc8Var.W;
        int i = wc8Var.O;
        boolean z2 = false;
        wc8Var.V = false;
        TLRPC.InputGroupCall inputGroupCall = wc8Var.P;
        if (inputGroupCall != null && inputGroupCall.id == getgroupcallstars.call.id) {
            if (groupcallstars != null) {
                xi7.s1(i).k4(groupcallstars.users, false);
                xi7.s1(i).d4(groupcallstars.chats, false);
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
                if (j != wc8Var.R || wc8Var.T != z) {
                    z2 = true;
                }
                wc8Var.R = j;
                wc8Var.U = groupcallstars.top_donors;
                wc8Var.T = z;
                if (z2) {
                    wc8Var.i();
                }
                wc8Var.s();
            }
            if (wc8Var.isAttachedToWindow()) {
                bm.r(ue6Var);
                bm.g3(ue6Var, 5000L);
            }
        }
    }

    private final void c(Object obj, Object obj2) {
        xi7 xi7Var = (xi7) this.b;
        zkc zkcVar = (zkc) this.c;
        TLRPC.messages_Chats messages_chats = (TLRPC.messages_Chats) obj;
        TLRPC.TL_error tL_error = (TLRPC.TL_error) obj2;
        if (messages_chats != null) {
            ArrayList arrayList = new ArrayList(messages_chats.chats.size());
            xi7Var.d4(messages_chats.chats, true);
            ArrayList<TLRPC.Chat> arrayList2 = messages_chats.chats;
            int size = arrayList2.size();
            int i = 0;
            while (i < size) {
                TLRPC.Chat chat = arrayList2.get(i);
                i++;
                TLRPC.Chat chat2 = chat;
                if (chat2.creator && !we2.p0(chat2) && !we2.Y(chat2)) {
                    arrayList.add(chat2);
                }
            }
            zkcVar.a(arrayList, null);
            return;
        }
        zkcVar.a(null, tL_error);
    }

    @Override
    public final void a(java.lang.Object r25, java.lang.Object r26) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.pg2.a(java.lang.Object, java.lang.Object):void");
    }

    public pg2(Object obj, Object obj2, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
    }
}
