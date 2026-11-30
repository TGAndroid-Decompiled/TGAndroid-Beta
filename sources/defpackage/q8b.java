package defpackage;

import java.io.File;
import org.telegram.messenger.MediaController;
import org.telegram.tgnet.TLRPC;
public final class q8b implements gfc {
    public final byte a;
    public final r8b b;

    public q8b(r8b r8bVar, byte b) {
        this.a = b;
        this.b = r8bVar;
    }

    @Override
    public final void a(Object obj) {
        byte b = this.a;
        r8b r8bVar = this.b;
        switch (b) {
            case 0:
                rab rabVar = r8bVar.c;
                rabVar.c0 = (TLRPC.Document) obj;
                TLRPC.TL_inputFileStoryDocument tL_inputFileStoryDocument = new TLRPC.TL_inputFileStoryDocument();
                TLRPC.Document document = rabVar.c0;
                int i = ce7.s5;
                TLRPC.TL_inputDocument tL_inputDocument = new TLRPC.TL_inputDocument();
                tL_inputDocument.id = document.id;
                tL_inputDocument.access_hash = document.access_hash;
                tL_inputDocument.file_reference = document.file_reference;
                tL_inputFileStoryDocument.doc = tL_inputDocument;
                r8bVar.c(tL_inputFileStoryDocument);
                return;
            default:
                fhc fhcVar = (fhc) obj;
                r8bVar.G = fhcVar;
                r8bVar.F.r0 = fhcVar;
                r8bVar.E = fhcVar.r / 1000;
                if (fhcVar.b()) {
                    MediaController.z().k0(r8bVar.F, false, false, false);
                    return;
                } else if (new File(r8bVar.F.r0.o).renameTo(new File(r8bVar.e))) {
                    tc4.H(r8bVar.N.a).i0(false, 33554432, r8bVar.e, false);
                    return;
                } else {
                    return;
                }
        }
    }
}
