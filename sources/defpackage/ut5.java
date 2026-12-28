package defpackage;

import org.telegram.tgnet.TLRPC;
public final class ut5 extends TLRPC.PhotoSize {
    public final TLRPC.Photo a;
    public final f6c b;

    public ut5(TLRPC.Photo photo) {
        this.a = photo;
        f6c f6cVar = new f6c((byte) 0);
        f6cVar.id = photo.id;
        f6cVar.file_reference = photo.file_reference;
        f6cVar.access_hash = photo.access_hash;
        this.b = f6cVar;
    }
}
