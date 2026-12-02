package defpackage;

import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_phone;
import org.telegram.ui.Wallet.c;
public final class gg2 implements jic {
    public final byte a;
    public final Object b;
    public final Object c;

    public gg2(c cVar, String str, qic qicVar) {
        this.a = (byte) 16;
        this.b = str;
        this.c = qicVar;
    }

    private final void b(Object obj, Object obj2) {
        boolean z;
        ba8 ba8Var = (ba8) this.b;
        TL_phone.getGroupCallStars getgroupcallstars = (TL_phone.getGroupCallStars) this.c;
        TL_phone.groupCallStars groupcallstars = (TL_phone.groupCallStars) obj;
        TLRPC.TL_error tL_error = (TLRPC.TL_error) obj2;
        zc6 zc6Var = ba8Var.W;
        int i = ba8Var.O;
        boolean z2 = false;
        ba8Var.V = false;
        TLRPC.InputGroupCall inputGroupCall = ba8Var.P;
        if (inputGroupCall != null && inputGroupCall.id == getgroupcallstars.call.id) {
            if (groupcallstars != null) {
                zg7.s1(i).i4(groupcallstars.users, false);
                zg7.s1(i).b4(groupcallstars.chats, false);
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
                if (j != ba8Var.R || ba8Var.T != z) {
                    z2 = true;
                }
                ba8Var.R = j;
                ba8Var.U = groupcallstars.top_donors;
                ba8Var.T = z;
                if (z2) {
                    ba8Var.i();
                }
                ba8Var.s();
            }
            if (ba8Var.isAttachedToWindow()) {
                ol.r(zc6Var);
                ol.e3(zc6Var, 5000L);
            }
        }
    }

    private final void c(Object obj, Object obj2) {
        zg7 zg7Var = (zg7) this.b;
        jic jicVar = (jic) this.c;
        TLRPC.messages_Chats messages_chats = (TLRPC.messages_Chats) obj;
        TLRPC.TL_error tL_error = (TLRPC.TL_error) obj2;
        if (messages_chats != null) {
            ArrayList arrayList = new ArrayList(messages_chats.chats.size());
            zg7Var.b4(messages_chats.chats, true);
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
            jicVar.a(arrayList, null);
            return;
        }
        jicVar.a(null, tL_error);
    }

    @Override
    public final void a(java.lang.Object r24, java.lang.Object r25) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.gg2.a(java.lang.Object, java.lang.Object):void");
    }

    public gg2(Object obj, Object obj2, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
    }
}
