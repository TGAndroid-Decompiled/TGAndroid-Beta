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
public final class vc4 implements Runnable {
    public final byte a;
    public final byte b;
    public final Object c;
    public final Object d;

    public vc4(Object obj, int i, Object obj2, byte b) {
        this.a = b;
        this.c = obj;
        this.b = i;
        this.d = obj2;
    }

    @Override
    public final void run() {
        int O;
        int i;
        ro5 ro5Var;
        ep5 ep5Var;
        TLRPC.Document document;
        h1a h1aVar;
        r0d r0dVar;
        TLRPC.FileLocation fileLocation;
        h1a h1aVar2;
        String str;
        r0d r0dVar2;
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
                ad4 ad4Var = (ad4) obj2;
                String str3 = (String) obj;
                kc4 kc4Var = (kc4) ad4Var.w.get(str3);
                if (kc4Var != null && kc4Var.W0 != (O = ad4Var.O(b2))) {
                    kc4Var.W0 = O;
                    cd4 cd4Var = kc4Var.e1;
                    ((ArrayList) cd4Var.d).remove(kc4Var);
                    cd4Var.a(kc4Var);
                    cd4Var.b(false);
                    StringBuilder p = um8.p("update priority ", str3, " position in queue ");
                    p.append(((ArrayList) kc4Var.e1.d).indexOf(kc4Var));
                    p.append(" account=");
                    b10.q(ad4Var.currentAccount, p);
                    return;
                }
                return;
            case 1:
                ((cx8) ((gg3) obj2).c).f(b2, (Serializable) obj);
                return;
            case 2:
                us3 us3Var = (us3) obj2;
                ((vs3) obj).n(us3Var.a, us3Var.b, b2);
                return;
            case 3:
                dp5 dp5Var = (dp5) obj2;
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
                    if (A != 0 && (ro5Var = (ro5) dp5Var.k.get(A)) != null && (ep5Var = ro5Var.i) != null) {
                        TLRPC.TL_fileLocationToBeDeprecated tL_fileLocationToBeDeprecated = ep5Var.f;
                        if (tL_fileLocationToBeDeprecated != null) {
                            str = ro5Var.g;
                            fileLocation = tL_fileLocationToBeDeprecated;
                            document = null;
                            h1aVar = null;
                            r0dVar2 = null;
                        } else {
                            TLRPC.Document document2 = ep5Var.i;
                            if (document2 != null) {
                                document = document2;
                                h1aVar = null;
                            } else {
                                h1a h1aVar3 = ep5Var.h;
                                if (h1aVar3 != null) {
                                    h1aVar = h1aVar3;
                                    document = null;
                                    h1aVar2 = null;
                                    fileLocation = h1aVar2;
                                    r0dVar = h1aVar2;
                                    str = fileLocation;
                                    r0dVar2 = r0dVar;
                                } else {
                                    r0d r0dVar3 = ep5Var.v;
                                    if (r0dVar3 != null) {
                                        r0dVar = r0dVar3;
                                        document = null;
                                        h1aVar = null;
                                        fileLocation = null;
                                        str = fileLocation;
                                        r0dVar2 = r0dVar;
                                    } else {
                                        document = null;
                                        h1aVar = null;
                                    }
                                }
                            }
                            h1aVar2 = h1aVar;
                            fileLocation = h1aVar2;
                            r0dVar = h1aVar2;
                            str = fileLocation;
                            r0dVar2 = r0dVar;
                        }
                        ad4.G(ro5Var.o).h(this.b, document, h1aVar, r0dVar2, fileLocation, str);
                    }
                }
                return;
            case 4:
                dp5 dp5Var2 = (dp5) obj2;
                uo5 uo5Var = (uo5) obj;
                LinkedList linkedList = dp5Var2.B;
                HashMap hashMap = dp5Var2.C;
                if (uo5Var != null) {
                    File file2 = uo5Var.b;
                    dp5Var2.E--;
                    int i6 = uo5Var.h;
                    String str4 = uo5Var.a;
                    if (b2 == 1) {
                        if (uo5Var.f) {
                            uo5 uo5Var2 = new uo5(dp5Var2, uo5Var.a, file2, uo5Var.c, uo5Var.h);
                            dp5Var2 = dp5Var2;
                            hi5 hi5Var = new hi5(dp5Var2, uo5Var2, (byte) 6);
                            dp5Var2.D.put(str4, hi5Var);
                            hm.d3(hi5Var, 1000L);
                        } else {
                            hashMap.remove(str4);
                            op7.f(i6).k(137, str4, 0);
                        }
                    } else if (b2 == 2) {
                        hashMap.remove(str4);
                        File file3 = new File(ad4.z(4), Utilities.a(str4) + "." + uo5Var.c);
                        if (file2.renameTo(file3)) {
                            file = file3.toString();
                        } else {
                            file = file2.toString();
                        }
                        op7.f(i6).k(136, str4, file);
                    }
                }
                while (dp5Var2.E < 2 && !linkedList.isEmpty()) {
                    ((uo5) linkedList.poll()).executeOnExecutor(AsyncTask.THREAD_POOL_EXECUTOR, null, null, null);
                    dp5Var2.E++;
                }
                return;
            case 5:
                hf6 hf6Var = (hf6) obj2;
                gf6 gf6Var = (gf6) obj;
                try {
                    if (b2 == 2) {
                        hf6Var.getMessagesStorage().b.executeFast("DELETE FROM sharing_locations WHERE 1").stepThis().dispose();
                    } else if (b2 == 1) {
                        if (gf6Var != null) {
                            hf6Var.getMessagesStorage().b.executeFast("DELETE FROM sharing_locations WHERE uid = " + gf6Var.a).stepThis().dispose();
                        } else {
                            return;
                        }
                    } else if (gf6Var != null) {
                        SQLitePreparedStatement executeFast = hf6Var.getMessagesStorage().b.executeFast("REPLACE INTO sharing_locations VALUES(?, ?, ?, ?, ?, ?)");
                        executeFast.requery();
                        NativeByteBuffer nativeByteBuffer = new NativeByteBuffer(gf6Var.h.k.getObjectSize());
                        gf6Var.h.k.serializeToStream(nativeByteBuffer);
                        executeFast.bindLong(1, gf6Var.a);
                        executeFast.bindInteger(2, gf6Var.b);
                        executeFast.bindInteger(3, gf6Var.c);
                        executeFast.bindInteger(4, gf6Var.d);
                        executeFast.bindByteBuffer(5, nativeByteBuffer);
                        executeFast.bindInteger(6, gf6Var.f);
                        executeFast.step();
                        executeFast.dispose();
                        nativeByteBuffer.reuse();
                    } else {
                        return;
                    }
                    return;
                } catch (Exception e) {
                    fd4.g(e, true);
                    return;
                }
            case 6:
                iu6 iu6Var = (iu6) obj2;
                TLRPC.Document document3 = (TLRPC.Document) obj;
                if (b2 == 0) {
                    i4 = 3;
                } else if (b2 == 1) {
                    i4 = 4;
                } else if (b2 == 5) {
                    i4 = 7;
                }
                try {
                    iu6Var.getMessagesStorage().b.executeFast("DELETE FROM web_recent_v3 WHERE id = '" + document3.id + "' AND type = " + i4).stepThis().dispose();
                    return;
                } catch (Exception e2) {
                    fd4.g(e2, true);
                    return;
                }
            case 7:
                iu6 iu6Var2 = (iu6) obj2;
                TL_account.TL_emojiStatuses tL_emojiStatuses = (TL_account.TL_emojiStatuses) obj;
                try {
                    iu6Var2.getMessagesStorage().b.executeFast("DELETE FROM emoji_statuses WHERE type = " + ((int) b2)).stepThis().dispose();
                    SQLitePreparedStatement executeFast2 = iu6Var2.getMessagesStorage().b.executeFast("INSERT INTO emoji_statuses VALUES(?, ?)");
                    executeFast2.requery();
                    NativeByteBuffer nativeByteBuffer2 = new NativeByteBuffer(tL_emojiStatuses.getObjectSize());
                    tL_emojiStatuses.serializeToStream(nativeByteBuffer2);
                    executeFast2.bindByteBuffer(1, nativeByteBuffer2);
                    executeFast2.bindInteger(2, b2);
                    executeFast2.step();
                    nativeByteBuffer2.reuse();
                    executeFast2.dispose();
                } catch (Exception e3) {
                    fd4.g(e3, true);
                }
                iu6Var2.I0[b2] = false;
                return;
            case 8:
                iu6 iu6Var3 = (iu6) obj2;
                TLRPC.StickerSet stickerSet = (TLRPC.StickerSet) obj;
                iu6Var3.U.l(stickerSet.id);
                iu6Var3.d1(this.b, false, true, false, new gt6(iu6Var3, stickerSet, (byte) 1));
                return;
            case 9:
                Pair pair = (Pair) obj;
                ((c27) obj2).b.i.n(((Integer) pair.first).intValue(), (s17) pair.second, b2);
                return;
            case 10:
                ye7 ye7Var = (ye7) obj2;
                up2 up2Var = (up2) obj;
                if (up2Var != null) {
                    up2Var.a(Integer.valueOf(b2), null);
                }
                ye7Var.getNotificationCenter().k(2, 8192);
                return;
            case 11:
                nh7 nh7Var = (nh7) obj2;
                nh7Var.f1((TLRPC.messages_Dialogs) obj, b2);
                try {
                    nh7Var.a.c(new lf7(nh7Var, (byte) 24));
                    return;
                } catch (Exception e4) {
                    nh7Var.p(e4, true);
                    return;
                }
            case 12:
                ArrayList arrayList2 = (ArrayList) obj;
                sr3 downloadController = ((nh7) obj2).getDownloadController();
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
                        tr3 tr3Var = (tr3) arrayList2.get(i7);
                        TLObject tLObject = tr3Var.a;
                        if (tLObject instanceof TLRPC.Document) {
                            str2 = ad4.r(null, (TLRPC.Document) tLObject);
                            photoSize = null;
                        } else if (tLObject instanceof TLRPC.Photo) {
                            TLRPC.PhotoSize w = ad4.w(((TLRPC.Photo) tLObject).sizes, hm.Y0(false), false, null, false);
                            photoSize = w;
                            str2 = ad4.r(null, w);
                        } else {
                            str2 = null;
                            photoSize = null;
                        }
                        if (str2 != null && !hashMap2.containsKey(str2)) {
                            TLObject tLObject2 = tr3Var.a;
                            if (photoSize != null) {
                                TLRPC.Photo photo = (TLRPC.Photo) tLObject2;
                                if (tr3Var.d) {
                                    i3 = 2;
                                } else if (tr3Var.e) {
                                    i3 = 1;
                                } else {
                                    i3 = 0;
                                }
                                downloadController.getFileLoader().V(ep5.i(photoSize, photo), tr3Var.f, null, 0, i3);
                            } else if (tLObject2 instanceof TLRPC.Document) {
                                TLRPC.Document document4 = (TLRPC.Document) tLObject2;
                                ad4 fileLoader = downloadController.getFileLoader();
                                String str5 = tr3Var.f;
                                if (tr3Var.d) {
                                    i2 = 2;
                                } else {
                                    i2 = 0;
                                }
                                fileLoader.X(document4, str5, 0, i2);
                            }
                            arrayList.add(tr3Var);
                            hashMap2.put(str2, tr3Var);
                            downloadController.h.put(new Pair(Long.valueOf(tr3Var.c), Integer.valueOf(tr3Var.b)), tr3Var);
                        }
                    }
                    return;
                }
                return;
            case 13:
                ((j38) obj2).x1((h1a) obj, b2);
                return;
            default:
                ml0 ml0Var = (ml0) obj;
                cp9 cp9Var = ((xo9) obj2).a;
                if (cp9Var.E != null) {
                    cp9.c(ml0Var.b, "");
                    ((rk9) cp9Var.E).c(ml0Var, b2);
                    return;
                }
                return;
        }
    }

    public vc4(Object obj, Object obj2, int i, byte b) {
        this.a = b;
        this.c = obj;
        this.d = obj2;
        this.b = i;
    }
}
