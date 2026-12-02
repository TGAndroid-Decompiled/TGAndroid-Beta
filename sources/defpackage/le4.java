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
public final class le4 implements Runnable {
    public final byte a;
    public final byte b;
    public final Object c;
    public final Object d;

    public le4(Object obj, int i, Object obj2, byte b) {
        this.a = b;
        this.c = obj;
        this.b = i;
        this.d = obj2;
    }

    @Override
    public final void run() {
        int Q;
        int i;
        qq5 qq5Var;
        dr5 dr5Var;
        TLRPC.Document document;
        z3a z3aVar;
        b4d b4dVar;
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
                qe4 qe4Var = (qe4) obj2;
                String str3 = (String) obj;
                ae4 ae4Var = (ae4) qe4Var.w.get(str3);
                if (ae4Var != null && ae4Var.W0 != (Q = qe4Var.Q(b2))) {
                    ae4Var.W0 = Q;
                    se4 se4Var = ae4Var.e1;
                    ((ArrayList) se4Var.d).remove(ae4Var);
                    se4Var.a(ae4Var);
                    se4Var.b(false);
                    StringBuilder p = op8.p("update priority ", str3, " position in queue ");
                    p.append(((ArrayList) ae4Var.e1.d).indexOf(ae4Var));
                    p.append(" account=");
                    z00.q(qe4Var.currentAccount, p);
                    return;
                }
                return;
            case 1:
                ((wz8) ((wg3) obj2).c).i(b2, (Serializable) obj);
                return;
            case 2:
                nt3 nt3Var = (nt3) obj2;
                ((ot3) obj).n(nt3Var.a, nt3Var.b, b2);
                return;
            case 3:
                cr5 cr5Var = (cr5) obj2;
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
                    if (A != 0 && (qq5Var = (qq5) cr5Var.k.get(A)) != null && (dr5Var = qq5Var.i) != null) {
                        TLRPC.TL_fileLocationToBeDeprecated tL_fileLocationToBeDeprecated = dr5Var.f;
                        if (tL_fileLocationToBeDeprecated != null) {
                            str = qq5Var.g;
                            document = null;
                            z3aVar = null;
                            b4dVar = null;
                            fileLocation = tL_fileLocationToBeDeprecated;
                        } else {
                            TLRPC.Document document2 = dr5Var.i;
                            if (document2 != null) {
                                z3aVar = null;
                                b4dVar = null;
                                fileLocation = null;
                                str = 0;
                                document = document2;
                            } else {
                                z3a z3aVar2 = dr5Var.h;
                                if (z3aVar2 != null) {
                                    document = null;
                                    b4dVar = null;
                                    fileLocation = null;
                                    str = 0;
                                    z3aVar = z3aVar2;
                                } else {
                                    b4d b4dVar2 = dr5Var.v;
                                    if (b4dVar2 != null) {
                                        b4dVar = b4dVar2;
                                        document = null;
                                        z3aVar = null;
                                        fileLocation = null;
                                    } else {
                                        document = null;
                                        z3aVar = null;
                                        b4dVar = null;
                                        fileLocation = null;
                                    }
                                    str = fileLocation;
                                }
                            }
                        }
                        qe4.H(qq5Var.o).i(this.b, document, z3aVar, b4dVar, fileLocation, str);
                    }
                }
                return;
            case 4:
                cr5 cr5Var2 = (cr5) obj2;
                tq5 tq5Var = (tq5) obj;
                LinkedList linkedList = cr5Var2.B;
                HashMap hashMap = cr5Var2.C;
                if (tq5Var != null) {
                    File file2 = tq5Var.b;
                    cr5Var2.E--;
                    int i6 = tq5Var.h;
                    String str4 = tq5Var.a;
                    if (b2 == 1) {
                        if (tq5Var.f) {
                            tq5 tq5Var2 = new tq5(cr5Var2, tq5Var.a, file2, tq5Var.c, tq5Var.h);
                            cr5Var2 = cr5Var2;
                            ok5 ok5Var = new ok5(cr5Var2, tq5Var2, (byte) 5);
                            cr5Var2.D.put(str4, ok5Var);
                            ol.e3(ok5Var, 1000L);
                        } else {
                            hashMap.remove(str4);
                            es7.f(i6).k(137, str4, 0);
                        }
                    } else if (b2 == 2) {
                        hashMap.remove(str4);
                        File file3 = new File(qe4.A(4), Utilities.a(str4) + "." + tq5Var.c);
                        if (file2.renameTo(file3)) {
                            file = file3.toString();
                        } else {
                            file = file2.toString();
                        }
                        es7.f(i6).k(136, str4, file);
                    }
                }
                while (cr5Var2.E < 2 && !linkedList.isEmpty()) {
                    ((tq5) linkedList.poll()).executeOnExecutor(AsyncTask.THREAD_POOL_EXECUTOR, null, null, null);
                    cr5Var2.E++;
                }
                return;
            case 5:
                jh6 jh6Var = (jh6) obj2;
                ih6 ih6Var = (ih6) obj;
                try {
                    if (b2 == 2) {
                        jh6Var.getMessagesStorage().b.executeFast("DELETE FROM sharing_locations WHERE 1").stepThis().dispose();
                    } else if (b2 == 1) {
                        if (ih6Var != null) {
                            jh6Var.getMessagesStorage().b.executeFast("DELETE FROM sharing_locations WHERE uid = " + ih6Var.a).stepThis().dispose();
                        } else {
                            return;
                        }
                    } else if (ih6Var != null) {
                        SQLitePreparedStatement executeFast = jh6Var.getMessagesStorage().b.executeFast("REPLACE INTO sharing_locations VALUES(?, ?, ?, ?, ?, ?)");
                        executeFast.requery();
                        NativeByteBuffer nativeByteBuffer = new NativeByteBuffer(ih6Var.h.k.getObjectSize());
                        ih6Var.h.k.serializeToStream(nativeByteBuffer);
                        executeFast.bindLong(1, ih6Var.a);
                        executeFast.bindInteger(2, ih6Var.b);
                        executeFast.bindInteger(3, ih6Var.c);
                        executeFast.bindInteger(4, ih6Var.d);
                        executeFast.bindByteBuffer(5, nativeByteBuffer);
                        executeFast.bindInteger(6, ih6Var.f);
                        executeFast.step();
                        executeFast.dispose();
                        nativeByteBuffer.reuse();
                    } else {
                        return;
                    }
                    return;
                } catch (Exception e) {
                    ve4.g(e, true);
                    return;
                }
            case 6:
                hw6 hw6Var = (hw6) obj2;
                TLRPC.Document document3 = (TLRPC.Document) obj;
                if (b2 == 0) {
                    i4 = 3;
                } else if (b2 == 1) {
                    i4 = 4;
                } else if (b2 == 5) {
                    i4 = 7;
                }
                try {
                    hw6Var.getMessagesStorage().b.executeFast("DELETE FROM web_recent_v3 WHERE id = '" + document3.id + "' AND type = " + i4).stepThis().dispose();
                    return;
                } catch (Exception e2) {
                    ve4.g(e2, true);
                    return;
                }
            case 7:
                hw6 hw6Var2 = (hw6) obj2;
                TL_account.TL_emojiStatuses tL_emojiStatuses = (TL_account.TL_emojiStatuses) obj;
                try {
                    hw6Var2.getMessagesStorage().b.executeFast("DELETE FROM emoji_statuses WHERE type = " + ((int) b2)).stepThis().dispose();
                    SQLitePreparedStatement executeFast2 = hw6Var2.getMessagesStorage().b.executeFast("INSERT INTO emoji_statuses VALUES(?, ?)");
                    executeFast2.requery();
                    NativeByteBuffer nativeByteBuffer2 = new NativeByteBuffer(tL_emojiStatuses.getObjectSize());
                    tL_emojiStatuses.serializeToStream(nativeByteBuffer2);
                    executeFast2.bindByteBuffer(1, nativeByteBuffer2);
                    executeFast2.bindInteger(2, b2);
                    executeFast2.step();
                    nativeByteBuffer2.reuse();
                    executeFast2.dispose();
                } catch (Exception e3) {
                    ve4.g(e3, true);
                }
                hw6Var2.I0[b2] = false;
                return;
            case 8:
                hw6 hw6Var3 = (hw6) obj2;
                TLRPC.StickerSet stickerSet = (TLRPC.StickerSet) obj;
                hw6Var3.U.l(stickerSet.id);
                hw6Var3.d1(this.b, false, true, false, new fv6(hw6Var3, stickerSet, (byte) 1));
                return;
            case 9:
                Pair pair = (Pair) obj;
                ((c47) obj2).b.i.n(((Integer) pair.first).intValue(), (s37) pair.second, b2);
                return;
            case 10:
                zg7 zg7Var = (zg7) obj2;
                eq2 eq2Var = (eq2) obj;
                if (eq2Var != null) {
                    eq2Var.a(Integer.valueOf(b2), null);
                }
                zg7Var.getNotificationCenter().k(2, 8192);
                return;
            case 11:
                ArrayList arrayList2 = (ArrayList) obj;
                ms3 downloadController = ((pj7) obj2).getDownloadController();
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
                            str2 = qe4.s(null, (TLRPC.Document) tLObject);
                            photoSize = null;
                        } else if (tLObject instanceof TLRPC.Photo) {
                            TLRPC.PhotoSize x = qe4.x(((TLRPC.Photo) tLObject).sizes, ol.Z0(false), false, null, false);
                            photoSize = x;
                            str2 = qe4.s(null, x);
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
                                downloadController.getFileLoader().X(dr5.i(photoSize, photo), ns3Var.f, null, 0, i3);
                            } else if (tLObject2 instanceof TLRPC.Document) {
                                TLRPC.Document document4 = (TLRPC.Document) tLObject2;
                                qe4 fileLoader = downloadController.getFileLoader();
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
                pj7 pj7Var = (pj7) obj2;
                pj7Var.f1((TLRPC.messages_Dialogs) obj, b2);
                try {
                    pj7Var.a.c(new lh7(pj7Var, (byte) 24));
                    return;
                } catch (Exception e4) {
                    pj7Var.p(e4, true);
                    return;
                }
            case 13:
                ((b68) obj2).x1((z3a) obj, b2);
                return;
            default:
                jl0 jl0Var = (jl0) obj;
                ur9 ur9Var = ((pr9) obj2).a;
                if (ur9Var.E != null) {
                    ur9.c(jl0Var.b, "");
                    ((in9) ur9Var.E).c(jl0Var, b2);
                    return;
                }
                return;
        }
    }

    public le4(Object obj, Object obj2, int i, byte b) {
        this.a = b;
        this.c = obj;
        this.d = obj2;
        this.b = i;
    }
}
