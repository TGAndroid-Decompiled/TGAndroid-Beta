package defpackage;

import android.os.SystemClock;
import android.util.Pair;
import java.util.ArrayList;
import java.util.HashMap;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stories;
public final class qh4 extends ph0 {
    public static volatile qh4[] s = new qh4[4];
    public final HashMap a;
    public final HashMap b;
    public final HashMap c;
    public final HashMap d;
    public long e;
    public final ArrayList f;
    public final ArrayList h;
    public final ArrayList n;
    public final ArrayList r;

    public qh4(int i) {
        super(i);
        this.a = new HashMap();
        this.b = new HashMap();
        this.c = new HashMap();
        this.d = new HashMap();
        this.e = SystemClock.elapsedRealtime();
        this.f = new ArrayList();
        this.h = new ArrayList();
        this.n = new ArrayList();
        this.r = new ArrayList();
    }

    public static int c(String str) {
        if (str != null && str.startsWith("FILE_REFERENCE_") && str.endsWith("_EXPIRED")) {
            try {
                return Integer.parseInt(str.substring(15, str.length() - 8));
            } catch (Exception unused) {
            }
        }
        return -1;
    }

    public static byte[] f(j2d j2dVar, q3c q3cVar, boolean[] zArr, q3c[] q3cVarArr) {
        byte[] g = g(j2dVar.document, null, q3cVar, zArr, q3cVarArr);
        if (g != null) {
            return g;
        }
        byte[] i = i(j2dVar.photo, q3cVar, zArr, q3cVarArr);
        if (i != null) {
            return i;
        }
        if (!j2dVar.attributes.isEmpty()) {
            int size = j2dVar.attributes.size();
            for (int i2 = 0; i2 < size; i2++) {
                TLRPC.WebPageAttribute webPageAttribute = j2dVar.attributes.get(i2);
                if (webPageAttribute instanceof TLRPC.TL_webPageAttributeTheme) {
                    TLRPC.TL_webPageAttributeTheme tL_webPageAttributeTheme = (TLRPC.TL_webPageAttributeTheme) webPageAttribute;
                    int size2 = tL_webPageAttributeTheme.documents.size();
                    for (int i3 = 0; i3 < size2; i3++) {
                        byte[] g2 = g(tL_webPageAttributeTheme.documents.get(i3), null, q3cVar, zArr, q3cVarArr);
                        if (g2 != null) {
                            return g2;
                        }
                    }
                    continue;
                }
            }
        }
        fhc fhcVar = j2dVar.cached_page;
        if (fhcVar != null) {
            int size3 = fhcVar.documents.size();
            int i4 = 0;
            while (true) {
                fhc fhcVar2 = j2dVar.cached_page;
                if (i4 < size3) {
                    byte[] g3 = g(fhcVar2.documents.get(i4), null, q3cVar, zArr, q3cVarArr);
                    if (g3 != null) {
                        return g3;
                    }
                    i4++;
                } else {
                    int size4 = fhcVar2.photos.size();
                    for (int i5 = 0; i5 < size4; i5++) {
                        byte[] i6 = i(j2dVar.cached_page.photos.get(i5), q3cVar, zArr, q3cVarArr);
                        if (i6 != null) {
                            return i6;
                        }
                    }
                }
            }
        }
        return null;
    }

    public static byte[] g(TLRPC.Document document, ArrayList arrayList, q3c q3cVar, boolean[] zArr, q3c[] q3cVarArr) {
        byte[] bArr;
        if (document != null && q3cVar != null) {
            if (q3cVar instanceof r3c) {
                if (document.id == q3cVar.id) {
                    if (zArr != null && q3cVarArr != 0 && document.access_hash != q3cVar.access_hash) {
                        ?? tLObject = new TLObject();
                        tLObject.id = document.id;
                        tLObject.access_hash = document.access_hash;
                        tLObject.file_reference = document.file_reference;
                        tLObject.thumb_size = q3cVar.thumb_size;
                        q3cVarArr[0] = tLObject;
                        zArr[0] = true;
                    }
                    return document.file_reference;
                }
            } else {
                int size = document.thumbs.size();
                for (int i = 0; i < size; i++) {
                    TLRPC.PhotoSize photoSize = document.thumbs.get(i);
                    if (photoSize != null && (q3cVar instanceof t3c)) {
                        bArr = h(photoSize.location, q3cVar, zArr);
                    } else {
                        bArr = null;
                    }
                    if (zArr != null && zArr[0]) {
                        ?? tLObject2 = new TLObject();
                        q3cVarArr[0] = tLObject2;
                        tLObject2.id = document.id;
                        tLObject2.volume_id = q3cVar.volume_id;
                        tLObject2.local_id = q3cVar.local_id;
                        tLObject2.access_hash = document.access_hash;
                        byte[] bArr2 = document.file_reference;
                        tLObject2.file_reference = bArr2;
                        tLObject2.thumb_size = photoSize.type;
                        return bArr2;
                    } else if (bArr != null) {
                        return bArr;
                    }
                }
            }
            if (arrayList != null) {
                for (int i2 = 0; i2 < arrayList.size(); i2++) {
                    byte[] g = g((TLRPC.Document) arrayList.get(i2), null, q3cVar, zArr, q3cVarArr);
                    if (g != null) {
                        return g;
                    }
                }
            }
        }
        return null;
    }

