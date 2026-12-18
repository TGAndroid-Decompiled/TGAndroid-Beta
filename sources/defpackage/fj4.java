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
public final class fj4 implements Runnable {
    public final byte a;
    public final byte b;
    public final Object c;
    public final Object d;

    public fj4(Object obj, int i, Object obj2, byte b) {
        this.a = b;
        this.c = obj;
        this.b = i;
        this.d = obj2;
    }

    @Override
    public final void run() {
        int Q;
        int i;
        dy5 dy5Var;
        qy5 qy5Var;
        TLRPC.Document document;
        dfa dfaVar;
        vid vidVar;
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
                kj4 kj4Var = (kj4) obj2;
                String str3 = (String) obj;
                ui4 ui4Var = (ui4) kj4Var.w.get(str3);
                if (ui4Var != null && ui4Var.W0 != (Q = kj4Var.Q(b2))) {
                    ui4Var.W0 = Q;
                    mj4 mj4Var = ui4Var.e1;
                    ((ArrayList) mj4Var.d).remove(ui4Var);
                    mj4Var.a(ui4Var);
                    mj4Var.b(false);
                    StringBuilder p = wz8.p("update priority ", str3, " position in queue ");
                    p.append(((ArrayList) ui4Var.e1.d).indexOf(ui4Var));
                    p.append(" account=");
                    y40.q(kj4Var.currentAccount, p);
                    return;
                }
                return;
            case 1:
                ((ma9) ((hk3) obj2).c).n(b2, (Serializable) obj);
                return;
            case 2:
                ax3 ax3Var = (ax3) obj2;
                ((bx3) obj).o(ax3Var.a, ax3Var.b, b2);
                return;
            case 3:
                py5 py5Var = (py5) obj2;
                ImageReceiver imageReceiver = (ImageReceiver) obj;
                for (int i5 = 0; i5 < 3; i5++) {
                    if (i5 == 0) {
                        i = 1;
                    } else if (i5 == 1) {
                        i = 0;
                    } else {
                        i = 3;
                    }
                    int z = imageReceiver.z(i);
                    if (z != 0 && (dy5Var = (dy5) py5Var.k.get(z)) != null && (qy5Var = dy5Var.i) != null) {
                        TLRPC.TL_fileLocationToBeDeprecated tL_fileLocationToBeDeprecated = qy5Var.f;
                        if (tL_fileLocationToBeDeprecated != null) {
                            str = dy5Var.g;
                            document = null;
                            dfaVar = null;
                            vidVar = null;
                            fileLocation = tL_fileLocationToBeDeprecated;
                        } else {
                            TLRPC.Document document2 = qy5Var.i;
                            if (document2 != null) {
                                dfaVar = null;
                                vidVar = null;
                                fileLocation = null;
                                str = 0;
                                document = document2;
                            } else {
                                dfa dfaVar2 = qy5Var.h;
                                if (dfaVar2 != null) {
                                    document = null;
                                    vidVar = null;
                                    fileLocation = null;
                                    str = 0;
                                    dfaVar = dfaVar2;
                                } else {
                                    vid vidVar2 = qy5Var.v;
                                    if (vidVar2 != null) {
                                        vidVar = vidVar2;
                                        document = null;
                                        dfaVar = null;
                                        fileLocation = null;
                                    } else {
                                        document = null;
                                        dfaVar = null;
                                        vidVar = null;
                                        fileLocation = null;
                                    }
                                    str = fileLocation;
                                }
                            }
                        }
                        kj4.H(dy5Var.o).i(this.b, document, dfaVar, vidVar, fileLocation, str);
                    }
                }
                return;
            case 4:
                py5 py5Var2 = (py5) obj2;
                gy5 gy5Var = (gy5) obj;
                LinkedList linkedList = py5Var2.B;
                HashMap hashMap = py5Var2.C;
                if (gy5Var != null) {
                    File file2 = gy5Var.b;
                    py5Var2.E--;
                    int i6 = gy5Var.h;
                    String str4 = gy5Var.a;
                    if (b2 == 1) {
                        if (gy5Var.f) {
                            gy5 gy5Var2 = new gy5(py5Var2, gy5Var.a, file2, gy5Var.c, gy5Var.h);
                            py5Var2 = py5Var2;
                            dg5 dg5Var = new dg5(py5Var2, gy5Var2, (byte) 16);
                            py5Var2.D.put(str4, dg5Var);
                            cm.g3(dg5Var, 1000L);
                        } else {
                            hashMap.remove(str4);
                            v18.f(i6).k(139, str4, 0);
                        }
                    } else if (b2 == 2) {
                        hashMap.remove(str4);
                        File file3 = new File(kj4.A(4), Utilities.a(str4) + "." + gy5Var.c);
                        if (file2.renameTo(file3)) {
                            file = file3.toString();
                        } else {
                            file = file2.toString();
                        }
                        v18.f(i6).k(138, str4, file);
                    }
                }
                while (py5Var2.E < 2 && !linkedList.isEmpty()) {
                    ((gy5) linkedList.poll()).executeOnExecutor(AsyncTask.THREAD_POOL_EXECUTOR, null, null, null);
                    py5Var2.E++;
                }
                return;
            case 5:
                jp6 jp6Var = (jp6) obj2;
                ip6 ip6Var = (ip6) obj;
                try {
                    if (b2 == 2) {
                        jp6Var.getMessagesStorage().b.executeFast("DELETE FROM sharing_locations WHERE 1").stepThis().dispose();
                    } else if (b2 == 1) {
                        if (ip6Var != null) {
                            jp6Var.getMessagesStorage().b.executeFast("DELETE FROM sharing_locations WHERE uid = " + ip6Var.a).stepThis().dispose();
                        } else {
                            return;
                        }
                    } else if (ip6Var != null) {
                        SQLitePreparedStatement executeFast = jp6Var.getMessagesStorage().b.executeFast("REPLACE INTO sharing_locations VALUES(?, ?, ?, ?, ?, ?)");
                        executeFast.requery();
                        NativeByteBuffer nativeByteBuffer = new NativeByteBuffer(ip6Var.h.k.getObjectSize());
                        ip6Var.h.k.serializeToStream(nativeByteBuffer);
                        executeFast.bindLong(1, ip6Var.a);
                        executeFast.bindInteger(2, ip6Var.b);
                        executeFast.bindInteger(3, ip6Var.c);
                        executeFast.bindInteger(4, ip6Var.d);
                        executeFast.bindByteBuffer(5, nativeByteBuffer);
                        executeFast.bindInteger(6, ip6Var.f);
                        executeFast.step();
                        executeFast.dispose();
                        nativeByteBuffer.reuse();
                    } else {
                        return;
                    }
                    return;
                } catch (Exception e) {
                    pj4.g(e, true);
                    return;
                }
            case 6:
                l47 l47Var = (l47) obj2;
                TLRPC.Document document3 = (TLRPC.Document) obj;
                if (b2 == 0) {
                    i4 = 3;
                } else if (b2 == 1) {
                    i4 = 4;
                } else if (b2 == 5) {
                    i4 = 7;
                }
                try {
                    l47Var.getMessagesStorage().b.executeFast("DELETE FROM web_recent_v3 WHERE id = '" + document3.id + "' AND type = " + i4).stepThis().dispose();
                    return;
                } catch (Exception e2) {
                    pj4.g(e2, true);
                    return;
                }
            case 7:
                l47 l47Var2 = (l47) obj2;
                TL_account.TL_emojiStatuses tL_emojiStatuses = (TL_account.TL_emojiStatuses) obj;
                try {
                    l47Var2.getMessagesStorage().b.executeFast("DELETE FROM emoji_statuses WHERE type = " + ((int) b2)).stepThis().dispose();
                    SQLitePreparedStatement executeFast2 = l47Var2.getMessagesStorage().b.executeFast("INSERT INTO emoji_statuses VALUES(?, ?)");
                    executeFast2.requery();
                    NativeByteBuffer nativeByteBuffer2 = new NativeByteBuffer(tL_emojiStatuses.getObjectSize());
                    tL_emojiStatuses.serializeToStream(nativeByteBuffer2);
                    executeFast2.bindByteBuffer(1, nativeByteBuffer2);
                    executeFast2.bindInteger(2, b2);
                    executeFast2.step();
                    nativeByteBuffer2.reuse();
                    executeFast2.dispose();
                } catch (Exception e3) {
                    pj4.g(e3, true);
                }
                l47Var2.L0[b2] = false;
                return;
            case 8:
                l47 l47Var3 = (l47) obj2;
                TLRPC.StickerSet stickerSet = (TLRPC.StickerSet) obj;
                l47Var3.X.l(stickerSet.id);
                l47Var3.d1(this.b, false, true, false, new i37(l47Var3, stickerSet, (byte) 1));
                return;
            case 9:
                Pair pair = (Pair) obj;
                ((cc7) obj2).b.i.o(((Integer) pair.first).intValue(), (sb7) pair.second, b2);
                return;
            case 10:
                ep7 ep7Var = (ep7) obj2;
                es2 es2Var = (es2) obj;
                if (es2Var != null) {
                    es2Var.a(Integer.valueOf(b2), null);
                }
                ep7Var.getNotificationCenter().k(2, 8192);
                return;
            case 11:
                sr7 sr7Var = (sr7) obj2;
                sr7Var.i1((TLRPC.messages_Dialogs) obj, b2);
                try {
                    sr7Var.a.b(new qp7(sr7Var, (byte) 26));
                    return;
                } catch (Exception e4) {
                    sr7Var.p(e4, true);
                    return;
                }
            case 12:
                ArrayList arrayList2 = (ArrayList) obj;
                bw3 downloadController = ((sr7) obj2).getDownloadController();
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
                        cw3 cw3Var = (cw3) arrayList2.get(i7);
                        TLObject tLObject = cw3Var.a;
                        if (tLObject instanceof TLRPC.Document) {
                            str2 = kj4.s(null, (TLRPC.Document) tLObject);
                            photoSize = null;
                        } else if (tLObject instanceof TLRPC.Photo) {
                            TLRPC.PhotoSize x = kj4.x(((TLRPC.Photo) tLObject).sizes, cm.a1(false), false, null, false);
                            photoSize = x;
                            str2 = kj4.s(null, x);
                        } else {
                            str2 = null;
                            photoSize = null;
                        }
                        if (str2 != null && !hashMap2.containsKey(str2)) {
                            TLObject tLObject2 = cw3Var.a;
                            if (photoSize != null) {
                                TLRPC.Photo photo = (TLRPC.Photo) tLObject2;
                                if (cw3Var.d) {
                                    i3 = 2;
                                } else if (cw3Var.e) {
                                    i3 = 1;
                                } else {
                                    i3 = 0;
                                }
                                downloadController.getFileLoader().X(qy5.i(photoSize, photo), cw3Var.f, null, 0, i3);
                            } else if (tLObject2 instanceof TLRPC.Document) {
                                TLRPC.Document document4 = (TLRPC.Document) tLObject2;
                                kj4 fileLoader = downloadController.getFileLoader();
                                String str5 = cw3Var.f;
                                if (cw3Var.d) {
                                    i2 = 2;
                                } else {
                                    i2 = 0;
                                }
                                fileLoader.Z(document4, str5, 0, i2);
                            }
                            arrayList.add(cw3Var);
                            hashMap2.put(str2, cw3Var);
                            downloadController.h.put(new Pair(Long.valueOf(cw3Var.c), Integer.valueOf(cw3Var.b)), cw3Var);
                        }
                    }
                    return;
                }
                return;
            case 13:
                ((lg8) obj2).F1((dfa) obj, b2);
                return;
            default:
                mm0 mm0Var = (mm0) obj;
                g2a g2aVar = ((b2a) obj2).a;
                if (g2aVar.H != null) {
                    g2a.c(mm0Var.b, "");
                    ((tx9) g2aVar.H).c(mm0Var, b2);
                    return;
                }
                return;
        }
    }

    public fj4(Object obj, Object obj2, int i, byte b) {
        this.a = b;
        this.c = obj;
        this.d = obj2;
        this.b = i;
    }
}
