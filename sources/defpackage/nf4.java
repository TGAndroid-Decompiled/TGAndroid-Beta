package defpackage;

import android.os.SystemClock;
import android.util.Pair;
import java.util.ArrayList;
import java.util.HashMap;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public final class nf4 extends jh0 {
    public static volatile nf4[] s = new nf4[4];
    public final HashMap a;
    public final HashMap b;
    public final HashMap c;
    public final HashMap d;
    public long e;
    public final ArrayList f;
    public final ArrayList h;
    public final ArrayList n;
    public final ArrayList r;

    public nf4(int i) {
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

    public static byte[] f(tcd tcdVar, l1c l1cVar, boolean[] zArr, l1c[] l1cVarArr) {
        byte[] g = g(tcdVar.document, null, l1cVar, zArr, l1cVarArr);
        if (g != null) {
            return g;
        }
        byte[] i = i(tcdVar.photo, l1cVar, zArr, l1cVarArr);
        if (i != null) {
            return i;
        }
        if (!tcdVar.attributes.isEmpty()) {
            int size = tcdVar.attributes.size();
            for (int i2 = 0; i2 < size; i2++) {
                ucd ucdVar = tcdVar.attributes.get(i2);
                if (ucdVar instanceof bdd) {
                    bdd bddVar = (bdd) ucdVar;
                    int size2 = bddVar.documents.size();
                    for (int i3 = 0; i3 < size2; i3++) {
                        byte[] g2 = g(bddVar.documents.get(i3), null, l1cVar, zArr, l1cVarArr);
                        if (g2 != null) {
                            return g2;
                        }
                    }
                    continue;
                }
            }
        }
        vjc vjcVar = tcdVar.cached_page;
        if (vjcVar != null) {
            int size3 = vjcVar.documents.size();
            int i4 = 0;
            while (true) {
                vjc vjcVar2 = tcdVar.cached_page;
                if (i4 < size3) {
                    byte[] g3 = g(vjcVar2.documents.get(i4), null, l1cVar, zArr, l1cVarArr);
                    if (g3 != null) {
                        return g3;
                    }
                    i4++;
                } else {
                    int size4 = vjcVar2.photos.size();
                    for (int i5 = 0; i5 < size4; i5++) {
                        byte[] i6 = i(tcdVar.cached_page.photos.get(i5), l1cVar, zArr, l1cVarArr);
                        if (i6 != null) {
                            return i6;
                        }
                    }
                }
            }
        }
        return null;
    }

    public static byte[] g(TLRPC.Document document, ArrayList arrayList, l1c l1cVar, boolean[] zArr, l1c[] l1cVarArr) {
        byte[] bArr;
        if (document != null && l1cVar != null) {
            if (l1cVar instanceof m1c) {
                if (document.id == l1cVar.id) {
                    if (zArr != null && l1cVarArr != 0 && document.access_hash != l1cVar.access_hash) {
                        ?? tLObject = new TLObject();
                        tLObject.id = document.id;
                        tLObject.access_hash = document.access_hash;
                        tLObject.file_reference = document.file_reference;
                        tLObject.thumb_size = l1cVar.thumb_size;
                        l1cVarArr[0] = tLObject;
                        zArr[0] = true;
                    }
                    return document.file_reference;
                }
            } else {
                int size = document.thumbs.size();
                for (int i = 0; i < size; i++) {
                    TLRPC.PhotoSize photoSize = document.thumbs.get(i);
                    if (photoSize != null && (l1cVar instanceof o1c)) {
                        bArr = h(photoSize.location, l1cVar, zArr);
                    } else {
                        bArr = null;
                    }
                    if (zArr != null && zArr[0]) {
                        ?? tLObject2 = new TLObject();
                        l1cVarArr[0] = tLObject2;
                        tLObject2.id = document.id;
                        tLObject2.volume_id = l1cVar.volume_id;
                        tLObject2.local_id = l1cVar.local_id;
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
                    byte[] g = g((TLRPC.Document) arrayList.get(i2), null, l1cVar, zArr, l1cVarArr);
                    if (g != null) {
                        return g;
                    }
                }
            }
        }
        return null;
    }

    public static byte[] h(TLRPC.FileLocation fileLocation, l1c l1cVar, boolean[] zArr) {
        if (fileLocation != null && (l1cVar instanceof o1c) && fileLocation.local_id == l1cVar.local_id && fileLocation.volume_id == l1cVar.volume_id) {
            byte[] bArr = fileLocation.file_reference;
            if (bArr == null && zArr != null) {
                zArr[0] = true;
            }
            return bArr;
        }
        return null;
    }

    public static byte[] i(TLRPC.Photo photo, l1c l1cVar, boolean[] zArr, l1c[] l1cVarArr) {
        byte[] bArr;
        if (photo != null) {
            if (l1cVar instanceof r1c) {
                if (photo.id == l1cVar.id) {
                    return photo.file_reference;
                }
            } else if (l1cVar instanceof o1c) {
                int size = photo.sizes.size();
                for (int i = 0; i < size; i++) {
                    TLRPC.PhotoSize photoSize = photo.sizes.get(i);
                    if (photoSize != null) {
                        bArr = h(photoSize.location, l1cVar, zArr);
                    } else {
                        bArr = null;
                    }
                    if (zArr != null && zArr[0]) {
                        ?? tLObject = new TLObject();
                        l1cVarArr[0] = tLObject;
                        tLObject.id = photo.id;
                        tLObject.volume_id = l1cVar.volume_id;
                        tLObject.local_id = l1cVar.local_id;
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

    public static byte[] j(mfc mfcVar, l1c l1cVar, boolean[] zArr, l1c[] l1cVarArr) {
        TLRPC.Photo photo;
        byte[] bArr = null;
        if (mfcVar == null) {
            return null;
        }
        TLRPC.Document document = mfcVar.document;
        if (document != null) {
            bArr = g(document, mfcVar.alt_documents, l1cVar, zArr, l1cVarArr);
        } else {
            kyb kybVar = mfcVar.game;
            if (kybVar != null) {
                bArr = g(kybVar.document, null, l1cVar, zArr, l1cVarArr);
                if (bArr == null) {
                    bArr = i(mfcVar.game.photo, l1cVar, zArr, l1cVarArr);
                }
            } else {
                TLRPC.Photo photo2 = mfcVar.photo;
                if (photo2 != null) {
                    bArr = i(photo2, l1cVar, zArr, l1cVarArr);
                } else {
                    tcd tcdVar = mfcVar.webpage;
                    if (tcdVar != null) {
                        bArr = f(tcdVar, l1cVar, zArr, l1cVarArr);
                    }
                }
            }
        }
        if (bArr == null && (photo = mfcVar.video_cover) != null) {
            return i(photo, l1cVar, zArr, l1cVarArr);
        }
        return bArr;
    }

    public static byte[] k(hgc hgcVar, l1c l1cVar, boolean[] zArr, l1c[] l1cVarArr) {
        ArrayList<toc> arrayList;
        apc apcVar;
        mfc mfcVar;
        if (hgcVar == null) {
            return null;
        }
        byte[] j = j(hgcVar.attached_media, l1cVar, zArr, l1cVarArr);
        if (j == null && (apcVar = hgcVar.results) != null && (mfcVar = apcVar.solution_media) != null) {
            j = j(mfcVar, l1cVar, zArr, l1cVarArr);
        }
        if (j == null && (arrayList = hgcVar.poll.answers) != null) {
            int size = arrayList.size();
            int i = 0;
            while (i < size) {
                toc tocVar = arrayList.get(i);
                i++;
                j = j(tocVar.media, l1cVar, zArr, l1cVarArr);
                if (j != null) {
                    break;
                }
            }
        }
        return j;
    }

    public static byte[] l(trc trcVar, l1c l1cVar, boolean[] zArr, l1c[] l1cVarArr) {
        if (trcVar == null) {
            return null;
        }
        ArrayList<TLRPC.Photo> arrayList = trcVar.photos;
        int size = arrayList.size();
        int i = 0;
        byte[] bArr = null;
        int i2 = 0;
        while (i2 < size) {
            TLRPC.Photo photo = arrayList.get(i2);
            i2++;
            bArr = i(photo, l1cVar, zArr, l1cVarArr);
            if (bArr != null) {
                return bArr;
            }
        }
        ArrayList<TLRPC.Document> arrayList2 = trcVar.documents;
        int size2 = arrayList2.size();
        while (i < size2) {
            TLRPC.Document document = arrayList2.get(i);
            i++;
            bArr = g(document, null, l1cVar, zArr, l1cVarArr);
            if (bArr != null) {
                break;
            }
        }
        return bArr;
    }

    public static nf4 n(int i) {
        nf4 nf4Var;
        nf4 nf4Var2 = s[i];
        if (nf4Var2 == null) {
            synchronized (nf4.class) {
                nf4Var = s[i];
                if (nf4Var == null) {
                    nf4[] nf4VarArr = s;
                    nf4 nf4Var3 = new nf4(i);
                    nf4VarArr[i] = nf4Var3;
                    nf4Var = nf4Var3;
                }
            }
            return nf4Var;
        }
        return nf4Var2;
    }

    public static String o(Object obj) {
        fac facVar;
        jfc jfcVar;
        bnc bncVar;
        if (obj instanceof e8b) {
            e8b e8bVar = (e8b) obj;
            if (e8bVar.a == null) {
                qe4.b("failed request reference can't find list in botpreview");
                return null;
            }
            mfc mfcVar = e8bVar.media;
            if (mfcVar.document != null) {
                return "botstory_doc_" + e8bVar.media.document.id;
            } else if (mfcVar.photo != null) {
                return "botstory_photo_" + e8bVar.media.photo.id;
            } else {
                return "botstory_" + e8bVar.id;
            }
        }
        long j = 0;
        if (obj instanceof e0d) {
            e0d e0dVar = (e0d) obj;
            if (e0dVar.dialogId == 0) {
                qe4.b("failed request reference can't find dialogId");
                return null;
            }
            return "story_" + e0dVar.dialogId + "_" + e0dVar.id;
        } else if (obj instanceof gkd) {
            return "premium_promo";
        } else {
            if (obj instanceof blb) {
                return "available_reaction_" + ((blb) obj).reaction;
            } else if (obj instanceof qlb) {
                return "bot_info_" + ((qlb) obj).user_id;
            } else if (obj instanceof qkb) {
                return zo6.n(((mkb) obj).bot_id, "attach_menu_bot_");
            } else {
                if (obj instanceof z77) {
                    z77 z77Var = (z77) obj;
                    long w0 = z77.w0(z77Var.k);
                    if (z77Var.D == 29 && (facVar = z77Var.k) != null && (jfcVar = facVar.fwd_from) != null && (bncVar = jfcVar.from_id) != null) {
                        w0 = nth.n(bncVar);
                    }
                    return "message" + z77Var.Q1() + "_" + w0 + "_" + z77Var.r1 + "_" + z77.N1(z77Var.k);
                } else if (obj instanceof fac) {
                    fac facVar2 = (fac) obj;
                    bnc bncVar2 = facVar2.peer_id;
                    if (bncVar2 != null) {
                        j = bncVar2.channel_id;
                    }
                    return "message" + facVar2.id + "_" + j + "_" + facVar2.from_scheduled;
                } else if (obj instanceof tcd) {
                    return "webpage" + ((tcd) obj).id;
                } else if (obj instanceof s8d) {
                    return "user" + ((s8d) obj).id;
                } else if (obj instanceof iqb) {
                    return "chat" + ((iqb) obj).id;
                } else if (obj instanceof String) {
                    return "str".concat((String) obj);
                } else {
                    if (obj instanceof dpd) {
                        return "set" + ((dpd) obj).set.id;
                    } else if (obj instanceof szc) {
                        return "set" + ((szc) obj).set.id;
                    } else if (obj instanceof q6c) {
                        return "set" + ((q6c) obj).id;
                    } else if (obj instanceof mbd) {
                        return "wallpaper" + ((mbd) obj).id;
                    } else if (obj instanceof c1d) {
                        return "theme" + ((c1d) obj).id;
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
        if ((obj2 instanceof wee) || (((z = obj2 instanceof TLRPC.TL_messages_sendMedia)) && (((TLRPC.TL_messages_sendMedia) obj2).media instanceof d3c) && (obj instanceof ArrayList))) {
            return null;
        }
        if (z && (((TLRPC.TL_messages_sendMedia) obj2).media instanceof i3c) && (obj instanceof ArrayList)) {
            return null;
        }
        boolean z2 = obj2 instanceof y5e;
        if (z2 && (((y5e) obj2).media instanceof d3c) && (obj instanceof ArrayList)) {
            return null;
        }
        if (z2 && (((y5e) obj2).media instanceof i3c) && (obj instanceof ArrayList)) {
            return null;
        }
        if (obj2 instanceof e8b) {
            e8b e8bVar = (e8b) obj2;
            mfc mfcVar = e8bVar.media;
            if (mfcVar.document != null) {
                ?? tLObject = new TLObject();
                tLObject.id = e8bVar.media.document.id;
                return new Pair(tLObject, "botstory_doc_" + e8bVar.media.document.id);
            } else if (mfcVar.photo != null) {
                ?? tLObject2 = new TLObject();
                tLObject2.id = e8bVar.media.photo.id;
                return new Pair(tLObject2, "botstory_photo_" + e8bVar.media.photo.id);
            } else {
                TLObject tLObject3 = new TLObject();
                return new Pair(tLObject3, "botstory_" + e8bVar.id);
            }
        } else if (obj2 instanceof f0d) {
            f0d f0dVar = (f0d) obj2;
            ?? tLObject4 = new TLObject();
            tLObject4.id = f0dVar.media.document.id;
            return new Pair(tLObject4, "story_" + f0dVar.id);
        } else {
            if (obj2 instanceof m6c) {
                v2c v2cVar = ((m6c) obj2).media;
                if (v2cVar instanceof y2c) {
                    y2c y2cVar = (y2c) v2cVar;
                    ?? tLObject5 = new TLObject();
                    tLObject5.id = y2cVar.id.id;
                    return new Pair(tLObject5, "file_" + y2cVar.id.id);
                } else if (v2cVar instanceof f3c) {
                    f3c f3cVar = (f3c) v2cVar;
                    ?? tLObject6 = new TLObject();
                    tLObject6.id = f3cVar.id.id;
                    return new Pair(tLObject6, "photo_" + f3cVar.id.id);
                }
            } else if (obj2 instanceof y2c) {
                y2c y2cVar2 = (y2c) obj2;
                ?? tLObject7 = new TLObject();
                tLObject7.id = y2cVar2.id.id;
                return new Pair(tLObject7, "file_" + y2cVar2.id.id);
            } else if (obj2 instanceof f3c) {
                f3c f3cVar2 = (f3c) obj2;
                ?? tLObject8 = new TLObject();
                tLObject8.id = f3cVar2.id.id;
                return new Pair(tLObject8, "photo_" + f3cVar2.id.id);
            } else if (z) {
                v2c v2cVar2 = ((TLRPC.TL_messages_sendMedia) obj2).media;
                if (v2cVar2 instanceof y2c) {
                    y2c y2cVar3 = (y2c) v2cVar2;
                    ?? tLObject9 = new TLObject();
                    tLObject9.id = y2cVar3.id.id;
                    return new Pair(tLObject9, "file_" + y2cVar3.id.id);
                } else if (v2cVar2 instanceof f3c) {
                    f3c f3cVar3 = (f3c) v2cVar2;
                    ?? tLObject10 = new TLObject();
                    tLObject10.id = f3cVar3.id.id;
                    return new Pair(tLObject10, "photo_" + f3cVar3.id.id);
                } else if (v2cVar2 instanceof d3c) {
                    d3c d3cVar = (d3c) v2cVar2;
                    if (!(obj instanceof ArrayList) && d3cVar.extended_media.size() == 1) {
                        v2c v2cVar3 = d3cVar.extended_media.get(0);
                        if (v2cVar3 instanceof y2c) {
                            y2c y2cVar4 = (y2c) v2cVar3;
                            ?? tLObject11 = new TLObject();
                            tLObject11.id = y2cVar4.id.id;
                            return new Pair(tLObject11, "file_" + y2cVar4.id.id);
                        } else if (v2cVar3 instanceof f3c) {
                            f3c f3cVar4 = (f3c) v2cVar3;
                            ?? tLObject12 = new TLObject();
                            tLObject12.id = f3cVar4.id.id;
                            return new Pair(tLObject12, "photo_" + f3cVar4.id.id);
                        }
                    }
                }
            } else if (z2) {
                v2c v2cVar4 = ((y5e) obj2).media;
                if (v2cVar4 instanceof y2c) {
                    y2c y2cVar5 = (y2c) v2cVar4;
                    ?? tLObject13 = new TLObject();
                    tLObject13.id = y2cVar5.id.id;
                    return new Pair(tLObject13, "file_" + y2cVar5.id.id);
                } else if (v2cVar4 instanceof f3c) {
                    f3c f3cVar5 = (f3c) v2cVar4;
                    ?? tLObject14 = new TLObject();
                    tLObject14.id = f3cVar5.id.id;
                    return new Pair(tLObject14, "photo_" + f3cVar5.id.id);
                } else if (v2cVar4 instanceof d3c) {
                    d3c d3cVar2 = (d3c) v2cVar4;
                    if (!(obj instanceof ArrayList) && d3cVar2.extended_media.size() == 1) {
                        v2c v2cVar5 = d3cVar2.extended_media.get(0);
                        if (v2cVar5 instanceof y2c) {
                            y2c y2cVar6 = (y2c) v2cVar5;
                            ?? tLObject15 = new TLObject();
                            tLObject15.id = y2cVar6.id.id;
                            return new Pair(tLObject15, "file_" + y2cVar6.id.id);
                        } else if (v2cVar5 instanceof f3c) {
                            f3c f3cVar6 = (f3c) v2cVar5;
                            ?? tLObject16 = new TLObject();
                            tLObject16.id = f3cVar6.id.id;
                            return new Pair(tLObject16, "photo_" + f3cVar6.id.id);
                        }
                    }
                }
            } else if (obj2 instanceof y8e) {
                v2c v2cVar6 = ((y8e) obj2).media;
                if (v2cVar6 instanceof y2c) {
                    y2c y2cVar7 = (y2c) v2cVar6;
                    ?? tLObject17 = new TLObject();
                    tLObject17.id = y2cVar7.id.id;
                    return new Pair(tLObject17, "file_" + y2cVar7.id.id);
                } else if (v2cVar6 instanceof f3c) {
                    f3c f3cVar7 = (f3c) v2cVar6;
                    ?? tLObject18 = new TLObject();
                    tLObject18.id = f3cVar7.id.id;
                    return new Pair(tLObject18, "photo_" + f3cVar7.id.id);
                }
            } else if (obj2 instanceof w4c) {
                w4c w4cVar = (w4c) obj2;
                ?? tLObject19 = new TLObject();
                tLObject19.id = w4cVar.id;
                return new Pair(tLObject19, "photo_" + w4cVar.id);
            } else if (obj2 instanceof c1c) {
                c1c c1cVar = (c1c) obj2;
                ?? tLObject20 = new TLObject();
                tLObject20.id = c1cVar.id;
                return new Pair(tLObject20, "file_" + c1cVar.id);
            } else if (obj2 instanceof k7e) {
                v2c v2cVar7 = ((k7e) obj2).answer.input_media;
                if (v2cVar7 instanceof y2c) {
                    y2c y2cVar8 = (y2c) v2cVar7;
                    ?? tLObject21 = new TLObject();
                    tLObject21.id = y2cVar8.id.id;
                    return new Pair(tLObject21, "file_" + y2cVar8.id.id);
                } else if (v2cVar7 instanceof f3c) {
                    f3c f3cVar8 = (f3c) v2cVar7;
                    ?? tLObject22 = new TLObject();
                    tLObject22.id = f3cVar8.id.id;
                    return new Pair(tLObject22, "photo_" + f3cVar8.id.id);
                }
            } else if (obj2 instanceof jee) {
                jee jeeVar = (jee) obj2;
                ?? tLObject23 = new TLObject();
                tLObject23.id = jeeVar.id.id;
                return new Pair(tLObject23, "file_" + jeeVar.id.id);
            } else if (obj2 instanceof kee) {
                kee keeVar = (kee) obj2;
                ?? tLObject24 = new TLObject();
                tLObject24.id = keeVar.id.id;
                return new Pair(tLObject24, "file_" + keeVar.id.id);
            } else if (obj2 instanceof ole) {
                ole oleVar = (ole) obj2;
                ?? tLObject25 = new TLObject();
                tLObject25.id = oleVar.sticker.document.id;
                return new Pair(tLObject25, "file_" + oleVar.sticker.document.id);
            } else if (obj2 instanceof b9e) {
                b9e b9eVar = (b9e) obj2;
                ?? tLObject26 = new TLObject();
                tLObject26.id = b9eVar.id.id;
                return new Pair(tLObject26, "file_" + b9eVar.id.id);
            } else if (obj2 instanceof j9e) {
                e7c e7cVar = ((j9e) obj2).media;
                if (e7cVar instanceof f7c) {
                    f7c f7cVar = (f7c) e7cVar;
                    ?? tLObject27 = new TLObject();
                    tLObject27.id = f7cVar.id.id;
                    return new Pair(tLObject27, "file_" + f7cVar.id.id);
                } else if (e7cVar instanceof g7c) {
                    g7c g7cVar = (g7c) e7cVar;
                    ?? tLObject28 = new TLObject();
                    tLObject28.id = g7cVar.id.id;
                    return new Pair(tLObject28, "photo_" + g7cVar.id.id);
                }
            } else if (obj2 instanceof o1c) {
                o1c o1cVar = (o1c) obj2;
                return new Pair(o1cVar, "loc_" + o1cVar.local_id + "_" + o1cVar.volume_id);
            } else if (obj2 instanceof m1c) {
                m1c m1cVar = (m1c) obj2;
                return new Pair(m1cVar, "file_" + m1cVar.id);
            } else if (obj2 instanceof r1c) {
                r1c r1cVar = (r1c) obj2;
                return new Pair(r1cVar, "photo_" + r1cVar.id);
            } else if (obj2 instanceof q1c) {
                q1c q1cVar = (q1c) obj2;
                return new Pair(q1cVar, "avatar_" + q1cVar.id);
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

    public static boolean w(byte[] r6, defpackage.l1c r7, defpackage.l1c r8, java.lang.Object... r9) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.nf4.w(byte[], l1c, l1c, java.lang.Object[]):boolean");
    }

    public final void a(ArrayList arrayList, TLObject tLObject, jxb jxbVar) {
        boolean z;
        int size = arrayList.size();
        for (int i = 0; i < size; i++) {
            mf4 mf4Var = (mf4) arrayList.get(i);
            String str = mf4Var.a;
            String str2 = mf4Var.b;
            if (i == size - 1) {
                z = true;
            } else {
                z = false;
            }
            s(str, str2, tLObject, jxbVar, z, false);
        }
        arrayList.clear();
    }

    public final kf4 b(String str) {
        HashMap hashMap = this.c;
        kf4 kf4Var = (kf4) hashMap.get(str);
        if (kf4Var != null && Math.abs(System.currentTimeMillis() - kf4Var.b) >= 60000) {
            hashMap.remove(str);
            return null;
        }
        return kf4Var;
    }

    public final byte[] d(iqb iqbVar, l1c l1cVar, boolean[] zArr, l1c[] l1cVarArr) {
        wsb wsbVar;
        if (iqbVar != null && (wsbVar = iqbVar.photo) != null) {
            if ((l1cVar instanceof o1c) || (l1cVar instanceof q1c)) {
                if (l1cVar instanceof q1c) {
                    zArr[0] = true;
                    if (q(null, iqbVar, false, l1cVar, l1cVarArr, zArr)) {
                        return new byte[0];
                    }
                    return null;
                }
                byte[] h = h(wsbVar.photo_small, l1cVar, zArr);
                if (q(null, iqbVar, false, l1cVar, l1cVarArr, zArr)) {
                    return new byte[0];
                }
                if (h == null) {
                    byte[] h2 = h(iqbVar.photo.photo_big, l1cVar, zArr);
                    if (q(null, iqbVar, true, l1cVar, l1cVarArr, zArr)) {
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

    public final byte[] e(s8d s8dVar, l1c l1cVar, boolean[] zArr, l1c[] l1cVarArr) {
        q9d q9dVar = s8dVar.photo;
        if (q9dVar != null && (l1cVar instanceof o1c)) {
            byte[] h = h(q9dVar.photo_small, l1cVar, zArr);
            if (q(s8dVar, null, false, l1cVar, l1cVarArr, zArr)) {
                return new byte[0];
            }
            if (h == null) {
                byte[] h2 = h(s8dVar.photo.photo_big, l1cVar, zArr);
                if (q(s8dVar, null, true, l1cVar, l1cVarArr, zArr)) {
                    return new byte[0];
                }
                return h2;
            }
            return h;
        }
        return null;
    }

    public final android.util.Pair m(defpackage.l1c r18, java.lang.String r19, org.telegram.tgnet.TLObject r20, java.lang.Object... r21) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.nf4.m(l1c, java.lang.String, org.telegram.tgnet.TLObject, java.lang.Object[]):android.util.Pair");
    }

    public final boolean q(s8d s8dVar, iqb iqbVar, boolean z, l1c l1cVar, l1c[] l1cVarArr, boolean[] zArr) {
        h4c h4cVar;
        h4c h4cVar2;
        if (zArr == null || !zArr[0]) {
            return false;
        }
        ?? tLObject = new TLObject();
        long j = l1cVar.volume_id;
        tLObject.id = j;
        tLObject.volume_id = j;
        tLObject.local_id = l1cVar.local_id;
        tLObject.big = z;
        if (s8dVar != null) {
            if (s8dVar.access_hash == 0 && s8dVar.fromMessageId != 0 && s8dVar.fromMessageDialogId != 0) {
                ?? tLObject2 = new TLObject();
                tLObject2.user_id = s8dVar.id;
                tLObject2.peer = getMessagesController().n1(s8dVar.fromMessageDialogId);
                tLObject2.msg_id = s8dVar.fromMessageId;
                tLObject.photo_id = s8dVar.photo.photo_id;
                h4cVar2 = tLObject2;
            } else {
                ?? tLObject3 = new TLObject();
                tLObject3.user_id = s8dVar.id;
                tLObject3.access_hash = s8dVar.access_hash;
                tLObject.photo_id = s8dVar.photo.photo_id;
                h4cVar2 = tLObject3;
            }
        } else {
            if (gd2.T(iqbVar)) {
                if (iqbVar.access_hash == 0 && iqbVar.fromMessageDialogId != 0 && iqbVar.fromMessageId != 0) {
                    ?? tLObject4 = new TLObject();
                    tLObject4.channel_id = iqbVar.id;
                    tLObject4.peer = getMessagesController().n1(iqbVar.fromMessageDialogId);
                    tLObject4.msg_id = iqbVar.fromMessageId;
                    h4cVar = tLObject4;
                } else {
                    ?? tLObject5 = new TLObject();
                    tLObject5.channel_id = iqbVar.id;
                    tLObject5.access_hash = iqbVar.access_hash;
                    h4cVar = tLObject5;
                }
            } else {
                ?? tLObject6 = new TLObject();
                tLObject6.chat_id = iqbVar.id;
                h4cVar = tLObject6;
            }
            tLObject.photo_id = iqbVar.photo.photo_id;
            h4cVar2 = h4cVar;
        }
        tLObject.peer = h4cVar2;
        l1cVarArr[0] = tLObject;
        return true;
    }

    public final boolean s(java.lang.String r32, java.lang.String r33, org.telegram.tgnet.TLObject r34, defpackage.jxb r35, boolean r36, boolean r37) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.nf4.s(java.lang.String, java.lang.String, org.telegram.tgnet.TLObject, jxb, boolean, boolean):boolean");
    }

    public final boolean t(final defpackage.lf4 r12, byte[] r13, defpackage.l1c r14, boolean r15) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.nf4.t(lf4, byte[], l1c, boolean):boolean");
    }

    public final void u(java.lang.Object[] r24, java.lang.Object r25) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.nf4.u(java.lang.Object[], java.lang.Object):void");
    }

    public final void v(final java.lang.Object[] r8) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.nf4.v(java.lang.Object[]):void");
    }
}
