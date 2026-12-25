package defpackage;

import java.io.File;
import org.telegram.messenger.MediaController;
import org.telegram.tgnet.TLRPC;
public final class sob implements cxc {
    public final byte a;
    public final tob b;

    public sob(tob tobVar, byte b) {
        this.a = b;
        this.b = tobVar;
    }

    @Override
    public final void a(Object obj) {
        byte b = this.a;
        tob tobVar = this.b;
        switch (b) {
            case 0:
                crb crbVar = tobVar.c;
                crbVar.c0 = (TLRPC.Document) obj;
                TLRPC.TL_inputFileStoryDocument tL_inputFileStoryDocument = new TLRPC.TL_inputFileStoryDocument();
                TLRPC.Document document = crbVar.c0;
                int i = cq7.A5;
                TLRPC.TL_inputDocument tL_inputDocument = new TLRPC.TL_inputDocument();
                tL_inputDocument.id = document.id;
                tL_inputDocument.access_hash = document.access_hash;
                tL_inputDocument.file_reference = document.file_reference;
                tL_inputFileStoryDocument.doc = tL_inputDocument;
                tobVar.c(tL_inputFileStoryDocument);
                return;
            default:
                bzc bzcVar = (bzc) obj;
                tobVar.J = bzcVar;
                tobVar.I.r0 = bzcVar;
                tobVar.H = bzcVar.r / 1000;
                if (bzcVar.b()) {
                    MediaController.x().e0(tobVar.I, false, false, false);
                    return;
                } else if (new File(tobVar.I.r0.o).renameTo(new File(tobVar.e))) {
                    mk4.I(tobVar.Q.a).k0(false, 33554432, tobVar.e, false);
                    return;
                } else {
                    return;
                }
        }
    }
}
