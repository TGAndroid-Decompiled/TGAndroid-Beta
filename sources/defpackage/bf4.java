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
public final class bf4 implements Runnable {
    public final byte a;
    public final byte b;
    public final Object c;
    public final Object d;

    public bf4(Object obj, int i, Object obj2, byte b) {
        this.a = b;
        this.c = obj;
        this.b = i;
        this.d = obj2;
    }

    @Override
    public final void run() {
        int Q;
        int i;
        is5 is5Var;
        vs5 vs5Var;
        TLRPC.Document document;
        d6a d6aVar;
        g6d g6dVar;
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
                gf4 gf4Var = (gf4) obj2;
                String str3 = (String) obj;
                qe4 qe4Var = (qe4) gf4Var.w.get(str3);
                if (qe4Var != null && qe4Var.W0 != (Q = gf4Var.Q(b2))) {
                    qe4Var.W0 = Q;
                    if4 if4Var = qe4Var.e1;
                    ((ArrayList) if4Var.d).remove(qe4Var);
                    if4Var.a(qe4Var);
                    if4Var.b(false);
                    StringBuilder p = zr8.p("update priority ", str3, " position in queue ");
                    p.append(((ArrayList) qe4Var.e1.d).indexOf(qe4Var));
                    p.append(" account=");
                    j10.q(gf4Var.currentAccount, p);
                    return;
                }
                return;
            case 1:
                ((l29) ((gh3) obj2).c).h(b2, (Serializable) obj);
                return;
            case 2:
                vt3 vt3Var = (vt3) obj2;
                ((wt3) obj).n(vt3Var.a, vt3Var.b, b2);
                return;
            case 3:
                us5 us5Var = (us5) obj2;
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
                    if (A != 0 && (is5Var = (is5) us5Var.k.get(A)) != null && (vs5Var = is5Var.i) != null) {
                        TLRPC.TL_fileLocationToBeDeprecated tL_fileLocationToBeDeprecated = vs5Var.f;
                        if (tL_fileLocationToBeDeprecated != null) {
                            str = is5Var.g;
                            document = null;
                            d6aVar = null;
                            g6dVar = null;
                            fileLocation = tL_fileLocationToBeDeprecated;
                        } else {
                            TLRPC.Document document2 = vs5Var.i;
                            if (document2 != null) {
                                d6aVar = null;
                                g6dVar = null;
                                fileLocation = null;
                                str = 0;
                                document = document2;
                            } else {
                                d6a d6aVar2 = vs5Var.h;
                                if (d6aVar2 != null) {
                                    document = null;
                                    g6dVar = null;
                                    fileLocation = null;
                                    str = 0;
                                    d6aVar = d6aVar2;
                                } else {
                                    g6d g6dVar2 = vs5Var.v;
                                    if (g6dVar2 != null) {
                                        g6dVar = g6dVar2;
                                        document = null;
                                        d6aVar = null;
                                        fileLocation = null;
                                    } else {
                                        document = null;
                                        d6aVar = null;
                                        g6dVar = null;
                                        fileLocation = null;
                                    }
                                    str = fileLocation;
                                }
                            }
                        }
                        gf4.H(is5Var.o).i(this.b, document, d6aVar, g6dVar, fileLocation, str);
                    }
                }
                return;
            case 4:
                us5 us5Var2 = (us5) obj2;
                ls5 ls5Var = (ls5) obj;
                LinkedList linkedList = us5Var2.B;
                HashMap hashMap = us5Var2.C;
                if (ls5Var != null) {
                    File file2 = ls5Var.b;
                    us5Var2.E--;
                    int i6 = ls5Var.h;
                    String str4 = ls5Var.a;
                    if (b2 == 1) {
                        if (ls5Var.f) {
                            ls5 ls5Var2 = new ls5(us5Var2, ls5Var.a, file2, ls5Var.c, ls5Var.h);
                            us5Var2 = us5Var2;
                            ti5 ti5Var = new ti5(us5Var2, ls5Var2, (byte) 10);
                            us5Var2.D.put(str4, ti5Var);
                            am.g3(ti5Var, 1000L);
                        } else {
                            hashMap.remove(str4);
                            ru7.f(i6).k(139, str4, 0);
                        }
                    } else if (b2 == 2) {
                        hashMap.remove(str4);
                        File file3 = new File(gf4.A(4), Utilities.a(str4) + "." + ls5Var.c);
                        if (file2.renameTo(file3)) {
                            file = file3.toString();
                        } else {
                            file = file2.toString();
                        }
                        ru7.f(i6).k(138, str4, file);
                    }
                }
                while (us5Var2.E < 2 && !linkedList.isEmpty()) {
                    ((ls5) linkedList.poll()).executeOnExecutor(AsyncTask.THREAD_POOL_EXECUTOR, null, null, null);
                    us5Var2.E++;
                }
                return;
            case 5:
                dj6 dj6Var = (dj6) obj2;
                cj6 cj6Var = (cj6) obj;
                try {
                    if (b2 == 2) {
                        dj6Var.getMessagesStorage().b.executeFast("DELETE FROM sharing_locations WHERE 1").stepThis().dispose();
                    } else if (b2 == 1) {
                        if (cj6Var != null) {
                            dj6Var.getMessagesStorage().b.executeFast("DELETE FROM sharing_locations WHERE uid = " + cj6Var.a).stepThis().dispose();
                        } else {
                            return;
                        }
                    } else if (cj6Var != null) {
                        SQLitePreparedStatement executeFast = dj6Var.getMessagesStorage().b.executeFast("REPLACE INTO sharing_locations VALUES(?, ?, ?, ?, ?, ?)");
                        executeFast.requery();
                        NativeByteBuffer nativeByteBuffer = new NativeByteBuffer(cj6Var.h.k.getObjectSize());
                        cj6Var.h.k.serializeToStream(nativeByteBuffer);
                        executeFast.bindLong(1, cj6Var.a);
                        executeFast.bindInteger(2, cj6Var.b);
                        executeFast.bindInteger(3, cj6Var.c);
                        executeFast.bindInteger(4, cj6Var.d);
                        executeFast.bindByteBuffer(5, nativeByteBuffer);
                        executeFast.bindInteger(6, cj6Var.f);
                        executeFast.step();
                        executeFast.dispose();
                        nativeByteBuffer.reuse();
                    } else {
                        return;
                    }
                    return;
                } catch (Exception e) {
                    lf4.g(e, true);
                    return;
                }
            case 6:
                rx6 rx6Var = (rx6) obj2;
                TLRPC.Document document3 = (TLRPC.Document) obj;
                if (b2 == 0) {
                    i4 = 3;
                } else if (b2 == 1) {
                    i4 = 4;
                } else if (b2 == 5) {
                    i4 = 7;
                }
                try {
                    rx6Var.getMessagesStorage().b.executeFast("DELETE FROM web_recent_v3 WHERE id = '" + document3.id + "' AND type = " + i4).stepThis().dispose();
                    return;
                } catch (Exception e2) {
                    lf4.g(e2, true);
                    return;
                }
            case 7:
                rx6 rx6Var2 = (rx6) obj2;
                TL_account.TL_emojiStatuses tL_emojiStatuses = (TL_account.TL_emojiStatuses) obj;
                try {
                    rx6Var2.getMessagesStorage().b.executeFast("DELETE FROM emoji_statuses WHERE type = " + ((int) b2)).stepThis().dispose();
                    SQLitePreparedStatement executeFast2 = rx6Var2.getMessagesStorage().b.executeFast("INSERT INTO emoji_statuses VALUES(?, ?)");
                    executeFast2.requery();
                    NativeByteBuffer nativeByteBuffer2 = new NativeByteBuffer(tL_emojiStatuses.getObjectSize());
                    tL_emojiStatuses.serializeToStream(nativeByteBuffer2);
                    executeFast2.bindByteBuffer(1, nativeByteBuffer2);
                    executeFast2.bindInteger(2, b2);
                    executeFast2.step();
                    nativeByteBuffer2.reuse();
                    executeFast2.dispose();
                } catch (Exception e3) {
                    lf4.g(e3, true);
                }
                rx6Var2.I0[b2] = false;
                return;
            case 8:
                rx6 rx6Var3 = (rx6) obj2;
                TLRPC.StickerSet stickerSet = (TLRPC.StickerSet) obj;
                rx6Var3.U.l(stickerSet.id);
                rx6Var3.d1(this.b, false, true, false, new pw6(rx6Var3, stickerSet, (byte) 1));
                return;
            case 9:
                Pair pair = (Pair) obj;
                ((l57) obj2).b.i.n(((Integer) pair.first).intValue(), (b57) pair.second, b2);
                return;
            case 10:
                li7 li7Var = (li7) obj2;
                nq2 nq2Var = (nq2) obj;
                if (nq2Var != null) {
                    nq2Var.a(Integer.valueOf(b2), null);
                }
                li7Var.getNotificationCenter().k(2, 8192);
                return;
            case 11:
                zk7 zk7Var = (zk7) obj2;
                zk7Var.g1((TLRPC.messages_Dialogs) obj, b2);
                try {
                    zk7Var.a.b(new xi7(zk7Var, (byte) 25));
                    return;
                } catch (Exception e4) {
                    zk7Var.p(e4, true);
                    return;
                }
            case 12:
                ArrayList arrayList2 = (ArrayList) obj;
                us3 downloadController = ((zk7) obj2).getDownloadController();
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
                        vs3 vs3Var = (vs3) arrayList2.get(i7);
                        TLObject tLObject = vs3Var.a;
                        if (tLObject instanceof TLRPC.Document) {
                            str2 = gf4.s(null, (TLRPC.Document) tLObject);
                            photoSize = null;
                        } else if (tLObject instanceof TLRPC.Photo) {
                            TLRPC.PhotoSize x = gf4.x(((TLRPC.Photo) tLObject).sizes, am.a1(false), false, null, false);
                            photoSize = x;
                            str2 = gf4.s(null, x);
                        } else {
                            str2 = null;
                            photoSize = null;
                        }
                        if (str2 != null && !hashMap2.containsKey(str2)) {
                            TLObject tLObject2 = vs3Var.a;
                            if (photoSize != null) {
                                TLRPC.Photo photo = (TLRPC.Photo) tLObject2;
                                if (vs3Var.d) {
                                    i3 = 2;
                                } else if (vs3Var.e) {
                                    i3 = 1;
                                } else {
                                    i3 = 0;
                                }
                                downloadController.getFileLoader().X(vs5.i(photoSize, photo), vs3Var.f, null, 0, i3);
                            } else if (tLObject2 instanceof TLRPC.Document) {
                                TLRPC.Document document4 = (TLRPC.Document) tLObject2;
                                gf4 fileLoader = downloadController.getFileLoader();
                                String str5 = vs3Var.f;
                                if (vs3Var.d) {
                                    i2 = 2;
                                } else {
                                    i2 = 0;
                                }
                                fileLoader.Z(document4, str5, 0, i2);
                            }
                            arrayList.add(vs3Var);
                            hashMap2.put(str2, vs3Var);
                            downloadController.h.put(new Pair(Long.valueOf(vs3Var.c), Integer.valueOf(vs3Var.b)), vs3Var);
                        }
                    }
                    return;
                }
                return;
            case 13:
                ((m88) obj2).y1((d6a) obj, b2);
                return;
            default:
                wl0 wl0Var = (wl0) obj;
                xt9 xt9Var = ((st9) obj2).a;
                if (xt9Var.E != null) {
                    xt9.c(wl0Var.b, "");
                    ((lp9) xt9Var.E).c(wl0Var, b2);
                    return;
                }
                return;
        }
    }

    public bf4(Object obj, Object obj2, int i, byte b) {
        this.a = b;
        this.c = obj;
        this.d = obj2;
        this.b = i;
    }
}
