package defpackage;

import org.telegram.tgnet.TLRPC;
public final class m8b {
    public int a;
    public String b;
    public TLRPC.Photo c;
    public TLRPC.Document d;

    public static m8b a(c0d c0dVar) {
        ?? obj = new Object();
        obj.a = c0dVar.album_id;
        obj.b = c0dVar.title;
        obj.c = c0dVar.icon_photo;
        obj.d = c0dVar.icon_video;
        return obj;
    }
}
