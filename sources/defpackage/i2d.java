package defpackage;

import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.HashMap;
import org.telegram.messenger.MediaController;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_account;
import org.telegram.ui.WallpapersListActivity;
public final class i2d implements Runnable {
    public final byte a;
    public final boolean b;
    public final Object c;
    public final Object d;

    public i2d(Object obj, Object obj2, boolean z, byte b) {
        this.a = b;
        this.c = obj;
        this.d = obj2;
        this.b = z;
    }

    @Override
    public final void run() {
        o2d o2dVar;
        int i;
        TLRPC.WallPaperSettings wallPaperSettings;
        boolean z;
        TLRPC.WallPaperSettings wallPaperSettings2;
        TLRPC.WallPaperSettings wallPaperSettings3;
        TLRPC.Document document;
        int i2;
        int position;
        int writeFrame;
        byte b = this.a;
        boolean z2 = true;
        boolean z3 = this.b;
        Object obj = this.d;
        Object obj2 = this.c;
        char c = 2;
        switch (b) {
            case 0:
                WallpapersListActivity wallpapersListActivity = (WallpapersListActivity) obj2;
                TLObject tLObject = (TLObject) obj;
                ArrayList arrayList = wallpapersListActivity.Y;
                HashMap hashMap = wallpapersListActivity.Z;
                boolean z4 = wallpapersListActivity.r;
                HashMap hashMap2 = wallpapersListActivity.e0;
                ArrayList arrayList2 = wallpapersListActivity.b0;
                if (tLObject instanceof TL_account.TL_wallPapers) {
                    TL_account.TL_wallPapers tL_wallPapers = (TL_account.TL_wallPapers) tLObject;
                    wallpapersListActivity.d0.clear();
                    hashMap2.clear();
                    if (!z4 && !z4) {
                        arrayList2.clear();
                        hashMap.clear();
                        arrayList.clear();
                        arrayList.addAll(tL_wallPapers.wallpapers);
                        arrayList2.addAll(wallpapersListActivity.c0);
                    }
                    int size = tL_wallPapers.wallpapers.size();
                    int i3 = 0;
                    while (i3 < size) {
                        TLRPC.WallPaper wallPaper = tL_wallPapers.wallpapers.get(i3);
                        if (!"fqv01SQemVIBAAAApND8LDRUhRU".equals(wallPaper.slug)) {
                            if ((wallPaper instanceof TLRPC.TL_wallPaper) && !(wallPaper.document instanceof TLRPC.TL_documentEmpty)) {
                                hashMap.put(wallPaper.slug, wallPaper);
                                if (wallPaper.pattern && (document = wallPaper.document) != null && !hashMap2.containsKey(Long.valueOf(document.id))) {
                                    wallpapersListActivity.d0.add(wallPaper);
                                    hashMap2.put(Long.valueOf(wallPaper.document.id), wallPaper);
                                }
                                if (z4 != z2 && ((!(z = wallPaper.pattern) || ((wallPaperSettings3 = wallPaper.settings) != null && wallPaperSettings3.background_color != 0)) && ((z4 != c || z) && (wtb.I.o() || (wallPaperSettings2 = wallPaper.settings) == null || wallPaperSettings2.intensity >= 0)))) {
                                    arrayList2.add(wallPaper);
                                }
                            } else if (wallPaper.settings.background_color != 0 && (wtb.I.o() || (wallPaperSettings = wallPaper.settings) == null || wallPaperSettings.intensity >= 0)) {
                                TLRPC.WallPaperSettings wallPaperSettings4 = wallPaper.settings;
                                int i4 = wallPaperSettings4.second_background_color;
                                if (i4 != 0 && (i = wallPaperSettings4.third_background_color) != 0) {
                                    o2dVar = new o2d(wallPaperSettings4.background_color, i4, i, wallPaperSettings4.fourth_background_color, null);
                                } else {
                                    o2dVar = new o2d(wallPaperSettings4.background_color, i4, wallPaperSettings4.rotation, null);
                                }
                                o2dVar.a = wallPaper.slug;
                                o2dVar.h = wallPaperSettings4.intensity / 100.0f;
                                o2dVar.f = pl.s1(wallPaperSettings4.rotation, false);
                                o2dVar.k = wallPaper;
                                arrayList2.add(o2dVar);
                            }
                        }
                        i3++;
                        z2 = true;
                        c = 2;
                    }
                    wallpapersListActivity.B0();
                    wallpapersListActivity.getMessagesStorage().r1(1, tL_wallPapers.wallpapers);
                }
                qd qdVar = wallpapersListActivity.M;
                if (qdVar != null) {
                    qdVar.dismiss();
                    if (!z3) {
                        wallpapersListActivity.G.C0(0);
                        return;
                    }
                    return;
                }
                return;
            default:
                gw3 gw3Var = (gw3) obj2;
                ByteBuffer byteBuffer = (ByteBuffer) obj;
                MediaController mediaController = (MediaController) gw3Var.b;
                while (byteBuffer.hasRemaining()) {
                    int remaining = byteBuffer.remaining();
                    ByteBuffer byteBuffer2 = mediaController.z1;
                    if (remaining > byteBuffer2.remaining()) {
                        i2 = byteBuffer.limit();
                        byteBuffer.limit(byteBuffer.position() + byteBuffer2.remaining());
                    } else {
                        i2 = -1;
                    }
                    byteBuffer2.put(byteBuffer);
                    if (byteBuffer2.position() == byteBuffer2.limit() || z3) {
                        if (!z3) {
                            position = byteBuffer2.limit();
                        } else {
                            position = byteBuffer.position();
                        }
                        writeFrame = mediaController.writeFrame(byteBuffer2, position);
                        if (writeFrame != 0) {
                            byteBuffer2.rewind();
                            mediaController.l1 += (byteBuffer2.limit() / 2) / (mediaController.B1 / 1000);
                            mediaController.m1++;
                        } else {
                            ve4.d("writing frame failed");
                        }
                    }
                    if (i2 != -1) {
                        byteBuffer.limit(i2);
                    }
                }
                mediaController.N1.b(new nr6(gw3Var, byteBuffer, (byte) 2));
                return;
        }
    }
}
