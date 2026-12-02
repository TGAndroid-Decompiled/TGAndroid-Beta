package defpackage;

import java.io.File;
import org.telegram.messenger.MediaController;
import org.telegram.tgnet.TLRPC;
public final class vbb implements qic {
    public final byte a;
    public final wbb b;

    public vbb(wbb wbbVar, byte b) {
        this.a = b;
        this.b = wbbVar;
    }

    @Override
    public final void a(Object obj) {
        byte b = this.a;
        wbb wbbVar = this.b;
        switch (b) {
            case 0:
                wdb wdbVar = wbbVar.c;
                wdbVar.c0 = (TLRPC.Document) obj;
                TLRPC.TL_inputFileStoryDocument tL_inputFileStoryDocument = new TLRPC.TL_inputFileStoryDocument();
                TLRPC.Document document = wdbVar.c0;
                int i = zg7.s5;
                TLRPC.TL_inputDocument tL_inputDocument = new TLRPC.TL_inputDocument();
                tL_inputDocument.id = document.id;
                tL_inputDocument.access_hash = document.access_hash;
                tL_inputDocument.file_reference = document.file_reference;
                tL_inputFileStoryDocument.doc = tL_inputDocument;
                wbbVar.c(tL_inputFileStoryDocument);
                return;
            default:
                pkc pkcVar = (pkc) obj;
                wbbVar.G = pkcVar;
                wbbVar.F.r0 = pkcVar;
                wbbVar.E = pkcVar.r / 1000;
                if (pkcVar.b()) {
                    MediaController.y().i0(wbbVar.F, false, false, false);
                    return;
                } else if (new File(wbbVar.F.r0.o).renameTo(new File(wbbVar.e))) {
                    qe4.H(wbbVar.N.a).j0(false, 33554432, wbbVar.e, false);
                    return;
                } else {
                    return;
                }
        }
    }
}
