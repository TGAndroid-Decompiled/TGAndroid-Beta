package defpackage;

import java.io.File;
import java.util.ArrayList;
import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
public final class fe7 implements RequestDelegate {
    public final byte a = 2;
    public final Object b;
    public final long c;
    public final String d;
    public final Object e;
    public final Object f;
    public final Object g;
    public final Object h;

    public fe7(gj7 gj7Var, long j, String str, Runnable runnable, e eVar, esd esdVar, Runnable runnable2) {
        this.b = gj7Var;
        this.c = j;
        this.d = str;
        this.e = runnable;
        this.f = eVar;
        this.g = esdVar;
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
                gj7 gj7Var = (gj7) obj5;
                o2c o2cVar = (o2c) obj4;
                TLRPC.FileLocation fileLocation = (TLRPC.FileLocation) obj3;
                TLRPC.FileLocation fileLocation2 = (TLRPC.FileLocation) obj2;
                r45 r45Var = (r45) obj;
                if (tL_error == null) {
                    ezc ezcVar = (ezc) tLObject;
                    if (o2cVar == null) {
                        int size = ezcVar.updates.size();
                        int i = 0;
                        while (true) {
                            if (i < size) {
                                zsc zscVar = ezcVar.updates.get(i);
                                if (zscVar instanceof dwc) {
                                    ibc ibcVar = ((dwc) zscVar).message.action;
                                    if (ibcVar instanceof ybc) {
                                        photo = ibcVar.photo;
                                        if (photo instanceof TLRPC.TL_photo) {
                                        }
                                    } else {
                                        continue;
                                    }
                                    i++;
                                } else {
                                    if (zscVar instanceof gwc) {
                                        ibc ibcVar2 = ((gwc) zscVar).message.action;
                                        if (ibcVar2 instanceof ybc) {
                                            photo = ibcVar2.photo;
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
                            TLRPC.PhotoSize y = og4.y(photo.sizes, 150, false, null, false);
                            if (photo.video_sizes.isEmpty()) {
                                videoSize = null;
                            } else {
                                videoSize = photo.video_sizes.get(0);
                            }
                            if (y != null && fileLocation != null) {
                                gj7Var.getFileLoader().getClass();
                                File M = og4.M(y, null, true, true);
                                gj7Var.getFileLoader().getClass();
                                og4.M(fileLocation, null, true, true).renameTo(M);
                                StringBuilder sb = new StringBuilder();
                                sb.append(fileLocation.volume_id);
                                sb.append("_");
                                String k = emb.k(sb, fileLocation.local_id, "@50_50");
                                StringBuilder sb2 = new StringBuilder();
                                sb2.append(y.location.volume_id);
                                sb2.append("_");
                                String k2 = emb.k(sb2, y.location.local_id, "@50_50");
                                photo2 = photo;
                                xt5.z().O(k, k2, yt5.i(y, photo2), true);
                            } else {
                                photo2 = photo;
                            }
                            TLRPC.PhotoSize y2 = og4.y(photo2.sizes, 800, false, null, false);
                            if (y2 != null && fileLocation2 != null) {
                                gj7Var.getFileLoader().getClass();
                                File M2 = og4.M(y2, null, true, true);
                                gj7Var.getFileLoader().getClass();
                                og4.M(fileLocation2, null, true, true).renameTo(M2);
                            }
                            if (videoSize != null && (str = this.d) != null) {
                                gj7Var.getFileLoader().getClass();
                                new File(str).renameTo(og4.M(videoSize, "mp4", true, true));
                            }
                            gj7Var.W0(-this.c);
                        }
                    }
                    gj7Var.f4(ezcVar, false);
                    nm.h3(new d77(gj7Var, r45Var, (byte) 15));
                    return;
                }
                return;
            case 1:
                gj7 gj7Var2 = (gj7) obj5;
                Runnable runnable = (Runnable) obj4;
                e eVar = (e) obj3;
                esd esdVar = (esd) obj2;
                Runnable runnable2 = (Runnable) obj;
                if (!emb.d(hqb.boolTrue, tLObject) && (tL_error == null || !"USERNAME_NOT_MODIFIED".equals(tL_error.text))) {
                    nm.h3(new sg7(gj7Var2, tL_error, eVar, esdVar, runnable2, (byte) 0));
                    return;
                } else {
                    nm.h3(new kg7(gj7Var2, this.c, this.d, runnable, (byte) 16));
                    return;
                }
            case 2:
                final c3b c3bVar = (c3b) obj5;
                final ze zeVar = (ze) obj4;
                final TLRPC.Document document = (TLRPC.Document) obj3;
                final String str2 = (String) obj2;
                final String str3 = (String) obj;
                final String str4 = this.d;
                final long j = this.c;
                nm.h3(new Runnable() {
                    @Override
                    public final void run() {
                        throw new UnsupportedOperationException("Method not decompiled: defpackage.j0b.run():void");
                    }
                });
                return;
            default:
                final i0f i0fVar = (i0f) obj5;
                final xa7 xa7Var = (xa7) obj4;
                final o31 o31Var = (o31) obj3;
                final xi8 xi8Var = (xi8) obj2;
                TLRPC.TL_textWithEntities tL_textWithEntities = (TLRPC.TL_textWithEntities) obj;
                i0fVar.getClass();
                boolean z = tLObject instanceof ied;
                final String str5 = this.d;
                final long j2 = this.c;
                if (z) {
                    ArrayList<TLRPC.TL_textWithEntities> arrayList = ((ied) tLObject).result;
                    if (arrayList.size() <= 0) {
                        nm.h3(new Runnable() {
                            @Override
                            public final void run() {
                                byte b2 = r8;
                                long j3 = j2;
                                xi8 xi8Var2 = xi8Var;
                                o31 o31Var2 = o31Var;
                                String str6 = str5;
                                xa7 xa7Var2 = xa7Var;
                                i0f i0fVar2 = i0fVar;
                                i0fVar2.getClass();
                                switch (b2) {
                                    case 0:
                                        TLRPC.Message message = xa7Var2.k;
                                        message.translatedToLanguage = str6;
                                        message.translatedText = null;
                                        i0fVar2.getMessagesStorage().d2(o31Var2.a, xa7Var2.k);
                                        i0fVar2.R.remove(o31Var2);
                                        nm.i3(xi8Var2, Math.max(0L, 400 - (System.currentTimeMillis() - j3)));
                                        return;
                                    default:
                                        TLRPC.Message message2 = xa7Var2.k;
                                        message2.translatedToLanguage = str6;
                                        message2.translatedText = null;
                                        i0fVar2.getMessagesStorage().d2(o31Var2.a, xa7Var2.k);
                                        i0fVar2.R.remove(o31Var2);
                                        nm.i3(xi8Var2, Math.max(0L, 400 - (System.currentTimeMillis() - j3)));
                                        return;
                                }
                            }
                        });
                        return;
                    } else {
                        nm.h3(new mk3(i0fVar, xa7Var, str5, tL_textWithEntities, arrayList.get(0), o31Var, xi8Var, j2));
                        return;
                    }
                }
                nm.h3(new Runnable() {
                    @Override
                    public final void run() {
                        byte b2 = r8;
                        long j3 = j2;
                        xi8 xi8Var2 = xi8Var;
                        o31 o31Var2 = o31Var;
                        String str6 = str5;
                        xa7 xa7Var2 = xa7Var;
                        i0f i0fVar2 = i0fVar;
                        i0fVar2.getClass();
                        switch (b2) {
                            case 0:
                                TLRPC.Message message = xa7Var2.k;
                                message.translatedToLanguage = str6;
                                message.translatedText = null;
                                i0fVar2.getMessagesStorage().d2(o31Var2.a, xa7Var2.k);
                                i0fVar2.R.remove(o31Var2);
                                nm.i3(xi8Var2, Math.max(0L, 400 - (System.currentTimeMillis() - j3)));
                                return;
                            default:
                                TLRPC.Message message2 = xa7Var2.k;
                                message2.translatedToLanguage = str6;
                                message2.translatedText = null;
                                i0fVar2.getMessagesStorage().d2(o31Var2.a, xa7Var2.k);
                                i0fVar2.R.remove(o31Var2);
                                nm.i3(xi8Var2, Math.max(0L, 400 - (System.currentTimeMillis() - j3)));
                                return;
                        }
                    }
                });
                return;
        }
    }

    public fe7(gj7 gj7Var, o2c o2cVar, TLRPC.FileLocation fileLocation, TLRPC.FileLocation fileLocation2, String str, long j, r45 r45Var) {
        this.b = gj7Var;
        this.e = o2cVar;
        this.f = fileLocation;
        this.g = fileLocation2;
        this.d = str;
        this.c = j;
        this.h = r45Var;
    }

    public fe7(c3b c3bVar, ze zeVar, TLRPC.Document document, String str, String str2, String str3, long j) {
        this.b = c3bVar;
        this.e = zeVar;
        this.f = document;
        this.d = str;
        this.g = str2;
        this.h = str3;
        this.c = j;
    }

    public fe7(i0f i0fVar, xa7 xa7Var, String str, o31 o31Var, xi8 xi8Var, long j, TLRPC.TL_textWithEntities tL_textWithEntities) {
        this.b = i0fVar;
        this.e = xa7Var;
        this.d = str;
        this.f = o31Var;
        this.g = xi8Var;
        this.c = j;
        this.h = tL_textWithEntities;
    }
}
