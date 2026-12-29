package defpackage;

import java.util.regex.Pattern;
import org.telegram.messenger.Utilities;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public final class au5 {
    public int a;
    public byte[] b;
    public byte[] c;
    public byte[] d;
    public long e;
    public TLRPC.TL_fileLocationToBeDeprecated f;
    public String g;
    public n8a h;
    public TLRPC.Document i;
    public long j;
    public TLRPC.PhotoSize k;
    public TLRPC.Photo l;
    public byte m;
    public g8c n;
    public oac o;
    public byte p;
    public int q;
    public long r;
    public long s;
    public long t;
    public String u;
    public wyf v;

    public static au5 a(int i, bxb bxbVar) {
        TLRPC.ChatPhoto chatPhoto;
        TLRPC.FileLocation fileLocation;
        g8c g8cVar;
        if (bxbVar != null && (chatPhoto = bxbVar.photo) != null) {
            if (i == 2) {
                if (chatPhoto.stripped_thumb != null) {
                    ?? obj = new Object();
                    TLRPC.TL_photoStrippedSize tL_photoStrippedSize = new TLRPC.TL_photoStrippedSize();
                    obj.k = tL_photoStrippedSize;
                    tL_photoStrippedSize.type = "s";
                    tL_photoStrippedSize.bytes = bxbVar.photo.stripped_thumb;
                    return obj;
                }
                return null;
            }
            if (i == 0) {
                fileLocation = chatPhoto.photo_big;
            } else {
                fileLocation = chatPhoto.photo_small;
            }
            TLRPC.FileLocation fileLocation2 = fileLocation;
            if (fileLocation2 != null) {
                if (qe2.T(bxbVar)) {
                    if (bxbVar.access_hash != 0) {
                        ?? tLObject = new TLObject();
                        tLObject.channel_id = bxbVar.id;
                        tLObject.access_hash = bxbVar.access_hash;
                        g8cVar = tLObject;
                    } else {
                        return null;
                    }
                } else {
                    ?? tLObject2 = new TLObject();
                    tLObject2.chat_id = bxbVar.id;
                    g8cVar = tLObject2;
                }
                g8c g8cVar2 = g8cVar;
                int i2 = bxbVar.photo.dc_id;
                if (i2 == 0) {
                    i2 = fileLocation2.dc_id;
                }
                au5 h = h(fileLocation2, 0, null, null, g8cVar2, i, i2, null, null);
                h.s = bxbVar.photo.photo_id;
                return h;
            }
            return null;
        }
        return null;
    }

    public static au5 b(TLRPC.Document document) {
        if (document == null) {
            return null;
        }
        ?? obj = new Object();
        obj.i = document;
        obj.c = document.key;
        obj.d = document.iv;
        obj.r = document.size;
        return obj;
    }

    public static au5 c(TLRPC.PhotoSize photoSize, TLRPC.Document document) {
        if (!(photoSize instanceof TLRPC.TL_photoStrippedSize) && !(photoSize instanceof TLRPC.TL_photoPathSize)) {
            if (photoSize != null && document != null) {
                return h(photoSize.location, photoSize.size, null, document, null, 1, document.dc_id, null, photoSize.type);
            }
            return null;
        }
        ?? obj = new Object();
        obj.k = photoSize;
        return obj;
    }

    public static au5 d(TLRPC.VideoSize videoSize, TLRPC.Document document) {
        if (videoSize != null && document != null) {
            au5 h = h(videoSize.location, videoSize.size, null, document, null, 1, document.dc_id, null, videoSize.type);
            if ("f".equals(videoSize.type)) {
                h.p = (byte) 1;
                return h;
            }
            h.p = (byte) 2;
            return h;
        }
        return null;
    }

    public static au5 e(TLRPC.FileLocation fileLocation) {
        if (fileLocation == null) {
            return null;
        }
        ?? obj = new Object();
        TLRPC.TL_fileLocationToBeDeprecated tL_fileLocationToBeDeprecated = new TLRPC.TL_fileLocationToBeDeprecated();
        obj.f = tL_fileLocationToBeDeprecated;
        tL_fileLocationToBeDeprecated.local_id = fileLocation.local_id;
        tL_fileLocationToBeDeprecated.volume_id = fileLocation.volume_id;
        tL_fileLocationToBeDeprecated.secret = fileLocation.secret;
        tL_fileLocationToBeDeprecated.dc_id = fileLocation.dc_id;
        return obj;
    }

    public static au5 f(TLRPC.PhotoSize photoSize, TLObject tLObject) {
        if (tLObject instanceof TLRPC.Photo) {
            return i(photoSize, (TLRPC.Photo) tLObject);
        }
        if (tLObject instanceof TLRPC.Document) {
            return c(photoSize, (TLRPC.Document) tLObject);
        }
        if (!(tLObject instanceof TLRPC.Message)) {
            return null;
        }
        if (!(photoSize instanceof TLRPC.TL_photoStrippedSize) && !(photoSize instanceof TLRPC.TL_photoPathSize)) {
            return null;
        }
        ?? obj = new Object();
        obj.k = photoSize;
        return obj;
    }

    public static au5 g(String str) {
        if (str == null) {
            return null;
        }
        ?? obj = new Object();
        obj.g = str;
        return obj;
    }

    public static au5 h(TLRPC.FileLocation fileLocation, int i, TLRPC.Photo photo, TLRPC.Document document, g8c g8cVar, int i2, int i3, oac oacVar, String str) {
        if (fileLocation != null) {
            if (photo != null || g8cVar != null || oacVar != null || document != null) {
                ?? obj = new Object();
                obj.a = i3;
                obj.l = photo;
                obj.r = i;
                obj.n = g8cVar;
                obj.m = i2;
                obj.o = oacVar;
                if (fileLocation instanceof TLRPC.TL_fileLocationToBeDeprecated) {
                    obj.f = (TLRPC.TL_fileLocationToBeDeprecated) fileLocation;
                    if (photo != null) {
                        obj.b = photo.file_reference;
                        obj.e = photo.access_hash;
                        obj.s = photo.id;
                        obj.u = str;
                        return obj;
                    }
                    if (document != null) {
                        obj.b = document.file_reference;
                        obj.e = document.access_hash;
                        obj.t = document.id;
                        obj.u = str;
                    }
                    return obj;
                }
                TLRPC.TL_fileLocationToBeDeprecated tL_fileLocationToBeDeprecated = new TLRPC.TL_fileLocationToBeDeprecated();
                obj.f = tL_fileLocationToBeDeprecated;
                tL_fileLocationToBeDeprecated.local_id = fileLocation.local_id;
                tL_fileLocationToBeDeprecated.volume_id = fileLocation.volume_id;
                tL_fileLocationToBeDeprecated.secret = fileLocation.secret;
                obj.a = fileLocation.dc_id;
                obj.b = fileLocation.file_reference;
                obj.c = fileLocation.key;
                obj.d = fileLocation.iv;
                obj.e = fileLocation.secret;
                return obj;
            }
            return null;
        }
        return null;
    }

    public static au5 i(TLRPC.PhotoSize photoSize, TLRPC.Photo photo) {
        if (!(photoSize instanceof TLRPC.TL_photoStrippedSize) && !(photoSize instanceof TLRPC.TL_photoPathSize)) {
            if (photoSize != null && photo != null) {
                int i = photo.dc_id;
                if (i == 0) {
                    i = photoSize.location.dc_id;
                }
                return h(photoSize.location, photoSize.size, photo, null, null, 1, i, null, photoSize.type);
            }
            return null;
        }
        ?? obj = new Object();
        obj.k = photoSize;
        return obj;
    }

    public static au5 j(TLRPC.VideoSize videoSize, TLRPC.Photo photo) {
        if (videoSize != null && photo != null) {
            au5 h = h(videoSize.location, videoSize.size, photo, null, null, 1, photo.dc_id, null, videoSize.type);
            h.p = (byte) 2;
            if ((videoSize.flags & 1) != 0) {
                h.j = (int) (videoSize.video_start_ts * 1000.0d);
            }
            return h;
        }
        return null;
    }

    public static au5 k(TLRPC.PhotoSize photoSize, TLRPC.Document document, int i) {
        oac oacVar;
        if (!(photoSize instanceof TLRPC.TL_photoStrippedSize) && !(photoSize instanceof TLRPC.TL_photoPathSize)) {
            if (photoSize != null && document != null) {
                Pattern pattern = zz6.X1;
                int i2 = 0;
                while (true) {
                    if (i2 >= document.attributes.size()) {
                        break;
                    }
                    u0c u0cVar = document.attributes.get(i2);
                    if (u0cVar instanceof a1c) {
                        oac oacVar2 = u0cVar.stickerset;
                        if (!(oacVar2 instanceof vac)) {
                            oacVar = oacVar2;
                        }
                    } else {
                        i2++;
                    }
                }
                oacVar = null;
                if (oacVar != null) {
                    au5 h = h(photoSize.location, photoSize.size, null, null, null, 1, document.dc_id, oacVar, photoSize.type);
                    if (photoSize.type.equalsIgnoreCase("a")) {
                        h.p = (byte) 1;
                    } else if (photoSize.type.equalsIgnoreCase("v")) {
                        h.p = (byte) 2;
                    }
                    h.q = i;
                    return h;
                }
            }
            return null;
        }
        ?? obj = new Object();
        obj.k = photoSize;
        return obj;
    }

    public static defpackage.au5 l(int r11, int r12, defpackage.k2d r13) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.au5.l(int, int, k2d):au5");
    }

    public static au5 m(int i, int i2, TLObject tLObject) {
        if (tLObject instanceof k2d) {
            return l(i, i2, (k2d) tLObject);
        }
        if (tLObject instanceof bxb) {
            return a(i2, (bxb) tLObject);
        }
        return null;
    }

    public static au5 n(k2d k2dVar) {
        return m(t9f.w0, 2, k2dVar);
    }

    public static au5 o(String str) {
        if (str == null) {
            return null;
        }
        ?? obj = new Object();
        obj.g = str;
        obj.p = (byte) 2;
        return obj;
    }

    public static au5 p(wyf wyfVar) {
        if (wyfVar == null) {
            return null;
        }
        ?? obj = new Object();
        if (wyfVar.f) {
            obj.g = wyfVar.a;
            return obj;
        }
        obj.v = wyfVar;
        obj.r = wyfVar.d;
        return obj;
    }

    public static java.lang.String s(java.lang.Object r4, java.lang.Object r5, java.lang.Object r6) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.au5.s(java.lang.Object, java.lang.Object, java.lang.Object):java.lang.String");
    }

    public final String q(Object obj, Object obj2, boolean z) {
        int i;
        if (this.h != null) {
            return this.h.b.dc_id + "_" + this.h.b.id;
        }
        TLRPC.PhotoSize photoSize = this.k;
        if (!(photoSize instanceof TLRPC.TL_photoStrippedSize) && !(photoSize instanceof TLRPC.TL_photoPathSize)) {
            if (this.f != null) {
                return this.f.volume_id + "_" + this.f.local_id;
            }
            wyf wyfVar = this.v;
            if (wyfVar != null) {
                return Utilities.a(wyfVar.a);
            }
            TLRPC.Document document = this.i;
            if (document != null) {
                if (!z && (document instanceof at3)) {
                    StringBuilder sb = new StringBuilder();
                    sb.append(this.i.dc_id);
                    sb.append("_");
                    sb.append(this.i.id);
                    sb.append("_");
                    avc avcVar = ((at3) document).a;
                    sb.append(yle.p0(avcVar));
                    sb.append("_");
                    sb.append(avcVar.accent_color);
                    sb.append("_");
                    int i2 = 0;
                    if (avcVar.message_colors.size() > 1) {
                        i = avcVar.message_colors.get(1).intValue();
                    } else {
                        i = 0;
                    }
                    sb.append(i);
                    sb.append("_");
                    if (avcVar.message_colors.size() > 0) {
                        i2 = avcVar.message_colors.get(0).intValue();
                    }
                    sb.append(i2);
                    return sb.toString();
                } else if (document.id != 0 && document.dc_id != 0) {
                    return this.i.dc_id + "_" + this.i.id;
                } else {
                    return null;
                }
            }
            String str = this.g;
            if (str != null) {
                return Utilities.a(str);
            }
            return null;
        } else if (photoSize.bytes.length > 0) {
            if (obj2 != 0) {
                this = obj2;
            }
            return s(obj, this, photoSize);
        } else {
            return null;
        }
    }

    public final long r() {
        int i;
        TLRPC.PhotoSize photoSize = this.k;
        if (photoSize != null) {
            i = photoSize.size;
        } else {
            n8a n8aVar = this.h;
            if (n8aVar != null) {
                jpc jpcVar = n8aVar.b;
                if (jpcVar != null) {
                    return jpcVar.size;
                }
            } else {
                TLRPC.Document document = this.i;
                if (document != null) {
                    return document.size;
                }
                wyf wyfVar = this.v;
                if (wyfVar != null) {
                    i = wyfVar.d;
                }
            }
            return this.r;
        }
        return i;
    }
}
