package defpackage;

import android.os.SystemClock;
import android.util.Pair;
import java.util.ArrayList;
import java.util.HashMap;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stories;
public final class rh4 extends ph0 {
    public static volatile rh4[] s = new rh4[4];
    public final HashMap a;
    public final HashMap b;
    public final HashMap c;
    public final HashMap d;
    public long e;
    public final ArrayList f;
    public final ArrayList h;
    public final ArrayList n;
    public final ArrayList r;

    public rh4(int i) {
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

    public static byte[] f(d5d d5dVar, h6c h6cVar, boolean[] zArr, h6c[] h6cVarArr) {
        byte[] g = g(d5dVar.document, null, h6cVar, zArr, h6cVarArr);
        if (g != null) {
            return g;
        }
        byte[] i = i(d5dVar.photo, h6cVar, zArr, h6cVarArr);
        if (i != null) {
            return i;
        }
        if (!d5dVar.attributes.isEmpty()) {
            int size = d5dVar.attributes.size();
            for (int i2 = 0; i2 < size; i2++) {
                TLRPC.WebPageAttribute webPageAttribute = d5dVar.attributes.get(i2);
                if (webPageAttribute instanceof TLRPC.TL_webPageAttributeTheme) {
                    TLRPC.TL_webPageAttributeTheme tL_webPageAttributeTheme = (TLRPC.TL_webPageAttributeTheme) webPageAttribute;
                    int size2 = tL_webPageAttributeTheme.documents.size();
                    for (int i3 = 0; i3 < size2; i3++) {
                        byte[] g2 = g(tL_webPageAttributeTheme.documents.get(i3), null, h6cVar, zArr, h6cVarArr);
                        if (g2 != null) {
                            return g2;
                        }
                    }
                    continue;
                }
            }
        }
        xjc xjcVar = d5dVar.cached_page;
        if (xjcVar != null) {
            int size3 = xjcVar.documents.size();
            int i4 = 0;
            while (true) {
                xjc xjcVar2 = d5dVar.cached_page;
                if (i4 < size3) {
                    byte[] g3 = g(xjcVar2.documents.get(i4), null, h6cVar, zArr, h6cVarArr);
                    if (g3 != null) {
                        return g3;
                    }
                    i4++;
                } else {
                    int size4 = xjcVar2.photos.size();
                    for (int i5 = 0; i5 < size4; i5++) {
                        byte[] i6 = i(d5dVar.cached_page.photos.get(i5), h6cVar, zArr, h6cVarArr);
                        if (i6 != null) {
                            return i6;
                        }
                    }
                }
            }
        }
        return null;
    }

    public static byte[] g(TLRPC.Document document, ArrayList arrayList, h6c h6cVar, boolean[] zArr, h6c[] h6cVarArr) {
        byte[] bArr;
        if (document != null && h6cVar != null) {
            if (h6cVar instanceof i6c) {
                if (document.id == h6cVar.id) {
                    if (zArr != null && h6cVarArr != 0 && document.access_hash != h6cVar.access_hash) {
                        ?? tLObject = new TLObject();
                        tLObject.id = document.id;
                        tLObject.access_hash = document.access_hash;
                        tLObject.file_reference = document.file_reference;
                        tLObject.thumb_size = h6cVar.thumb_size;
                        h6cVarArr[0] = tLObject;
                        zArr[0] = true;
                    }
                    return document.file_reference;
                }
            } else {
                int size = document.thumbs.size();
                for (int i = 0; i < size; i++) {
                    TLRPC.PhotoSize photoSize = document.thumbs.get(i);
                    if (photoSize != null && (h6cVar instanceof k6c)) {
                        bArr = h(photoSize.location, h6cVar, zArr);
                    } else {
                        bArr = null;
                    }
                    if (zArr != null && zArr[0]) {
                        ?? tLObject2 = new TLObject();
                        h6cVarArr[0] = tLObject2;
                        tLObject2.id = document.id;
                        tLObject2.volume_id = h6cVar.volume_id;
                        tLObject2.local_id = h6cVar.local_id;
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
                    byte[] g = g((TLRPC.Document) arrayList.get(i2), null, h6cVar, zArr, h6cVarArr);
                    if (g != null) {
                        return g;
                    }
                }
            }
        }
        return null;
    }

    public static byte[] h(TLRPC.FileLocation fileLocation, h6c h6cVar, boolean[] zArr) {
        if (fileLocation != null && (h6cVar instanceof k6c) && fileLocation.local_id == h6cVar.local_id && fileLocation.volume_id == h6cVar.volume_id) {
            byte[] bArr = fileLocation.file_reference;
            if (bArr == null && zArr != null) {
                zArr[0] = true;
            }
            return bArr;
        }
        return null;
    }

    public static byte[] i(TLRPC.Photo photo, h6c h6cVar, boolean[] zArr, h6c[] h6cVarArr) {
        byte[] bArr;
        if (photo != null) {
            if (h6cVar instanceof n6c) {
                if (photo.id == h6cVar.id) {
                    return photo.file_reference;
                }
            } else if (h6cVar instanceof k6c) {
                int size = photo.sizes.size();
                for (int i = 0; i < size; i++) {
                    TLRPC.PhotoSize photoSize = photo.sizes.get(i);
                    if (photoSize != null) {
                        bArr = h(photoSize.location, h6cVar, zArr);
                    } else {
                        bArr = null;
                    }
                    if (zArr != null && zArr[0]) {
                        ?? tLObject = new TLObject();
                        h6cVarArr[0] = tLObject;
                        tLObject.id = photo.id;
                        tLObject.volume_id = h6cVar.volume_id;
                        tLObject.local_id = h6cVar.local_id;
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

    public static byte[] j(TLRPC.MessageMedia messageMedia, h6c h6cVar, boolean[] zArr, h6c[] h6cVarArr) {
        TLRPC.Photo photo;
        byte[] bArr = null;
        if (messageMedia == null) {
            return null;
        }
        TLRPC.Document document = messageMedia.document;
        if (document != null) {
            bArr = g(document, messageMedia.alt_documents, h6cVar, zArr, h6cVarArr);
        } else {
            j3c j3cVar = messageMedia.game;
            if (j3cVar != null) {
                bArr = g(j3cVar.document, null, h6cVar, zArr, h6cVarArr);
                if (bArr == null) {
                    bArr = i(messageMedia.game.photo, h6cVar, zArr, h6cVarArr);
                }
            } else {
                TLRPC.Photo photo2 = messageMedia.photo;
                if (photo2 != null) {
                    bArr = i(photo2, h6cVar, zArr, h6cVarArr);
                } else {
                    d5d d5dVar = messageMedia.webpage;
                    if (d5dVar != null) {
                        bArr = f(d5dVar, h6cVar, zArr, h6cVarArr);
                    }
                }
            }
        }
        if (bArr == null && (photo = messageMedia.video_cover) != null) {
            return i(photo, h6cVar, zArr, h6cVarArr);
        }
        return bArr;
    }

    public static byte[] k(TLRPC.TL_messageMediaPoll tL_messageMediaPoll, h6c h6cVar, boolean[] zArr, h6c[] h6cVarArr) {
        ArrayList<TLRPC.PollAnswer> arrayList;
        jmc jmcVar;
        TLRPC.MessageMedia messageMedia;
        if (tL_messageMediaPoll == null) {
            return null;
        }
        byte[] j = j(tL_messageMediaPoll.attached_media, h6cVar, zArr, h6cVarArr);
        if (j == null && (jmcVar = tL_messageMediaPoll.results) != null && (messageMedia = jmcVar.solution_media) != null) {
            j = j(messageMedia, h6cVar, zArr, h6cVarArr);
        }
        if (j == null && (arrayList = tL_messageMediaPoll.poll.answers) != null) {
            int size = arrayList.size();
            int i = 0;
            while (i < size) {
                TLRPC.PollAnswer pollAnswer = arrayList.get(i);
                i++;
                j = j(pollAnswer.media, h6cVar, zArr, h6cVarArr);
                if (j != null) {
                    break;
                }
            }
        }
        return j;
    }

    public static byte[] l(qoc qocVar, h6c h6cVar, boolean[] zArr, h6c[] h6cVarArr) {
        if (qocVar == null) {
            return null;
        }
        ArrayList<TLRPC.Photo> arrayList = qocVar.photos;
        int size = arrayList.size();
        int i = 0;
        byte[] bArr = null;
        int i2 = 0;
        while (i2 < size) {
            TLRPC.Photo photo = arrayList.get(i2);
            i2++;
            bArr = i(photo, h6cVar, zArr, h6cVarArr);
            if (bArr != null) {
                return bArr;
            }
        }
        ArrayList<TLRPC.Document> arrayList2 = qocVar.documents;
        int size2 = arrayList2.size();
        while (i < size2) {
            TLRPC.Document document = arrayList2.get(i);
            i++;
            bArr = g(document, null, h6cVar, zArr, h6cVarArr);
            if (bArr != null) {
                break;
            }
        }
        return bArr;
    }

    public static rh4 n(int i) {
        rh4 rh4Var;
        rh4 rh4Var2 = s[i];
        if (rh4Var2 == null) {
            synchronized (rh4.class) {
                rh4Var = s[i];
                if (rh4Var == null) {
                    rh4[] rh4VarArr = s;
                    rh4 rh4Var3 = new rh4(i);
                    rh4VarArr[i] = rh4Var3;
                    rh4Var = rh4Var3;
                }
            }
            return rh4Var;
        }
        return rh4Var2;
    }

    public static String o(Object obj) {
        TLRPC.Message message;
        zhc zhcVar;
        ukc ukcVar;
        if (obj instanceof ifb) {
            ifb ifbVar = (ifb) obj;
            if (ifbVar.a == null) {
                ug4.b("failed request reference can't find list in botpreview");
                return null;
            }
            TLRPC.MessageMedia messageMedia = ifbVar.media;
            if (messageMedia.document != null) {
                return "botstory_doc_" + ifbVar.media.document.id;
            } else if (messageMedia.photo != null) {
                return "botstory_photo_" + ifbVar.media.photo.id;
            } else {
                return "botstory_" + ifbVar.id;
            }
        }
        long j = 0;
        if (obj instanceof TL_stories.StoryItem) {
            TL_stories.StoryItem storyItem = (TL_stories.StoryItem) obj;
            if (storyItem.dialogId == 0) {
                ug4.b("failed request reference can't find dialogId");
                return null;
            }
            return "story_" + storyItem.dialogId + "_" + storyItem.id;
        } else if (obj instanceof TLRPC.TL_help_premiumPromo) {
            return "premium_promo";
        } else {
            if (obj instanceof lsb) {
                return "available_reaction_" + ((lsb) obj).reaction;
            } else if (obj instanceof wsb) {
                return "bot_info_" + ((wsb) obj).user_id;
            } else if (obj instanceof asb) {
                return zt6.n(((wrb) obj).bot_id, "attach_menu_bot_");
            } else {
                if (obj instanceof dc7) {
                    dc7 dc7Var = (dc7) obj;
                    long w0 = dc7.w0(dc7Var.k);
                    if (dc7Var.D == 29 && (message = dc7Var.k) != null && (zhcVar = message.fwd_from) != null && (ukcVar = zhcVar.from_id) != null) {
                        w0 = gj3.n(ukcVar);
                    }
                    return "message" + dc7Var.Q1() + "_" + w0 + "_" + dc7Var.r1 + "_" + dc7.N1(dc7Var.k);
                } else if (obj instanceof TLRPC.Message) {
                    TLRPC.Message message2 = (TLRPC.Message) obj;
                    ukc ukcVar2 = message2.peer_id;
                    if (ukcVar2 != null) {
                        j = ukcVar2.channel_id;
                    }
                    return "message" + message2.id + "_" + j + "_" + message2.from_scheduled;
                } else if (obj instanceof d5d) {
                    return "webpage" + ((d5d) obj).id;
                } else if (obj instanceof k2d) {
                    return "user" + ((k2d) obj).id;
                } else if (obj instanceof bxb) {
                    return "chat" + ((bxb) obj).id;
                } else if (obj instanceof String) {
                    return "str".concat((String) obj);
                } else {
                    if (obj instanceof TLRPC.TL_messages_stickerSet) {
                        return "set" + ((TLRPC.TL_messages_stickerSet) obj).set.id;
                    } else if (obj instanceof juc) {
                        return "set" + ((juc) obj).set.id;
                    } else if (obj instanceof oac) {
                        return "set" + ((oac) obj).id;
                    } else if (obj instanceof q4d) {
                        return "wallpaper" + ((q4d) obj).id;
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
        if ((obj2 instanceof v5e) || (((z = obj2 instanceof TLRPC.TL_messages_sendMedia)) && (((TLRPC.TL_messages_sendMedia) obj2).media instanceof TLRPC.TL_inputMediaPaidMedia) && (obj instanceof ArrayList))) {
            return null;
        }
        if (z && (((TLRPC.TL_messages_sendMedia) obj2).media instanceof TLRPC.TL_inputMediaPoll) && (obj instanceof ArrayList)) {
            return null;
        }
        boolean z2 = obj2 instanceof wwd;
        if (z2 && (((wwd) obj2).media instanceof TLRPC.TL_inputMediaPaidMedia) && (obj instanceof ArrayList)) {
            return null;
        }
        if (z2 && (((wwd) obj2).media instanceof TLRPC.TL_inputMediaPoll) && (obj instanceof ArrayList)) {
            return null;
        }
        if (obj2 instanceof ifb) {
            ifb ifbVar = (ifb) obj2;
            TLRPC.MessageMedia messageMedia = ifbVar.media;
            if (messageMedia.document != null) {
                ?? tLObject = new TLObject();
                tLObject.id = ifbVar.media.document.id;
                return new Pair(tLObject, "botstory_doc_" + ifbVar.media.document.id);
            } else if (messageMedia.photo != null) {
                ?? tLObject2 = new TLObject();
                tLObject2.id = ifbVar.media.photo.id;
                return new Pair(tLObject2, "botstory_photo_" + ifbVar.media.photo.id);
            } else {
                TLObject tLObject3 = new TLObject();
                return new Pair(tLObject3, "botstory_" + ifbVar.id);
            }
        } else if (obj2 instanceof TL_stories.TL_storyItem) {
            TL_stories.TL_storyItem tL_storyItem = (TL_stories.TL_storyItem) obj2;
            ?? tLObject4 = new TLObject();
            tLObject4.id = tL_storyItem.media.document.id;
            return new Pair(tLObject4, "story_" + tL_storyItem.id);
        } else {
            if (obj2 instanceof kac) {
                TLRPC.InputMedia inputMedia = ((kac) obj2).media;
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
                TLRPC.InputMedia inputMedia4 = ((wwd) obj2).media;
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
            } else if (obj2 instanceof xzd) {
                TLRPC.InputMedia inputMedia6 = ((xzd) obj2).media;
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
            } else if (obj2 instanceof v8c) {
                v8c v8cVar = (v8c) obj2;
                ?? tLObject19 = new TLObject();
                tLObject19.id = v8cVar.id;
                return new Pair(tLObject19, "photo_" + v8cVar.id);
            } else if (obj2 instanceof y5c) {
                y5c y5cVar = (y5c) obj2;
                ?? tLObject20 = new TLObject();
                tLObject20.id = y5cVar.id;
                return new Pair(tLObject20, "file_" + y5cVar.id);
            } else if (obj2 instanceof jyd) {
                TLRPC.InputMedia inputMedia7 = ((jyd) obj2).answer.input_media;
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
            } else if (obj2 instanceof i5e) {
                i5e i5eVar = (i5e) obj2;
                ?? tLObject23 = new TLObject();
                tLObject23.id = i5eVar.id.id;
                return new Pair(tLObject23, "file_" + i5eVar.id.id);
            } else if (obj2 instanceof j5e) {
                j5e j5eVar = (j5e) obj2;
                ?? tLObject24 = new TLObject();
                tLObject24.id = j5eVar.id.id;
                return new Pair(tLObject24, "file_" + j5eVar.id.id);
            } else if (obj2 instanceof nce) {
                nce nceVar = (nce) obj2;
                ?? tLObject25 = new TLObject();
                tLObject25.id = nceVar.sticker.document.id;
                return new Pair(tLObject25, "file_" + nceVar.sticker.document.id);
            } else if (obj2 instanceof a0e) {
                a0e a0eVar = (a0e) obj2;
                ?? tLObject26 = new TLObject();
                tLObject26.id = a0eVar.id.id;
                return new Pair(tLObject26, "file_" + a0eVar.id.id);
            } else if (obj2 instanceof h0e) {
                abc abcVar = ((h0e) obj2).media;
                if (abcVar instanceof bbc) {
                    bbc bbcVar = (bbc) abcVar;
                    ?? tLObject27 = new TLObject();
                    tLObject27.id = bbcVar.id.id;
                    return new Pair(tLObject27, "file_" + bbcVar.id.id);
                } else if (abcVar instanceof cbc) {
                    cbc cbcVar = (cbc) abcVar;
                    ?? tLObject28 = new TLObject();
                    tLObject28.id = cbcVar.id.id;
                    return new Pair(tLObject28, "photo_" + cbcVar.id.id);
                }
            } else if (obj2 instanceof k6c) {
                k6c k6cVar = (k6c) obj2;
                return new Pair(k6cVar, "loc_" + k6cVar.local_id + "_" + k6cVar.volume_id);
            } else if (obj2 instanceof i6c) {
                i6c i6cVar = (i6c) obj2;
                return new Pair(i6cVar, "file_" + i6cVar.id);
            } else if (obj2 instanceof n6c) {
                n6c n6cVar = (n6c) obj2;
                return new Pair(n6cVar, "photo_" + n6cVar.id);
            } else if (obj2 instanceof m6c) {
                m6c m6cVar = (m6c) obj2;
                return new Pair(m6cVar, "avatar_" + m6cVar.id);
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

    public static boolean w(byte[] r6, defpackage.h6c r7, defpackage.h6c r8, java.lang.Object... r9) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.rh4.w(byte[], h6c, h6c, java.lang.Object[]):boolean");
    }

    public final void a(ArrayList arrayList, TLObject tLObject, TLRPC.TL_error tL_error) {
        boolean z;
        int size = arrayList.size();
        for (int i = 0; i < size; i++) {
            qh4 qh4Var = (qh4) arrayList.get(i);
            String str = qh4Var.a;
            String str2 = qh4Var.b;
            if (i == size - 1) {
                z = true;
            } else {
                z = false;
            }
            s(str, str2, tLObject, tL_error, z, false);
        }
        arrayList.clear();
    }

    public final oh4 b(String str) {
        HashMap hashMap = this.c;
        oh4 oh4Var = (oh4) hashMap.get(str);
        if (oh4Var != null && Math.abs(System.currentTimeMillis() - oh4Var.b) >= 60000) {
            hashMap.remove(str);
            return null;
        }
        return oh4Var;
    }

    public final byte[] d(bxb bxbVar, h6c h6cVar, boolean[] zArr, h6c[] h6cVarArr) {
        TLRPC.ChatPhoto chatPhoto;
        if (bxbVar != null && (chatPhoto = bxbVar.photo) != null) {
            if ((h6cVar instanceof k6c) || (h6cVar instanceof m6c)) {
                if (h6cVar instanceof m6c) {
                    zArr[0] = true;
                    if (q(null, bxbVar, false, h6cVar, h6cVarArr, zArr)) {
                        return new byte[0];
                    }
                    return null;
                }
                byte[] h = h(chatPhoto.photo_small, h6cVar, zArr);
                if (q(null, bxbVar, false, h6cVar, h6cVarArr, zArr)) {
                    return new byte[0];
                }
                if (h == null) {
                    byte[] h2 = h(bxbVar.photo.photo_big, h6cVar, zArr);
                    if (q(null, bxbVar, true, h6cVar, h6cVarArr, zArr)) {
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

    public final byte[] e(k2d k2dVar, h6c h6cVar, boolean[] zArr, h6c[] h6cVarArr) {
        TLRPC.UserProfilePhoto userProfilePhoto = k2dVar.photo;
        if (userProfilePhoto != null && (h6cVar instanceof k6c)) {
            byte[] h = h(userProfilePhoto.photo_small, h6cVar, zArr);
            if (q(k2dVar, null, false, h6cVar, h6cVarArr, zArr)) {
                return new byte[0];
            }
            if (h == null) {
                byte[] h2 = h(k2dVar.photo.photo_big, h6cVar, zArr);
                if (q(k2dVar, null, true, h6cVar, h6cVarArr, zArr)) {
                    return new byte[0];
                }
                return h2;
            }
            return h;
        }
        return null;
    }

    public final android.util.Pair m(defpackage.h6c r18, java.lang.String r19, org.telegram.tgnet.TLObject r20, java.lang.Object... r21) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.rh4.m(h6c, java.lang.String, org.telegram.tgnet.TLObject, java.lang.Object[]):android.util.Pair");
    }

    public final boolean q(k2d k2dVar, bxb bxbVar, boolean z, h6c h6cVar, h6c[] h6cVarArr, boolean[] zArr) {
        g8c g8cVar;
        g8c g8cVar2;
        if (zArr == null || !zArr[0]) {
            return false;
        }
        ?? tLObject = new TLObject();
        long j = h6cVar.volume_id;
        tLObject.id = j;
        tLObject.volume_id = j;
        tLObject.local_id = h6cVar.local_id;
        tLObject.big = z;
        if (k2dVar != null) {
            if (k2dVar.access_hash == 0 && k2dVar.fromMessageId != 0 && k2dVar.fromMessageDialogId != 0) {
                ?? tLObject2 = new TLObject();
                tLObject2.user_id = k2dVar.id;
                tLObject2.peer = getMessagesController().n1(k2dVar.fromMessageDialogId);
                tLObject2.msg_id = k2dVar.fromMessageId;
                tLObject.photo_id = k2dVar.photo.photo_id;
                g8cVar2 = tLObject2;
            } else {
                ?? tLObject3 = new TLObject();
                tLObject3.user_id = k2dVar.id;
                tLObject3.access_hash = k2dVar.access_hash;
                tLObject.photo_id = k2dVar.photo.photo_id;
                g8cVar2 = tLObject3;
            }
        } else {
            if (qe2.T(bxbVar)) {
                if (bxbVar.access_hash == 0 && bxbVar.fromMessageDialogId != 0 && bxbVar.fromMessageId != 0) {
                    ?? tLObject4 = new TLObject();
                    tLObject4.channel_id = bxbVar.id;
                    tLObject4.peer = getMessagesController().n1(bxbVar.fromMessageDialogId);
                    tLObject4.msg_id = bxbVar.fromMessageId;
                    g8cVar = tLObject4;
                } else {
                    ?? tLObject5 = new TLObject();
                    tLObject5.channel_id = bxbVar.id;
                    tLObject5.access_hash = bxbVar.access_hash;
                    g8cVar = tLObject5;
                }
            } else {
                ?? tLObject6 = new TLObject();
                tLObject6.chat_id = bxbVar.id;
                g8cVar = tLObject6;
            }
            tLObject.photo_id = bxbVar.photo.photo_id;
            g8cVar2 = g8cVar;
        }
        tLObject.peer = g8cVar2;
        h6cVarArr[0] = tLObject;
        return true;
    }

    public final boolean s(java.lang.String r32, java.lang.String r33, org.telegram.tgnet.TLObject r34, org.telegram.tgnet.TLRPC.TL_error r35, boolean r36, boolean r37) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.rh4.s(java.lang.String, java.lang.String, org.telegram.tgnet.TLObject, org.telegram.tgnet.TLRPC$TL_error, boolean, boolean):boolean");
    }

    public final boolean t(final defpackage.ph4 r12, byte[] r13, defpackage.h6c r14, boolean r15) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.rh4.t(ph4, byte[], h6c, boolean):boolean");
    }

    public final void u(java.lang.Object[] r24, java.lang.Object r25) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.rh4.u(java.lang.Object[], java.lang.Object):void");
    }

    public final void v(final java.lang.Object[] r8) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.rh4.v(java.lang.Object[]):void");
    }
}
