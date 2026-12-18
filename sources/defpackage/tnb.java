package defpackage;

import java.io.File;
import org.telegram.messenger.MediaController;
import org.telegram.tgnet.TLRPC;
public final class tnb implements yvc {
    public final byte a;
    public final unb b;

    public tnb(unb unbVar, byte b) {
        this.a = b;
        this.b = unbVar;
    }

    @Override
    public final void a(Object obj) {
        byte b = this.a;
        unb unbVar = this.b;
        switch (b) {
            case 0:
                aqb aqbVar = unbVar.c;
                aqbVar.c0 = (TLRPC.Document) obj;
                TLRPC.TL_inputFileStoryDocument tL_inputFileStoryDocument = new TLRPC.TL_inputFileStoryDocument();
                TLRPC.Document document = aqbVar.c0;
                int i = ep7.z5;
                TLRPC.TL_inputDocument tL_inputDocument = new TLRPC.TL_inputDocument();
                tL_inputDocument.id = document.id;
                tL_inputDocument.access_hash = document.access_hash;
                tL_inputDocument.file_reference = document.file_reference;
                tL_inputFileStoryDocument.doc = tL_inputDocument;
                unbVar.c(tL_inputFileStoryDocument);
                return;
            default:
                byc bycVar = (byc) obj;
                unbVar.J = bycVar;
                unbVar.I.r0 = bycVar;
                unbVar.H = bycVar.r / 1000;
                if (bycVar.b()) {
                    MediaController.x().e0(unbVar.I, false, false, false);
                    return;
                } else if (new File(unbVar.I.r0.o).renameTo(new File(unbVar.e))) {
                    kj4.H(unbVar.Q.a).j0(false, 33554432, unbVar.e, false);
                    return;
                } else {
                    return;
                }
        }
    }
}
