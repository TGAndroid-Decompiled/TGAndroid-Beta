package defpackage;

import java.util.regex.Pattern;
import org.telegram.messenger.Utilities;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public final class tq5 {
    public int a;
    public byte[] b;
    public byte[] c;
    public byte[] d;
    public long e;
    public TLRPC.TL_fileLocationToBeDeprecated f;
    public String g;
    public m2a h;
    public TLRPC.Document i;
    public long j;
    public TLRPC.PhotoSize k;
    public TLRPC.Photo l;
    public byte m;
    public h4c n;
    public q6c o;
    public byte p;
    public int q;
    public long r;
    public long s;
    public long t;
    public String u;
    public o6g v;

    public static tq5 a(int i, iqb iqbVar) {
        wsb wsbVar;
        TLRPC.FileLocation fileLocation;
        h4c h4cVar;
        if (iqbVar != null && (wsbVar = iqbVar.photo) != null) {
            if (i == 2) {
                if (wsbVar.stripped_thumb != null) {
                    ?? obj = new Object();
                    TLRPC.TL_photoStrippedSize tL_photoStrippedSize = new TLRPC.TL_photoStrippedSize();
                    obj.k = tL_photoStrippedSize;
                    tL_photoStrippedSize.type = "s";
                    tL_photoStrippedSize.bytes = iqbVar.photo.stripped_thumb;
                    return obj;
                }
                return null;
            }
            if (i == 0) {
                fileLocation = wsbVar.photo_big;
            } else {
                fileLocation = wsbVar.photo_small;
            }
            TLRPC.FileLocation fileLocation2 = fileLocation;
            if (fileLocation2 != null) {
                if (gd2.T(iqbVar)) {
                    if (iqbVar.access_hash != 0) {
                        ?? tLObject = new TLObject();
                        tLObject.channel_id = iqbVar.id;
                        tLObject.access_hash = iqbVar.access_hash;
                        h4cVar = tLObject;
                    } else {
                        return null;
                    }
                } else {
                    ?? tLObject2 = new TLObject();
                    tLObject2.chat_id = iqbVar.id;
                    h4cVar = tLObject2;
                }
                h4c h4cVar2 = h4cVar;
                int i2 = iqbVar.photo.dc_id;
                if (i2 == 0) {
                    i2 = fileLocation2.dc_id;
                }
                tq5 i3 = i(fileLocation2, 0, null, null, h4cVar2, i, i2, null, null);
                i3.s = iqbVar.photo.photo_id;
                return i3;
            }
            return null;
        }
        return null;
    }

    public static tq5 b(dbd dbdVar, TLRPC.Document document) {
        if (dbdVar != null && document != null) {
            tq5 i = i(dbdVar.location, dbdVar.size, null, document, null, 1, document.dc_id, null, dbdVar.type);
            if ("f".equals(dbdVar.type)) {
                i.p = (byte) 1;
                return i;
            }
            i.p = (byte) 2;
            return i;
        }
        return null;
    }

    public static tq5 c(TLRPC.Document document) {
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

    public static tq5 d(TLRPC.PhotoSize photoSize, TLRPC.Document document) {
        if (!(photoSize instanceof TLRPC.TL_photoStrippedSize) && !(photoSize instanceof TLRPC.TL_photoPathSize)) {
            if (photoSize != null && document != null) {
                return i(photoSize.location, photoSize.size, null, document, null, 1, document.dc_id, null, photoSize.type);
            }
            return null;
        }
        ?? obj = new Object();
        obj.k = photoSize;
        return obj;
    }

    public static tq5 e(TLRPC.FileLocation fileLocation) {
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

    public static tq5 f(TLRPC.PhotoSize photoSize, TLObject tLObject) {
        if (tLObject instanceof TLRPC.Photo) {
            return j(photoSize, (TLRPC.Photo) tLObject);
        }
        if (tLObject instanceof TLRPC.Document) {
            return d(photoSize, (TLRPC.Document) tLObject);
        }
        if (!(tLObject instanceof fac)) {
            return null;
        }
        if (!(photoSize instanceof TLRPC.TL_photoStrippedSize) && !(photoSize instanceof TLRPC.TL_photoPathSize)) {
            return null;
        }
        ?? obj = new Object();
        obj.k = photoSize;
        return obj;
    }

    public static tq5 g(String str) {
        if (str == null) {
            return null;
        }
        ?? obj = new Object();
        obj.g = str;
        return obj;
    }

    public static tq5 h(dbd dbdVar, TLRPC.Photo photo) {
        if (dbdVar != null && photo != null) {
            tq5 i = i(dbdVar.location, dbdVar.size, photo, null, null, 1, photo.dc_id, null, dbdVar.type);
            i.p = (byte) 2;
            if ((dbdVar.flags & 1) != 0) {
                i.j = (int) (dbdVar.video_start_ts * 1000.0d);
            }
            return i;
        }
        return null;
    }

    public static tq5 i(TLRPC.FileLocation fileLocation, int i, TLRPC.Photo photo, TLRPC.Document document, h4c h4cVar, int i2, int i3, q6c q6cVar, String str) {
        if (fileLocation != null) {
            if (photo != null || h4cVar != null || q6cVar != null || document != null) {
                ?? obj = new Object();
                obj.a = i3;
                obj.l = photo;
                obj.r = i;
                obj.n = h4cVar;
                obj.m = i2;
                obj.o = q6cVar;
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

    public static tq5 j(TLRPC.PhotoSize photoSize, TLRPC.Photo photo) {
        if (!(photoSize instanceof TLRPC.TL_photoStrippedSize) && !(photoSize instanceof TLRPC.TL_photoPathSize)) {
            if (photoSize != null && photo != null) {
                int i = photo.dc_id;
                if (i == 0) {
                    i = photoSize.location.dc_id;
                }
                return i(photoSize.location, photoSize.size, photo, null, null, 1, i, null, photoSize.type);
            }
            return null;
        }
        ?? obj = new Object();
        obj.k = photoSize;
        return obj;
    }

    public static tq5 k(TLRPC.PhotoSize photoSize, TLRPC.Document document, int i) {
        q6c q6cVar;
        if (!(photoSize instanceof TLRPC.TL_photoStrippedSize) && !(photoSize instanceof TLRPC.TL_photoPathSize)) {
            if (photoSize != null && document != null) {
                Pattern pattern = cw6.X1;
                int i2 = 0;
                while (true) {
                    if (i2 >= document.attributes.size()) {
                        break;
                    }
                    jvb jvbVar = document.attributes.get(i2);
                    if (jvbVar instanceof pvb) {
                        q6c q6cVar2 = jvbVar.stickerset;
                        if (!(q6cVar2 instanceof z6c)) {
                            q6cVar = q6cVar2;
                        }
                    } else {
                        i2++;
                    }
                }
                q6cVar = null;
                if (q6cVar != null) {
                    tq5 i3 = i(photoSize.location, photoSize.size, null, null, null, 1, document.dc_id, q6cVar, photoSize.type);
                    if (photoSize.type.equalsIgnoreCase("a")) {
                        i3.p = (byte) 1;
                    } else if (photoSize.type.equalsIgnoreCase("v")) {
                        i3.p = (byte) 2;
                    }
                    i3.q = i;
                    return i3;
                }
            }
            return null;
        }
        ?? obj = new Object();
        obj.k = photoSize;
        return obj;
    }

    public static defpackage.tq5 l(int r11, int r12, defpackage.s8d r13) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.tq5.l(int, int, s8d):tq5");
    }

    public static tq5 m(int i, int i2, TLObject tLObject) {
        if (tLObject instanceof s8d) {
            return l(i, i2, (s8d) tLObject);
        }
        if (tLObject instanceof iqb) {
            return a(i2, (iqb) tLObject);
        }
        return null;
    }

    public static tq5 n(s8d s8dVar) {
        return m(zhf.w0, 2, s8dVar);
    }

    public static tq5 o(String str) {
        if (str == null) {
            return null;
        }
        ?? obj = new Object();
        obj.g = str;
        obj.p = (byte) 2;
        return obj;
    }

    public static tq5 p(o6g o6gVar) {
        if (o6gVar == null) {
            return null;
        }
        ?? obj = new Object();
        if (o6gVar.f) {
            obj.g = o6gVar.a;
            return obj;
        }
        obj.v = o6gVar;
        obj.r = o6gVar.d;
        return obj;
    }

    public static java.lang.String s(java.lang.Object r4, java.lang.Object r5, java.lang.Object r6) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.tq5.s(java.lang.Object, java.lang.Object, java.lang.Object):java.lang.String");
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
            o6g o6gVar = this.v;
            if (o6gVar != null) {
                return Utilities.a(o6gVar.a);
            }
            TLRPC.Document document = this.i;
            if (document != null) {
                if (!z && (document instanceof kr3)) {
                    StringBuilder sb = new StringBuilder();
                    sb.append(this.i.dc_id);
                    sb.append("_");
                    sb.append(this.i.id);
                    sb.append("_");
                    d1d d1dVar = ((kr3) document).a;
                    sb.append(ave.p0(d1dVar));
                    sb.append("_");
                    sb.append(d1dVar.accent_color);
                    sb.append("_");
                    int i2 = 0;
                    if (d1dVar.message_colors.size() > 1) {
                        i = d1dVar.message_colors.get(1).intValue();
                    } else {
                        i = 0;
                    }
                    sb.append(i);
                    sb.append("_");
                    if (d1dVar.message_colors.size() > 0) {
                        i2 = d1dVar.message_colors.get(0).intValue();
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
            m2a m2aVar = this.h;
            if (m2aVar != null) {
                stc stcVar = m2aVar.b;
                if (stcVar != null) {
                    return stcVar.size;
                }
            } else {
                TLRPC.Document document = this.i;
                if (document != null) {
                    return document.size;
                }
                o6g o6gVar = this.v;
                if (o6gVar != null) {
                    i = o6gVar.d;
                }
            }
            return this.r;
        }
        return i;
    }
}
