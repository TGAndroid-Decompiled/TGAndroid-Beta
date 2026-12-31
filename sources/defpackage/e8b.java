package defpackage;

import org.telegram.tgnet.TLRPC;
public final class e8b extends e0d {
    public final f8b a;

    public e8b(f8b f8bVar, long j, wmb wmbVar) {
        this.a = f8bVar;
        this.dialogId = j;
        mfc mfcVar = wmbVar.media;
        this.media = mfcVar;
        TLRPC.Document document = mfcVar.document;
        if (document != null) {
            document.date = wmbVar.date;
            return;
        }
        TLRPC.Photo photo = mfcVar.photo;
        if (photo != null) {
            photo.date = wmbVar.date;
        }
    }
}
