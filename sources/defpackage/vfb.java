package defpackage;

import java.io.File;
import org.telegram.messenger.MediaController;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public final class vfb implements ubf {
    public final byte a;
    public final wfb b;

    public vfb(wfb wfbVar, byte b) {
        this.a = b;
        this.b = wfbVar;
    }

    @Override
    public final void a(Object obj) {
        byte b = this.a;
        wfb wfbVar = this.b;
        switch (b) {
            case 0:
                fib fibVar = wfbVar.c;
                fibVar.c0 = (TLRPC.Document) obj;
                ?? tLObject = new TLObject();
                TLRPC.Document document = fibVar.c0;
                int i = mk7.A5;
                z5c z5cVar = new z5c((byte) 0);
                z5cVar.id = document.id;
                z5cVar.access_hash = document.access_hash;
                z5cVar.file_reference = document.file_reference;
                tLObject.doc = z5cVar;
                wfbVar.c(tLObject);
                return;
            default:
                ydf ydfVar = (ydf) obj;
                wfbVar.J = ydfVar;
                wfbVar.I.r0 = ydfVar;
                wfbVar.H = ydfVar.r / 1000;
                if (ydfVar.b()) {
                    MediaController.x().e0(wfbVar.I, false, false, false);
                    return;
                } else if (new File(wfbVar.I.r0.o).renameTo(new File(wfbVar.e))) {
                    pg4.I(wfbVar.Q.a).k0(false, 33554432, wfbVar.e, false);
                    return;
                } else {
                    return;
                }
        }
    }
}
