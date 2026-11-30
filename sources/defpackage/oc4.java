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
public final class oc4 implements Runnable {
    public final byte a;
    public final byte b;
    public final Object c;
    public final Object d;

    public oc4(Object obj, int i, Object obj2, byte b) {
        this.a = b;
        this.c = obj;
        this.b = i;
        this.d = obj2;
    }

    @Override
    public final void run() {
        int P;
        int i;
        vn5 vn5Var;
        io5 io5Var;
        TLRPC.Document document;
        z0a z0aVar;
        g0d g0dVar;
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
                tc4 tc4Var = (tc4) obj2;
                String str3 = (String) obj;
                dc4 dc4Var = (dc4) tc4Var.w.get(str3);
                if (dc4Var != null && dc4Var.W0 != (P = tc4Var.P(b2))) {
                    dc4Var.W0 = P;
                    vc4 vc4Var = dc4Var.e1;
                    ((ArrayList) vc4Var.d).remove(dc4Var);
                    vc4Var.a(dc4Var);
                    vc4Var.b(false);
                    StringBuilder p = km8.p("update priority ", str3, " position in queue ");
                    p.append(((ArrayList) dc4Var.e1.d).indexOf(dc4Var));
                    p.append(" account=");
                    b00.q(tc4Var.currentAccount, p);
                    return;
                }
                return;
            case 1:
                ((sw8) ((hf3) obj2).c).f(b2, (Serializable) obj);
                return;
            case 2:
                wr3 wr3Var = (wr3) obj2;
                ((xr3) obj).n(wr3Var.a, wr3Var.b, b2);
                return;
            case 3:
                ho5 ho5Var = (ho5) obj2;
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
                    if (A != 0 && (vn5Var = (vn5) ho5Var.k.get(A)) != null && (io5Var = vn5Var.i) != null) {
                        TLRPC.TL_fileLocationToBeDeprecated tL_fileLocationToBeDeprecated = io5Var.f;
                        if (tL_fileLocationToBeDeprecated != null) {
                            str = vn5Var.g;
                            document = null;
                            z0aVar = null;
                            g0dVar = null;
                            fileLocation = tL_fileLocationToBeDeprecated;
                        } else {
                            TLRPC.Document document2 = io5Var.i;
                            if (document2 != null) {
                                z0aVar = null;
                                g0dVar = null;
                                fileLocation = null;
                                str = 0;
                                document = document2;
                            } else {
                                z0a z0aVar2 = io5Var.h;
                                if (z0aVar2 != null) {
                                    document = null;
                                    g0dVar = null;
                                    fileLocation = null;
                                    str = 0;
                                    z0aVar = z0aVar2;
                                } else {
                                    g0d g0dVar2 = io5Var.v;
                                    if (g0dVar2 != null) {
                                        g0dVar = g0dVar2;
                                        document = null;
                                        z0aVar = null;
                                        fileLocation = null;
                                    } else {
                                        document = null;
                                        z0aVar = null;
                                        g0dVar = null;
                                        fileLocation = null;
                                    }
                                    str = fileLocation;
                                }
                            }
                        }
                        tc4.H(vn5Var.o).i(this.b, document, z0aVar, g0dVar, fileLocation, str);
                    }
                }
                return;
            case 4:
                ho5 ho5Var2 = (ho5) obj2;
                yn5 yn5Var = (yn5) obj;
                LinkedList linkedList = ho5Var2.B;
                HashMap hashMap = ho5Var2.C;
                if (yn5Var != null) {
                    File file2 = yn5Var.b;
                    ho5Var2.E--;
                    int i6 = yn5Var.h;
                    String str4 = yn5Var.a;
                    if (b2 == 1) {
                        if (yn5Var.f) {
                            yn5 yn5Var2 = new yn5(ho5Var2, yn5Var.a, file2, yn5Var.c, yn5Var.h);
                            ho5Var2 = ho5Var2;
                            sh5 sh5Var = new sh5(ho5Var2, yn5Var2, (byte) 5);
                            ho5Var2.D.put(str4, sh5Var);
                            gl.e3(sh5Var, 1000L);
                        } else {
                            hashMap.remove(str4);
                            ep7.f(i6).k(137, str4, 0);
                        }
                    } else if (b2 == 2) {
                        hashMap.remove(str4);
                        File file3 = new File(tc4.A(4), Utilities.a(str4) + "." + yn5Var.c);
                        if (file2.renameTo(file3)) {
                            file = file3.toString();
                        } else {
                            file = file2.toString();
                        }
                        ep7.f(i6).k(136, str4, file);
                    }
                }
                while (ho5Var2.E < 2 && !linkedList.isEmpty()) {
                    ((yn5) linkedList.poll()).executeOnExecutor(AsyncTask.THREAD_POOL_EXECUTOR, null, null, null);
                    ho5Var2.E++;
                }
                return;
            case 5:
                me6 me6Var = (me6) obj2;
                le6 le6Var = (le6) obj;
                try {
                    if (b2 == 2) {
                        me6Var.getMessagesStorage().b.executeFast("DELETE FROM sharing_locations WHERE 1").stepThis().dispose();
                    } else if (b2 == 1) {
                        if (le6Var != null) {
                            me6Var.getMessagesStorage().b.executeFast("DELETE FROM sharing_locations WHERE uid = " + le6Var.a).stepThis().dispose();
                        } else {
                            return;
                        }
                    } else if (le6Var != null) {
                        SQLitePreparedStatement executeFast = me6Var.getMessagesStorage().b.executeFast("REPLACE INTO sharing_locations VALUES(?, ?, ?, ?, ?, ?)");
                        executeFast.requery();
                        NativeByteBuffer nativeByteBuffer = new NativeByteBuffer(le6Var.h.k.getObjectSize());
                        le6Var.h.k.serializeToStream(nativeByteBuffer);
                        executeFast.bindLong(1, le6Var.a);
                        executeFast.bindInteger(2, le6Var.b);
                        executeFast.bindInteger(3, le6Var.c);
                        executeFast.bindInteger(4, le6Var.d);
                        executeFast.bindByteBuffer(5, nativeByteBuffer);
                        executeFast.bindInteger(6, le6Var.f);
                        executeFast.step();
                        executeFast.dispose();
                        nativeByteBuffer.reuse();
                    } else {
                        return;
                    }
                    return;
                } catch (Exception e) {
                    yc4.g(e, true);
                    return;
                }
            case 6:
                ot6 ot6Var = (ot6) obj2;
                TLRPC.Document document3 = (TLRPC.Document) obj;
                if (b2 == 0) {
                    i4 = 3;
                } else if (b2 == 1) {
                    i4 = 4;
                } else if (b2 == 5) {
                    i4 = 7;
                }
                try {
                    ot6Var.getMessagesStorage().b.executeFast("DELETE FROM web_recent_v3 WHERE id = '" + document3.id + "' AND type = " + i4).stepThis().dispose();
                    return;
                } catch (Exception e2) {
                    yc4.g(e2, true);
                    return;
                }
            case 7:
                ot6 ot6Var2 = (ot6) obj2;
                TL_account.TL_emojiStatuses tL_emojiStatuses = (TL_account.TL_emojiStatuses) obj;
                try {
                    ot6Var2.getMessagesStorage().b.executeFast("DELETE FROM emoji_statuses WHERE type = " + ((int) b2)).stepThis().dispose();
                    SQLitePreparedStatement executeFast2 = ot6Var2.getMessagesStorage().b.executeFast("INSERT INTO emoji_statuses VALUES(?, ?)");
                    executeFast2.requery();
                    NativeByteBuffer nativeByteBuffer2 = new NativeByteBuffer(tL_emojiStatuses.getObjectSize());
                    tL_emojiStatuses.serializeToStream(nativeByteBuffer2);
                    executeFast2.bindByteBuffer(1, nativeByteBuffer2);
                    executeFast2.bindInteger(2, b2);
                    executeFast2.step();
                    nativeByteBuffer2.reuse();
                    executeFast2.dispose();
                } catch (Exception e3) {
                    yc4.g(e3, true);
                }
                ot6Var2.I0[b2] = false;
                return;
            case 8:
                ot6 ot6Var3 = (ot6) obj2;
                TLRPC.StickerSet stickerSet = (TLRPC.StickerSet) obj;
                ot6Var3.U.l(stickerSet.id);
                ot6Var3.d1(this.b, false, true, false, new ms6(ot6Var3, stickerSet, (byte) 1));
                return;
            case 9:
                Pair pair = (Pair) obj;
                ((j17) obj2).b.i.n(((Integer) pair.first).intValue(), (z07) pair.second, b2);
                return;
            case 10:
                ce7 ce7Var = (ce7) obj2;
                xo2 xo2Var = (xo2) obj;
                if (xo2Var != null) {
                    xo2Var.a(Integer.valueOf(b2), null);
                }
                ce7Var.getNotificationCenter().k(2, 8192);
                return;
            case 11:
                rg7 rg7Var = (rg7) obj2;
                rg7Var.f1((TLRPC.messages_Dialogs) obj, b2);
                try {
                    rg7Var.a.c(new pe7(rg7Var, (byte) 24));
                    return;
                } catch (Exception e4) {
                    rg7Var.p(e4, true);
                    return;
                }
            case 12:
                ArrayList arrayList2 = (ArrayList) obj;
                vq3 downloadController = ((rg7) obj2).getDownloadController();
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
                        wq3 wq3Var = (wq3) arrayList2.get(i7);
                        TLObject tLObject = wq3Var.a;
                        if (tLObject instanceof TLRPC.Document) {
                            str2 = tc4.s(null, (TLRPC.Document) tLObject);
                            photoSize = null;
                        } else if (tLObject instanceof TLRPC.Photo) {
                            TLRPC.PhotoSize x = tc4.x(((TLRPC.Photo) tLObject).sizes, gl.Z0(false), false, null, false);
                            photoSize = x;
                            str2 = tc4.s(null, x);
                        } else {
                            str2 = null;
                            photoSize = null;
                        }
                        if (str2 != null && !hashMap2.containsKey(str2)) {
                            TLObject tLObject2 = wq3Var.a;
                            if (photoSize != null) {
                                TLRPC.Photo photo = (TLRPC.Photo) tLObject2;
                                if (wq3Var.d) {
                                    i3 = 2;
                                } else if (wq3Var.e) {
                                    i3 = 1;
                                } else {
                                    i3 = 0;
                                }
                                downloadController.getFileLoader().W(io5.i(photoSize, photo), wq3Var.f, null, 0, i3);
                            } else if (tLObject2 instanceof TLRPC.Document) {
                                TLRPC.Document document4 = (TLRPC.Document) tLObject2;
                                tc4 fileLoader = downloadController.getFileLoader();
                                String str5 = wq3Var.f;
                                if (wq3Var.d) {
                                    i2 = 2;
                                } else {
                                    i2 = 0;
                                }
                                fileLoader.Y(document4, str5, 0, i2);
                            }
                            arrayList.add(wq3Var);
                            hashMap2.put(str2, wq3Var);
                            downloadController.h.put(new Pair(Long.valueOf(wq3Var.c), Integer.valueOf(wq3Var.b)), wq3Var);
                        }
                    }
                    return;
                }
                return;
            case 13:
                ((z28) obj2).w1((z0a) obj, b2);
                return;
            default:
                mk0 mk0Var = (mk0) obj;
                so9 so9Var = ((no9) obj2).a;
                if (so9Var.E != null) {
                    so9.c(mk0Var.b, "");
                    ((hk9) so9Var.E).c(mk0Var, b2);
                    return;
                }
                return;
        }
    }

    public oc4(Object obj, Object obj2, int i, byte b) {
        this.a = b;
        this.c = obj;
        this.d = obj2;
        this.b = i;
    }
}