    public static byte[] h(TLRPC.FileLocation fileLocation, q3c q3cVar, boolean[] zArr) {
        if (fileLocation != null && (q3cVar instanceof t3c) && fileLocation.local_id == q3cVar.local_id && fileLocation.volume_id == q3cVar.volume_id) {
            byte[] bArr = fileLocation.file_reference;
            if (bArr == null && zArr != null) {
                zArr[0] = true;
            }
            return bArr;
        }
        return null;
    }

    public static byte[] i(TLRPC.Photo photo, q3c q3cVar, boolean[] zArr, q3c[] q3cVarArr) {
        byte[] bArr;
        if (photo != null) {
            if (q3cVar instanceof w3c) {
                if (photo.id == q3cVar.id) {
                    return photo.file_reference;
                }
            } else if (q3cVar instanceof t3c) {
                int size = photo.sizes.size();
                for (int i = 0; i < size; i++) {
                    TLRPC.PhotoSize photoSize = photo.sizes.get(i);
                    if (photoSize != null) {
                        bArr = h(photoSize.location, q3cVar, zArr);
                    } else {
                        bArr = null;
                    }
                    if (zArr != null && zArr[0]) {
                        ?? tLObject = new TLObject();
                        q3cVarArr[0] = tLObject;
                        tLObject.id = photo.id;
                        tLObject.volume_id = q3cVar.volume_id;
                        tLObject.local_id = q3cVar.local_id;
                        tLObject.access_hash = photo.access_hash;
                        byte[] bArr2 = photo.file_reference;
                        tLObject.file_reference = bArr2;
                        tLObject.thumb_size = photoSize.type;
                        return bArr2;
                    } else if (bArr != null) {
                        return bArr;
                    }
                }
            }
        }
        return null;
    }

    public static byte[] j(TLRPC.MessageMedia messageMedia, q3c q3cVar, boolean[] zArr, q3c[] q3cVarArr) {
        TLRPC.Photo photo;
        byte[] bArr = null;
        if (messageMedia == null) {
            return null;
        }
        TLRPC.Document document = messageMedia.document;
        if (document != null) {
            bArr = g(document, messageMedia.alt_documents, q3cVar, zArr, q3cVarArr);
        } else {
            s0c s0cVar = messageMedia.game;
            if (s0cVar != null) {
                bArr = g(s0cVar.document, null, q3cVar, zArr, q3cVarArr);
                if (bArr == null) {
                    bArr = i(messageMedia.game.photo, q3cVar, zArr, q3cVarArr);
                }
            } else {
                TLRPC.Photo photo2 = messageMedia.photo;
                if (photo2 != null) {
                    bArr = i(photo2, q3cVar, zArr, q3cVarArr);
                } else {
                    j2d j2dVar = messageMedia.webpage;
                    if (j2dVar != null) {
                        bArr = f(j2dVar, q3cVar, zArr, q3cVarArr);
                    }
                }
            }
        }
        if (bArr == null && (photo = messageMedia.video_cover) != null) {
            return i(photo, q3cVar, zArr, q3cVarArr);
        }
        return bArr;
    }

