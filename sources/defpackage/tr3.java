package defpackage;

import org.telegram.tgnet.TLRPC;
public final class tr3 extends TLRPC.TL_document {
    public final TLRPC.ThemeSettings a;
    public final TLRPC.Document b;
    public final iwb c;
    public final hwb d;

    public tr3(TLRPC.ThemeSettings themeSettings) {
        this.a = themeSettings;
        iwb P0 = jwb.P0(jwb.q0(themeSettings));
        this.c = P0;
        P0.getClass();
        hwb hwbVar = new hwb();
        iwb.g(hwbVar, themeSettings);
        hwbVar.b = P0;
        this.d = hwbVar;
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
