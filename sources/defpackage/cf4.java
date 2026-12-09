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
public final class cf4 implements Runnable {
    public final byte a;
    public final byte b;
    public final Object c;
    public final Object d;

    public cf4(Object obj, int i, Object obj2, byte b) {
        this.a = b;
        this.c = obj;
        this.b = i;
        this.d = obj2;
    }

    @Override
    public final void run() {
        int Q;
        int i;
        js5 js5Var;
        ws5 ws5Var;
        TLRPC.Document document;
        l6a l6aVar;
        q6d q6dVar;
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
                hf4 hf4Var = (hf4) obj2;
                String str3 = (String) obj;
                re4 re4Var = (re4) hf4Var.w.get(str3);
                if (re4Var != null && re4Var.W0 != (Q = hf4Var.Q(b2))) {
                    re4Var.W0 = Q;
                    jf4 jf4Var = re4Var.e1;
                    ((ArrayList) jf4Var.d).remove(re4Var);
                    jf4Var.a(re4Var);
                    jf4Var.b(false);
                    StringBuilder p = js8.p("update priority ", str3, " position in queue ");
                    p.append(((ArrayList) re4Var.e1.d).indexOf(re4Var));
                    p.append(" account=");
                    k10.q(hf4Var.currentAccount, p);
                    return;
                }
                return;
            case 1:
                ((w29) ((hh3) obj2).c).h(b2, (Serializable) obj);
                return;
            case 2:
                xt3 xt3Var = (xt3) obj2;
                ((yt3) obj).n(xt3Var.a, xt3Var.b, b2);
                return;
            case 3:
                vs5 vs5Var = (vs5) obj2;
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
                    if (A != 0 && (js5Var = (js5) vs5Var.k.get(A)) != null && (ws5Var = js5Var.i) != null) {
                        TLRPC.TL_fileLocationToBeDeprecated tL_fileLocationToBeDeprecated = ws5Var.f;
                        if (tL_fileLocationToBeDeprecated != null) {
                            str = js5Var.g;
                            document = null;
                            l6aVar = null;
                            q6dVar = null;
                            fileLocation = tL_fileLocationToBeDeprecated;
                        } else {
                            TLRPC.Document document2 = ws5Var.i;
                            if (document2 != null) {
                                l6aVar = null;
                                q6dVar = null;
                                fileLocation = null;
                                str = 0;
                                document = document2;
                            } else {
                                l6a l6aVar2 = ws5Var.h;
                                if (l6aVar2 != null) {
                                    document = null;
                                    q6dVar = null;
                                    fileLocation = null;
                                    str = 0;
                                    l6aVar = l6aVar2;
                                } else {
                                    q6d q6dVar2 = ws5Var.v;
                                    if (q6dVar2 != null) {
                                        q6dVar = q6dVar2;
                                        document = null;
                                        l6aVar = null;
                                        fileLocation = null;
                                    } else {
                                        document = null;
                                        l6aVar = null;
                                        q6dVar = null;
                                        fileLocation = null;
                                    }
                                    str = fileLocation;
                                }
                            }
                        }
                        hf4.H(js5Var.o).i(this.b, document, l6aVar, q6dVar, fileLocation, str);
                    }
                }
                return;
            case 4:
                vs5 vs5Var2 = (vs5) obj2;
                ms5 ms5Var = (ms5) obj;
                LinkedList linkedList = vs5Var2.B;
                HashMap hashMap = vs5Var2.C;
                if (ms5Var != null) {
                    File file2 = ms5Var.b;
                    vs5Var2.E--;
                    int i6 = ms5Var.h;
                    String str4 = ms5Var.a;
                    if (b2 == 1) {
                        if (ms5Var.f) {
                            ms5 ms5Var2 = new ms5(vs5Var2, ms5Var.a, file2, ms5Var.c, ms5Var.h);
                            vs5Var2 = vs5Var2;
                            ui5 ui5Var = new ui5(vs5Var2, ms5Var2, (byte) 10);
                            vs5Var2.D.put(str4, ui5Var);
                            bm.g3(ui5Var, 1000L);
                        } else {
                            hashMap.remove(str4);
                            dv7.f(i6).k(139, str4, 0);
                        }
                    } else if (b2 == 2) {
                        hashMap.remove(str4);
                        File file3 = new File(hf4.A(4), Utilities.a(str4) + "." + ms5Var.c);
                        if (file2.renameTo(file3)) {
                            file = file3.toString();
                        } else {
                            file = file2.toString();
                        }
                        dv7.f(i6).k(138, str4, file);
                    }
                }
                while (vs5Var2.E < 2 && !linkedList.isEmpty()) {
                    ((ms5) linkedList.poll()).executeOnExecutor(AsyncTask.THREAD_POOL_EXECUTOR, null, null, null);
                    vs5Var2.E++;
                }
                return;
            case 5:
                ej6 ej6Var = (ej6) obj2;
                dj6 dj6Var = (dj6) obj;
                try {
                    if (b2 == 2) {
                        ej6Var.getMessagesStorage().b.executeFast("DELETE FROM sharing_locations WHERE 1").stepThis().dispose();
                    } else if (b2 == 1) {
                        if (dj6Var != null) {
                            ej6Var.getMessagesStorage().b.executeFast("DELETE FROM sharing_locations WHERE uid = " + dj6Var.a).stepThis().dispose();
                        } else {
                            return;
                        }
                    } else if (dj6Var != null) {
                        SQLitePreparedStatement executeFast = ej6Var.getMessagesStorage().b.executeFast("REPLACE INTO sharing_locations VALUES(?, ?, ?, ?, ?, ?)");
                        executeFast.requery();
                        NativeByteBuffer nativeByteBuffer = new NativeByteBuffer(dj6Var.h.k.getObjectSize());
                        dj6Var.h.k.serializeToStream(nativeByteBuffer);
                        executeFast.bindLong(1, dj6Var.a);
                        executeFast.bindInteger(2, dj6Var.b);
                        executeFast.bindInteger(3, dj6Var.c);
                        executeFast.bindInteger(4, dj6Var.d);
                        executeFast.bindByteBuffer(5, nativeByteBuffer);
                        executeFast.bindInteger(6, dj6Var.f);
                        executeFast.step();
                        executeFast.dispose();
                        nativeByteBuffer.reuse();
                    } else {
                        return;
                    }
                    return;
                } catch (Exception e) {
                    mf4.g(e, true);
                    return;
                }
            case 6:
                dy6 dy6Var = (dy6) obj2;
                TLRPC.Document document3 = (TLRPC.Document) obj;
                if (b2 == 0) {
                    i4 = 3;
                } else if (b2 == 1) {
                    i4 = 4;
                } else if (b2 == 5) {
                    i4 = 7;
                }
                try {
                    dy6Var.getMessagesStorage().b.executeFast("DELETE FROM web_recent_v3 WHERE id = '" + document3.id + "' AND type = " + i4).stepThis().dispose();
                    return;
                } catch (Exception e2) {
                    mf4.g(e2, true);
                    return;
                }
            case 7:
                dy6 dy6Var2 = (dy6) obj2;
                TL_account.TL_emojiStatuses tL_emojiStatuses = (TL_account.TL_emojiStatuses) obj;
                try {
                    dy6Var2.getMessagesStorage().b.executeFast("DELETE FROM emoji_statuses WHERE type = " + ((int) b2)).stepThis().dispose();
                    SQLitePreparedStatement executeFast2 = dy6Var2.getMessagesStorage().b.executeFast("INSERT INTO emoji_statuses VALUES(?, ?)");
                    executeFast2.requery();
                    NativeByteBuffer nativeByteBuffer2 = new NativeByteBuffer(tL_emojiStatuses.getObjectSize());
                    tL_emojiStatuses.serializeToStream(nativeByteBuffer2);
                    executeFast2.bindByteBuffer(1, nativeByteBuffer2);
                    executeFast2.bindInteger(2, b2);
                    executeFast2.step();
                    nativeByteBuffer2.reuse();
                    executeFast2.dispose();
                } catch (Exception e3) {
                    mf4.g(e3, true);
                }
                dy6Var2.I0[b2] = false;
                return;
            case 8:
                dy6 dy6Var3 = (dy6) obj2;
                TLRPC.StickerSet stickerSet = (TLRPC.StickerSet) obj;
                dy6Var3.U.l(stickerSet.id);
                dy6Var3.d1(this.b, false, true, false, new bx6(dy6Var3, stickerSet, (byte) 1));
                return;
            case 9:
                Pair pair = (Pair) obj;
                ((x57) obj2).b.i.n(((Integer) pair.first).intValue(), (n57) pair.second, b2);
                return;
            case 10:
                xi7 xi7Var = (xi7) obj2;
                oq2 oq2Var = (oq2) obj;
                if (oq2Var != null) {
                    oq2Var.a(Integer.valueOf(b2), null);
                }
                xi7Var.getNotificationCenter().k(2, 8192);
                return;
            case 11:
                ml7 ml7Var = (ml7) obj2;
                ml7Var.g1((TLRPC.messages_Dialogs) obj, b2);
                try {
                    ml7Var.a.b(new jj7(ml7Var, (byte) 25));
                    return;
                } catch (Exception e4) {
                    ml7Var.p(e4, true);
                    return;
                }
            case 12:
                ArrayList arrayList2 = (ArrayList) obj;
                ws3 downloadController = ((ml7) obj2).getDownloadController();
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
                        xs3 xs3Var = (xs3) arrayList2.get(i7);
                        TLObject tLObject = xs3Var.a;
                        if (tLObject instanceof TLRPC.Document) {
                            str2 = hf4.s(null, (TLRPC.Document) tLObject);
                            photoSize = null;
                        } else if (tLObject instanceof TLRPC.Photo) {
                            TLRPC.PhotoSize x = hf4.x(((TLRPC.Photo) tLObject).sizes, bm.a1(false), false, null, false);
                            photoSize = x;
                            str2 = hf4.s(null, x);
                        } else {
                            str2 = null;
                            photoSize = null;
                        }
                        if (str2 != null && !hashMap2.containsKey(str2)) {
                            TLObject tLObject2 = xs3Var.a;
                            if (photoSize != null) {
                                TLRPC.Photo photo = (TLRPC.Photo) tLObject2;
                                if (xs3Var.d) {
                                    i3 = 2;
                                } else if (xs3Var.e) {
                                    i3 = 1;
                                } else {
                                    i3 = 0;
                                }
                                downloadController.getFileLoader().X(ws5.i(photoSize, photo), xs3Var.f, null, 0, i3);
                            } else if (tLObject2 instanceof TLRPC.Document) {
                                TLRPC.Document document4 = (TLRPC.Document) tLObject2;
                                hf4 fileLoader = downloadController.getFileLoader();
                                String str5 = xs3Var.f;
                                if (xs3Var.d) {
                                    i2 = 2;
                                } else {
                                    i2 = 0;
                                }
                                fileLoader.Z(document4, str5, 0, i2);
                            }
                            arrayList.add(xs3Var);
                            hashMap2.put(str2, xs3Var);
                            downloadController.h.put(new Pair(Long.valueOf(xs3Var.c), Integer.valueOf(xs3Var.b)), xs3Var);
                        }
                    }
                    return;
                }
                return;
            case 13:
                ((w88) obj2).x1((l6a) obj, b2);
                return;
            default:
                vl0 vl0Var = (vl0) obj;
                fu9 fu9Var = ((au9) obj2).a;
                if (fu9Var.E != null) {
                    fu9.c(vl0Var.b, "");
                    ((tp9) fu9Var.E).c(vl0Var, b2);
                    return;
                }
                return;
        }
    }

    public cf4(Object obj, Object obj2, int i, byte b) {
        this.a = b;
        this.c = obj;
        this.d = obj2;
        this.b = i;
    }
}
