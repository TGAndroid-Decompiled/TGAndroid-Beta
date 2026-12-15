package defpackage;

import java.io.File;
import org.telegram.messenger.MediaController;
import org.telegram.tgnet.TLRPC;
public final class cgb implements cnc {
    public final byte a;
    public final dgb b;

    public cgb(dgb dgbVar, byte b) {
        this.a = b;
        this.b = dgbVar;
    }

    @Override
    public final void a(Object obj) {
        byte b = this.a;
        dgb dgbVar = this.b;
        switch (b) {
            case 0:
                iib iibVar = dgbVar.c;
                iibVar.c0 = (TLRPC.Document) obj;
                TLRPC.TL_inputFileStoryDocument tL_inputFileStoryDocument = new TLRPC.TL_inputFileStoryDocument();
                TLRPC.Document document = iibVar.c0;
                int i = oj7.w5;
                TLRPC.TL_inputDocument tL_inputDocument = new TLRPC.TL_inputDocument();
                tL_inputDocument.id = document.id;
                tL_inputDocument.access_hash = document.access_hash;
                tL_inputDocument.file_reference = document.file_reference;
                tL_inputFileStoryDocument.doc = tL_inputDocument;
                dgbVar.c(tL_inputFileStoryDocument);
                return;
            default:
                bpc bpcVar = (bpc) obj;
                dgbVar.G = bpcVar;
                dgbVar.F.r0 = bpcVar;
                dgbVar.E = bpcVar.r / 1000;
                if (bpcVar.b()) {
                    MediaController.y().e0(dgbVar.F, false, false, false);
                    return;
                } else if (new File(dgbVar.F.r0.o).renameTo(new File(dgbVar.e))) {
                    xf4.H(dgbVar.N.a).j0(false, 33554432, dgbVar.e, false);
                    return;
                } else {
                    return;
                }
        }
    }
}
