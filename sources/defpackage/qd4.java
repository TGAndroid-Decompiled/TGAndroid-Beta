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
public final class qd4 implements Runnable {
    public final byte a;
    public final byte b;
    public final Object c;
    public final Object d;

    public qd4(Object obj, int i, Object obj2, byte b) {
        this.a = b;
        this.c = obj;
        this.b = i;
        this.d = obj2;
    }

    @Override
    public final void run() {
        int Q;
        int i;
        wp5 wp5Var;
        jq5 jq5Var;
        TLRPC.Document document;
        i3a i3aVar;
        b3d b3dVar;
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
                vd4 vd4Var = (vd4) obj2;
                String str3 = (String) obj;
                fd4 fd4Var = (fd4) vd4Var.w.get(str3);
                if (fd4Var != null && fd4Var.W0 != (Q = vd4Var.Q(b2))) {
                    fd4Var.W0 = Q;
                    xd4 xd4Var = fd4Var.e1;
                    ((ArrayList) xd4Var.d).remove(fd4Var);
                    xd4Var.a(fd4Var);
                    xd4Var.b(false);
                    StringBuilder p = yo8.p("update priority ", str3, " position in queue ");
                    p.append(((ArrayList) fd4Var.e1.d).indexOf(fd4Var));
                    p.append(" account=");
                    m00.q(vd4Var.currentAccount, p);
                    return;
                }
                return;
            case 1:
                ((ez8) ((dg3) obj2).c).f(b2, (Serializable) obj);
                return;
            case 2:
                us3 us3Var = (us3) obj2;
                ((vs3) obj).n(us3Var.a, us3Var.b, b2);
                return;
            case 3:
                iq5 iq5Var = (iq5) obj2;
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
                    if (A != 0 && (wp5Var = (wp5) iq5Var.k.get(A)) != null && (jq5Var = wp5Var.i) != null) {
                        TLRPC.TL_fileLocationToBeDeprecated tL_fileLocationToBeDeprecated = jq5Var.f;
                        if (tL_fileLocationToBeDeprecated != null) {
                            str = wp5Var.g;
                            document = null;
                            i3aVar = null;
                            b3dVar = null;
                            fileLocation = tL_fileLocationToBeDeprecated;
                        } else {
                            TLRPC.Document document2 = jq5Var.i;
                            if (document2 != null) {
                                i3aVar = null;
                                b3dVar = null;
                                fileLocation = null;
                                str = 0;
                                document = document2;
                            } else {
                                i3a i3aVar2 = jq5Var.h;
                                if (i3aVar2 != null) {
                                    document = null;
                                    b3dVar = null;
                                    fileLocation = null;
                                    str = 0;
                                    i3aVar = i3aVar2;
                                } else {
                                    b3d b3dVar2 = jq5Var.v;
                                    if (b3dVar2 != null) {
                                        b3dVar = b3dVar2;
                                        document = null;
                                        i3aVar = null;
                                        fileLocation = null;
                                    } else {
                                        document = null;
                                        i3aVar = null;
                                        b3dVar = null;
                                        fileLocation = null;
                                    }
                                    str = fileLocation;
                                }
                            }
                        }
                        vd4.H(wp5Var.o).i(this.b, document, i3aVar, b3dVar, fileLocation, str);
                    }
                }
                return;
            case 4:
                iq5 iq5Var2 = (iq5) obj2;
                zp5 zp5Var = (zp5) obj;
                LinkedList linkedList = iq5Var2.B;
                HashMap hashMap = iq5Var2.C;
                if (zp5Var != null) {
                    File file2 = zp5Var.b;
                    iq5Var2.E--;
                    int i6 = zp5Var.h;
                    String str4 = zp5Var.a;
                    if (b2 == 1) {
                        if (zp5Var.f) {
                            zp5 zp5Var2 = new zp5(iq5Var2, zp5Var.a, file2, zp5Var.c, zp5Var.h);
                            iq5Var2 = iq5Var2;
                            uj5 uj5Var = new uj5(iq5Var2, zp5Var2, (byte) 5);
                            iq5Var2.D.put(str4, uj5Var);
                            gl.e3(uj5Var, 1000L);
                        } else {
                            hashMap.remove(str4);
                            nr7.f(i6).k(137, str4, 0);
                        }
                    } else if (b2 == 2) {
                        hashMap.remove(str4);
                        File file3 = new File(vd4.A(4), Utilities.a(str4) + "." + zp5Var.c);
                        if (file2.renameTo(file3)) {
                            file = file3.toString();
                        } else {
                            file = file2.toString();
                        }
                        nr7.f(i6).k(136, str4, file);
                    }
                }
                while (iq5Var2.E < 2 && !linkedList.isEmpty()) {
                    ((zp5) linkedList.poll()).executeOnExecutor(AsyncTask.THREAD_POOL_EXECUTOR, null, null, null);
                    iq5Var2.E++;
                }
                return;
            case 5:
                pg6 pg6Var = (pg6) obj2;
                og6 og6Var = (og6) obj;
                try {
                    if (b2 == 2) {
                        pg6Var.getMessagesStorage().b.executeFast("DELETE FROM sharing_locations WHERE 1").stepThis().dispose();
                    } else if (b2 == 1) {
                        if (og6Var != null) {
                            pg6Var.getMessagesStorage().b.executeFast("DELETE FROM sharing_locations WHERE uid = " + og6Var.a).stepThis().dispose();
                        } else {
                            return;
                        }
                    } else if (og6Var != null) {
                        SQLitePreparedStatement executeFast = pg6Var.getMessagesStorage().b.executeFast("REPLACE INTO sharing_locations VALUES(?, ?, ?, ?, ?, ?)");
                        executeFast.requery();
                        NativeByteBuffer nativeByteBuffer = new NativeByteBuffer(og6Var.h.k.getObjectSize());
                        og6Var.h.k.serializeToStream(nativeByteBuffer);
                        executeFast.bindLong(1, og6Var.a);
                        executeFast.bindInteger(2, og6Var.b);
                        executeFast.bindInteger(3, og6Var.c);
                        executeFast.bindInteger(4, og6Var.d);
                        executeFast.bindByteBuffer(5, nativeByteBuffer);
                        executeFast.bindInteger(6, og6Var.f);
                        executeFast.step();
                        executeFast.dispose();
                        nativeByteBuffer.reuse();
                    } else {
                        return;
                    }
                    return;
                } catch (Exception e) {
                    ae4.g(e, true);
                    return;
                }
            case 6:
                ov6 ov6Var = (ov6) obj2;
                TLRPC.Document document3 = (TLRPC.Document) obj;
                if (b2 == 0) {
                    i4 = 3;
                } else if (b2 == 1) {
                    i4 = 4;
                } else if (b2 == 5) {
                    i4 = 7;
                }
                try {
                    ov6Var.getMessagesStorage().b.executeFast("DELETE FROM web_recent_v3 WHERE id = '" + document3.id + "' AND type = " + i4).stepThis().dispose();
                    return;
                } catch (Exception e2) {
                    ae4.g(e2, true);
                    return;
                }
            case 7:
                ov6 ov6Var2 = (ov6) obj2;
                TL_account.TL_emojiStatuses tL_emojiStatuses = (TL_account.TL_emojiStatuses) obj;
                try {
                    ov6Var2.getMessagesStorage().b.executeFast("DELETE FROM emoji_statuses WHERE type = " + ((int) b2)).stepThis().dispose();
                    SQLitePreparedStatement executeFast2 = ov6Var2.getMessagesStorage().b.executeFast("INSERT INTO emoji_statuses VALUES(?, ?)");
                    executeFast2.requery();
                    NativeByteBuffer nativeByteBuffer2 = new NativeByteBuffer(tL_emojiStatuses.getObjectSize());
                    tL_emojiStatuses.serializeToStream(nativeByteBuffer2);
                    executeFast2.bindByteBuffer(1, nativeByteBuffer2);
                    executeFast2.bindInteger(2, b2);
                    executeFast2.step();
                    nativeByteBuffer2.reuse();
                    executeFast2.dispose();
                } catch (Exception e3) {
                    ae4.g(e3, true);
                }
                ov6Var2.I0[b2] = false;
                return;
            case 8:
                ov6 ov6Var3 = (ov6) obj2;
                TLRPC.StickerSet stickerSet = (TLRPC.StickerSet) obj;
                ov6Var3.U.l(stickerSet.id);
                ov6Var3.d1(this.b, false, true, false, new mu6(ov6Var3, stickerSet, (byte) 1));
                return;
            case 9:
                Pair pair = (Pair) obj;
                ((j37) obj2).b.i.n(((Integer) pair.first).intValue(), (z27) pair.second, b2);
                return;
            case 10:
                fg7 fg7Var = (fg7) obj2;
                rp2 rp2Var = (rp2) obj;
                if (rp2Var != null) {
                    rp2Var.a(Integer.valueOf(b2), null);
                }
                fg7Var.getNotificationCenter().k(2, 8192);
                return;
            case 11:
                vi7 vi7Var = (vi7) obj2;
                vi7Var.f1((TLRPC.messages_Dialogs) obj, b2);
                try {
                    vi7Var.a.c(new sg7(vi7Var, (byte) 24));
                    return;
                } catch (Exception e4) {
                    vi7Var.p(e4, true);
                    return;
                }
            case 12:
                ArrayList arrayList2 = (ArrayList) obj;
                tr3 downloadController = ((vi7) obj2).getDownloadController();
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
                        ur3 ur3Var = (ur3) arrayList2.get(i7);
                        TLObject tLObject = ur3Var.a;
                        if (tLObject instanceof TLRPC.Document) {
                            str2 = vd4.s(null, (TLRPC.Document) tLObject);
                            photoSize = null;
                        } else if (tLObject instanceof TLRPC.Photo) {
                            TLRPC.PhotoSize x = vd4.x(((TLRPC.Photo) tLObject).sizes, gl.Z0(false), false, null, false);
                            photoSize = x;
                            str2 = vd4.s(null, x);
                        } else {
                            str2 = null;
                            photoSize = null;
                        }
                        if (str2 != null && !hashMap2.containsKey(str2)) {
                            TLObject tLObject2 = ur3Var.a;
                            if (photoSize != null) {
                                TLRPC.Photo photo = (TLRPC.Photo) tLObject2;
                                if (ur3Var.d) {
                                    i3 = 2;
                                } else if (ur3Var.e) {
                                    i3 = 1;
                                } else {
                                    i3 = 0;
                                }
                                downloadController.getFileLoader().X(jq5.i(photoSize, photo), ur3Var.f, null, 0, i3);
                            } else if (tLObject2 instanceof TLRPC.Document) {
                                TLRPC.Document document4 = (TLRPC.Document) tLObject2;
                                vd4 fileLoader = downloadController.getFileLoader();
                                String str5 = ur3Var.f;
                                if (ur3Var.d) {
                                    i2 = 2;
                                } else {
                                    i2 = 0;
                                }
                                fileLoader.Z(document4, str5, 0, i2);
                            }
                            arrayList.add(ur3Var);
                            hashMap2.put(str2, ur3Var);
                            downloadController.h.put(new Pair(Long.valueOf(ur3Var.c), Integer.valueOf(ur3Var.b)), ur3Var);
                        }
                    }
                    return;
                }
                return;
            case 13:
                ((j58) obj2).w1((i3a) obj, b2);
                return;
            default:
                xk0 xk0Var = (xk0) obj;
                dr9 dr9Var = ((yq9) obj2).a;
                if (dr9Var.E != null) {
                    dr9.c(xk0Var.b, "");
                    ((rm9) dr9Var.E).c(xk0Var, b2);
                    return;
                }
                return;
        }
    }

    public qd4(Object obj, Object obj2, int i, byte b) {
        this.a = b;
        this.c = obj;
        this.d = obj2;
        this.b = i;
    }
}
