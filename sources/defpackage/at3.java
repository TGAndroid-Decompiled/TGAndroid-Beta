package defpackage;

import org.telegram.tgnet.TLRPC;
public final class at3 extends TLRPC.TL_document {
    public final avc a;
    public final TLRPC.Document b;
    public final xle c;
    public final wle d;

    public at3(avc avcVar) {
        this.a = avcVar;
        xle Q0 = yle.Q0(yle.p0(avcVar));
        this.c = Q0;
        Q0.getClass();
        wle wleVar = new wle();
        xle.g(wleVar, avcVar);
        wleVar.b = Q0;
        this.d = wleVar;
        m4d m4dVar = avcVar.wallpaper;
        if (m4dVar instanceof q4d) {
            TLRPC.Document document = ((q4d) m4dVar).document;
            this.b = document;
            this.id = document.id;
            this.access_hash = document.access_hash;
            this.file_reference = document.file_reference;
            this.user_id = document.user_id;
            this.date = document.date;
            this.file_name = document.file_name;
            this.mime_type = document.mime_type;
            this.size = document.size;
            this.thumbs = document.thumbs;
            this.version = document.version;
            this.dc_id = document.dc_id;
            this.key = document.key;
            this.iv = document.iv;
            this.attributes = document.attributes;
            return;
        }
        this.id = -2147483648L;
        this.dc_id = Integer.MIN_VALUE;
    }
}
