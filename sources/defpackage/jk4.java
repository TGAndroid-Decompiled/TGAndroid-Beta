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
import org.telegram.messenger.a;
import org.telegram.tgnet.NativeByteBuffer;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_account;
public final class jk4 implements Runnable {
    public final byte a;
    public final byte b;
    public final Object c;
    public final Object d;

    public jk4(Object obj, int i, Object obj2, byte b) {
        this.a = b;
        this.c = obj;
        this.b = i;
        this.d = obj2;
    }

    @Override
    public final void run() {
        int R;
        int i;
        kz5 kz5Var;
        xz5 xz5Var;
        TLRPC.Document document;
        tga tgaVar;
        kld kldVar;
        TLRPC.FileLocation fileLocation;
        tga tgaVar2;
        String str;
        kld kldVar2;
        String file;
        ArrayList arrayList;
        String str2;
        TLRPC.PhotoSize photoSize;
        int i2;
        int i3;
        boolean z;
        boolean z2;
        int i4 = 5;
        switch (this.a) {
            case 0:
                ok4 ok4Var = (ok4) this.c;
                String str3 = (String) this.d;
                byte b = this.b;
                yj4 yj4Var = (yj4) ok4Var.w.get(str3);
                if (yj4Var != null && yj4Var.X0 != (R = ok4Var.R(b))) {
                    yj4Var.X0 = R;
                    qk4 qk4Var = yj4Var.f1;
                    ((ArrayList) qk4Var.d).remove(yj4Var);
                    qk4Var.a(yj4Var);
                    qk4Var.b(false);
                    StringBuilder p = j19.p("update priority ", str3, " position in queue ");
                    p.append(((ArrayList) yj4Var.f1.d).indexOf(yj4Var));
                    p.append(" account=");
                    y50.q(ok4Var.currentAccount, p);
                    return;
                }
                return;
            case 1:
                ((bc9) ((ml3) this.c).c).g(this.b, (Serializable) this.d);
                return;
            case 2:
                iy3 iy3Var = (iy3) this.c;
                ((jy3) this.d).o(iy3Var.a, iy3Var.b, this.b);
                return;
            case 3:
                wz5 wz5Var = (wz5) this.c;
                ImageReceiver imageReceiver = (ImageReceiver) this.d;
                int i5 = this.b;
                for (int i6 = 0; i6 < 3; i6++) {
                    if (i6 == 0) {
                        i = 1;
                    } else if (i6 == 1) {
                        i = 0;
                    } else {
                        i = 3;
                    }
                    int z3 = imageReceiver.z(i);
                    if (z3 != 0 && (kz5Var = (kz5) wz5Var.k.get(z3)) != null && (xz5Var = kz5Var.i) != null) {
                        TLRPC.TL_fileLocationToBeDeprecated tL_fileLocationToBeDeprecated = xz5Var.f;
                        if (tL_fileLocationToBeDeprecated != null) {
                            str = kz5Var.g;
                            fileLocation = tL_fileLocationToBeDeprecated;
                            document = null;
                            tgaVar = null;
                            kldVar2 = null;
                        } else {
                            TLRPC.Document document2 = xz5Var.i;
                            if (document2 != null) {
                                document = document2;
                                tgaVar = null;
                            } else {
                                tga tgaVar3 = xz5Var.h;
                                if (tgaVar3 != null) {
                                    tgaVar = tgaVar3;
                                    document = null;
                                    tgaVar2 = null;
                                    fileLocation = tgaVar2;
                                    kldVar = tgaVar2;
                                    str = fileLocation;
                                    kldVar2 = kldVar;
                                } else {
                                    kld kldVar3 = xz5Var.v;
                                    if (kldVar3 != null) {
                                        kldVar = kldVar3;
                                        document = null;
                                        tgaVar = null;
                                        fileLocation = null;
                                        str = fileLocation;
                                        kldVar2 = kldVar;
                                    } else {
                                        document = null;
                                        tgaVar = null;
                                    }
                                }
                            }
                            tgaVar2 = tgaVar;
                            fileLocation = tgaVar2;
                            kldVar = tgaVar2;
                            str = fileLocation;
                            kldVar2 = kldVar;
                        }
                        ok4.I(kz5Var.o).i(i5, document, tgaVar, kldVar2, fileLocation, str);
                    }
                }
                return;
            case 4:
                wz5 wz5Var2 = (wz5) this.c;
                nz5 nz5Var = (nz5) this.d;
                byte b2 = this.b;
                LinkedList linkedList = wz5Var2.B;
                HashMap hashMap = wz5Var2.C;
                if (nz5Var != null) {
                    File file2 = nz5Var.b;
                    wz5Var2.E--;
                    int i7 = nz5Var.h;
                    String str4 = nz5Var.a;
                    if (b2 == 1) {
                        if (nz5Var.f) {
                            ef5 ef5Var = new ef5(wz5Var2, new nz5(wz5Var2, nz5Var.a, file2, nz5Var.c, nz5Var.h), (byte) 18);
                            wz5Var2.D.put(str4, ef5Var);
                            cn.h3(ef5Var, 1000L);
                        } else {
                            hashMap.remove(str4);
                            j38.f(i7).k(139, str4, 0);
                        }
                    } else if (b2 == 2) {
                        hashMap.remove(str4);
                        File file3 = new File(ok4.B(4), Utilities.a(str4) + "." + nz5Var.c);
                        if (file2.renameTo(file3)) {
                            file = file3.toString();
                        } else {
                            file = file2.toString();
                        }
                        j38.f(i7).k(138, str4, file);
                    }
                }
                while (wz5Var2.E < 2 && !linkedList.isEmpty()) {
                    ((nz5) linkedList.poll()).executeOnExecutor(AsyncTask.THREAD_POOL_EXECUTOR, null, null, null);
                    wz5Var2.E++;
                }
                return;
            case 5:
                sq6 sq6Var = (sq6) this.c;
                byte b3 = this.b;
                rq6 rq6Var = (rq6) this.d;
                try {
                    if (b3 == 2) {
                        sq6Var.getMessagesStorage().b.executeFast("DELETE FROM sharing_locations WHERE 1").stepThis().dispose();
                    } else if (b3 == 1) {
                        if (rq6Var != null) {
                            sq6Var.getMessagesStorage().b.executeFast("DELETE FROM sharing_locations WHERE uid = " + rq6Var.a).stepThis().dispose();
                        } else {
                            return;
                        }
                    } else if (rq6Var != null) {
                        SQLitePreparedStatement executeFast = sq6Var.getMessagesStorage().b.executeFast("REPLACE INTO sharing_locations VALUES(?, ?, ?, ?, ?, ?)");
                        executeFast.requery();
                        NativeByteBuffer nativeByteBuffer = new NativeByteBuffer(rq6Var.h.k.getObjectSize());
                        rq6Var.h.k.serializeToStream(nativeByteBuffer);
                        executeFast.bindLong(1, rq6Var.a);
                        executeFast.bindInteger(2, rq6Var.b);
                        executeFast.bindInteger(3, rq6Var.c);
                        executeFast.bindInteger(4, rq6Var.d);
                        executeFast.bindByteBuffer(5, nativeByteBuffer);
                        executeFast.bindInteger(6, rq6Var.f);
                        executeFast.step();
                        executeFast.dispose();
                        nativeByteBuffer.reuse();
                    } else {
                        return;
                    }
                    return;
                } catch (Exception e) {
                    tk4.g(e, true);
                    return;
                }
            case 6:
                x57 x57Var = (x57) this.c;
                byte b4 = this.b;
                TLRPC.Document document3 = (TLRPC.Document) this.d;
                if (b4 == 0) {
                    i4 = 3;
                } else if (b4 == 1) {
                    i4 = 4;
                } else if (b4 == 5) {
                    i4 = 7;
                }
                try {
                    x57Var.getMessagesStorage().b.executeFast("DELETE FROM web_recent_v3 WHERE id = '" + document3.id + "' AND type = " + i4).stepThis().dispose();
                    return;
                } catch (Exception e2) {
                    tk4.g(e2, true);
                    return;
                }
            case 7:
                x57 x57Var2 = (x57) this.c;
                byte b5 = this.b;
                TL_account.TL_emojiStatuses tL_emojiStatuses = (TL_account.TL_emojiStatuses) this.d;
                try {
                    x57Var2.getMessagesStorage().b.executeFast("DELETE FROM emoji_statuses WHERE type = " + ((int) b5)).stepThis().dispose();
                    SQLitePreparedStatement executeFast2 = x57Var2.getMessagesStorage().b.executeFast("INSERT INTO emoji_statuses VALUES(?, ?)");
                    executeFast2.requery();
                    NativeByteBuffer nativeByteBuffer2 = new NativeByteBuffer(tL_emojiStatuses.getObjectSize());
                    tL_emojiStatuses.serializeToStream(nativeByteBuffer2);
                    executeFast2.bindByteBuffer(1, nativeByteBuffer2);
                    executeFast2.bindInteger(2, b5);
                    executeFast2.step();
                    nativeByteBuffer2.reuse();
                    executeFast2.dispose();
                } catch (Exception e3) {
                    tk4.g(e3, true);
                }
                x57Var2.L0[b5] = false;
                return;
            case 8:
                x57 x57Var3 = (x57) this.c;
                TLRPC.StickerSet stickerSet = (TLRPC.StickerSet) this.d;
                byte b6 = this.b;
                x57Var3.X.l(stickerSet.id);
                x57Var3.e1(b6, false, true, false, new s47(x57Var3, stickerSet, (byte) 1));
                return;
            case 9:
                Pair pair = (Pair) this.d;
                ((pd7) this.c).b.i.o(((Integer) pair.first).intValue(), (fd7) pair.second, this.b);
                return;
            case 10:
                pq7 pq7Var = (pq7) this.c;
                it2 it2Var = (it2) this.d;
                byte b7 = this.b;
                if (it2Var != null) {
                    it2Var.a(Integer.valueOf(b7), null);
                }
                pq7Var.getNotificationCenter().k(2, 8192);
                return;
            case 11:
                et7 et7Var = (et7) this.c;
                et7Var.i1((TLRPC.messages_Dialogs) this.d, this.b);
                try {
                    et7Var.a.b(new cr7(et7Var, (byte) 26));
                    return;
                } catch (Exception e4) {
                    et7Var.p(e4, true);
                    return;
                }
            case 12:
                byte b8 = this.b;
                ArrayList arrayList2 = (ArrayList) this.d;
                ix3 downloadController = ((et7) this.c).getDownloadController();
                HashMap hashMap2 = downloadController.f;
                if (!arrayList2.isEmpty()) {
                    if (b8 == 1) {
                        arrayList = downloadController.b;
                    } else if (b8 == 2) {
                        arrayList = downloadController.c;
                    } else if (b8 == 4) {
                        arrayList = downloadController.e;
                    } else {
                        arrayList = downloadController.d;
                    }
                    for (int i8 = 0; i8 < arrayList2.size(); i8++) {
                        jx3 jx3Var = (jx3) arrayList2.get(i8);
                        TLObject tLObject = jx3Var.a;
                        if (tLObject instanceof TLRPC.Document) {
                            str2 = ok4.t(null, (TLRPC.Document) tLObject);
                            photoSize = null;
                        } else if (tLObject instanceof TLRPC.Photo) {
                            TLRPC.PhotoSize y = ok4.y(((TLRPC.Photo) tLObject).sizes, cn.b1(false), false, null, false);
                            photoSize = y;
                            str2 = ok4.t(null, y);
                        } else {
                            str2 = null;
                            photoSize = null;
                        }
                        if (str2 != null && !hashMap2.containsKey(str2)) {
                            TLObject tLObject2 = jx3Var.a;
                            if (photoSize != null) {
                                TLRPC.Photo photo = (TLRPC.Photo) tLObject2;
                                if (jx3Var.d) {
                                    i3 = 2;
                                } else if (jx3Var.e) {
                                    i3 = 1;
                                } else {
                                    i3 = 0;
                                }
                                downloadController.getFileLoader().Y(xz5.i(photoSize, photo), jx3Var.f, null, 0, i3);
                            } else if (tLObject2 instanceof TLRPC.Document) {
                                TLRPC.Document document4 = (TLRPC.Document) tLObject2;
                                ok4 fileLoader = downloadController.getFileLoader();
                                String str5 = jx3Var.f;
                                if (jx3Var.d) {
                                    i2 = 2;
                                } else {
                                    i2 = 0;
                                }
                                fileLoader.a0(document4, str5, 0, i2);
                            }
                            arrayList.add(jx3Var);
                            hashMap2.put(str2, jx3Var);
                            downloadController.h.put(new Pair(Long.valueOf(jx3Var.c), Integer.valueOf(jx3Var.b)), jx3Var);
                        }
                    }
                    return;
                }
                return;
            case 13:
                ((wh8) this.c).F1((tga) this.d, this.b);
                return;
            case 14:
                nn0 nn0Var = (nn0) this.d;
                byte b9 = this.b;
                w3a w3aVar = ((r3a) this.c).a;
                if (w3aVar.H != null) {
                    w3a.c(nn0Var.b, "");
                    ((lz9) w3aVar.H).c(nn0Var, b9);
                    return;
                }
                return;
            default:
                k4b k4bVar = (k4b) this.c;
                final ww1 ww1Var = (ww1) this.d;
                byte b10 = this.b;
                if (!k4bVar.r()) {
                    cn.g3(new Runnable() {
                        @Override
                        public final void run() {
                            byte b11 = r2;
                            ww1 ww1Var2 = ww1Var;
                            switch (b11) {
                                case 0:
                                    ww1Var2.a(Boolean.FALSE);
                                    return;
                                default:
                                    ww1Var2.a(Boolean.FALSE);
                                    return;
                            }
                        }
                    });
                    return;
                }
                TL_account.inputSimStatus inputsimstatus = p4b.d(k4bVar.d, a.b, k4bVar.a()).a;
                if (inputsimstatus == null) {
                    inputsimstatus = new TL_account.inputSimStatus();
                }
                if (b10 == 1) {
                    inputsimstatus.status = new TL_account.simMatchStatusSimMissing();
                    inputsimstatus.slots = null;
                    inputsimstatus.ambiguous = false;
                    inputsimstatus.active_subscription_count = 0;
                    inputsimstatus.flags = (inputsimstatus.flags & (-3)) | 16;
                } else if (b10 == 2) {
                    inputsimstatus.status = new TL_account.simMatchStatusNumberMismatch();
                    ArrayList<TL_account.inputSimSlot> arrayList3 = inputsimstatus.slots;
                    if (arrayList3 != null) {
                        int size = arrayList3.size();
                        int i9 = 0;
                        while (i9 < size) {
                            TL_account.inputSimSlot inputsimslot = arrayList3.get(i9);
                            i9++;
                            TL_account.inputSimSlot inputsimslot2 = inputsimslot;
                            if ((inputsimslot2.flags & 1) != 0) {
                                z2 = true;
                            } else {
                                z2 = false;
                            }
                            inputsimslot2.number_readable = z2;
                            inputsimslot2.number_matches = false;
                        }
                    }
                } else {
                    inputsimstatus.status = new TL_account.simMatchStatusMatched();
                    ArrayList<TL_account.inputSimSlot> arrayList4 = inputsimstatus.slots;
                    if (arrayList4 != null && !arrayList4.isEmpty()) {
                        TL_account.inputSimSlot inputsimslot3 = inputsimstatus.slots.get(0);
                        ArrayList<TL_account.inputSimSlot> arrayList5 = inputsimstatus.slots;
                        int size2 = arrayList5.size();
                        int i10 = 0;
                        while (i10 < size2) {
                            TL_account.inputSimSlot inputsimslot4 = arrayList5.get(i10);
                            i10++;
                            TL_account.inputSimSlot inputsimslot5 = inputsimslot4;
                            if (inputsimslot5.subscription_id == k4bVar.d) {
                                inputsimslot3 = inputsimslot5;
                            }
                        }
                        if ((inputsimslot3.flags & 1) != 0) {
                            z = true;
                        } else {
                            z = false;
                        }
                        inputsimslot3.number_matches = z;
                        inputsimslot3.number_readable = z;
                        if (z) {
                            inputsimstatus.matched_subscription_id = inputsimslot3.subscription_id;
                            inputsimstatus.flags |= 2;
                            inputsimstatus.ambiguous = false;
                        }
                    }
                }
                if (inputsimstatus.status == null) {
                    cn.g3(new Runnable() {
                        @Override
                        public final void run() {
                            byte b11 = r2;
                            ww1 ww1Var2 = ww1Var;
                            switch (b11) {
                                case 0:
                                    ww1Var2.a(Boolean.FALSE);
                                    return;
                                default:
                                    ww1Var2.a(Boolean.FALSE);
                                    return;
                            }
                        }
                    });
                    return;
                }
                inputsimstatus.env = p4b.e(a.b);
                inputsimstatus.trigger = "recovery";
                inputsimstatus.seq = k4bVar.w();
                inputsimstatus.check_date = (int) (System.currentTimeMillis() / 1000);
                inputsimstatus.fresh = true;
                k4bVar.v("debug report: ".concat(k4b.f(inputsimstatus)));
                k4bVar.k(inputsimstatus, k4b.C(inputsimstatus));
                k4bVar.D();
                k4bVar.K = inputsimstatus.seq;
                k4bVar.L = new fz9(ww1Var, (byte) 10);
                k4bVar.w = 0;
                k4bVar.m();
                return;
        }
    }

    public jk4(Object obj, Object obj2, int i, byte b) {
        this.a = b;
        this.c = obj;
        this.d = obj2;
        this.b = i;
    }
}
