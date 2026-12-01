package defpackage;

import java.io.File;
import org.telegram.messenger.MediaController;
import org.telegram.tgnet.TLRPC;
public final class bbb implements shc {
    public final byte a;
    public final cbb b;

    public bbb(cbb cbbVar, byte b) {
        this.a = b;
        this.b = cbbVar;
    }

    @Override
    public final void a(Object obj) {
        byte b = this.a;
        cbb cbbVar = this.b;
        switch (b) {
            case 0:
                cdb cdbVar = cbbVar.c;
                cdbVar.c0 = (TLRPC.Document) obj;
                TLRPC.TL_inputFileStoryDocument tL_inputFileStoryDocument = new TLRPC.TL_inputFileStoryDocument();
                TLRPC.Document document = cdbVar.c0;
                int i = fg7.s5;
                TLRPC.TL_inputDocument tL_inputDocument = new TLRPC.TL_inputDocument();
                tL_inputDocument.id = document.id;
                tL_inputDocument.access_hash = document.access_hash;
                tL_inputDocument.file_reference = document.file_reference;
                tL_inputFileStoryDocument.doc = tL_inputDocument;
                cbbVar.c(tL_inputFileStoryDocument);
                return;
            default:
                sjc sjcVar = (sjc) obj;
                cbbVar.G = sjcVar;
                cbbVar.F.r0 = sjcVar;
                cbbVar.E = sjcVar.r / 1000;
                if (sjcVar.b()) {
                    MediaController.z().j0(cbbVar.F, false, false, false);
                    return;
                } else if (new File(cbbVar.F.r0.o).renameTo(new File(cbbVar.e))) {
                    vd4.H(cbbVar.N.a).j0(false, 33554432, cbbVar.e, false);
                    return;
                } else {
                    return;
                }
        }
    }
}
