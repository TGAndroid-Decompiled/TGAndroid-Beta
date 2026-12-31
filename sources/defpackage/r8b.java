package defpackage;

import java.io.File;
import org.telegram.messenger.MediaController;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public final class r8b implements yjf {
    public final byte a;
    public final s8b b;

    public r8b(s8b s8bVar, byte b) {
        this.a = b;
        this.b = s8bVar;
    }

    @Override
    public final void a(Object obj) {
        byte b = this.a;
        s8b s8bVar = this.b;
        switch (b) {
            case 0:
                bbb bbbVar = s8bVar.c;
                bbbVar.c0 = (TLRPC.Document) obj;
                ?? tLObject = new TLObject();
                TLRPC.Document document = bbbVar.c0;
                int i = gg7.A5;
                d1c d1cVar = new d1c((byte) 0);
                d1cVar.id = document.id;
                d1cVar.access_hash = document.access_hash;
                d1cVar.file_reference = document.file_reference;
                tLObject.doc = d1cVar;
                s8bVar.c(tLObject);
                return;
            default:
                bmf bmfVar = (bmf) obj;
                s8bVar.J = bmfVar;
                s8bVar.I.r0 = bmfVar;
                s8bVar.H = bmfVar.r / 1000;
                if (bmfVar.b()) {
                    MediaController.x().e0(s8bVar.I, false, false, false);
                    return;
                } else if (new File(s8bVar.I.r0.o).renameTo(new File(s8bVar.e))) {
                    le4.I(s8bVar.Q.a).k0(false, 33554432, s8bVar.e, false);
                    return;
                } else {
                    return;
                }
        }
    }
}
