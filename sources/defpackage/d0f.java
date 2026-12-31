package defpackage;

import j$.util.List;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.zip.CRC32;
import org.telegram.messenger.a;
import org.telegram.tgnet.TLRPC;
public abstract class d0f {
    public static void a(tyb tybVar, tyb tybVar2) {
        if ((tybVar2 instanceof dzb) && (tybVar instanceof dzb)) {
            dzb dzbVar = (dzb) tybVar2;
            dzb dzbVar2 = (dzb) tybVar;
            int i = dzbVar.flags;
            if ((i & 16) == 0 && (dzbVar2.flags & 16) != 0 && dzbVar.id == dzbVar2.id) {
                dzbVar.stream_dc_id = dzbVar2.stream_dc_id;
                dzbVar.flags = i | 16;
            }
            if (dzbVar.min) {
                dzbVar.can_change_join_muted = dzbVar2.can_change_join_muted;
                dzbVar.can_start_video = dzbVar2.can_start_video;
                dzbVar.creator = dzbVar2.creator;
                dzbVar.can_change_messages_enabled = dzbVar2.can_change_messages_enabled;
            }
        }
    }

    public static void b(soc socVar, long j) {
        if (socVar != null) {
            int size = socVar.answers.size();
            for (int i = 0; i < size; i++) {
                socVar.answers.get(i).unshuffled_index = i;
            }
            if (!socVar.creator && socVar.shuffle_answers) {
                CRC32 crc32 = new CRC32();
                int size2 = socVar.answers.size();
                for (int i2 = 0; i2 < size2; i2++) {
                    toc tocVar = socVar.answers.get(i2);
                    if (tocVar.option != null) {
                        crc32.reset();
                        String l = Long.toString(j);
                        Charset charset = StandardCharsets.UTF_8;
                        crc32.update(l.getBytes(charset));
                        crc32.update(tocVar.option);
                        crc32.update(Long.toString(socVar.id).getBytes(charset));
                        tocVar.shuffle_hash = crc32.getValue();
                    }
                }
                ArrayList<toc> arrayList = new ArrayList<>(socVar.answers);
                socVar.shuffled_answers = arrayList;
                List.EL.sort(arrayList, new mx9((byte) 26));
            }
        }
    }

    public static ArrayList c(Class cls, java.util.List list) {
        ArrayList arrayList = new ArrayList();
        if (list != null) {
            for (Object obj : list) {
                if (cls.isInstance(obj)) {
                    arrayList.add(cls.cast(obj));
                }
            }
        }
        return arrayList;
    }

    public static Object d(ArrayList arrayList, Class cls) {
        if (arrayList != null) {
            int size = arrayList.size();
            int i = 0;
            while (i < size) {
                Object obj = arrayList.get(i);
                i++;
                if (cls.isInstance(obj)) {
                    return cls.cast(obj);
                }
            }
            return null;
        }
        return null;
    }

    public static TLRPC.Document e(fwc fwcVar) {
        TLRPC.Document document = fwcVar.sticker;
        ArrayList<hwc> arrayList = fwcVar.attributes;
        if (arrayList != null && document == null) {
            int size = arrayList.size();
            int i = 0;
            while (i < size) {
                hwc hwcVar = arrayList.get(i);
                i++;
                hwc hwcVar2 = hwcVar;
                if (hwcVar2 instanceof vwc) {
                    return ((vwc) hwcVar2).document;
                }
            }
        }
        return document;
    }

    public static String f(dtb dtbVar) {
        if (dtbVar instanceof etb) {
            return ((etb) dtbVar).emoticon;
        }
        if (dtbVar instanceof ftb) {
            return ((ftb) dtbVar).gift.title;
        }
        return null;
    }

    public static boolean g(Object obj, Class... clsArr) {
        if (obj != null) {
            for (Class cls : clsArr) {
                if (cls.isInstance(obj)) {
                    return true;
                }
            }
        }
        return false;
    }

    public static v2c h(mfc mfcVar) {
        w2c w2cVar;
        if (mfcVar instanceof mgc) {
            w2cVar = new w2c((byte) 3);
            w2cVar.address = mfcVar.address;
            w2cVar.title = mfcVar.title;
            w2cVar.provider = mfcVar.provider;
            w2cVar.venue_id = mfcVar.venue_id;
            w2cVar.venue_type = "";
        } else if (mfcVar instanceof yfc) {
            w2cVar = new w2c((byte) 1);
            w2cVar.period = mfcVar.period;
            int i = w2cVar.flags;
            int i2 = i | 2;
            w2cVar.flags = i2;
            int i3 = mfcVar.heading;
            if (i3 != 0) {
                w2cVar.heading = i3;
                i2 = i | 6;
                w2cVar.flags = i2;
            }
            int i4 = mfcVar.proximity_notification_radius;
            if (i4 != 0) {
                w2cVar.proximity_notification_radius = i4;
                w2cVar.flags = i2 | 8;
            }
        } else {
            w2cVar = new w2c((byte) 2);
        }
        b2c b2cVar = new b2c((byte) 0);
        w2cVar.geo_point = b2cVar;
        lyb lybVar = mfcVar.geo;
        b2cVar.lat = lybVar.lat;
        b2cVar._long = lybVar._long;
        return w2cVar;
    }

    public static void i(String str, ArrayList arrayList) {
        int i;
        int i2;
        int i3;
        if (arrayList != null && !arrayList.isEmpty()) {
            a.l();
            if (str != null) {
                i = str.length();
            } else {
                i = 0;
            }
            for (int i4 = 0; i4 < arrayList.size(); i4++) {
                fec fecVar = (fec) arrayList.get(i4);
                if (fecVar == null || (i2 = fecVar.offset) < 0 || i2 > i || (i3 = fecVar.length) <= 0 || i3 > i - i2 || ((fecVar instanceof gec) && ((gec) fecVar).user_id == null)) {
                    arrayList.clear();
                    return;
                }
            }
        }
    }
}
