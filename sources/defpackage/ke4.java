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
public final class ke4 implements Runnable {
    public final byte a;
    public final byte b;
    public final Object c;
    public final Object d;

    public ke4(Object obj, int i, Object obj2, byte b) {
        this.a = b;
        this.c = obj;
        this.b = i;
        this.d = obj2;
    }

    @Override
    public final void run() {
        int Q;
        int i;
        pq5 pq5Var;
        cr5 cr5Var;
        TLRPC.Document document;
        y3a y3aVar;
        a4d a4dVar;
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
                pe4 pe4Var = (pe4) obj2;
                String str3 = (String) obj;
                zd4 zd4Var = (zd4) pe4Var.w.get(str3);
                if (zd4Var != null && zd4Var.W0 != (Q = pe4Var.Q(b2))) {
                    zd4Var.W0 = Q;
                    re4 re4Var = zd4Var.e1;
                    ((ArrayList) re4Var.d).remove(zd4Var);
                    re4Var.a(zd4Var);
                    re4Var.b(false);
                    StringBuilder p = np8.p("update priority ", str3, " position in queue ");
                    p.append(((ArrayList) zd4Var.e1.d).indexOf(zd4Var));
                    p.append(" account=");
                    z00.q(pe4Var.currentAccount, p);
                    return;
                }
                return;
            case 1:
                ((vz8) ((wg3) obj2).c).i(b2, (Serializable) obj);
                return;
            case 2:
                nt3 nt3Var = (nt3) obj2;
                ((ot3) obj).n(nt3Var.a, nt3Var.b, b2);
                return;
            case 3:
                br5 br5Var = (br5) obj2;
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
                    if (A != 0 && (pq5Var = (pq5) br5Var.k.get(A)) != null && (cr5Var = pq5Var.i) != null) {
                        TLRPC.TL_fileLocationToBeDeprecated tL_fileLocationToBeDeprecated = cr5Var.f;
                        if (tL_fileLocationToBeDeprecated != null) {
                            str = pq5Var.g;
                            document = null;
                            y3aVar = null;
                            a4dVar = null;
                            fileLocation = tL_fileLocationToBeDeprecated;
                        } else {
                            TLRPC.Document document2 = cr5Var.i;
                            if (document2 != null) {
                                y3aVar = null;
                                a4dVar = null;
                                fileLocation = null;
                                str = 0;
                                document = document2;
                            } else {
                                y3a y3aVar2 = cr5Var.h;
                                if (y3aVar2 != null) {
                                    document = null;
                                    a4dVar = null;
                                    fileLocation = null;
                                    str = 0;
                                    y3aVar = y3aVar2;
                                } else {
                                    a4d a4dVar2 = cr5Var.v;
                                    if (a4dVar2 != null) {
                                        a4dVar = a4dVar2;
                                        document = null;
                                        y3aVar = null;
                                        fileLocation = null;
                                    } else {
                                        document = null;
                                        y3aVar = null;
                                        a4dVar = null;
                                        fileLocation = null;
                                    }
                                    str = fileLocation;
                                }
                            }
                        }
                        pe4.H(pq5Var.o).i(this.b, document, y3aVar, a4dVar, fileLocation, str);
                    }
                }
                return;
            case 4:
                br5 br5Var2 = (br5) obj2;
                sq5 sq5Var = (sq5) obj;
                LinkedList linkedList = br5Var2.B;
                HashMap hashMap = br5Var2.C;
                if (sq5Var != null) {
                    File file2 = sq5Var.b;
                    br5Var2.E--;
                    int i6 = sq5Var.h;
                    String str4 = sq5Var.a;
                    if (b2 == 1) {
                        if (sq5Var.f) {
                            sq5 sq5Var2 = new sq5(br5Var2, sq5Var.a, file2, sq5Var.c, sq5Var.h);
                            br5Var2 = br5Var2;
                            nk5 nk5Var = new nk5(br5Var2, sq5Var2, (byte) 5);
                            br5Var2.D.put(str4, nk5Var);
                            ol.e3(nk5Var, 1000L);
                        } else {
                            hashMap.remove(str4);
                            ds7.f(i6).k(137, str4, 0);
                        }
                    } else if (b2 == 2) {
                        hashMap.remove(str4);
                        File file3 = new File(pe4.A(4), Utilities.a(str4) + "." + sq5Var.c);
                        if (file2.renameTo(file3)) {
                            file = file3.toString();
                        } else {
                            file = file2.toString();
                        }
                        ds7.f(i6).k(136, str4, file);
                    }
                }
                while (br5Var2.E < 2 && !linkedList.isEmpty()) {
                    ((sq5) linkedList.poll()).executeOnExecutor(AsyncTask.THREAD_POOL_EXECUTOR, null, null, null);
                    br5Var2.E++;
                }
                return;
            case 5:
                ih6 ih6Var = (ih6) obj2;
                hh6 hh6Var = (hh6) obj;
                try {
                    if (b2 == 2) {
                        ih6Var.getMessagesStorage().b.executeFast("DELETE FROM sharing_locations WHERE 1").stepThis().dispose();
                    } else if (b2 == 1) {
                        if (hh6Var != null) {
                            ih6Var.getMessagesStorage().b.executeFast("DELETE FROM sharing_locations WHERE uid = " + hh6Var.a).stepThis().dispose();
                        } else {
                            return;
                        }
                    } else if (hh6Var != null) {
                        SQLitePreparedStatement executeFast = ih6Var.getMessagesStorage().b.executeFast("REPLACE INTO sharing_locations VALUES(?, ?, ?, ?, ?, ?)");
                        executeFast.requery();
                        NativeByteBuffer nativeByteBuffer = new NativeByteBuffer(hh6Var.h.k.getObjectSize());
                        hh6Var.h.k.serializeToStream(nativeByteBuffer);
                        executeFast.bindLong(1, hh6Var.a);
                        executeFast.bindInteger(2, hh6Var.b);
                        executeFast.bindInteger(3, hh6Var.c);
                        executeFast.bindInteger(4, hh6Var.d);
                        executeFast.bindByteBuffer(5, nativeByteBuffer);
                        executeFast.bindInteger(6, hh6Var.f);
                        executeFast.step();
                        executeFast.dispose();
                        nativeByteBuffer.reuse();
                    } else {
                        return;
                    }
                    return;
                } catch (Exception e) {
                    ue4.g(e, true);
                    return;
                }
            case 6:
                gw6 gw6Var = (gw6) obj2;
                TLRPC.Document document3 = (TLRPC.Document) obj;
                if (b2 == 0) {
                    i4 = 3;
                } else if (b2 == 1) {
                    i4 = 4;
                } else if (b2 == 5) {
                    i4 = 7;
                }
                try {
                    gw6Var.getMessagesStorage().b.executeFast("DELETE FROM web_recent_v3 WHERE id = '" + document3.id + "' AND type = " + i4).stepThis().dispose();
                    return;
                } catch (Exception e2) {
                    ue4.g(e2, true);
                    return;
                }
            case 7:
                gw6 gw6Var2 = (gw6) obj2;
                TL_account.TL_emojiStatuses tL_emojiStatuses = (TL_account.TL_emojiStatuses) obj;
                try {
                    gw6Var2.getMessagesStorage().b.executeFast("DELETE FROM emoji_statuses WHERE type = " + ((int) b2)).stepThis().dispose();
                    SQLitePreparedStatement executeFast2 = gw6Var2.getMessagesStorage().b.executeFast("INSERT INTO emoji_statuses VALUES(?, ?)");
                    executeFast2.requery();
                    NativeByteBuffer nativeByteBuffer2 = new NativeByteBuffer(tL_emojiStatuses.getObjectSize());
                    tL_emojiStatuses.serializeToStream(nativeByteBuffer2);
                    executeFast2.bindByteBuffer(1, nativeByteBuffer2);
                    executeFast2.bindInteger(2, b2);
                    executeFast2.step();
                    nativeByteBuffer2.reuse();
                    executeFast2.dispose();
                } catch (Exception e3) {
                    ue4.g(e3, true);
                }
                gw6Var2.I0[b2] = false;
                return;
            case 8:
                gw6 gw6Var3 = (gw6) obj2;
                TLRPC.StickerSet stickerSet = (TLRPC.StickerSet) obj;
                gw6Var3.U.l(stickerSet.id);
                gw6Var3.d1(this.b, false, true, false, new ev6(gw6Var3, stickerSet, (byte) 1));
                return;
            case 9:
                Pair pair = (Pair) obj;
                ((b47) obj2).b.i.n(((Integer) pair.first).intValue(), (r37) pair.second, b2);
                return;
            case 10:
                yg7 yg7Var = (yg7) obj2;
                eq2 eq2Var = (eq2) obj;
                if (eq2Var != null) {
                    eq2Var.a(Integer.valueOf(b2), null);
                }
                yg7Var.getNotificationCenter().k(2, 8192);
                return;
            case 11:
                ArrayList arrayList2 = (ArrayList) obj;
                ms3 downloadController = ((oj7) obj2).getDownloadController();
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
                        ns3 ns3Var = (ns3) arrayList2.get(i7);
                        TLObject tLObject = ns3Var.a;
                        if (tLObject instanceof TLRPC.Document) {
                            str2 = pe4.s(null, (TLRPC.Document) tLObject);
                            photoSize = null;
                        } else if (tLObject instanceof TLRPC.Photo) {
                            TLRPC.PhotoSize x = pe4.x(((TLRPC.Photo) tLObject).sizes, ol.Z0(false), false, null, false);
                            photoSize = x;
                            str2 = pe4.s(null, x);
                        } else {
                            str2 = null;
                            photoSize = null;
                        }
                        if (str2 != null && !hashMap2.containsKey(str2)) {
                            TLObject tLObject2 = ns3Var.a;
                            if (photoSize != null) {
                                TLRPC.Photo photo = (TLRPC.Photo) tLObject2;
                                if (ns3Var.d) {
                                    i3 = 2;
                                } else if (ns3Var.e) {
                                    i3 = 1;
                                } else {
                                    i3 = 0;
                                }
                                downloadController.getFileLoader().X(cr5.i(photoSize, photo), ns3Var.f, null, 0, i3);
                            } else if (tLObject2 instanceof TLRPC.Document) {
                                TLRPC.Document document4 = (TLRPC.Document) tLObject2;
                                pe4 fileLoader = downloadController.getFileLoader();
                                String str5 = ns3Var.f;
                                if (ns3Var.d) {
                                    i2 = 2;
                                } else {
                                    i2 = 0;
                                }
                                fileLoader.Z(document4, str5, 0, i2);
                            }
                            arrayList.add(ns3Var);
                            hashMap2.put(str2, ns3Var);
                            downloadController.h.put(new Pair(Long.valueOf(ns3Var.c), Integer.valueOf(ns3Var.b)), ns3Var);
                        }
                    }
                    return;
                }
                return;
            case 12:
                oj7 oj7Var = (oj7) obj2;
                oj7Var.f1((TLRPC.messages_Dialogs) obj, b2);
                try {
                    oj7Var.a.c(new kh7(oj7Var, (byte) 24));
                    return;
                } catch (Exception e4) {
                    oj7Var.p(e4, true);
                    return;
                }
            case 13:
                ((a68) obj2).x1((y3a) obj, b2);
                return;
            default:
                jl0 jl0Var = (jl0) obj;
                tr9 tr9Var = ((or9) obj2).a;
                if (tr9Var.E != null) {
                    tr9.c(jl0Var.b, "");
                    ((hn9) tr9Var.E).c(jl0Var, b2);
                    return;
                }
                return;
        }
    }

    public ke4(Object obj, Object obj2, int i, byte b) {
        this.a = b;
        this.c = obj;
        this.d = obj2;
        this.b = i;
    }
}
