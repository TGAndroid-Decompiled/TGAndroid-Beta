package defpackage;

import java.io.File;
import org.telegram.messenger.MediaController;
import org.telegram.tgnet.TLRPC;
public final class peb implements glc {
    public final byte a;
    public final qeb b;

    public peb(qeb qebVar, byte b) {
        this.a = b;
        this.b = qebVar;
    }

    @Override
    public final void a(Object obj) {
        byte b = this.a;
        qeb qebVar = this.b;
        switch (b) {
            case 0:
                pgb pgbVar = qebVar.c;
                pgbVar.c0 = (TLRPC.Document) obj;
                TLRPC.TL_inputFileStoryDocument tL_inputFileStoryDocument = new TLRPC.TL_inputFileStoryDocument();
                TLRPC.Document document = pgbVar.c0;
                int i = xi7.w5;
                TLRPC.TL_inputDocument tL_inputDocument = new TLRPC.TL_inputDocument();
                tL_inputDocument.id = document.id;
                tL_inputDocument.access_hash = document.access_hash;
                tL_inputDocument.file_reference = document.file_reference;
                tL_inputFileStoryDocument.doc = tL_inputDocument;
                qebVar.c(tL_inputFileStoryDocument);
                return;
            default:
                gnc gncVar = (gnc) obj;
                qebVar.G = gncVar;
                qebVar.F.r0 = gncVar;
                qebVar.E = gncVar.r / 1000;
                if (gncVar.b()) {
                    MediaController.z().j0(qebVar.F, false, false, false);
                    return;
                } else if (new File(qebVar.F.r0.o).renameTo(new File(qebVar.e))) {
                    hf4.H(qebVar.N.a).j0(false, 33554432, qebVar.e, false);
                    return;
                } else {
                    return;
                }
        }
    }
}
