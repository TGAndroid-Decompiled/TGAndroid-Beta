package defpackage;

import j$.util.List;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.zip.CRC32;
import org.telegram.messenger.a;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stars;
public abstract class hre {
    public static void a(r3c r3cVar, r3c r3cVar2) {
        if ((r3cVar2 instanceof a4c) && (r3cVar instanceof a4c)) {
            a4c a4cVar = (a4c) r3cVar2;
            a4c a4cVar2 = (a4c) r3cVar;
            int i = a4cVar.flags;
            if ((i & 16) == 0 && (a4cVar2.flags & 16) != 0 && a4cVar.id == a4cVar2.id) {
                a4cVar.stream_dc_id = a4cVar2.stream_dc_id;
                a4cVar.flags = i | 16;
            }
            if (a4cVar.min) {
                a4cVar.can_change_join_muted = a4cVar2.can_change_join_muted;
                a4cVar.can_start_video = a4cVar2.can_start_video;
                a4cVar.creator = a4cVar2.creator;
                a4cVar.can_change_messages_enabled = a4cVar2.can_change_messages_enabled;
            }
        }
    }

    public static void b(gmc gmcVar, long j) {
        if (gmcVar != null) {
            int size = gmcVar.answers.size();
            for (int i = 0; i < size; i++) {
                gmcVar.answers.get(i).unshuffled_index = i;
            }
            if (!gmcVar.creator && gmcVar.shuffle_answers) {
                CRC32 crc32 = new CRC32();
                int size2 = gmcVar.answers.size();
                for (int i2 = 0; i2 < size2; i2++) {
                    TLRPC.PollAnswer pollAnswer = gmcVar.answers.get(i2);
                    if (pollAnswer.option != null) {
                        crc32.reset();
                        String l = Long.toString(j);
                        Charset charset = StandardCharsets.UTF_8;
                        crc32.update(l.getBytes(charset));
                        crc32.update(pollAnswer.option);
                        crc32.update(Long.toString(gmcVar.id).getBytes(charset));
                        pollAnswer.shuffle_hash = crc32.getValue();
                    }
                }
                ArrayList<TLRPC.PollAnswer> arrayList = new ArrayList<>(gmcVar.answers);
                gmcVar.shuffled_answers = arrayList;
                List.EL.sort(arrayList, new k3a((byte) 26));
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
        ArrayList<xrc> arrayList = starGift.attributes;
        if (arrayList != null && document == null) {
            int size = arrayList.size();
            int i = 0;
            while (i < size) {
                xrc xrcVar = arrayList.get(i);
                i++;
                xrc xrcVar2 = xrcVar;
                if (xrcVar2 instanceof lsc) {
                    return ((lsc) xrcVar2).document;
                }
            }
        }
        return document;
    }

    public static String f(czb czbVar) {
        if (czbVar instanceof dzb) {
            return ((dzb) czbVar).emoticon;
        }
        if (czbVar instanceof ezb) {
            return ((ezb) czbVar).gift.title;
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
        x6c x6cVar = new x6c((byte) 0);
        tL_inputMediaGeoPoint.geo_point = x6cVar;
        k3c k3cVar = messageMedia.geo;
        x6cVar.lat = k3cVar.lat;
        x6cVar._long = k3cVar._long;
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
                if (messageEntity == null || (i2 = messageEntity.offset) < 0 || i2 > i || (i3 = messageEntity.length) <= 0 || i3 > i - i2 || ((messageEntity instanceof TLRPC.TL_inputMessageEntityMentionName) && ((TLRPC.TL_inputMessageEntityMentionName) messageEntity).user_id == null)) {
                    arrayList.clear();
                    return;
                }
            }
        }
    }
}
