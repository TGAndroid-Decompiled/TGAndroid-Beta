package defpackage;

import android.os.AsyncTask;
import android.util.Pair;
import java.io.File;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.LinkedList;
import org.telegram.SQLite.SQLitePreparedStatement;
import org.telegram.messenger.ImageReceiver;
import org.telegram.messenger.Utilities;
import org.telegram.tgnet.NativeByteBuffer;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_account;
public final class sf4 implements Runnable {
    public final byte a;
    public final byte b;
    public final Object c;
    public final Object d;

    public sf4(Object obj, int i, Object obj2, byte b) {
        this.a = b;
        this.c = obj;
        this.b = i;
        this.d = obj2;
    }

    @Override
    public final void run() {
        int Q;
        int i;
        it5 it5Var;
        vt5 vt5Var;
        TLRPC.Document document;
        n7a n7aVar;
        p8d p8dVar;
        TLRPC.FileLocation fileLocation;
        String str;
        String file;
        ArrayList arrayList;
        String str2;
        TLRPC.PhotoSize photoSize;
        int i2;
        int i3;
        byte b = this.a;
        int i4 = 5;
        byte b2 = this.b;
        Object obj = this.d;
        Object obj2 = this.c;
        switch (b) {
            case 0:
                xf4 xf4Var = (xf4) obj2;
                String str3 = (String) obj;
                hf4 hf4Var = (hf4) xf4Var.w.get(str3);
                if (hf4Var != null && hf4Var.W0 != (Q = xf4Var.Q(b2))) {
                    hf4Var.W0 = Q;
                    zf4 zf4Var = hf4Var.e1;
                    ((ArrayList) zf4Var.d).remove(hf4Var);
                    zf4Var.a(hf4Var);
                    zf4Var.b(false);
                    StringBuilder p = ft8.p("update priority ", str3, " position in queue ");
                    p.append(((ArrayList) hf4Var.e1.d).indexOf(hf4Var));
                    p.append(" account=");
                    o40.q(xf4Var.currentAccount, p);
                    return;
                }
                return;
            case 1:
                ((u39) ((sh3) obj2).c).i(b2, (Serializable) obj);
                return;
            case 2:
                mu3 mu3Var = (mu3) obj2;
                ((nu3) obj).n(mu3Var.a, mu3Var.b, b2);
                return;
            case 3:
                ut5 ut5Var = (ut5) obj2;
                ImageReceiver imageReceiver = (ImageReceiver) obj;
                for (int i5 = 0; i5 < 3; i5++) {
                    if (i5 == 0) {
                        i = 1;
                    } else if (i5 == 1) {
                        i = 0;
                    } else {
                        i = 3;
                    }
                    int A = imageReceiver.A(i);
                    if (A != 0 && (it5Var = (it5) ut5Var.k.get(A)) != null && (vt5Var = it5Var.i) != null) {
                        TLRPC.TL_fileLocationToBeDeprecated tL_fileLocationToBeDeprecated = vt5Var.f;
                        if (tL_fileLocationToBeDeprecated != null) {
                            str = it5Var.g;
                            document = null;
                            n7aVar = null;
                            p8dVar = null;
                            fileLocation = tL_fileLocationToBeDeprecated;
                        } else {
                            TLRPC.Document document2 = vt5Var.i;
                            if (document2 != null) {
                                n7aVar = null;
                                p8dVar = null;
                                fileLocation = null;
                                str = 0;
                                document = document2;
                            } else {
                                n7a n7aVar2 = vt5Var.h;
                                if (n7aVar2 != null) {
                                    document = null;
                                    p8dVar = null;
                                    fileLocation = null;
                                    str = 0;
                                    n7aVar = n7aVar2;
                                } else {
                                    p8d p8dVar2 = vt5Var.v;
                                    if (p8dVar2 != null) {
                                        p8dVar = p8dVar2;
                                        document = null;
                                        n7aVar = null;
                                        fileLocation = null;
                                    } else {
                                        document = null;
                                        n7aVar = null;
                                        p8dVar = null;
                                        fileLocation = null;
                                    }
                                    str = fileLocation;
                                }
                            }
                        }
                        xf4.H(it5Var.o).i(this.b, document, n7aVar, p8dVar, fileLocation, str);
                    }
                }
                return;
            case 4:
                ut5 ut5Var2 = (ut5) obj2;
                lt5 lt5Var = (lt5) obj;
                LinkedList linkedList = ut5Var2.B;
                HashMap hashMap = ut5Var2.C;
                if (lt5Var != null) {
                    File file2 = lt5Var.b;
                    ut5Var2.E--;
                    int i6 = lt5Var.h;
                    String str4 = lt5Var.a;
                    if (b2 == 1) {
                        if (lt5Var.f) {
                            lt5 lt5Var2 = new lt5(ut5Var2, lt5Var.a, file2, lt5Var.c, lt5Var.h);
                            ut5Var2 = ut5Var2;
                            uj5 uj5Var = new uj5(ut5Var2, lt5Var2, (byte) 9);
                            ut5Var2.D.put(str4, uj5Var);
                            bm.g3(uj5Var, 1000L);
                        } else {
                            hashMap.remove(str4);
                            uv7.f(i6).k(139, str4, 0);
                        }
                    } else if (b2 == 2) {
                        hashMap.remove(str4);
                        File file3 = new File(xf4.A(4), Utilities.a(str4) + "." + lt5Var.c);
                        if (file2.renameTo(file3)) {
                            file = file3.toString();
                        } else {
                            file = file2.toString();
                        }
                        uv7.f(i6).k(138, str4, file);
                    }
                }
                while (ut5Var2.E < 2 && !linkedList.isEmpty()) {
                    ((lt5) linkedList.poll()).executeOnExecutor(AsyncTask.THREAD_POOL_EXECUTOR, null, null, null);
                    ut5Var2.E++;
                }
                return;
            case 5:
                ek6 ek6Var = (ek6) obj2;
                dk6 dk6Var = (dk6) obj;
                try {
                    if (b2 == 2) {
                        ek6Var.getMessagesStorage().b.executeFast("DELETE FROM sharing_locations WHERE 1").stepThis().dispose();
                    } else if (b2 == 1) {
                        if (dk6Var != null) {
                            ek6Var.getMessagesStorage().b.executeFast("DELETE FROM sharing_locations WHERE uid = " + dk6Var.a).stepThis().dispose();
                        } else {
                            return;
                        }
                    } else if (dk6Var != null) {
                        SQLitePreparedStatement executeFast = ek6Var.getMessagesStorage().b.executeFast("REPLACE INTO sharing_locations VALUES(?, ?, ?, ?, ?, ?)");
                        executeFast.requery();
                        NativeByteBuffer nativeByteBuffer = new NativeByteBuffer(dk6Var.h.k.getObjectSize());
                        dk6Var.h.k.serializeToStream(nativeByteBuffer);
                        executeFast.bindLong(1, dk6Var.a);
                        executeFast.bindInteger(2, dk6Var.b);
                        executeFast.bindInteger(3, dk6Var.c);
                        executeFast.bindInteger(4, dk6Var.d);
                        executeFast.bindByteBuffer(5, nativeByteBuffer);
                        executeFast.bindInteger(6, dk6Var.f);
                        executeFast.step();
                        executeFast.dispose();
                        nativeByteBuffer.reuse();
                    } else {
                        return;
                    }
                    return;
                } catch (Exception e) {
                    cg4.g(e, true);
                    return;
                }
            case 6:
                sy6 sy6Var = (sy6) obj2;
                TLRPC.Document document3 = (TLRPC.Document) obj;
                if (b2 == 0) {
                    i4 = 3;
                } else if (b2 == 1) {
                    i4 = 4;
                } else if (b2 == 5) {
                    i4 = 7;
                }
                try {
                    sy6Var.getMessagesStorage().b.executeFast("DELETE FROM web_recent_v3 WHERE id = '" + document3.id + "' AND type = " + i4).stepThis().dispose();
                    return;
                } catch (Exception e2) {
                    cg4.g(e2, true);
                    return;
                }
            case 7:
                sy6 sy6Var2 = (sy6) obj2;
                TL_account.TL_emojiStatuses tL_emojiStatuses = (TL_account.TL_emojiStatuses) obj;
                try {
                    sy6Var2.getMessagesStorage().b.executeFast("DELETE FROM emoji_statuses WHERE type = " + ((int) b2)).stepThis().dispose();
                    SQLitePreparedStatement executeFast2 = sy6Var2.getMessagesStorage().b.executeFast("INSERT INTO emoji_statuses VALUES(?, ?)");
                    executeFast2.requery();
                    NativeByteBuffer nativeByteBuffer2 = new NativeByteBuffer(tL_emojiStatuses.getObjectSize());
                    tL_emojiStatuses.serializeToStream(nativeByteBuffer2);
                    executeFast2.bindByteBuffer(1, nativeByteBuffer2);
                    executeFast2.bindInteger(2, b2);
                    executeFast2.step();
                    nativeByteBuffer2.reuse();
                    executeFast2.dispose();
                } catch (Exception e3) {
                    cg4.g(e3, true);
                }
                sy6Var2.I0[b2] = false;
                return;
            case 8:
                sy6 sy6Var3 = (sy6) obj2;
                TLRPC.StickerSet stickerSet = (TLRPC.StickerSet) obj;
                sy6Var3.U.l(stickerSet.id);
                sy6Var3.d1(this.b, false, true, false, new qx6(sy6Var3, stickerSet, (byte) 1));
                return;
            case 9:
                Pair pair = (Pair) obj;
                ((m67) obj2).b.i.n(((Integer) pair.first).intValue(), (c67) pair.second, b2);
                return;
            case 10:
                oj7 oj7Var = (oj7) obj2;
                zq2 zq2Var = (zq2) obj;
                if (zq2Var != null) {
                    zq2Var.a(Integer.valueOf(b2), null);
                }
                oj7Var.getNotificationCenter().k(2, 8192);
                return;
            case 11:
                cm7 cm7Var = (cm7) obj2;
                cm7Var.i1((TLRPC.messages_Dialogs) obj, b2);
                try {
                    cm7Var.a.b(new ak7(cm7Var, (byte) 26));
                    return;
                } catch (Exception e4) {
                    cm7Var.p(e4, true);
                    return;
                }
            case 12:
                ArrayList arrayList2 = (ArrayList) obj;
                lt3 downloadController = ((cm7) obj2).getDownloadController();
                HashMap hashMap2 = downloadController.f;
                if (!arrayList2.isEmpty()) {
                    if (b2 == 1) {
                        arrayList = downloadController.b;
                    } else if (b2 == 2) {
                        arrayList = downloadController.c;
                    } else if (b2 == 4) {
                        arrayList = downloadController.e;
                    } else {
                        arrayList = downloadController.d;
                    }
                    for (int i7 = 0; i7 < arrayList2.size(); i7++) {
                        mt3 mt3Var = (mt3) arrayList2.get(i7);
                        TLObject tLObject = mt3Var.a;
                        if (tLObject instanceof TLRPC.Document) {
                            str2 = xf4.s(null, (TLRPC.Document) tLObject);
                            photoSize = null;
                        } else if (tLObject instanceof TLRPC.Photo) {
                            TLRPC.PhotoSize x = xf4.x(((TLRPC.Photo) tLObject).sizes, bm.a1(false), false, null, false);
                            photoSize = x;
                            str2 = xf4.s(null, x);
                        } else {
                            str2 = null;
                            photoSize = null;
                        }
                        if (str2 != null && !hashMap2.containsKey(str2)) {
                            TLObject tLObject2 = mt3Var.a;
                            if (photoSize != null) {
                                TLRPC.Photo photo = (TLRPC.Photo) tLObject2;
                                if (mt3Var.d) {
                                    i3 = 2;
                                } else if (mt3Var.e) {
                                    i3 = 1;
                                } else {
                                    i3 = 0;
                                }
                                downloadController.getFileLoader().X(vt5.i(photoSize, photo), mt3Var.f, null, 0, i3);
                            } else if (tLObject2 instanceof TLRPC.Document) {
                                TLRPC.Document document4 = (TLRPC.Document) tLObject2;
                                xf4 fileLoader = downloadController.getFileLoader();
                                String str5 = mt3Var.f;
                                if (mt3Var.d) {
                                    i2 = 2;
                                } else {
                                    i2 = 0;
                                }
                                fileLoader.Z(document4, str5, 0, i2);
                            }
                            arrayList.add(mt3Var);
                            hashMap2.put(str2, mt3Var);
                            downloadController.h.put(new Pair(Long.valueOf(mt3Var.c), Integer.valueOf(mt3Var.b)), mt3Var);
                        }
                    }
                    return;
                }
                return;
            case 13:
                ((u98) obj2).y1((n7a) obj, b2);
                return;
            default:
                wl0 wl0Var = (wl0) obj;
                jv9 jv9Var = ((ev9) obj2).a;
                if (jv9Var.E != null) {
                    jv9.c(wl0Var.b, "");
                    ((wq9) jv9Var.E).c(wl0Var, b2);
                    return;
                }
                return;
        }
    }

    public sf4(Object obj, Object obj2, int i, byte b) {
        this.a = b;
        this.c = obj;
        this.d = obj2;
        this.b = i;
    }
}
