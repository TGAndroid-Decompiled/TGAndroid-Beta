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
        gt5 gt5Var;
        tt5 tt5Var;
        TLRPC.Document document;
        l7a l7aVar;
        n8d n8dVar;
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
                    StringBuilder p = dt8.p("update priority ", str3, " position in queue ");
                    p.append(((ArrayList) hf4Var.e1.d).indexOf(hf4Var));
                    p.append(" account=");
                    o40.q(xf4Var.currentAccount, p);
                    return;
                }
                return;
            case 1:
                ((s39) ((sh3) obj2).c).i(b2, (Serializable) obj);
                return;
            case 2:
                mu3 mu3Var = (mu3) obj2;
                ((nu3) obj).n(mu3Var.a, mu3Var.b, b2);
                return;
            case 3:
                st5 st5Var = (st5) obj2;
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
                    if (A != 0 && (gt5Var = (gt5) st5Var.k.get(A)) != null && (tt5Var = gt5Var.i) != null) {
                        TLRPC.TL_fileLocationToBeDeprecated tL_fileLocationToBeDeprecated = tt5Var.f;
                        if (tL_fileLocationToBeDeprecated != null) {
                            str = gt5Var.g;
                            document = null;
                            l7aVar = null;
                            n8dVar = null;
                            fileLocation = tL_fileLocationToBeDeprecated;
                        } else {
                            TLRPC.Document document2 = tt5Var.i;
                            if (document2 != null) {
                                l7aVar = null;
                                n8dVar = null;
                                fileLocation = null;
                                str = 0;
                                document = document2;
                            } else {
                                l7a l7aVar2 = tt5Var.h;
                                if (l7aVar2 != null) {
                                    document = null;
                                    n8dVar = null;
                                    fileLocation = null;
                                    str = 0;
                                    l7aVar = l7aVar2;
                                } else {
                                    n8d n8dVar2 = tt5Var.v;
                                    if (n8dVar2 != null) {
                                        n8dVar = n8dVar2;
                                        document = null;
                                        l7aVar = null;
                                        fileLocation = null;
                                    } else {
                                        document = null;
                                        l7aVar = null;
                                        n8dVar = null;
                                        fileLocation = null;
                                    }
                                    str = fileLocation;
                                }
                            }
                        }
                        xf4.H(gt5Var.o).i(this.b, document, l7aVar, n8dVar, fileLocation, str);
                    }
                }
                return;
            case 4:
                st5 st5Var2 = (st5) obj2;
                jt5 jt5Var = (jt5) obj;
                LinkedList linkedList = st5Var2.B;
                HashMap hashMap = st5Var2.C;
                if (jt5Var != null) {
                    File file2 = jt5Var.b;
                    st5Var2.E--;
                    int i6 = jt5Var.h;
                    String str4 = jt5Var.a;
                    if (b2 == 1) {
                        if (jt5Var.f) {
                            jt5 jt5Var2 = new jt5(st5Var2, jt5Var.a, file2, jt5Var.c, jt5Var.h);
                            st5Var2 = st5Var2;
                            sj5 sj5Var = new sj5(st5Var2, jt5Var2, (byte) 9);
                            st5Var2.D.put(str4, sj5Var);
                            bm.g3(sj5Var, 1000L);
                        } else {
                            hashMap.remove(str4);
                            sv7.f(i6).k(139, str4, 0);
                        }
                    } else if (b2 == 2) {
                        hashMap.remove(str4);
                        File file3 = new File(xf4.A(4), Utilities.a(str4) + "." + jt5Var.c);
                        if (file2.renameTo(file3)) {
                            file = file3.toString();
                        } else {
                            file = file2.toString();
                        }
                        sv7.f(i6).k(138, str4, file);
                    }
                }
                while (st5Var2.E < 2 && !linkedList.isEmpty()) {
                    ((jt5) linkedList.poll()).executeOnExecutor(AsyncTask.THREAD_POOL_EXECUTOR, null, null, null);
                    st5Var2.E++;
                }
                return;
            case 5:
                ck6 ck6Var = (ck6) obj2;
                bk6 bk6Var = (bk6) obj;
                try {
                    if (b2 == 2) {
                        ck6Var.getMessagesStorage().b.executeFast("DELETE FROM sharing_locations WHERE 1").stepThis().dispose();
                    } else if (b2 == 1) {
                        if (bk6Var != null) {
                            ck6Var.getMessagesStorage().b.executeFast("DELETE FROM sharing_locations WHERE uid = " + bk6Var.a).stepThis().dispose();
                        } else {
                            return;
                        }
                    } else if (bk6Var != null) {
                        SQLitePreparedStatement executeFast = ck6Var.getMessagesStorage().b.executeFast("REPLACE INTO sharing_locations VALUES(?, ?, ?, ?, ?, ?)");
                        executeFast.requery();
                        NativeByteBuffer nativeByteBuffer = new NativeByteBuffer(bk6Var.h.k.getObjectSize());
                        bk6Var.h.k.serializeToStream(nativeByteBuffer);
                        executeFast.bindLong(1, bk6Var.a);
                        executeFast.bindInteger(2, bk6Var.b);
                        executeFast.bindInteger(3, bk6Var.c);
                        executeFast.bindInteger(4, bk6Var.d);
                        executeFast.bindByteBuffer(5, nativeByteBuffer);
                        executeFast.bindInteger(6, bk6Var.f);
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
                qy6 qy6Var = (qy6) obj2;
                TLRPC.Document document3 = (TLRPC.Document) obj;
                if (b2 == 0) {
                    i4 = 3;
                } else if (b2 == 1) {
                    i4 = 4;
                } else if (b2 == 5) {
                    i4 = 7;
                }
                try {
                    qy6Var.getMessagesStorage().b.executeFast("DELETE FROM web_recent_v3 WHERE id = '" + document3.id + "' AND type = " + i4).stepThis().dispose();
                    return;
                } catch (Exception e2) {
                    cg4.g(e2, true);
                    return;
                }
            case 7:
                qy6 qy6Var2 = (qy6) obj2;
                TL_account.TL_emojiStatuses tL_emojiStatuses = (TL_account.TL_emojiStatuses) obj;
                try {
                    qy6Var2.getMessagesStorage().b.executeFast("DELETE FROM emoji_statuses WHERE type = " + ((int) b2)).stepThis().dispose();
                    SQLitePreparedStatement executeFast2 = qy6Var2.getMessagesStorage().b.executeFast("INSERT INTO emoji_statuses VALUES(?, ?)");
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
                qy6Var2.I0[b2] = false;
                return;
            case 8:
                qy6 qy6Var3 = (qy6) obj2;
                TLRPC.StickerSet stickerSet = (TLRPC.StickerSet) obj;
                qy6Var3.U.l(stickerSet.id);
                qy6Var3.d1(this.b, false, true, false, new ox6(qy6Var3, stickerSet, (byte) 1));
                return;
            case 9:
                Pair pair = (Pair) obj;
                ((k67) obj2).b.i.n(((Integer) pair.first).intValue(), (a67) pair.second, b2);
                return;
            case 10:
                mj7 mj7Var = (mj7) obj2;
                zq2 zq2Var = (zq2) obj;
                if (zq2Var != null) {
                    zq2Var.a(Integer.valueOf(b2), null);
                }
                mj7Var.getNotificationCenter().k(2, 8192);
                return;
            case 11:
                am7 am7Var = (am7) obj2;
                am7Var.i1((TLRPC.messages_Dialogs) obj, b2);
                try {
                    am7Var.a.b(new yj7(am7Var, (byte) 26));
                    return;
                } catch (Exception e4) {
                    am7Var.p(e4, true);
                    return;
                }
            case 12:
                ArrayList arrayList2 = (ArrayList) obj;
                lt3 downloadController = ((am7) obj2).getDownloadController();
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
                                downloadController.getFileLoader().X(tt5.i(photoSize, photo), mt3Var.f, null, 0, i3);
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
                ((s98) obj2).y1((l7a) obj, b2);
                return;
            default:
                wl0 wl0Var = (wl0) obj;
                gv9 gv9Var = ((bv9) obj2).a;
                if (gv9Var.E != null) {
                    gv9.c(wl0Var.b, "");
                    ((uq9) gv9Var.E).c(wl0Var, b2);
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
