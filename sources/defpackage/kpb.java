package defpackage;

import java.io.File;
import org.telegram.messenger.MediaController;
import org.telegram.tgnet.TLRPC;
public final class kpb implements qhe {
    public final byte a;
    public final mpb b;

    public kpb(mpb mpbVar, byte b) {
        this.a = b;
        this.b = mpbVar;
    }

    @Override
    public final void a(Object obj) {
        byte b = this.a;
        mpb mpbVar = this.b;
        switch (b) {
            case 0:
                urb urbVar = mpbVar.c;
                urbVar.c0 = (TLRPC.Document) obj;
                TLRPC.TL_inputFileStoryDocument tL_inputFileStoryDocument = new TLRPC.TL_inputFileStoryDocument();
                TLRPC.Document document = urbVar.c0;
                int i = kq7.A5;
                TLRPC.TL_inputDocument tL_inputDocument = new TLRPC.TL_inputDocument();
                tL_inputDocument.id = document.id;
                tL_inputDocument.access_hash = document.access_hash;
                tL_inputDocument.file_reference = document.file_reference;
                tL_inputFileStoryDocument.doc = tL_inputDocument;
                mpbVar.c(tL_inputFileStoryDocument);
                return;
            default:
                sje sjeVar = (sje) obj;
                mpbVar.J = sjeVar;
                mpbVar.I.r0 = sjeVar;
                mpbVar.H = sjeVar.r / 1000;
                if (sjeVar.b()) {
                    MediaController.x().e0(mpbVar.I, false, false, false);
                    return;
                } else if (new File(mpbVar.I.r0.o).renameTo(new File(mpbVar.e))) {
                    hk4.I(mpbVar.Q.a).k0(false, 33554432, mpbVar.e, false);
                    return;
                } else {
                    return;
                }
        }
    }
}
