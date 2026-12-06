package defpackage;

import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_phone;
import org.telegram.ui.Wallet.c;
public final class lg2 implements fkc {
    public final byte a;
    public final Object b;
    public final Object c;

    public lg2(c cVar, String str, mkc mkcVar) {
        this.a = (byte) 16;
        this.b = str;
        this.c = mkcVar;
    }

    private final void b(Object obj, Object obj2) {
        boolean z;
        rb8 rb8Var = (rb8) this.b;
        TL_phone.getGroupCallStars getgroupcallstars = (TL_phone.getGroupCallStars) this.c;
        TL_phone.groupCallStars groupcallstars = (TL_phone.groupCallStars) obj;
        TLRPC.TL_error tL_error = (TLRPC.TL_error) obj2;
        od6 od6Var = rb8Var.W;
        int i = rb8Var.O;
        boolean z2 = false;
        rb8Var.V = false;
        TLRPC.InputGroupCall inputGroupCall = rb8Var.P;
        if (inputGroupCall != null && inputGroupCall.id == getgroupcallstars.call.id) {
            if (groupcallstars != null) {
                qh7.s1(i).k4(groupcallstars.users, false);
                qh7.s1(i).d4(groupcallstars.chats, false);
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
                if (j != rb8Var.R || rb8Var.T != z) {
                    z2 = true;
                }
                rb8Var.R = j;
                rb8Var.U = groupcallstars.top_donors;
                rb8Var.T = z;
                if (z2) {
                    rb8Var.i();
                }
                rb8Var.s();
            }
            if (rb8Var.isAttachedToWindow()) {
                ul.r(od6Var);
                ul.f3(od6Var, 5000L);
            }
        }
    }

    private final void c(Object obj, Object obj2) {
        qh7 qh7Var = (qh7) this.b;
        fkc fkcVar = (fkc) this.c;
        TLRPC.messages_Chats messages_chats = (TLRPC.messages_Chats) obj;
        TLRPC.TL_error tL_error = (TLRPC.TL_error) obj2;
        if (messages_chats != null) {
            ArrayList arrayList = new ArrayList(messages_chats.chats.size());
            qh7Var.d4(messages_chats.chats, true);
            ArrayList<TLRPC.Chat> arrayList2 = messages_chats.chats;
            int size = arrayList2.size();
            int i = 0;
            while (i < size) {
                TLRPC.Chat chat = arrayList2.get(i);
                i++;
                TLRPC.Chat chat2 = chat;
                if (chat2.creator && !se2.p0(chat2) && !se2.Y(chat2)) {
                    arrayList.add(chat2);
                }
            }
            fkcVar.a(arrayList, null);
            return;
        }
        fkcVar.a(null, tL_error);
    }

    @Override
    public final void a(java.lang.Object r25, java.lang.Object r26) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.lg2.a(java.lang.Object, java.lang.Object):void");
    }

    public lg2(Object obj, Object obj2, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
    }
}
