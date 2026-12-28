package defpackage;

import j$.util.List;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.zip.CRC32;
import org.telegram.messenger.a;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stars;
public abstract class goe {
    public static void a(a1c a1cVar, a1c a1cVar2) {
        if ((a1cVar2 instanceof j1c) && (a1cVar instanceof j1c)) {
            j1c j1cVar = (j1c) a1cVar2;
            j1c j1cVar2 = (j1c) a1cVar;
            int i = j1cVar.flags;
            if ((i & 16) == 0 && (j1cVar2.flags & 16) != 0 && j1cVar.id == j1cVar2.id) {
                j1cVar.stream_dc_id = j1cVar2.stream_dc_id;
                j1cVar.flags = i | 16;
            }
            if (j1cVar.min) {
                j1cVar.can_change_join_muted = j1cVar2.can_change_join_muted;
                j1cVar.can_start_video = j1cVar2.can_start_video;
                j1cVar.creator = j1cVar2.creator;
                j1cVar.can_change_messages_enabled = j1cVar2.can_change_messages_enabled;
            }
        }
    }

    public static void b(ojc ojcVar, long j) {
        if (ojcVar != null) {
            int size = ojcVar.answers.size();
            for (int i = 0; i < size; i++) {
                ojcVar.answers.get(i).unshuffled_index = i;
            }
            if (!ojcVar.creator && ojcVar.shuffle_answers) {
                CRC32 crc32 = new CRC32();
                int size2 = ojcVar.answers.size();
                for (int i2 = 0; i2 < size2; i2++) {
                    TLRPC.PollAnswer pollAnswer = ojcVar.answers.get(i2);
                    if (pollAnswer.option != null) {
                        crc32.reset();
                        String l = Long.toString(j);
                        Charset charset = StandardCharsets.UTF_8;
                        crc32.update(l.getBytes(charset));
                        crc32.update(pollAnswer.option);
                        crc32.update(Long.toString(ojcVar.id).getBytes(charset));
                        pollAnswer.shuffle_hash = crc32.getValue();
                    }
                }
                ArrayList<TLRPC.PollAnswer> arrayList = new ArrayList<>(ojcVar.answers);
                ojcVar.shuffled_answers = arrayList;
                List.EL.sort(arrayList, new v5a((byte) 21));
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

    public static TLRPC.Document e(TL_stars.StarGift starGift) {
        TLRPC.Document document = starGift.sticker;
        ArrayList<fpc> arrayList = starGift.attributes;
        if (arrayList != null && document == null) {
            int size = arrayList.size();
            int i = 0;
            while (i < size) {
                fpc fpcVar = arrayList.get(i);
                i++;
                fpc fpcVar2 = fpcVar;
                if (fpcVar2 instanceof tpc) {
                    return ((tpc) fpcVar2).document;
                }
            }
        }
        return document;
    }

    public static String f(uwb uwbVar) {
        if (uwbVar instanceof vwb) {
            return ((vwb) uwbVar).emoticon;
        }
        if (uwbVar instanceof wwb) {
            return ((wwb) uwbVar).gift.title;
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

    public static TLRPC.InputMedia h(TLRPC.MessageMedia messageMedia) {
        TLRPC.InputMedia tL_inputMediaGeoPoint;
        if (messageMedia instanceof TLRPC.TL_messageMediaVenue) {
            tL_inputMediaGeoPoint = new TLRPC.TL_inputMediaVenue();
            tL_inputMediaGeoPoint.address = messageMedia.address;
            tL_inputMediaGeoPoint.title = messageMedia.title;
            tL_inputMediaGeoPoint.provider = messageMedia.provider;
            tL_inputMediaGeoPoint.venue_id = messageMedia.venue_id;
            tL_inputMediaGeoPoint.venue_type = "";
        } else if (messageMedia instanceof TLRPC.TL_messageMediaGeoLive) {
            tL_inputMediaGeoPoint = new TLRPC.TL_inputMediaGeoLive();
            tL_inputMediaGeoPoint.period = messageMedia.period;
            int i = tL_inputMediaGeoPoint.flags;
            int i2 = i | 2;
            tL_inputMediaGeoPoint.flags = i2;
            int i3 = messageMedia.heading;
            if (i3 != 0) {
                tL_inputMediaGeoPoint.heading = i3;
                i2 = i | 6;
                tL_inputMediaGeoPoint.flags = i2;
            }
            int i4 = messageMedia.proximity_notification_radius;
            if (i4 != 0) {
                tL_inputMediaGeoPoint.proximity_notification_radius = i4;
                tL_inputMediaGeoPoint.flags = i2 | 8;
            }
        } else {
            tL_inputMediaGeoPoint = new TLRPC.TL_inputMediaGeoPoint();
        }
        g4c g4cVar = new g4c((byte) 0);
        tL_inputMediaGeoPoint.geo_point = g4cVar;
        t0c t0cVar = messageMedia.geo;
        g4cVar.lat = t0cVar.lat;
        g4cVar._long = t0cVar._long;
        return tL_inputMediaGeoPoint;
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
                TLRPC.MessageEntity messageEntity = (TLRPC.MessageEntity) arrayList.get(i4);
                if (messageEntity == null || (i2 = messageEntity.offset) < 0 || i2 > i || (i3 = messageEntity.length) <= 0 || i3 > i - i2) {
                    arrayList.clear();
                    return;
                }
            }
        }
    }
}