    public static byte[] k(TLRPC.TL_messageMediaPoll tL_messageMediaPoll, q3c q3cVar, boolean[] zArr, q3c[] q3cVarArr) {
        ArrayList<TLRPC.PollAnswer> arrayList;
        rjc rjcVar;
        TLRPC.MessageMedia messageMedia;
        if (tL_messageMediaPoll == null) {
            return null;
        }
        byte[] j = j(tL_messageMediaPoll.attached_media, q3cVar, zArr, q3cVarArr);
        if (j == null && (rjcVar = tL_messageMediaPoll.results) != null && (messageMedia = rjcVar.solution_media) != null) {
            j = j(messageMedia, q3cVar, zArr, q3cVarArr);
        }
        if (j == null && (arrayList = tL_messageMediaPoll.poll.answers) != null) {
            int size = arrayList.size();
            int i = 0;
            while (i < size) {
                TLRPC.PollAnswer pollAnswer = arrayList.get(i);
                i++;
                j = j(pollAnswer.media, q3cVar, zArr, q3cVarArr);
                if (j != null) {
                    break;
                }
            }
        }
        return j;
    }

    public static byte[] l(ylc ylcVar, q3c q3cVar, boolean[] zArr, q3c[] q3cVarArr) {
        if (ylcVar == null) {
            return null;
        }
        ArrayList<TLRPC.Photo> arrayList = ylcVar.photos;
        int size = arrayList.size();
        int i = 0;
        byte[] bArr = null;
        int i2 = 0;
        while (i2 < size) {
            TLRPC.Photo photo = arrayList.get(i2);
            i2++;
            bArr = i(photo, q3cVar, zArr, q3cVarArr);
            if (bArr != null) {
                return bArr;
            }
        }
        ArrayList<TLRPC.Document> arrayList2 = ylcVar.documents;
        int size2 = arrayList2.size();
        while (i < size2) {
            TLRPC.Document document = arrayList2.get(i);
            i++;
            bArr = g(document, null, q3cVar, zArr, q3cVarArr);
            if (bArr != null) {
                break;
            }
        }
        return bArr;
    }

    public static qh4 n(int i) {
        qh4 qh4Var;
        qh4 qh4Var2 = s[i];
        if (qh4Var2 == null) {
            synchronized (qh4.class) {
                qh4Var = s[i];
                if (qh4Var == null) {
                    qh4[] qh4VarArr = s;
                    qh4 qh4Var3 = new qh4(i);
                    qh4VarArr[i] = qh4Var3;
                    qh4Var = qh4Var3;
                }
            }
            return qh4Var;
        }
        return qh4Var2;
    }

    public static String o(Object obj) {
        TLRPC.Message message;
        hfc hfcVar;
        cic cicVar;
        if (obj instanceof odb) {
            odb odbVar = (odb) obj;
            if (odbVar.a == null) {
                tg4.b("failed request reference can't find list in botpreview");
                return null;
            }
            TLRPC.MessageMedia messageMedia = odbVar.media;
            if (messageMedia.document != null) {
                return "botstory_doc_" + odbVar.media.document.id;
            } else if (messageMedia.photo != null) {
                return "botstory_photo_" + odbVar.media.photo.id;
            } else {
                return "botstory_" + odbVar.id;
            }
        }
        long j = 0;
        if (obj instanceof TL_stories.StoryItem) {
            TL_stories.StoryItem storyItem = (TL_stories.StoryItem) obj;
            if (storyItem.dialogId == 0) {
                tg4.b("failed request reference can't find dialogId");
                return null;
            }
            return "story_" + storyItem.dialogId + "_" + storyItem.id;
        } else if (obj instanceof TLRPC.TL_help_premiumPromo) {
            return "premium_promo";
        } else {
            if (obj instanceof dqb) {
                return "available_reaction_" + ((dqb) obj).reaction;
            } else if (obj instanceof oqb) {
                return "bot_info_" + ((oqb) obj).user_id;
            } else if (obj instanceof spb) {
                return ss6.n(((ppb) obj).bot_id, "attach_menu_bot_");
            } else {
                if (obj instanceof xa7) {
                    xa7 xa7Var = (xa7) obj;
                    long w0 = xa7.w0(xa7Var.k);
                    if (xa7Var.D == 29 && (message = xa7Var.k) != null && (hfcVar = message.fwd_from) != null && (cicVar = hfcVar.from_id) != null) {
                        w0 = fj3.n(cicVar);
                    }
                    return "message" + xa7Var.Q1() + "_" + w0 + "_" + xa7Var.r1 + "_" + xa7.N1(xa7Var.k);
                } else if (obj instanceof TLRPC.Message) {
                    TLRPC.Message message2 = (TLRPC.Message) obj;
                    cic cicVar2 = message2.peer_id;
                    if (cicVar2 != null) {
                        j = cicVar2.channel_id;
                    }
                    return "message" + message2.id + "_" + j + "_" + message2.from_scheduled;
                } else if (obj instanceof j2d) {
                    return "webpage" + ((j2d) obj).id;
                } else if (obj instanceof qzc) {
                    return "user" + ((qzc) obj).id;
                } else if (obj instanceof tub) {
                    return "chat" + ((tub) obj).id;
                } else if (obj instanceof String) {
                    return "str".concat((String) obj);
                } else {
                    if (obj instanceof TLRPC.TL_messages_stickerSet) {
                        return "set" + ((TLRPC.TL_messages_stickerSet) obj).set.id;
                    } else if (obj instanceof rrc) {
                        return "set" + ((rrc) obj).set.id;
                    } else if (obj instanceof x7c) {
                        return "set" + ((x7c) obj).id;
                    } else if (obj instanceof w1d) {
                        return "wallpaper" + ((w1d) obj).id;
                    } else if (obj instanceof TLRPC.TL_theme) {
                        return "theme" + ((TLRPC.TL_theme) obj).id;
                    } else if (obj == null) {
                        return null;
                    } else {
                        return String.valueOf(obj);
                    }
                }
            }
        }
    }

