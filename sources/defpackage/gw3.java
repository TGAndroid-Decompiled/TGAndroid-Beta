package defpackage;

import org.telegram.tgnet.TLRPC;
public final class gw3 extends TLRPC.TL_document {
    public final TLRPC.ThemeSettings a;
    public final TLRPC.Document b;
    public final k8c c;
    public final j8c d;

    public gw3(TLRPC.ThemeSettings themeSettings) {
        this.a = themeSettings;
        k8c Q0 = l8c.Q0(l8c.p0(themeSettings));
        this.c = Q0;
        Q0.getClass();
        j8c j8cVar = new j8c();
        k8c.g(j8cVar, themeSettings);
        j8cVar.b = Q0;
        this.d = j8cVar;
        TLRPC.WallPaper wallPaper = themeSettings.wallpaper;
        if (wallPaper instanceof TLRPC.TL_wallPaper) {
            TLRPC.Document document = ((TLRPC.TL_wallPaper) wallPaper).document;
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
