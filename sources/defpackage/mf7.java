package defpackage;

import java.io.File;
import java.util.ArrayList;
import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
public final class mf7 implements RequestDelegate {
    public final byte a = 1;
    public final Object b;
    public final long c;
    public final String d;
    public final Object e;
    public final Object f;
    public final Object g;
    public final Object h;

    public mf7(mk7 mk7Var, long j, String str, Runnable runnable, e eVar, zud zudVar, Runnable runnable2) {
        this.b = mk7Var;
        this.c = j;
        this.d = str;
        this.e = runnable;
        this.f = eVar;
        this.g = zudVar;
        this.h = runnable2;
    }

    @Override
    public final void run(final TLObject tLObject, final TLRPC.TL_error tL_error) {
        TLRPC.Photo photo;
        TLRPC.VideoSize videoSize;
        TLRPC.Photo photo2;
        String str;
        byte b = this.a;
        Object obj = this.h;
        Object obj2 = this.g;
        Object obj3 = this.f;
        Object obj4 = this.e;
        Object obj5 = this.b;
        switch (b) {
            case 0:
                mk7 mk7Var = (mk7) obj5;
                f5c f5cVar = (f5c) obj4;
                TLRPC.FileLocation fileLocation = (TLRPC.FileLocation) obj3;
                TLRPC.FileLocation fileLocation2 = (TLRPC.FileLocation) obj2;
                s45 s45Var = (s45) obj;
                if (tL_error == null) {
                    y1d y1dVar = (y1d) tLObject;
                    if (f5cVar == null) {
                        int size = y1dVar.updates.size();
                        int i = 0;
                        while (true) {
                            if (i < size) {
                                rvc rvcVar = y1dVar.updates.get(i);
                                if (rvcVar instanceof wyc) {
                                    aec aecVar = ((wyc) rvcVar).message.action;
                                    if (aecVar instanceof qec) {
                                        photo = aecVar.photo;
                                        if (photo instanceof TLRPC.TL_photo) {
                                        }
                                    } else {
                                        continue;
                                    }
                                    i++;
                                } else {
                                    if (rvcVar instanceof zyc) {
                                        aec aecVar2 = ((zyc) rvcVar).message.action;
                                        if (aecVar2 instanceof qec) {
                                            photo = aecVar2.photo;
                                            if (!(photo instanceof TLRPC.TL_photo)) {
                                            }
                                        } else {
                                            continue;
                                        }
                                    } else {
                                        continue;
                                    }
                                    i++;
                                }
                            } else {
                                photo = null;
                            }
                        }
                        if (photo != null) {
                            TLRPC.PhotoSize y = pg4.y(photo.sizes, 150, false, null, false);
                            if (photo.video_sizes.isEmpty()) {
                                videoSize = null;
                            } else {
                                videoSize = photo.video_sizes.get(0);
                            }
                            if (y != null && fileLocation != null) {
                                mk7Var.getFileLoader().getClass();
                                File M = pg4.M(y, null, true, true);
                                mk7Var.getFileLoader().getClass();
                                pg4.M(fileLocation, null, true, true).renameTo(M);
                                StringBuilder sb = new StringBuilder();
                                sb.append(fileLocation.volume_id);
                                sb.append("_");
                                String k = mob.k(sb, fileLocation.local_id, "@50_50");
                                StringBuilder sb2 = new StringBuilder();
                                sb2.append(y.location.volume_id);
                                sb2.append("_");
                                String k2 = mob.k(sb2, y.location.local_id, "@50_50");
                                photo2 = photo;
                                zt5.z().O(k, k2, au5.i(y, photo2), true);
                            } else {
                                photo2 = photo;
                            }
                            TLRPC.PhotoSize y2 = pg4.y(photo2.sizes, 800, false, null, false);
                            if (y2 != null && fileLocation2 != null) {
                                mk7Var.getFileLoader().getClass();
                                File M2 = pg4.M(y2, null, true, true);
                                mk7Var.getFileLoader().getClass();
                                pg4.M(fileLocation2, null, true, true).renameTo(M2);
                            }
                            if (videoSize != null && (str = this.d) != null) {
                                mk7Var.getFileLoader().getClass();
                                new File(str).renameTo(pg4.M(videoSize, "mp4", true, true));
                            }
                            mk7Var.W0(-this.c);
                        }
                    }
                    mk7Var.d4(y1dVar, false);
                    nm.h3(new y57(mk7Var, s45Var, (byte) 18));
                    return;
                }
                return;
            case 1:
                mk7 mk7Var2 = (mk7) obj5;
                Runnable runnable = (Runnable) obj4;
                e eVar = (e) obj3;
                zud zudVar = (zud) obj2;
                Runnable runnable2 = (Runnable) obj;
                if (!mob.d(psb.boolTrue, tLObject) && (tL_error == null || !"USERNAME_NOT_MODIFIED".equals(tL_error.text))) {
                    nm.h3(new yh7(mk7Var2, tL_error, eVar, zudVar, runnable2, (byte) 0));
                    return;
                } else {
                    nm.h3(new qh7(mk7Var2, this.c, this.d, runnable, (byte) 16));
                    return;
                }
            case 2:
                final v4b v4bVar = (v4b) obj5;
                final ze zeVar = (ze) obj4;
                final TLRPC.Document document = (TLRPC.Document) obj3;
                final String str2 = (String) obj2;
                final String str3 = (String) obj;
                final String str4 = this.d;
                final long j = this.c;
                nm.h3(new Runnable() {
                    @Override
                    public final void run() {
                        throw new UnsupportedOperationException("Method not decompiled: defpackage.f2b.run():void");
                    }
                });
                return;
            default:
                final x3f x3fVar = (x3f) obj5;
                final dc7 dc7Var = (dc7) obj4;
                final p31 p31Var = (p31) obj3;
                final pk8 pk8Var = (pk8) obj2;
                TLRPC.TL_textWithEntities tL_textWithEntities = (TLRPC.TL_textWithEntities) obj;
                x3fVar.getClass();
                boolean z = tLObject instanceof chd;
                final String str5 = this.d;
                final long j2 = this.c;
                if (z) {
                    ArrayList<TLRPC.TL_textWithEntities> arrayList = ((chd) tLObject).result;
                    if (arrayList.size() <= 0) {
                        nm.h3(new Runnable() {
                            @Override
                            public final void run() {
                                byte b2 = r8;
                                long j3 = j2;
                                pk8 pk8Var2 = pk8Var;
                                p31 p31Var2 = p31Var;
                                String str6 = str5;
                                dc7 dc7Var2 = dc7Var;
                                x3f x3fVar2 = x3fVar;
                                x3fVar2.getClass();
                                switch (b2) {
                                    case 0:
                                        TLRPC.Message message = dc7Var2.k;
                                        message.translatedToLanguage = str6;
                                        message.translatedText = null;
                                        x3fVar2.getMessagesStorage().e2(p31Var2.a, dc7Var2.k);
                                        x3fVar2.V.remove(p31Var2);
                                        nm.i3(pk8Var2, Math.max(0L, 400 - (System.currentTimeMillis() - j3)));
                                        return;
                                    default:
                                        TLRPC.Message message2 = dc7Var2.k;
                                        message2.translatedToLanguage = str6;
                                        message2.translatedText = null;
                                        x3fVar2.getMessagesStorage().e2(p31Var2.a, dc7Var2.k);
                                        x3fVar2.V.remove(p31Var2);
                                        nm.i3(pk8Var2, Math.max(0L, 400 - (System.currentTimeMillis() - j3)));
                                        return;
                                }
                            }
                        });
                        return;
                    } else {
                        nm.h3(new nk3(x3fVar, dc7Var, str5, tL_textWithEntities, arrayList.get(0), p31Var, pk8Var, j2));
                        return;
                    }
                }
                nm.h3(new Runnable() {
                    @Override
                    public final void run() {
                        byte b2 = r8;
                        long j3 = j2;
                        pk8 pk8Var2 = pk8Var;
                        p31 p31Var2 = p31Var;
                        String str6 = str5;
                        dc7 dc7Var2 = dc7Var;
                        x3f x3fVar2 = x3fVar;
                        x3fVar2.getClass();
                        switch (b2) {
                            case 0:
                                TLRPC.Message message = dc7Var2.k;
                                message.translatedToLanguage = str6;
                                message.translatedText = null;
                                x3fVar2.getMessagesStorage().e2(p31Var2.a, dc7Var2.k);
                                x3fVar2.V.remove(p31Var2);
                                nm.i3(pk8Var2, Math.max(0L, 400 - (System.currentTimeMillis() - j3)));
                                return;
                            default:
                                TLRPC.Message message2 = dc7Var2.k;
                                message2.translatedToLanguage = str6;
                                message2.translatedText = null;
                                x3fVar2.getMessagesStorage().e2(p31Var2.a, dc7Var2.k);
                                x3fVar2.V.remove(p31Var2);
                                nm.i3(pk8Var2, Math.max(0L, 400 - (System.currentTimeMillis() - j3)));
                                return;
                        }
                    }
                });
                return;
        }
    }

    public mf7(mk7 mk7Var, f5c f5cVar, TLRPC.FileLocation fileLocation, TLRPC.FileLocation fileLocation2, String str, long j, s45 s45Var) {
        this.b = mk7Var;
        this.e = f5cVar;
        this.f = fileLocation;
        this.g = fileLocation2;
        this.d = str;
        this.c = j;
        this.h = s45Var;
    }

    public mf7(v4b v4bVar, ze zeVar, TLRPC.Document document, String str, String str2, String str3, long j) {
        this.b = v4bVar;
        this.e = zeVar;
        this.f = document;
        this.d = str;
        this.g = str2;
        this.h = str3;
        this.c = j;
    }

    public mf7(x3f x3fVar, dc7 dc7Var, String str, p31 p31Var, pk8 pk8Var, long j, TLRPC.TL_textWithEntities tL_textWithEntities) {
        this.b = x3fVar;
        this.e = dc7Var;
        this.d = str;
        this.f = p31Var;
        this.g = pk8Var;
        this.c = j;
        this.h = tL_textWithEntities;
    }
}
