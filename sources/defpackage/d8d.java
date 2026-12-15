package defpackage;

import android.graphics.Bitmap;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public final class d8d implements qmc {
    public final byte a;
    public final Object b;
    public final TLObject c;

    public d8d(Object obj, TLObject tLObject, byte b) {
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
                l8d l8dVar = (l8d) obj2;
                l8dVar.getClass();
                bm.f3(new szc(l8dVar, (k8d) tLObject, (Bitmap) obj, (byte) 12));
                return;
            default:
                TLRPC.Message message = (TLRPC.Message) tLObject;
                ij7 messagesController = ((qv1) obj2).a.getMessagesController();
                long n = ri3.n(message.peer_id);
                messagesController.t(message.id, -1, n, (String) obj, true);
                return;
        }
    }
}
