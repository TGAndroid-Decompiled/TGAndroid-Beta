package defpackage;

import java.io.File;
import org.telegram.messenger.MediaController;
import org.telegram.tgnet.TLRPC;
public final class spb implements kyc {
    public final byte a;
    public final tpb b;

    public spb(tpb tpbVar, byte b) {
        this.a = b;
        this.b = tpbVar;
    }

    @Override
    public final void a(Object obj) {
        byte b = this.a;
        tpb tpbVar = this.b;
        switch (b) {
            case 0:
                bsb bsbVar = tpbVar.c;
                bsbVar.c0 = (TLRPC.Document) obj;
                TLRPC.TL_inputFileStoryDocument tL_inputFileStoryDocument = new TLRPC.TL_inputFileStoryDocument();
                TLRPC.Document document = bsbVar.c0;
                int i = pq7.A5;
                TLRPC.TL_inputDocument tL_inputDocument = new TLRPC.TL_inputDocument();
                tL_inputDocument.id = document.id;
                tL_inputDocument.access_hash = document.access_hash;
                tL_inputDocument.file_reference = document.file_reference;
                tL_inputFileStoryDocument.doc = tL_inputDocument;
                tpbVar.c(tL_inputFileStoryDocument);
                return;
            default:
                n0d n0dVar = (n0d) obj;
                tpbVar.J = n0dVar;
                tpbVar.I.r0 = n0dVar;
                tpbVar.H = n0dVar.r / 1000;
                if (n0dVar.b()) {
                    MediaController.x().e0(tpbVar.I, false, false, false);
                    return;
                } else if (new File(tpbVar.I.r0.o).renameTo(new File(tpbVar.e))) {
                    ok4.I(tpbVar.Q.a).k0(false, 33554432, tpbVar.e, false);
                    return;
                } else {
                    return;
                }
        }
    }
}
