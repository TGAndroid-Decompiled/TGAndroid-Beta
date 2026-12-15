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
public final class rf4 implements Runnable {
    public final byte a;
    public final byte b;
    public final Object c;
    public final Object d;

    public rf4(Object obj, int i, Object obj2, byte b) {
        this.a = b;
        this.c = obj;
        this.b = i;
        this.d = obj2;
    }

    @Override
    public final void run() {
        int Q;
        int i;
        ft5 ft5Var;
        st5 st5Var;
        TLRPC.Document document;
        k7a k7aVar;
        k8d k8dVar;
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
                wf4 wf4Var = (wf4) obj2;
                String str3 = (String) obj;
                gf4 gf4Var = (gf4) wf4Var.w.get(str3);
                if (gf4Var != null && gf4Var.W0 != (Q = wf4Var.Q(b2))) {
                    gf4Var.W0 = Q;
                    yf4 yf4Var = gf4Var.e1;
                    ((ArrayList) yf4Var.d).remove(gf4Var);
                    yf4Var.a(gf4Var);
                    yf4Var.b(false);
                    StringBuilder p = ct8.p("update priority ", str3, " position in queue ");
                    p.append(((ArrayList) gf4Var.e1.d).indexOf(gf4Var));
                    p.append(" account=");
                    o40.q(wf4Var.currentAccount, p);
                    return;
                }
                return;
            case 1:
                ((r39) ((sh3) obj2).c).i(b2, (Serializable) obj);
                return;
            case 2:
                lu3 lu3Var = (lu3) obj2;
                ((mu3) obj).n(lu3Var.a, lu3Var.b, b2);
                return;
            case 3:
                rt5 rt5Var = (rt5) obj2;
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
                    if (A != 0 && (ft5Var = (ft5) rt5Var.k.get(A)) != null && (st5Var = ft5Var.i) != null) {
                        TLRPC.TL_fileLocationToBeDeprecated tL_fileLocationToBeDeprecated = st5Var.f;
                        if (tL_fileLocationToBeDeprecated != null) {
                            str = ft5Var.g;
                            document = null;
                            k7aVar = null;
                            k8dVar = null;
                            fileLocation = tL_fileLocationToBeDeprecated;
                        } else {
                            TLRPC.Document document2 = st5Var.i;
                            if (document2 != null) {
                                k7aVar = null;
                                k8dVar = null;
                                fileLocation = null;
                                str = 0;
                                document = document2;
                            } else {
                                k7a k7aVar2 = st5Var.h;
                                if (k7aVar2 != null) {
                                    document = null;
                                    k8dVar = null;
                                    fileLocation = null;
                                    str = 0;
                                    k7aVar = k7aVar2;
                                } else {
                                    k8d k8dVar2 = st5Var.v;
                                    if (k8dVar2 != null) {
                                        k8dVar = k8dVar2;
                                        document = null;
                                        k7aVar = null;
                                        fileLocation = null;
                                    } else {
                                        document = null;
                                        k7aVar = null;
                                        k8dVar = null;
                                        fileLocation = null;
                                    }
                                    str = fileLocation;
                                }
                            }
                        }
                        wf4.H(ft5Var.o).i(this.b, document, k7aVar, k8dVar, fileLocation, str);
                    }
                }
                return;
            case 4:
                rt5 rt5Var2 = (rt5) obj2;
                it5 it5Var = (it5) obj;
                LinkedList linkedList = rt5Var2.B;
                HashMap hashMap = rt5Var2.C;
                if (it5Var != null) {
                    File file2 = it5Var.b;
                    rt5Var2.E--;
                    int i6 = it5Var.h;
                    String str4 = it5Var.a;
                    if (b2 == 1) {
                        if (it5Var.f) {
                            it5 it5Var2 = new it5(rt5Var2, it5Var.a, file2, it5Var.c, it5Var.h);
                            rt5Var2 = rt5Var2;
                            rj5 rj5Var = new rj5(rt5Var2, it5Var2, (byte) 9);
                            rt5Var2.D.put(str4, rj5Var);
                            bm.g3(rj5Var, 1000L);
                        } else {
                            hashMap.remove(str4);
                            rv7.f(i6).k(139, str4, 0);
                        }
                    } else if (b2 == 2) {
                        hashMap.remove(str4);
                        File file3 = new File(wf4.A(4), Utilities.a(str4) + "." + it5Var.c);
                        if (file2.renameTo(file3)) {
                            file = file3.toString();
                        } else {
                            file = file2.toString();
                        }
                        rv7.f(i6).k(138, str4, file);
                    }
                }
                while (rt5Var2.E < 2 && !linkedList.isEmpty()) {
                    ((it5) linkedList.poll()).executeOnExecutor(AsyncTask.THREAD_POOL_EXECUTOR, null, null, null);
                    rt5Var2.E++;
                }
                return;
            case 5:
                bk6 bk6Var = (bk6) obj2;
                ak6 ak6Var = (ak6) obj;
                try {
                    if (b2 == 2) {
                        bk6Var.getMessagesStorage().b.executeFast("DELETE FROM sharing_locations WHERE 1").stepThis().dispose();
                    } else if (b2 == 1) {
                        if (ak6Var != null) {
                            bk6Var.getMessagesStorage().b.executeFast("DELETE FROM sharing_locations WHERE uid = " + ak6Var.a).stepThis().dispose();
                        } else {
                            return;
                        }
                    } else if (ak6Var != null) {
                        SQLitePreparedStatement executeFast = bk6Var.getMessagesStorage().b.executeFast("REPLACE INTO sharing_locations VALUES(?, ?, ?, ?, ?, ?)");
                        executeFast.requery();
                        NativeByteBuffer nativeByteBuffer = new NativeByteBuffer(ak6Var.h.k.getObjectSize());
                        ak6Var.h.k.serializeToStream(nativeByteBuffer);
                        executeFast.bindLong(1, ak6Var.a);
                        executeFast.bindInteger(2, ak6Var.b);
                        executeFast.bindInteger(3, ak6Var.c);
                        executeFast.bindInteger(4, ak6Var.d);
                        executeFast.bindByteBuffer(5, nativeByteBuffer);
                        executeFast.bindInteger(6, ak6Var.f);
                        executeFast.step();
                        executeFast.dispose();
                        nativeByteBuffer.reuse();
                    } else {
                        return;
                    }
                    return;
                } catch (Exception e) {
                    bg4.g(e, true);
                    return;
                }
            case 6:
                py6 py6Var = (py6) obj2;
                TLRPC.Document document3 = (TLRPC.Document) obj;
                if (b2 == 0) {
                    i4 = 3;
                } else if (b2 == 1) {
                    i4 = 4;
                } else if (b2 == 5) {
                    i4 = 7;
                }
                try {
                    py6Var.getMessagesStorage().b.executeFast("DELETE FROM web_recent_v3 WHERE id = '" + document3.id + "' AND type = " + i4).stepThis().dispose();
                    return;
                } catch (Exception e2) {
                    bg4.g(e2, true);
                    return;
                }
            case 7:
                py6 py6Var2 = (py6) obj2;
                TL_account.TL_emojiStatuses tL_emojiStatuses = (TL_account.TL_emojiStatuses) obj;
                try {
                    py6Var2.getMessagesStorage().b.executeFast("DELETE FROM emoji_statuses WHERE type = " + ((int) b2)).stepThis().dispose();
                    SQLitePreparedStatement executeFast2 = py6Var2.getMessagesStorage().b.executeFast("INSERT INTO emoji_statuses VALUES(?, ?)");
                    executeFast2.requery();
                    NativeByteBuffer nativeByteBuffer2 = new NativeByteBuffer(tL_emojiStatuses.getObjectSize());
                    tL_emojiStatuses.serializeToStream(nativeByteBuffer2);
                    executeFast2.bindByteBuffer(1, nativeByteBuffer2);
                    executeFast2.bindInteger(2, b2);
                    executeFast2.step();
                    nativeByteBuffer2.reuse();
                    executeFast2.dispose();
                } catch (Exception e3) {
                    bg4.g(e3, true);
                }
                py6Var2.I0[b2] = false;
                return;
            case 8:
                py6 py6Var3 = (py6) obj2;
                TLRPC.StickerSet stickerSet = (TLRPC.StickerSet) obj;
                py6Var3.U.l(stickerSet.id);
                py6Var3.d1(this.b, false, true, false, new nx6(py6Var3, stickerSet, (byte) 1));
                return;
            case 9:
                Pair pair = (Pair) obj;
                ((j67) obj2).b.i.n(((Integer) pair.first).intValue(), (z57) pair.second, b2);
                return;
            case 10:
                lj7 lj7Var = (lj7) obj2;
                zq2 zq2Var = (zq2) obj;
                if (zq2Var != null) {
                    zq2Var.a(Integer.valueOf(b2), null);
                }
                lj7Var.getNotificationCenter().k(2, 8192);
                return;
            case 11:
                zl7 zl7Var = (zl7) obj2;
                zl7Var.i1((TLRPC.messages_Dialogs) obj, b2);
                try {
                    zl7Var.a.b(new xj7(zl7Var, (byte) 26));
                    return;
                } catch (Exception e4) {
                    zl7Var.p(e4, true);
                    return;
                }
            case 12:
                ArrayList arrayList2 = (ArrayList) obj;
                kt3 downloadController = ((zl7) obj2).getDownloadController();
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
                        lt3 lt3Var = (lt3) arrayList2.get(i7);
                        TLObject tLObject = lt3Var.a;
                        if (tLObject instanceof TLRPC.Document) {
                            str2 = wf4.s(null, (TLRPC.Document) tLObject);
                            photoSize = null;
                        } else if (tLObject instanceof TLRPC.Photo) {
                            TLRPC.PhotoSize x = wf4.x(((TLRPC.Photo) tLObject).sizes, bm.a1(false), false, null, false);
                            photoSize = x;
                            str2 = wf4.s(null, x);
                        } else {
                            str2 = null;
                            photoSize = null;
                        }
                        if (str2 != null && !hashMap2.containsKey(str2)) {
                            TLObject tLObject2 = lt3Var.a;
                            if (photoSize != null) {
                                TLRPC.Photo photo = (TLRPC.Photo) tLObject2;
                                if (lt3Var.d) {
                                    i3 = 2;
                                } else if (lt3Var.e) {
                                    i3 = 1;
                                } else {
                                    i3 = 0;
                                }
                                downloadController.getFileLoader().X(st5.i(photoSize, photo), lt3Var.f, null, 0, i3);
                            } else if (tLObject2 instanceof TLRPC.Document) {
                                TLRPC.Document document4 = (TLRPC.Document) tLObject2;
                                wf4 fileLoader = downloadController.getFileLoader();
                                String str5 = lt3Var.f;
                                if (lt3Var.d) {
                                    i2 = 2;
                                } else {
                                    i2 = 0;
                                }
                                fileLoader.Z(document4, str5, 0, i2);
                            }
                            arrayList.add(lt3Var);
                            hashMap2.put(str2, lt3Var);
                            downloadController.h.put(new Pair(Long.valueOf(lt3Var.c), Integer.valueOf(lt3Var.b)), lt3Var);
                        }
                    }
                    return;
                }
                return;
            case 13:
                ((r98) obj2).y1((k7a) obj, b2);
                return;
            default:
                wl0 wl0Var = (wl0) obj;
                fv9 fv9Var = ((av9) obj2).a;
                if (fv9Var.E != null) {
                    fv9.c(wl0Var.b, "");
                    ((tq9) fv9Var.E).c(wl0Var, b2);
                    return;
                }
                return;
        }
    }

    public rf4(Object obj, Object obj2, int i, byte b) {
        this.a = b;
        this.c = obj;
        this.d = obj2;
        this.b = i;
    }
}
