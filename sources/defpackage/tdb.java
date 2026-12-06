package defpackage;

import java.io.File;
import org.telegram.messenger.MediaController;
import org.telegram.tgnet.TLRPC;
public final class tdb implements mkc {
    public final byte a;
    public final udb b;

    public tdb(udb udbVar, byte b) {
        this.a = b;
        this.b = udbVar;
    }

    @Override
    public final void a(Object obj) {
        byte b = this.a;
        udb udbVar = this.b;
        switch (b) {
            case 0:
                ufb ufbVar = udbVar.c;
                ufbVar.c0 = (TLRPC.Document) obj;
                TLRPC.TL_inputFileStoryDocument tL_inputFileStoryDocument = new TLRPC.TL_inputFileStoryDocument();
                TLRPC.Document document = ufbVar.c0;
                int i = qh7.w5;
                TLRPC.TL_inputDocument tL_inputDocument = new TLRPC.TL_inputDocument();
                tL_inputDocument.id = document.id;
                tL_inputDocument.access_hash = document.access_hash;
                tL_inputDocument.file_reference = document.file_reference;
                tL_inputFileStoryDocument.doc = tL_inputDocument;
                udbVar.c(tL_inputFileStoryDocument);
                return;
            default:
                lmc lmcVar = (lmc) obj;
                udbVar.G = lmcVar;
                udbVar.F.r0 = lmcVar;
                udbVar.E = lmcVar.r / 1000;
                if (lmcVar.b()) {
                    MediaController.z().j0(udbVar.F, false, false, false);
                    return;
                } else if (new File(udbVar.F.r0.o).renameTo(new File(udbVar.e))) {
                    df4.H(udbVar.N.a).j0(false, 33554432, udbVar.e, false);
                    return;
                } else {
                    return;
                }
        }
    }
}
