package defpackage;

import org.telegram.tgnet.TLRPC;
public final class qfb {
    public int a;
    public String b;
    public TLRPC.Photo c;
    public TLRPC.Document d;

    public static qfb a(puc pucVar) {
        ?? obj = new Object();
        obj.a = pucVar.album_id;
        obj.b = pucVar.title;
        obj.c = pucVar.icon_photo;
        obj.d = pucVar.icon_video;
        return obj;
    }
}
