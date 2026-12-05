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
public final class ue4 implements Runnable {
    public final byte a;
    public final byte b;
    public final Object c;
    public final Object d;

    public ue4(Object obj, int i, Object obj2, byte b) {
        this.a = b;
        this.c = obj;
        this.b = i;
        this.d = obj2;
    }

    @Override
    public final void run() {
        int Q;
        int i;
        yq5 yq5Var;
        lr5 lr5Var;
        TLRPC.Document document;
        h5a h5aVar;
        q5d q5dVar;
        TLRPC.FileLocation fileLocation;
        h5a h5aVar2;
        String str;
        q5d q5dVar2;
        String file;
        ArrayList arrayList;
        String str2;
        TLRPC.PhotoSize photoSize;
        int i2;
        int i3;
        byte b = this.a;
        int i4 = 7;
        byte b2 = this.b;
        Object obj = this.d;
        Object obj2 = this.c;
        switch (b) {
            case 0:
                ze4 ze4Var = (ze4) obj2;
                String str3 = (String) obj;
                je4 je4Var = (je4) ze4Var.w.get(str3);
                if (je4Var != null && je4Var.W0 != (Q = ze4Var.Q(b2))) {
                    je4Var.W0 = Q;
                    bf4 bf4Var = je4Var.e1;
                    ((ArrayList) bf4Var.d).remove(je4Var);
                    bf4Var.a(je4Var);
                    bf4Var.b(false);
                    StringBuilder p = xq8.p("update priority ", str3, " position in queue ");
                    p.append(((ArrayList) je4Var.e1.d).indexOf(je4Var));
                    p.append(" account=");
                    a10.q(ze4Var.currentAccount, p);
                    return;
                }
                return;
            case 1:
                ((e19) ((wg3) obj2).c).f(b2, (Serializable) obj);
                return;
            case 2:
                pt3 pt3Var = (pt3) obj2;
                ((qt3) obj).n(pt3Var.a, pt3Var.b, b2);
                return;
            case 3:
                kr5 kr5Var = (kr5) obj2;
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
                    if (A != 0 && (yq5Var = (yq5) kr5Var.k.get(A)) != null && (lr5Var = yq5Var.i) != null) {
                        TLRPC.TL_fileLocationToBeDeprecated tL_fileLocationToBeDeprecated = lr5Var.f;
                        if (tL_fileLocationToBeDeprecated != null) {
                            str = yq5Var.g;
                            fileLocation = tL_fileLocationToBeDeprecated;
                            document = null;
                            h5aVar = null;
                            q5dVar2 = null;
                        } else {
                            TLRPC.Document document2 = lr5Var.i;
                            if (document2 != null) {
                                document = document2;
                                h5aVar = null;
                            } else {
                                h5a h5aVar3 = lr5Var.h;
                                if (h5aVar3 != null) {
                                    h5aVar = h5aVar3;
                                    document = null;
                                    h5aVar2 = null;
                                    fileLocation = h5aVar2;
                                    q5dVar = h5aVar2;
                                    str = fileLocation;
                                    q5dVar2 = q5dVar;
                                } else {
                                    q5d q5dVar3 = lr5Var.v;
                                    if (q5dVar3 != null) {
                                        q5dVar = q5dVar3;
                                        document = null;
                                        h5aVar = null;
                                        fileLocation = null;
                                        str = fileLocation;
                                        q5dVar2 = q5dVar;
                                    } else {
                                        document = null;
                                        h5aVar = null;
                                    }
                                }
                            }
                            h5aVar2 = h5aVar;
                            fileLocation = h5aVar2;
                            q5dVar = h5aVar2;
                            str = fileLocation;
                            q5dVar2 = q5dVar;
                        }
                        ze4.H(yq5Var.o).i(this.b, document, h5aVar, q5dVar2, fileLocation, str);
                    }
                }
                return;
            case 4:
                kr5 kr5Var2 = (kr5) obj2;
                br5 br5Var = (br5) obj;
                LinkedList linkedList = kr5Var2.B;
                HashMap hashMap = kr5Var2.C;
                if (br5Var != null) {
                    File file2 = br5Var.b;
                    kr5Var2.E--;
                    int i6 = br5Var.h;
                    String str4 = br5Var.a;
                    if (b2 == 1) {
                        if (br5Var.f) {
                            br5 br5Var2 = new br5(kr5Var2, br5Var.a, file2, br5Var.c, br5Var.h);
                            kr5Var2 = kr5Var2;
                            oh5 oh5Var = new oh5(kr5Var2, br5Var2, (byte) 7);
                            kr5Var2.D.put(str4, oh5Var);
                            pl.f3(oh5Var, 1000L);
                        } else {
                            hashMap.remove(str4);
                            rt7.f(i6).k(139, str4, 0);
                        }
                    } else if (b2 == 2) {
                        hashMap.remove(str4);
                        File file3 = new File(ze4.A(4), Utilities.a(str4) + "." + br5Var.c);
                        if (file2.renameTo(file3)) {
                            file = file3.toString();
                        } else {
                            file = file2.toString();
                        }
                        rt7.f(i6).k(138, str4, file);
                    }
                }
                while (kr5Var2.E < 2 && !linkedList.isEmpty()) {
                    ((br5) linkedList.poll()).executeOnExecutor(AsyncTask.THREAD_POOL_EXECUTOR, null, null, null);
                    kr5Var2.E++;
                }
                return;
            case 5:
                uh6 uh6Var = (uh6) obj2;
                th6 th6Var = (th6) obj;
                try {
                    if (b2 == 2) {
                        uh6Var.getMessagesStorage().b.executeFast("DELETE FROM sharing_locations WHERE 1").stepThis().dispose();
                    } else if (b2 == 1) {
                        if (th6Var != null) {
                            uh6Var.getMessagesStorage().b.executeFast("DELETE FROM sharing_locations WHERE uid = " + th6Var.a).stepThis().dispose();
                        } else {
                            return;
                        }
                    } else if (th6Var != null) {
                        SQLitePreparedStatement executeFast = uh6Var.getMessagesStorage().b.executeFast("REPLACE INTO sharing_locations VALUES(?, ?, ?, ?, ?, ?)");
                        executeFast.requery();
                        NativeByteBuffer nativeByteBuffer = new NativeByteBuffer(th6Var.h.k.getObjectSize());
                        th6Var.h.k.serializeToStream(nativeByteBuffer);
                        executeFast.bindLong(1, th6Var.a);
                        executeFast.bindInteger(2, th6Var.b);
                        executeFast.bindInteger(3, th6Var.c);
                        executeFast.bindInteger(4, th6Var.d);
                        executeFast.bindByteBuffer(5, nativeByteBuffer);
                        executeFast.bindInteger(6, th6Var.f);
                        executeFast.step();
                        executeFast.dispose();
                        nativeByteBuffer.reuse();
                    } else {
                        return;
                    }
                    return;
                } catch (Exception e) {
                    ef4.g(e, true);
                    return;
                }
            case 6:
                sw6 sw6Var = (sw6) obj2;
                TLRPC.Document document3 = (TLRPC.Document) obj;
                if (b2 == 0) {
                    i4 = 3;
                } else if (b2 == 1) {
                    i4 = 4;
                } else if (b2 != 5) {
                    i4 = 5;
                }
                try {
                    sw6Var.getMessagesStorage().b.executeFast("DELETE FROM web_recent_v3 WHERE id = '" + document3.id + "' AND type = " + i4).stepThis().dispose();
                    return;
                } catch (Exception e2) {
                    ef4.g(e2, true);
                    return;
                }
            case 7:
                sw6 sw6Var2 = (sw6) obj2;
                TL_account.TL_emojiStatuses tL_emojiStatuses = (TL_account.TL_emojiStatuses) obj;
                try {
                    sw6Var2.getMessagesStorage().b.executeFast("DELETE FROM emoji_statuses WHERE type = " + ((int) b2)).stepThis().dispose();
                    SQLitePreparedStatement executeFast2 = sw6Var2.getMessagesStorage().b.executeFast("INSERT INTO emoji_statuses VALUES(?, ?)");
                    executeFast2.requery();
                    NativeByteBuffer nativeByteBuffer2 = new NativeByteBuffer(tL_emojiStatuses.getObjectSize());
                    tL_emojiStatuses.serializeToStream(nativeByteBuffer2);
                    executeFast2.bindByteBuffer(1, nativeByteBuffer2);
                    executeFast2.bindInteger(2, b2);
                    executeFast2.step();
                    nativeByteBuffer2.reuse();
                    executeFast2.dispose();
                } catch (Exception e3) {
                    ef4.g(e3, true);
                }
                sw6Var2.I0[b2] = false;
                return;
            case 8:
                sw6 sw6Var3 = (sw6) obj2;
                TLRPC.StickerSet stickerSet = (TLRPC.StickerSet) obj;
                sw6Var3.U.l(stickerSet.id);
                sw6Var3.d1(this.b, false, true, false, new qv6(sw6Var3, stickerSet, (byte) 1));
                return;
            case 9:
                Pair pair = (Pair) obj;
                ((n47) obj2).b.i.n(((Integer) pair.first).intValue(), (d47) pair.second, b2);
                return;
            case 10:
                kh7 kh7Var = (kh7) obj2;
                fq2 fq2Var = (fq2) obj;
                if (fq2Var != null) {
                    fq2Var.a(Integer.valueOf(b2), null);
                }
                kh7Var.getNotificationCenter().k(2, 8192);
                return;
            case 11:
                ak7 ak7Var = (ak7) obj2;
                ak7Var.g1((TLRPC.messages_Dialogs) obj, b2);
                try {
                    ak7Var.a.b(new xh7(ak7Var, (byte) 25));
                    return;
                } catch (Exception e4) {
                    ak7Var.p(e4, true);
                    return;
                }
            case 12:
                ArrayList arrayList2 = (ArrayList) obj;
                os3 downloadController = ((ak7) obj2).getDownloadController();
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
                        ps3 ps3Var = (ps3) arrayList2.get(i7);
                        TLObject tLObject = ps3Var.a;
                        if (tLObject instanceof TLRPC.Document) {
                            str2 = ze4.s(null, (TLRPC.Document) tLObject);
                            photoSize = null;
                        } else if (tLObject instanceof TLRPC.Photo) {
                            TLRPC.PhotoSize x = ze4.x(((TLRPC.Photo) tLObject).sizes, pl.Z0(false), false, null, false);
                            photoSize = x;
                            str2 = ze4.s(null, x);
                        } else {
                            str2 = null;
                            photoSize = null;
                        }
                        if (str2 != null && !hashMap2.containsKey(str2)) {
                            TLObject tLObject2 = ps3Var.a;
                            if (photoSize != null) {
                                TLRPC.Photo photo = (TLRPC.Photo) tLObject2;
                                if (ps3Var.d) {
                                    i3 = 2;
                                } else if (ps3Var.e) {
                                    i3 = 1;
                                } else {
                                    i3 = 0;
                                }
                                downloadController.getFileLoader().X(lr5.i(photoSize, photo), ps3Var.f, null, 0, i3);
                            } else if (tLObject2 instanceof TLRPC.Document) {
                                TLRPC.Document document4 = (TLRPC.Document) tLObject2;
                                ze4 fileLoader = downloadController.getFileLoader();
                                String str5 = ps3Var.f;
                                if (ps3Var.d) {
                                    i2 = 2;
                                } else {
                                    i2 = 0;
                                }
                                fileLoader.Z(document4, str5, 0, i2);
                            }
                            arrayList.add(ps3Var);
                            hashMap2.put(str2, ps3Var);
                            downloadController.h.put(new Pair(Long.valueOf(ps3Var.c), Integer.valueOf(ps3Var.b)), ps3Var);
                        }
                    }
                    return;
                }
                return;
            case 13:
                ((k78) obj2).x1((h5a) obj, b2);
                return;
            default:
                kl0 kl0Var = (kl0) obj;
                zs9 zs9Var = ((us9) obj2).a;
                if (zs9Var.E != null) {
                    zs9.c(kl0Var.b, "");
                    ((no9) zs9Var.E).c(kl0Var, b2);
                    return;
                }
                return;
        }
    }

    public ue4(Object obj, Object obj2, int i, byte b) {
        this.a = b;
        this.c = obj;
        this.d = obj2;
        this.b = i;
    }
}
