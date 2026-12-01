package defpackage;

import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_phone;
import org.telegram.ui.Wallet.c;
public final class tf2 implements lhc {
    public final byte a;
    public final Object b;
    public final Object c;

    public tf2(c cVar, String str, shc shcVar) {
        this.a = (byte) 16;
        this.b = str;
        this.c = shcVar;
    }

    private final void b(Object obj, Object obj2) {
        boolean z;
        k98 k98Var = (k98) this.b;
        TL_phone.getGroupCallStars getgroupcallstars = (TL_phone.getGroupCallStars) this.c;
        TL_phone.groupCallStars groupcallstars = (TL_phone.groupCallStars) obj;
        TLRPC.TL_error tL_error = (TLRPC.TL_error) obj2;
        fc6 fc6Var = k98Var.W;
        int i = k98Var.O;
        boolean z2 = false;
        k98Var.V = false;
        TLRPC.InputGroupCall inputGroupCall = k98Var.P;
        if (inputGroupCall != null && inputGroupCall.id == getgroupcallstars.call.id) {
            if (groupcallstars != null) {
                fg7.s1(i).j4(groupcallstars.users, false);
                fg7.s1(i).c4(groupcallstars.chats, false);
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
                if (j != k98Var.R || k98Var.T != z) {
                    z2 = true;
                }
                k98Var.R = j;
                k98Var.U = groupcallstars.top_donors;
                k98Var.T = z;
                if (z2) {
                    k98Var.i();
                }
                k98Var.s();
            }
            if (k98Var.isAttachedToWindow()) {
                gl.r(fc6Var);
                gl.e3(fc6Var, 5000L);
            }
        }
    }

    private final void c(Object obj, Object obj2) {
        fg7 fg7Var = (fg7) this.b;
        lhc lhcVar = (lhc) this.c;
        TLRPC.messages_Chats messages_chats = (TLRPC.messages_Chats) obj;
        TLRPC.TL_error tL_error = (TLRPC.TL_error) obj2;
        if (messages_chats != null) {
            ArrayList arrayList = new ArrayList(messages_chats.chats.size());
            fg7Var.c4(messages_chats.chats, true);
            ArrayList<TLRPC.Chat> arrayList2 = messages_chats.chats;
            int size = arrayList2.size();
            int i = 0;
            while (i < size) {
                TLRPC.Chat chat = arrayList2.get(i);
                i++;
                TLRPC.Chat chat2 = chat;
                if (chat2.creator && !ae2.p0(chat2) && !ae2.Y(chat2)) {
                    arrayList.add(chat2);
                }
            }
            lhcVar.a(arrayList, null);
            return;
        }
        lhcVar.a(null, tL_error);
    }

    @Override
    public final void a(java.lang.Object r24, java.lang.Object r25) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.tf2.a(java.lang.Object, java.lang.Object):void");
    }

    public tf2(Object obj, Object obj2, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
    }
}
