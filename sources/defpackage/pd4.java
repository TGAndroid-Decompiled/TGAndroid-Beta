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
public final class pd4 implements Runnable {
    public final byte a;
    public final byte b;
    public final Object c;
    public final Object d;

    public pd4(Object obj, int i, Object obj2, byte b) {
        this.a = b;
        this.c = obj;
        this.b = i;
        this.d = obj2;
    }

    @Override
    public final void run() {
        int Q;
        int i;
        vp5 vp5Var;
        iq5 iq5Var;
        TLRPC.Document document;
        j3a j3aVar;
        c3d c3dVar;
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
                ud4 ud4Var = (ud4) obj2;
                String str3 = (String) obj;
                ed4 ed4Var = (ed4) ud4Var.w.get(str3);
                if (ed4Var != null && ed4Var.W0 != (Q = ud4Var.Q(b2))) {
                    ed4Var.W0 = Q;
                    wd4 wd4Var = ed4Var.e1;
                    ((ArrayList) wd4Var.d).remove(ed4Var);
                    wd4Var.a(ed4Var);
                    wd4Var.b(false);
                    StringBuilder p = zo8.p("update priority ", str3, " position in queue ");
                    p.append(((ArrayList) ed4Var.e1.d).indexOf(ed4Var));
                    p.append(" account=");
                    m00.q(ud4Var.currentAccount, p);
                    return;
                }
                return;
            case 1:
                ((fz8) ((dg3) obj2).c).f(b2, (Serializable) obj);
                return;
            case 2:
                ts3 ts3Var = (ts3) obj2;
                ((us3) obj).n(ts3Var.a, ts3Var.b, b2);
                return;
            case 3:
                hq5 hq5Var = (hq5) obj2;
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
                    if (A != 0 && (vp5Var = (vp5) hq5Var.k.get(A)) != null && (iq5Var = vp5Var.i) != null) {
                        TLRPC.TL_fileLocationToBeDeprecated tL_fileLocationToBeDeprecated = iq5Var.f;
                        if (tL_fileLocationToBeDeprecated != null) {
                            str = vp5Var.g;
                            document = null;
                            j3aVar = null;
                            c3dVar = null;
                            fileLocation = tL_fileLocationToBeDeprecated;
                        } else {
                            TLRPC.Document document2 = iq5Var.i;
                            if (document2 != null) {
                                j3aVar = null;
                                c3dVar = null;
                                fileLocation = null;
                                str = 0;
                                document = document2;
                            } else {
                                j3a j3aVar2 = iq5Var.h;
                                if (j3aVar2 != null) {
                                    document = null;
                                    c3dVar = null;
                                    fileLocation = null;
                                    str = 0;
                                    j3aVar = j3aVar2;
                                } else {
                                    c3d c3dVar2 = iq5Var.v;
                                    if (c3dVar2 != null) {
                                        c3dVar = c3dVar2;
                                        document = null;
                                        j3aVar = null;
                                        fileLocation = null;
                                    } else {
                                        document = null;
                                        j3aVar = null;
                                        c3dVar = null;
                                        fileLocation = null;
                                    }
                                    str = fileLocation;
                                }
                            }
                        }
                        ud4.H(vp5Var.o).i(this.b, document, j3aVar, c3dVar, fileLocation, str);
                    }
                }
                return;
            case 4:
                hq5 hq5Var2 = (hq5) obj2;
                yp5 yp5Var = (yp5) obj;
                LinkedList linkedList = hq5Var2.B;
                HashMap hashMap = hq5Var2.C;
                if (yp5Var != null) {
                    File file2 = yp5Var.b;
                    hq5Var2.E--;
                    int i6 = yp5Var.h;
                    String str4 = yp5Var.a;
                    if (b2 == 1) {
                        if (yp5Var.f) {
                            yp5 yp5Var2 = new yp5(hq5Var2, yp5Var.a, file2, yp5Var.c, yp5Var.h);
                            hq5Var2 = hq5Var2;
                            tj5 tj5Var = new tj5(hq5Var2, yp5Var2, (byte) 5);
                            hq5Var2.D.put(str4, tj5Var);
                            gl.e3(tj5Var, 1000L);
                        } else {
                            hashMap.remove(str4);
                            or7.f(i6).k(137, str4, 0);
                        }
                    } else if (b2 == 2) {
                        hashMap.remove(str4);
                        File file3 = new File(ud4.A(4), Utilities.a(str4) + "." + yp5Var.c);
                        if (file2.renameTo(file3)) {
                            file = file3.toString();
                        } else {
                            file = file2.toString();
                        }
                        or7.f(i6).k(136, str4, file);
                    }
                }
                while (hq5Var2.E < 2 && !linkedList.isEmpty()) {
                    ((yp5) linkedList.poll()).executeOnExecutor(AsyncTask.THREAD_POOL_EXECUTOR, null, null, null);
                    hq5Var2.E++;
                }
                return;
            case 5:
                og6 og6Var = (og6) obj2;
                ng6 ng6Var = (ng6) obj;
                try {
                    if (b2 == 2) {
                        og6Var.getMessagesStorage().b.executeFast("DELETE FROM sharing_locations WHERE 1").stepThis().dispose();
                    } else if (b2 == 1) {
                        if (ng6Var != null) {
                            og6Var.getMessagesStorage().b.executeFast("DELETE FROM sharing_locations WHERE uid = " + ng6Var.a).stepThis().dispose();
                        } else {
                            return;
                        }
                    } else if (ng6Var != null) {
                        SQLitePreparedStatement executeFast = og6Var.getMessagesStorage().b.executeFast("REPLACE INTO sharing_locations VALUES(?, ?, ?, ?, ?, ?)");
                        executeFast.requery();
                        NativeByteBuffer nativeByteBuffer = new NativeByteBuffer(ng6Var.h.k.getObjectSize());
                        ng6Var.h.k.serializeToStream(nativeByteBuffer);
                        executeFast.bindLong(1, ng6Var.a);
                        executeFast.bindInteger(2, ng6Var.b);
                        executeFast.bindInteger(3, ng6Var.c);
                        executeFast.bindInteger(4, ng6Var.d);
                        executeFast.bindByteBuffer(5, nativeByteBuffer);
                        executeFast.bindInteger(6, ng6Var.f);
                        executeFast.step();
                        executeFast.dispose();
                        nativeByteBuffer.reuse();
                    } else {
                        return;
                    }
                    return;
                } catch (Exception e) {
                    zd4.g(e, true);
                    return;
                }
            case 6:
                nv6 nv6Var = (nv6) obj2;
                TLRPC.Document document3 = (TLRPC.Document) obj;
                if (b2 == 0) {
                    i4 = 3;
                } else if (b2 == 1) {
                    i4 = 4;
                } else if (b2 == 5) {
                    i4 = 7;
                }
                try {
                    nv6Var.getMessagesStorage().b.executeFast("DELETE FROM web_recent_v3 WHERE id = '" + document3.id + "' AND type = " + i4).stepThis().dispose();
                    return;
                } catch (Exception e2) {
                    zd4.g(e2, true);
                    return;
                }
            case 7:
                nv6 nv6Var2 = (nv6) obj2;
                TL_account.TL_emojiStatuses tL_emojiStatuses = (TL_account.TL_emojiStatuses) obj;
                try {
                    nv6Var2.getMessagesStorage().b.executeFast("DELETE FROM emoji_statuses WHERE type = " + ((int) b2)).stepThis().dispose();
                    SQLitePreparedStatement executeFast2 = nv6Var2.getMessagesStorage().b.executeFast("INSERT INTO emoji_statuses VALUES(?, ?)");
                    executeFast2.requery();
                    NativeByteBuffer nativeByteBuffer2 = new NativeByteBuffer(tL_emojiStatuses.getObjectSize());
                    tL_emojiStatuses.serializeToStream(nativeByteBuffer2);
                    executeFast2.bindByteBuffer(1, nativeByteBuffer2);
                    executeFast2.bindInteger(2, b2);
                    executeFast2.step();
                    nativeByteBuffer2.reuse();
                    executeFast2.dispose();
                } catch (Exception e3) {
                    zd4.g(e3, true);
                }
                nv6Var2.I0[b2] = false;
                return;
            case 8:
                nv6 nv6Var3 = (nv6) obj2;
                TLRPC.StickerSet stickerSet = (TLRPC.StickerSet) obj;
                nv6Var3.U.l(stickerSet.id);
                nv6Var3.d1(this.b, false, true, false, new lu6(nv6Var3, stickerSet, (byte) 1));
                return;
            case 9:
                Pair pair = (Pair) obj;
                ((i37) obj2).b.i.n(((Integer) pair.first).intValue(), (y27) pair.second, b2);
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
                ArrayList arrayList2 = (ArrayList) obj;
                sr3 downloadController = ((vi7) obj2).getDownloadController();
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
                            str2 = ud4.s(null, (TLRPC.Document) tLObject);
                            photoSize = null;
                        } else if (tLObject instanceof TLRPC.Photo) {
                            TLRPC.PhotoSize x = ud4.x(((TLRPC.Photo) tLObject).sizes, gl.Z0(false), false, null, false);
                            photoSize = x;
                            str2 = ud4.s(null, x);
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
                                downloadController.getFileLoader().X(iq5.i(photoSize, photo), tr3Var.f, null, 0, i3);
                            } else if (tLObject2 instanceof TLRPC.Document) {
                                TLRPC.Document document4 = (TLRPC.Document) tLObject2;
                                ud4 fileLoader = downloadController.getFileLoader();
                                String str5 = tr3Var.f;
                                if (tr3Var.d) {
                                    i2 = 2;
                                } else {
                                    i2 = 0;
                                }
                                fileLoader.Z(document4, str5, 0, i2);
                            }
                            arrayList.add(tr3Var);
                            hashMap2.put(str2, tr3Var);
                            downloadController.h.put(new Pair(Long.valueOf(tr3Var.c), Integer.valueOf(tr3Var.b)), tr3Var);
                        }
                    }
                    return;
                }
                return;
            case 12:
                vi7 vi7Var = (vi7) obj2;
                vi7Var.f1((TLRPC.messages_Dialogs) obj, b2);
                try {
                    vi7Var.a.c(new rg7(vi7Var, (byte) 24));
                    return;
                } catch (Exception e4) {
                    vi7Var.p(e4, true);
                    return;
                }
            case 13:
                ((l58) obj2).x1((j3a) obj, b2);
                return;
            default:
                xk0 xk0Var = (xk0) obj;
                er9 er9Var = ((zq9) obj2).a;
                if (er9Var.E != null) {
                    er9.c(xk0Var.b, "");
                    ((sm9) er9Var.E).c(xk0Var, b2);
                    return;
                }
                return;
        }
    }

    public pd4(Object obj, Object obj2, int i, byte b) {
        this.a = b;
        this.c = obj;
        this.d = obj2;
        this.b = i;
    }
}
