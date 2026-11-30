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
public final class uc4 implements Runnable {
    public final byte a;
    public final byte b;
    public final Object c;
    public final Object d;

    public uc4(Object obj, int i, Object obj2, byte b) {
        this.a = b;
        this.c = obj;
        this.b = i;
        this.d = obj2;
    }

    @Override
    public final void run() {
        int P;
        int i;
        zo5 zo5Var;
        mp5 mp5Var;
        TLRPC.Document document;
        g2a g2aVar;
        y1d y1dVar;
        TLRPC.FileLocation fileLocation;
        g2a g2aVar2;
        String str;
        y1d y1dVar2;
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
                zc4 zc4Var = (zc4) obj2;
                String str3 = (String) obj;
                jc4 jc4Var = (jc4) zc4Var.w.get(str3);
                if (jc4Var != null && jc4Var.W0 != (P = zc4Var.P(b2))) {
                    jc4Var.W0 = P;
                    bd4 bd4Var = jc4Var.e1;
                    ((ArrayList) bd4Var.d).remove(jc4Var);
                    bd4Var.a(jc4Var);
                    bd4Var.b(false);
                    StringBuilder p = tn8.p("update priority ", str3, " position in queue ");
                    p.append(((ArrayList) jc4Var.e1.d).indexOf(jc4Var));
                    p.append(" account=");
                    b00.q(zc4Var.currentAccount, p);
                    return;
                }
                return;
            case 1:
                ((by8) ((kf3) obj2).c).f(b2, (Serializable) obj);
                return;
            case 2:
                zr3 zr3Var = (zr3) obj2;
                ((as3) obj).n(zr3Var.a, zr3Var.b, b2);
                return;
            case 3:
                lp5 lp5Var = (lp5) obj2;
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
                    if (A != 0 && (zo5Var = (zo5) lp5Var.k.get(A)) != null && (mp5Var = zo5Var.i) != null) {
                        TLRPC.TL_fileLocationToBeDeprecated tL_fileLocationToBeDeprecated = mp5Var.f;
                        if (tL_fileLocationToBeDeprecated != null) {
                            str = zo5Var.g;
                            fileLocation = tL_fileLocationToBeDeprecated;
                            document = null;
                            g2aVar = null;
                            y1dVar2 = null;
                        } else {
                            TLRPC.Document document2 = mp5Var.i;
                            if (document2 != null) {
                                document = document2;
                                g2aVar = null;
                            } else {
                                g2a g2aVar3 = mp5Var.h;
                                if (g2aVar3 != null) {
                                    g2aVar = g2aVar3;
                                    document = null;
                                    g2aVar2 = null;
                                    fileLocation = g2aVar2;
                                    y1dVar = g2aVar2;
                                    str = fileLocation;
                                    y1dVar2 = y1dVar;
                                } else {
                                    y1d y1dVar3 = mp5Var.v;
                                    if (y1dVar3 != null) {
                                        y1dVar = y1dVar3;
                                        document = null;
                                        g2aVar = null;
                                        fileLocation = null;
                                        str = fileLocation;
                                        y1dVar2 = y1dVar;
                                    } else {
                                        document = null;
                                        g2aVar = null;
                                    }
                                }
                            }
                            g2aVar2 = g2aVar;
                            fileLocation = g2aVar2;
                            y1dVar = g2aVar2;
                            str = fileLocation;
                            y1dVar2 = y1dVar;
                        }
                        zc4.H(zo5Var.o).i(this.b, document, g2aVar, y1dVar2, fileLocation, str);
                    }
                }
                return;
            case 4:
                lp5 lp5Var2 = (lp5) obj2;
                cp5 cp5Var = (cp5) obj;
                LinkedList linkedList = lp5Var2.B;
                HashMap hashMap = lp5Var2.C;
                if (cp5Var != null) {
                    File file2 = cp5Var.b;
                    lp5Var2.E--;
                    int i6 = cp5Var.h;
                    String str4 = cp5Var.a;
                    if (b2 == 1) {
                        if (cp5Var.f) {
                            cp5 cp5Var2 = new cp5(lp5Var2, cp5Var.a, file2, cp5Var.c, cp5Var.h);
                            lp5Var2 = lp5Var2;
                            qi5 qi5Var = new qi5(lp5Var2, cp5Var2, (byte) 6);
                            lp5Var2.D.put(str4, qi5Var);
                            hl.e3(qi5Var, 1000L);
                        } else {
                            hashMap.remove(str4);
                            lq7.f(i6).k(137, str4, 0);
                        }
                    } else if (b2 == 2) {
                        hashMap.remove(str4);
                        File file3 = new File(zc4.A(4), Utilities.a(str4) + "." + cp5Var.c);
                        if (file2.renameTo(file3)) {
                            file = file3.toString();
                        } else {
                            file = file2.toString();
                        }
                        lq7.f(i6).k(136, str4, file);
                    }
                }
                while (lp5Var2.E < 2 && !linkedList.isEmpty()) {
                    ((cp5) linkedList.poll()).executeOnExecutor(AsyncTask.THREAD_POOL_EXECUTOR, null, null, null);
                    lp5Var2.E++;
                }
                return;
            case 5:
                rf6 rf6Var = (rf6) obj2;
                qf6 qf6Var = (qf6) obj;
                try {
                    if (b2 == 2) {
                        rf6Var.getMessagesStorage().b.executeFast("DELETE FROM sharing_locations WHERE 1").stepThis().dispose();
                    } else if (b2 == 1) {
                        if (qf6Var != null) {
                            rf6Var.getMessagesStorage().b.executeFast("DELETE FROM sharing_locations WHERE uid = " + qf6Var.a).stepThis().dispose();
                        } else {
                            return;
                        }
                    } else if (qf6Var != null) {
                        SQLitePreparedStatement executeFast = rf6Var.getMessagesStorage().b.executeFast("REPLACE INTO sharing_locations VALUES(?, ?, ?, ?, ?, ?)");
                        executeFast.requery();
                        NativeByteBuffer nativeByteBuffer = new NativeByteBuffer(qf6Var.h.k.getObjectSize());
                        qf6Var.h.k.serializeToStream(nativeByteBuffer);
                        executeFast.bindLong(1, qf6Var.a);
                        executeFast.bindInteger(2, qf6Var.b);
                        executeFast.bindInteger(3, qf6Var.c);
                        executeFast.bindInteger(4, qf6Var.d);
                        executeFast.bindByteBuffer(5, nativeByteBuffer);
                        executeFast.bindInteger(6, qf6Var.f);
                        executeFast.step();
                        executeFast.dispose();
                        nativeByteBuffer.reuse();
                    } else {
                        return;
                    }
                    return;
                } catch (Exception e) {
                    ed4.g(e, true);
                    return;
                }
            case 6:
                qu6 qu6Var = (qu6) obj2;
                TLRPC.Document document3 = (TLRPC.Document) obj;
                if (b2 == 0) {
                    i4 = 3;
                } else if (b2 == 1) {
                    i4 = 4;
                } else if (b2 == 5) {
                    i4 = 7;
                }
                try {
                    qu6Var.getMessagesStorage().b.executeFast("DELETE FROM web_recent_v3 WHERE id = '" + document3.id + "' AND type = " + i4).stepThis().dispose();
                    return;
                } catch (Exception e2) {
                    ed4.g(e2, true);
                    return;
                }
            case 7:
                qu6 qu6Var2 = (qu6) obj2;
                TL_account.TL_emojiStatuses tL_emojiStatuses = (TL_account.TL_emojiStatuses) obj;
                try {
                    qu6Var2.getMessagesStorage().b.executeFast("DELETE FROM emoji_statuses WHERE type = " + ((int) b2)).stepThis().dispose();
                    SQLitePreparedStatement executeFast2 = qu6Var2.getMessagesStorage().b.executeFast("INSERT INTO emoji_statuses VALUES(?, ?)");
                    executeFast2.requery();
                    NativeByteBuffer nativeByteBuffer2 = new NativeByteBuffer(tL_emojiStatuses.getObjectSize());
                    tL_emojiStatuses.serializeToStream(nativeByteBuffer2);
                    executeFast2.bindByteBuffer(1, nativeByteBuffer2);
                    executeFast2.bindInteger(2, b2);
                    executeFast2.step();
                    nativeByteBuffer2.reuse();
                    executeFast2.dispose();
                } catch (Exception e3) {
                    ed4.g(e3, true);
                }
                qu6Var2.I0[b2] = false;
                return;
            case 8:
                qu6 qu6Var3 = (qu6) obj2;
                TLRPC.StickerSet stickerSet = (TLRPC.StickerSet) obj;
                qu6Var3.U.l(stickerSet.id);
                qu6Var3.d1(this.b, false, true, false, new ot6(qu6Var3, stickerSet, (byte) 1));
                return;
            case 9:
                Pair pair = (Pair) obj;
                ((k27) obj2).b.i.n(((Integer) pair.first).intValue(), (a27) pair.second, b2);
                return;
            case 10:
                ef7 ef7Var = (ef7) obj2;
                yo2 yo2Var = (yo2) obj;
                if (yo2Var != null) {
                    yo2Var.a(Integer.valueOf(b2), null);
                }
                ef7Var.getNotificationCenter().k(2, 8192);
                return;
            case 11:
                uh7 uh7Var = (uh7) obj2;
                uh7Var.f1((TLRPC.messages_Dialogs) obj, b2);
                try {
                    uh7Var.a.c(new rf7(uh7Var, (byte) 24));
                    return;
                } catch (Exception e4) {
                    uh7Var.p(e4, true);
                    return;
                }
            case 12:
                ArrayList arrayList2 = (ArrayList) obj;
                yq3 downloadController = ((uh7) obj2).getDownloadController();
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
                        zq3 zq3Var = (zq3) arrayList2.get(i7);
                        TLObject tLObject = zq3Var.a;
                        if (tLObject instanceof TLRPC.Document) {
                            str2 = zc4.s(null, (TLRPC.Document) tLObject);
                            photoSize = null;
                        } else if (tLObject instanceof TLRPC.Photo) {
                            TLRPC.PhotoSize x = zc4.x(((TLRPC.Photo) tLObject).sizes, hl.Z0(false), false, null, false);
                            photoSize = x;
                            str2 = zc4.s(null, x);
                        } else {
                            str2 = null;
                            photoSize = null;
                        }
                        if (str2 != null && !hashMap2.containsKey(str2)) {
                            TLObject tLObject2 = zq3Var.a;
                            if (photoSize != null) {
                                TLRPC.Photo photo = (TLRPC.Photo) tLObject2;
                                if (zq3Var.d) {
                                    i3 = 2;
                                } else if (zq3Var.e) {
                                    i3 = 1;
                                } else {
                                    i3 = 0;
                                }
                                downloadController.getFileLoader().W(mp5.i(photoSize, photo), zq3Var.f, null, 0, i3);
                            } else if (tLObject2 instanceof TLRPC.Document) {
                                TLRPC.Document document4 = (TLRPC.Document) tLObject2;
                                zc4 fileLoader = downloadController.getFileLoader();
                                String str5 = zq3Var.f;
                                if (zq3Var.d) {
                                    i2 = 2;
                                } else {
                                    i2 = 0;
                                }
                                fileLoader.Y(document4, str5, 0, i2);
                            }
                            arrayList.add(zq3Var);
                            hashMap2.put(str2, zq3Var);
                            downloadController.h.put(new Pair(Long.valueOf(zq3Var.c), Integer.valueOf(zq3Var.b)), zq3Var);
                        }
                    }
                    return;
                }
                return;
            case 13:
                ((g48) obj2).w1((g2a) obj, b2);
                return;
            default:
                mk0 mk0Var = (mk0) obj;
                aq9 aq9Var = ((vp9) obj2).a;
                if (aq9Var.E != null) {
                    aq9.c(mk0Var.b, "");
                    ((ol9) aq9Var.E).c(mk0Var, b2);
                    return;
                }
                return;
        }
    }

    public uc4(Object obj, Object obj2, int i, byte b) {
        this.a = b;
        this.c = obj;
        this.d = obj2;
        this.b = i;
    }
}
