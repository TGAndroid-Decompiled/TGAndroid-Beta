package defpackage;

import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public final class hha {
    public String a;
    public String b;
    public boolean c;
    public String d;
    public boolean e;
    public TLRPC.TL_inputStickerSetItem f;
    public ydf g;

    public final void a(int i, g6c g6cVar, Runnable runnable) {
        ?? tLMethod = new TLMethod();
        tLMethod.peer = new TLObject();
        TLRPC.TL_inputMediaUploadedDocument tL_inputMediaUploadedDocument = new TLRPC.TL_inputMediaUploadedDocument();
        tLMethod.media = tL_inputMediaUploadedDocument;
        tL_inputMediaUploadedDocument.file = g6cVar;
        tL_inputMediaUploadedDocument.mime_type = this.d;
        ConnectionsManager.getInstance(i).sendRequest(tLMethod, new gha(this, runnable), 2);
    }
}
