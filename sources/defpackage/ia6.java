package defpackage;

import java.util.ArrayList;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public final class ia6 implements RequestDelegate {
    public final byte a;
    public final za6 b;

    public ia6(za6 za6Var, byte b) {
        this.a = b;
        this.b = za6Var;
    }

    @Override
    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
        String G;
        byte b = this.a;
        za6 za6Var = this.b;
        switch (b) {
            case 0:
                bm.f3(new x76(za6Var, tLObject, (byte) 2));
                return;
            case 1:
                if (tLObject instanceof TLRPC.TL_boolTrue) {
                    bm.f3(za6Var.y2);
                    return;
                }
                return;
            default:
                if (tL_error == null) {
                    TLRPC.TL_messages_inactiveChats tL_messages_inactiveChats = (TLRPC.TL_messages_inactiveChats) tLObject;
                    ArrayList arrayList = new ArrayList();
                    int min = Math.min(tL_messages_inactiveChats.chats.size(), tL_messages_inactiveChats.dates.size());
                    int i = 0;
                    while (true) {
                        za6 za6Var2 = this.b;
                        if (i < min) {
                            TLRPC.Chat chat = tL_messages_inactiveChats.chats.get(i);
                            int currentTime = (ConnectionsManager.getInstance(za6Var2.a).getCurrentTime() - tL_messages_inactiveChats.dates.get(i).intValue()) / 86400;
                            if (currentTime < 30) {
                                G = fi6.G(currentTime, "Days", new Object[0]);
                            } else if (currentTime < 365) {
                                G = fi6.G(currentTime / 30, "Months", new Object[0]);
                            } else {
                                G = fi6.G(currentTime / 365, "Years", new Object[0]);
                            }
                            if (bf2.n0(chat)) {
                                arrayList.add(fi6.a0("InactiveChatSignature", null, 2131748932, fi6.G(chat.participants_count, "Members", new Object[0]), G));
                            } else if (bf2.T(chat)) {
                                arrayList.add(fi6.a0("InactiveChannelSignature", null, 2131748933, G));
                            } else {
                                arrayList.add(fi6.a0("InactiveChatSignature", null, 2131748932, fi6.G(chat.participants_count, "Members", new Object[0]), G));
                            }
                            i++;
                        } else {
                            bm.f3(new la6(za6Var2, arrayList, min, tL_messages_inactiveChats, (byte) 0));
                            return;
                        }
                    }
                } else {
                    return;
                }
        }
    }
}
