package defpackage;

import java.util.ArrayList;
import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public final class od7 implements RequestDelegate {
    public final byte a;
    public final int b;
    public final int c;
    public final Object d;
    public final Object e;

    public od7(Object obj, int i, int i2, Object obj2, byte b) {
        this.a = b;
        this.d = obj;
        this.b = i;
        this.c = i2;
        this.e = obj2;
    }

    @Override
    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
        byte b = this.a;
        Object obj = this.e;
        Object obj2 = this.d;
        switch (b) {
            case 0:
                ah7 ah7Var = (ah7) obj2;
                bc7 bc7Var = (bc7) obj;
                if (tL_error == null) {
                    TLRPC.messages_Dialogs messages_dialogs = (TLRPC.messages_Dialogs) tLObject;
                    ah7Var.U3(messages_dialogs, null, null, this.b, 0, this.c, 0, false, false, false);
                    if (bc7Var != null && messages_dialogs.dialogs.isEmpty()) {
                        pl.e3(bc7Var);
                        return;
                    }
                    return;
                }
                return;
            default:
                qna qnaVar = (qna) obj2;
                String str = (String) obj;
                ArrayList arrayList = new ArrayList();
                if (tL_error == null) {
                    TLRPC.messages_Messages messages_messages = (TLRPC.messages_Messages) tLObject;
                    for (int i = 0; i < messages_messages.messages.size(); i++) {
                        TLRPC.Message message = messages_messages.messages.get(i);
                        int i2 = this.b;
                        if (i2 == 0 || message.id <= i2) {
                            arrayList.add(new u87(qnaVar.w.y1.getCurrentAccount(), message, false, true));
                        }
                    }
                }
                pl.e3(new tka(qnaVar, this.c, arrayList, str, (byte) 3));
                return;
        }
    }
}
