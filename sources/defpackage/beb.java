package defpackage;

import java.io.File;
import org.telegram.messenger.MediaController;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public final class beb implements d8f {
    public final byte a;
    public final ceb b;

    public beb(ceb cebVar, byte b) {
        this.a = b;
        this.b = cebVar;
    }

    @Override
    public final void a(Object obj) {
        byte b = this.a;
        ceb cebVar = this.b;
        switch (b) {
            case 0:
                kgb kgbVar = cebVar.c;
                kgbVar.c0 = (TLRPC.Document) obj;
                ?? tLObject = new TLObject();
                TLRPC.Document document = kgbVar.c0;
                int i = gj7.A5;
                i3c i3cVar = new i3c((byte) 0);
                i3cVar.id = document.id;
                i3cVar.access_hash = document.access_hash;
                i3cVar.file_reference = document.file_reference;
                tLObject.doc = i3cVar;
                cebVar.c(tLObject);
                return;
            default:
                daf dafVar = (daf) obj;
                cebVar.J = dafVar;
                cebVar.I.r0 = dafVar;
                cebVar.H = dafVar.r / 1000;
                if (dafVar.b()) {
                    MediaController.x().e0(cebVar.I, false, false, false);
                    return;
                } else if (new File(cebVar.I.r0.o).renameTo(new File(cebVar.e))) {
                    og4.I(cebVar.Q.a).k0(false, 33554432, cebVar.e, false);
                    return;
                } else {
                    return;
                }
        }
    }
}
