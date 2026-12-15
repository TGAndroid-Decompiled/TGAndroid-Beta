package defpackage;

import android.graphics.Bitmap;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public final class p8d implements zmc {
    public final byte a;
    public final Object b;
    public final TLObject c;

    public p8d(Object obj, TLObject tLObject, byte b) {
        this.a = b;
        this.b = obj;
        this.c = tLObject;
    }

    @Override
    public final void a(Object obj) {
        byte b = this.a;
        TLObject tLObject = this.c;
        Object obj2 = this.b;
        switch (b) {
            case 0:
                w8d w8dVar = (w8d) obj2;
                w8dVar.getClass();
                bm.f3(new d0d(w8dVar, (v8d) tLObject, (Bitmap) obj, (byte) 12));
                return;
            default:
                TLRPC.Message message = (TLRPC.Message) tLObject;
                mj7 messagesController = ((qv1) obj2).a.getMessagesController();
                long n = si3.n(message.peer_id);
                messagesController.t(message.id, -1, n, (String) obj, true);
                return;
        }
    }
}
