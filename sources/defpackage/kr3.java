package defpackage;

import org.telegram.tgnet.TLRPC;
public final class kr3 extends TLRPC.TL_document {
    public final d1d a;
    public final TLRPC.Document b;
    public final zue c;
    public final yue d;

    public kr3(d1d d1dVar) {
        this.a = d1dVar;
        zue Q0 = ave.Q0(ave.p0(d1dVar));
        this.c = Q0;
        Q0.getClass();
        yue yueVar = new yue();
        zue.g(yueVar, d1dVar);
        yueVar.b = Q0;
        this.d = yueVar;
        ibd ibdVar = d1dVar.wallpaper;
        if (ibdVar instanceof mbd) {
            TLRPC.Document document = ((mbd) ibdVar).document;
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
