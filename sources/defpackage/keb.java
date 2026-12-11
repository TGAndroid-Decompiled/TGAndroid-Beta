package defpackage;

import java.io.File;
import org.telegram.messenger.MediaController;
import org.telegram.tgnet.TLRPC;
public final class keb implements xkc {
    public final byte a;
    public final leb b;

    public keb(leb lebVar, byte b) {
        this.a = b;
        this.b = lebVar;
    }

    @Override
    public final void a(Object obj) {
        byte b = this.a;
        leb lebVar = this.b;
        switch (b) {
            case 0:
                kgb kgbVar = lebVar.c;
                kgbVar.c0 = (TLRPC.Document) obj;
                TLRPC.TL_inputFileStoryDocument tL_inputFileStoryDocument = new TLRPC.TL_inputFileStoryDocument();
                TLRPC.Document document = kgbVar.c0;
                int i = li7.w5;
                TLRPC.TL_inputDocument tL_inputDocument = new TLRPC.TL_inputDocument();
                tL_inputDocument.id = document.id;
                tL_inputDocument.access_hash = document.access_hash;
                tL_inputDocument.file_reference = document.file_reference;
                tL_inputFileStoryDocument.doc = tL_inputDocument;
                lebVar.c(tL_inputFileStoryDocument);
                return;
            default:
                wmc wmcVar = (wmc) obj;
                lebVar.G = wmcVar;
                lebVar.F.r0 = wmcVar;
                lebVar.E = wmcVar.r / 1000;
                if (wmcVar.b()) {
                    MediaController.y().f0(lebVar.F, false, false, false);
                    return;
                } else if (new File(lebVar.F.r0.o).renameTo(new File(lebVar.e))) {
                    gf4.H(lebVar.N.a).j0(false, 33554432, lebVar.e, false);
                    return;
                } else {
                    return;
                }
        }
    }
}