    public static Pair p(Object[] objArr, Object obj) {
        boolean z;
        Object obj2 = objArr[0];
        if ((obj2 instanceof y2e) || (((z = obj2 instanceof TLRPC.TL_messages_sendMedia)) && (((TLRPC.TL_messages_sendMedia) obj2).media instanceof TLRPC.TL_inputMediaPaidMedia) && (obj instanceof ArrayList))) {
            return null;
        }
        if (z && (((TLRPC.TL_messages_sendMedia) obj2).media instanceof TLRPC.TL_inputMediaPoll) && (obj instanceof ArrayList)) {
            return null;
        }
        boolean z2 = obj2 instanceof bud;
        if (z2 && (((bud) obj2).media instanceof TLRPC.TL_inputMediaPaidMedia) && (obj instanceof ArrayList)) {
            return null;
        }
        if (z2 && (((bud) obj2).media instanceof TLRPC.TL_inputMediaPoll) && (obj instanceof ArrayList)) {
            return null;
        }
        if (obj2 instanceof odb) {
            odb odbVar = (odb) obj2;
            TLRPC.MessageMedia messageMedia = odbVar.media;
            if (messageMedia.document != null) {
                ?? tLObject = new TLObject();
                tLObject.id = odbVar.media.document.id;
                return new Pair(tLObject, "botstory_doc_" + odbVar.media.document.id);
            } else if (messageMedia.photo != null) {
                ?? tLObject2 = new TLObject();
                tLObject2.id = odbVar.media.photo.id;
                return new Pair(tLObject2, "botstory_photo_" + odbVar.media.photo.id);
            } else {
                TLObject tLObject3 = new TLObject();
                return new Pair(tLObject3, "botstory_" + odbVar.id);
            }
        } else if (obj2 instanceof TL_stories.TL_storyItem) {
            TL_stories.TL_storyItem tL_storyItem = (TL_stories.TL_storyItem) obj2;
            ?? tLObject4 = new TLObject();
            tLObject4.id = tL_storyItem.media.document.id;
            return new Pair(tLObject4, "story_" + tL_storyItem.id);
        } else {
            if (obj2 instanceof t7c) {
                TLRPC.InputMedia inputMedia = ((t7c) obj2).media;
                if (inputMedia instanceof TLRPC.TL_inputMediaDocument) {
                    TLRPC.TL_inputMediaDocument tL_inputMediaDocument = (TLRPC.TL_inputMediaDocument) inputMedia;
                    ?? tLObject5 = new TLObject();
                    tLObject5.id = tL_inputMediaDocument.id.id;
                    return new Pair(tLObject5, "file_" + tL_inputMediaDocument.id.id);
                } else if (inputMedia instanceof TLRPC.TL_inputMediaPhoto) {
                    TLRPC.TL_inputMediaPhoto tL_inputMediaPhoto = (TLRPC.TL_inputMediaPhoto) inputMedia;
                    ?? tLObject6 = new TLObject();
                    tLObject6.id = tL_inputMediaPhoto.id.id;
                    return new Pair(tLObject6, "photo_" + tL_inputMediaPhoto.id.id);
                }
            } else if (obj2 instanceof TLRPC.TL_inputMediaDocument) {
                TLRPC.TL_inputMediaDocument tL_inputMediaDocument2 = (TLRPC.TL_inputMediaDocument) obj2;
                ?? tLObject7 = new TLObject();
                tLObject7.id = tL_inputMediaDocument2.id.id;
                return new Pair(tLObject7, "file_" + tL_inputMediaDocument2.id.id);
            } else if (obj2 instanceof TLRPC.TL_inputMediaPhoto) {
                TLRPC.TL_inputMediaPhoto tL_inputMediaPhoto2 = (TLRPC.TL_inputMediaPhoto) obj2;
                ?? tLObject8 = new TLObject();
                tLObject8.id = tL_inputMediaPhoto2.id.id;
                return new Pair(tLObject8, "photo_" + tL_inputMediaPhoto2.id.id);
            } else if (z) {
                TLRPC.InputMedia inputMedia2 = ((TLRPC.TL_messages_sendMedia) obj2).media;
                if (inputMedia2 instanceof TLRPC.TL_inputMediaDocument) {
                    TLRPC.TL_inputMediaDocument tL_inputMediaDocument3 = (TLRPC.TL_inputMediaDocument) inputMedia2;
                    ?? tLObject9 = new TLObject();
                    tLObject9.id = tL_inputMediaDocument3.id.id;
                    return new Pair(tLObject9, "file_" + tL_inputMediaDocument3.id.id);
                } else if (inputMedia2 instanceof TLRPC.TL_inputMediaPhoto) {
                    TLRPC.TL_inputMediaPhoto tL_inputMediaPhoto3 = (TLRPC.TL_inputMediaPhoto) inputMedia2;
                    ?? tLObject10 = new TLObject();
                    tLObject10.id = tL_inputMediaPhoto3.id.id;
                    return new Pair(tLObject10, "photo_" + tL_inputMediaPhoto3.id.id);
                } else if (inputMedia2 instanceof TLRPC.TL_inputMediaPaidMedia) {
                    TLRPC.TL_inputMediaPaidMedia tL_inputMediaPaidMedia = (TLRPC.TL_inputMediaPaidMedia) inputMedia2;
                    if (!(obj instanceof ArrayList) && tL_inputMediaPaidMedia.extended_media.size() == 1) {
                        TLRPC.InputMedia inputMedia3 = tL_inputMediaPaidMedia.extended_media.get(0);
                        if (inputMedia3 instanceof TLRPC.TL_inputMediaDocument) {
                            TLRPC.TL_inputMediaDocument tL_inputMediaDocument4 = (TLRPC.TL_inputMediaDocument) inputMedia3;
                            ?? tLObject11 = new TLObject();
                            tLObject11.id = tL_inputMediaDocument4.id.id;
                            return new Pair(tLObject11, "file_" + tL_inputMediaDocument4.id.id);
                        } else if (inputMedia3 instanceof TLRPC.TL_inputMediaPhoto) {
                            TLRPC.TL_inputMediaPhoto tL_inputMediaPhoto4 = (TLRPC.TL_inputMediaPhoto) inputMedia3;
                            ?? tLObject12 = new TLObject();
                            tLObject12.id = tL_inputMediaPhoto4.id.id;
                            return new Pair(tLObject12, "photo_" + tL_inputMediaPhoto4.id.id);
                        }
                    }
                }
            } else if (z2) {
                TLRPC.InputMedia inputMedia4 = ((bud) obj2).media;
                if (inputMedia4 instanceof TLRPC.TL_inputMediaDocument) {
                    TLRPC.TL_inputMediaDocument tL_inputMediaDocument5 = (TLRPC.TL_inputMediaDocument) inputMedia4;
                    ?? tLObject13 = new TLObject();
                    tLObject13.id = tL_inputMediaDocument5.id.id;
                    return new Pair(tLObject13, "file_" + tL_inputMediaDocument5.id.id);
                } else if (inputMedia4 instanceof TLRPC.TL_inputMediaPhoto) {
                    TLRPC.TL_inputMediaPhoto tL_inputMediaPhoto5 = (TLRPC.TL_inputMediaPhoto) inputMedia4;
                    ?? tLObject14 = new TLObject();
                    tLObject14.id = tL_inputMediaPhoto5.id.id;
                    return new Pair(tLObject14, "photo_" + tL_inputMediaPhoto5.id.id);
                } else if (inputMedia4 instanceof TLRPC.TL_inputMediaPaidMedia) {
                    TLRPC.TL_inputMediaPaidMedia tL_inputMediaPaidMedia2 = (TLRPC.TL_inputMediaPaidMedia) inputMedia4;
                    if (!(obj instanceof ArrayList) && tL_inputMediaPaidMedia2.extended_media.size() == 1) {
                        TLRPC.InputMedia inputMedia5 = tL_inputMediaPaidMedia2.extended_media.get(0);
                        if (inputMedia5 instanceof TLRPC.TL_inputMediaDocument) {
                            TLRPC.TL_inputMediaDocument tL_inputMediaDocument6 = (TLRPC.TL_inputMediaDocument) inputMedia5;
                            ?? tLObject15 = new TLObject();
                            tLObject15.id = tL_inputMediaDocument6.id.id;
                            return new Pair(tLObject15, "file_" + tL_inputMediaDocument6.id.id);
                        } else if (inputMedia5 instanceof TLRPC.TL_inputMediaPhoto) {
                            TLRPC.TL_inputMediaPhoto tL_inputMediaPhoto6 = (TLRPC.TL_inputMediaPhoto) inputMedia5;
                            ?? tLObject16 = new TLObject();
                            tLObject16.id = tL_inputMediaPhoto6.id.id;
                            return new Pair(tLObject16, "photo_" + tL_inputMediaPhoto6.id.id);
                        }
                    }
                }
            } else if (obj2 instanceof cxd) {
                TLRPC.InputMedia inputMedia6 = ((cxd) obj2).media;
                if (inputMedia6 instanceof TLRPC.TL_inputMediaDocument) {
                    TLRPC.TL_inputMediaDocument tL_inputMediaDocument7 = (TLRPC.TL_inputMediaDocument) inputMedia6;
                    ?? tLObject17 = new TLObject();
                    tLObject17.id = tL_inputMediaDocument7.id.id;
                    return new Pair(tLObject17, "file_" + tL_inputMediaDocument7.id.id);
                } else if (inputMedia6 instanceof TLRPC.TL_inputMediaPhoto) {
                    TLRPC.TL_inputMediaPhoto tL_inputMediaPhoto7 = (TLRPC.TL_inputMediaPhoto) inputMedia6;
                    ?? tLObject18 = new TLObject();
                    tLObject18.id = tL_inputMediaPhoto7.id.id;
                    return new Pair(tLObject18, "photo_" + tL_inputMediaPhoto7.id.id);
                }
            } else if (obj2 instanceof e6c) {
                e6c e6cVar = (e6c) obj2;
                ?? tLObject19 = new TLObject();
                tLObject19.id = e6cVar.id;
                return new Pair(tLObject19, "photo_" + e6cVar.id);
            } else if (obj2 instanceof h3c) {
                h3c h3cVar = (h3c) obj2;
                ?? tLObject20 = new TLObject();
                tLObject20.id = h3cVar.id;
                return new Pair(tLObject20, "file_" + h3cVar.id);
            } else if (obj2 instanceof ovd) {
                TLRPC.InputMedia inputMedia7 = ((ovd) obj2).answer.input_media;
                if (inputMedia7 instanceof TLRPC.TL_inputMediaDocument) {
                    TLRPC.TL_inputMediaDocument tL_inputMediaDocument8 = (TLRPC.TL_inputMediaDocument) inputMedia7;
                    ?? tLObject21 = new TLObject();
                    tLObject21.id = tL_inputMediaDocument8.id.id;
                    return new Pair(tLObject21, "file_" + tL_inputMediaDocument8.id.id);
                } else if (inputMedia7 instanceof TLRPC.TL_inputMediaPhoto) {
                    TLRPC.TL_inputMediaPhoto tL_inputMediaPhoto8 = (TLRPC.TL_inputMediaPhoto) inputMedia7;
                    ?? tLObject22 = new TLObject();
                    tLObject22.id = tL_inputMediaPhoto8.id.id;
                    return new Pair(tLObject22, "photo_" + tL_inputMediaPhoto8.id.id);
                }
            } else if (obj2 instanceof l2e) {
                l2e l2eVar = (l2e) obj2;
                ?? tLObject23 = new TLObject();
                tLObject23.id = l2eVar.id.id;
                return new Pair(tLObject23, "file_" + l2eVar.id.id);
            } else if (obj2 instanceof m2e) {
                m2e m2eVar = (m2e) obj2;
                ?? tLObject24 = new TLObject();
                tLObject24.id = m2eVar.id.id;
                return new Pair(tLObject24, "file_" + m2eVar.id.id);
            } else if (obj2 instanceof q9e) {
                q9e q9eVar = (q9e) obj2;
                ?? tLObject25 = new TLObject();
                tLObject25.id = q9eVar.sticker.document.id;
                return new Pair(tLObject25, "file_" + q9eVar.sticker.document.id);
            } else if (obj2 instanceof fxd) {
                fxd fxdVar = (fxd) obj2;
                ?? tLObject26 = new TLObject();
                tLObject26.id = fxdVar.id.id;
                return new Pair(tLObject26, "file_" + fxdVar.id.id);
            } else if (obj2 instanceof mxd) {
                j8c j8cVar = ((mxd) obj2).media;
                if (j8cVar instanceof k8c) {
                    k8c k8cVar = (k8c) j8cVar;
                    ?? tLObject27 = new TLObject();
                    tLObject27.id = k8cVar.id.id;
                    return new Pair(tLObject27, "file_" + k8cVar.id.id);
                } else if (j8cVar instanceof l8c) {
                    l8c l8cVar = (l8c) j8cVar;
                    ?? tLObject28 = new TLObject();
                    tLObject28.id = l8cVar.id.id;
                    return new Pair(tLObject28, "photo_" + l8cVar.id.id);
                }
            } else if (obj2 instanceof t3c) {
                t3c t3cVar = (t3c) obj2;
                return new Pair(t3cVar, "loc_" + t3cVar.local_id + "_" + t3cVar.volume_id);
            } else if (obj2 instanceof r3c) {
                r3c r3cVar = (r3c) obj2;
                return new Pair(r3cVar, "file_" + r3cVar.id);
            } else if (obj2 instanceof w3c) {
                w3c w3cVar = (w3c) obj2;
                return new Pair(w3cVar, "photo_" + w3cVar.id);
            } else if (obj2 instanceof v3c) {
                v3c v3cVar = (v3c) obj2;
                return new Pair(v3cVar, "avatar_" + v3cVar.id);
            }
            return null;
        }
    }

    public static boolean r(String str) {
        if (!"FILEREF_EXPIRED".equals(str) && !"FILE_REFERENCE_EXPIRED".equals(str) && !"FILE_REFERENCE_EMPTY".equals(str)) {
            if (str == null || !str.startsWith("FILE_REFERENCE_")) {
                return false;
            }
            return true;
        }
        return true;
    }

    public static boolean w(byte[] r6, defpackage.q3c r7, defpackage.q3c r8, java.lang.Object... r9) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.qh4.w(byte[], q3c, q3c, java.lang.Object[]):boolean");
    }

    public final void a(ArrayList arrayList, TLObject tLObject, TLRPC.TL_error tL_error) {
        boolean z;
        int size = arrayList.size();
        for (int i = 0; i < size; i++) {
            ph4 ph4Var = (ph4) arrayList.get(i);
            String str = ph4Var.a;
            String str2 = ph4Var.b;
            if (i == size - 1) {
                z = true;
            } else {
                z = false;
            }
            s(str, str2, tLObject, tL_error, z, false);
        }
        arrayList.clear();
    }

    public final nh4 b(String str) {
        HashMap hashMap = this.c;
        nh4 nh4Var = (nh4) hashMap.get(str);
        if (nh4Var != null && Math.abs(System.currentTimeMillis() - nh4Var.b) >= 60000) {
            hashMap.remove(str);
            return null;
        }
        return nh4Var;
    }

    public final byte[] d(tub tubVar, q3c q3cVar, boolean[] zArr, q3c[] q3cVarArr) {
        TLRPC.ChatPhoto chatPhoto;
        if (tubVar != null && (chatPhoto = tubVar.photo) != null) {
            if ((q3cVar instanceof t3c) || (q3cVar instanceof v3c)) {
                if (q3cVar instanceof v3c) {
                    zArr[0] = true;
                    if (q(null, tubVar, false, q3cVar, q3cVarArr, zArr)) {
                        return new byte[0];
                    }
                    return null;
                }
                byte[] h = h(chatPhoto.photo_small, q3cVar, zArr);
                if (q(null, tubVar, false, q3cVar, q3cVarArr, zArr)) {
                    return new byte[0];
                }
                if (h == null) {
                    byte[] h2 = h(tubVar.photo.photo_big, q3cVar, zArr);
                    if (q(null, tubVar, true, q3cVar, q3cVarArr, zArr)) {
                        return new byte[0];
                    }
                    return h2;
                }
                return h;
            }
            return null;
        }
        return null;
    }

    public final byte[] e(qzc qzcVar, q3c q3cVar, boolean[] zArr, q3c[] q3cVarArr) {
        TLRPC.UserProfilePhoto userProfilePhoto = qzcVar.photo;
        if (userProfilePhoto != null && (q3cVar instanceof t3c)) {
            byte[] h = h(userProfilePhoto.photo_small, q3cVar, zArr);
            if (q(qzcVar, null, false, q3cVar, q3cVarArr, zArr)) {
                return new byte[0];
            }
            if (h == null) {
                byte[] h2 = h(qzcVar.photo.photo_big, q3cVar, zArr);
                if (q(qzcVar, null, true, q3cVar, q3cVarArr, zArr)) {
                    return new byte[0];
                }
                return h2;
            }
            return h;
        }
        return null;
    }

    public final android.util.Pair m(defpackage.q3c r18, java.lang.String r19, org.telegram.tgnet.TLObject r20, java.lang.Object... r21) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.qh4.m(q3c, java.lang.String, org.telegram.tgnet.TLObject, java.lang.Object[]):android.util.Pair");
    }

    public final boolean q(qzc qzcVar, tub tubVar, boolean z, q3c q3cVar, q3c[] q3cVarArr, boolean[] zArr) {
        p5c p5cVar;
        p5c p5cVar2;
        if (zArr == null || !zArr[0]) {
            return false;
        }
        ?? tLObject = new TLObject();
        long j = q3cVar.volume_id;
        tLObject.id = j;
        tLObject.volume_id = j;
        tLObject.local_id = q3cVar.local_id;
        tLObject.big = z;
        if (qzcVar != null) {
            if (qzcVar.access_hash == 0 && qzcVar.fromMessageId != 0 && qzcVar.fromMessageDialogId != 0) {
                ?? tLObject2 = new TLObject();
                tLObject2.user_id = qzcVar.id;
                tLObject2.peer = getMessagesController().n1(qzcVar.fromMessageDialogId);
                tLObject2.msg_id = qzcVar.fromMessageId;
                tLObject.photo_id = qzcVar.photo.photo_id;
                p5cVar2 = tLObject2;
            } else {
                ?? tLObject3 = new TLObject();
                tLObject3.user_id = qzcVar.id;
                tLObject3.access_hash = qzcVar.access_hash;
                tLObject.photo_id = qzcVar.photo.photo_id;
                p5cVar2 = tLObject3;
            }
        } else {
            if (pe2.T(tubVar)) {
                if (tubVar.access_hash == 0 && tubVar.fromMessageDialogId != 0 && tubVar.fromMessageId != 0) {
                    ?? tLObject4 = new TLObject();
                    tLObject4.channel_id = tubVar.id;
                    tLObject4.peer = getMessagesController().n1(tubVar.fromMessageDialogId);
                    tLObject4.msg_id = tubVar.fromMessageId;
                    p5cVar = tLObject4;
                } else {
                    ?? tLObject5 = new TLObject();
                    tLObject5.channel_id = tubVar.id;
                    tLObject5.access_hash = tubVar.access_hash;
                    p5cVar = tLObject5;
                }
            } else {
                ?? tLObject6 = new TLObject();
                tLObject6.chat_id = tubVar.id;
                p5cVar = tLObject6;
            }
            tLObject.photo_id = tubVar.photo.photo_id;
            p5cVar2 = p5cVar;
        }
        tLObject.peer = p5cVar2;
        q3cVarArr[0] = tLObject;
        return true;
    }

    public final boolean s(java.lang.String r32, java.lang.String r33, org.telegram.tgnet.TLObject r34, org.telegram.tgnet.TLRPC.TL_error r35, boolean r36, boolean r37) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.qh4.s(java.lang.String, java.lang.String, org.telegram.tgnet.TLObject, org.telegram.tgnet.TLRPC$TL_error, boolean, boolean):boolean");
    }

    public final boolean t(final defpackage.oh4 r12, byte[] r13, defpackage.q3c r14, boolean r15) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.qh4.t(oh4, byte[], q3c, boolean):boolean");
    }

    public final void u(java.lang.Object[] r25, java.lang.Object r26) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.qh4.u(java.lang.Object[], java.lang.Object):void");
    }

    public final void v(final java.lang.Object[] r8) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.qh4.v(java.lang.Object[]):void");
    }
}
