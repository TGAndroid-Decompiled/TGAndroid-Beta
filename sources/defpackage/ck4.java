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
public final class ck4 implements Runnable {
    public final byte a;
    public final byte b;
    public final Object c;
    public final Object d;

    public ck4(Object obj, int i, Object obj2, byte b) {
        this.a = b;
        this.c = obj;
        this.b = i;
        this.d = obj2;
    }

    @Override
    public final void run() {
        int R;
        int i;
        bz5 bz5Var;
        oz5 oz5Var;
        TLRPC.Document document;
        mga mgaVar;
        r4f r4fVar;
        TLRPC.FileLocation fileLocation;
        mga mgaVar2;
        String str;
        r4f r4fVar2;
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
                hk4 hk4Var = (hk4) this.c;
                String str3 = (String) this.d;
                byte b = this.b;
                rj4 rj4Var = (rj4) hk4Var.w.get(str3);
                if (rj4Var != null && rj4Var.X0 != (R = hk4Var.R(b))) {
                    rj4Var.X0 = R;
                    jk4 jk4Var = rj4Var.f1;
                    ((ArrayList) jk4Var.d).remove(rj4Var);
                    jk4Var.a(rj4Var);
                    jk4Var.b(false);
                    StringBuilder p = g19.p("update priority ", str3, " position in queue ");
                    p.append(((ArrayList) rj4Var.f1.d).indexOf(rj4Var));
                    p.append(" account=");
                    w50.q(hk4Var.currentAccount, p);
                    return;
                }
                return;
            case 1:
                ((xb9) ((fl3) this.c).c).a(this.b, (Serializable) this.d);
                return;
            case 2:
                cy3 cy3Var = (cy3) this.c;
                ((dy3) this.d).o(cy3Var.a, cy3Var.b, this.b);
                return;
            case 3:
                nz5 nz5Var = (nz5) this.c;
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
                    if (z3 != 0 && (bz5Var = (bz5) nz5Var.k.get(z3)) != null && (oz5Var = bz5Var.i) != null) {
                        TLRPC.TL_fileLocationToBeDeprecated tL_fileLocationToBeDeprecated = oz5Var.f;
                        if (tL_fileLocationToBeDeprecated != null) {
                            str = bz5Var.g;
                            fileLocation = tL_fileLocationToBeDeprecated;
                            document = null;
                            mgaVar = null;
                            r4fVar2 = null;
                        } else {
                            TLRPC.Document document2 = oz5Var.i;
                            if (document2 != null) {
                                document = document2;
                                mgaVar = null;
                            } else {
                                mga mgaVar3 = oz5Var.h;
                                if (mgaVar3 != null) {
                                    mgaVar = mgaVar3;
                                    document = null;
                                    mgaVar2 = null;
                                    fileLocation = mgaVar2;
                                    r4fVar = mgaVar2;
                                    str = fileLocation;
                                    r4fVar2 = r4fVar;
                                } else {
                                    r4f r4fVar3 = oz5Var.v;
                                    if (r4fVar3 != null) {
                                        r4fVar = r4fVar3;
                                        document = null;
                                        mgaVar = null;
                                        fileLocation = null;
                                        str = fileLocation;
                                        r4fVar2 = r4fVar;
                                    } else {
                                        document = null;
                                        mgaVar = null;
                                    }
                                }
                            }
                            mgaVar2 = mgaVar;
                            fileLocation = mgaVar2;
                            r4fVar = mgaVar2;
                            str = fileLocation;
                            r4fVar2 = r4fVar;
                        }
                        hk4.I(bz5Var.o).i(i5, document, mgaVar, r4fVar2, fileLocation, str);
                    }
                }
                return;
            case 4:
                nz5 nz5Var2 = (nz5) this.c;
                ez5 ez5Var = (ez5) this.d;
                byte b2 = this.b;
                LinkedList linkedList = nz5Var2.B;
                HashMap hashMap = nz5Var2.C;
                if (ez5Var != null) {
                    File file2 = ez5Var.b;
                    nz5Var2.E--;
                    int i7 = ez5Var.h;
                    String str4 = ez5Var.a;
                    if (b2 == 1) {
                        if (ez5Var.f) {
                            xe5 xe5Var = new xe5(nz5Var2, new ez5(nz5Var2, ez5Var.a, file2, ez5Var.c, ez5Var.h), (byte) 18);
                            nz5Var2.D.put(str4, xe5Var);
                            an.i3(xe5Var, 1000L);
                        } else {
                            hashMap.remove(str4);
                            e38.f(i7).k(139, str4, 0);
                        }
                    } else if (b2 == 2) {
                        hashMap.remove(str4);
                        File file3 = new File(hk4.B(4), Utilities.a(str4) + "." + ez5Var.c);
                        if (file2.renameTo(file3)) {
                            file = file3.toString();
                        } else {
                            file = file2.toString();
                        }
                        e38.f(i7).k(138, str4, file);
                    }
                }
                while (nz5Var2.E < 2 && !linkedList.isEmpty()) {
                    ((ez5) linkedList.poll()).executeOnExecutor(AsyncTask.THREAD_POOL_EXECUTOR, null, null, null);
                    nz5Var2.E++;
                }
                return;
            case 5:
                lq6 lq6Var = (lq6) this.c;
                byte b3 = this.b;
                kq6 kq6Var = (kq6) this.d;
                try {
                    if (b3 == 2) {
                        lq6Var.getMessagesStorage().b.executeFast("DELETE FROM sharing_locations WHERE 1").stepThis().dispose();
                    } else if (b3 == 1) {
                        if (kq6Var != null) {
                            lq6Var.getMessagesStorage().b.executeFast("DELETE FROM sharing_locations WHERE uid = " + kq6Var.a).stepThis().dispose();
                        } else {
                            return;
                        }
                    } else if (kq6Var != null) {
                        SQLitePreparedStatement executeFast = lq6Var.getMessagesStorage().b.executeFast("REPLACE INTO sharing_locations VALUES(?, ?, ?, ?, ?, ?)");
                        executeFast.requery();
                        NativeByteBuffer nativeByteBuffer = new NativeByteBuffer(kq6Var.h.k.getObjectSize());
                        kq6Var.h.k.serializeToStream(nativeByteBuffer);
                        executeFast.bindLong(1, kq6Var.a);
                        executeFast.bindInteger(2, kq6Var.b);
                        executeFast.bindInteger(3, kq6Var.c);
                        executeFast.bindInteger(4, kq6Var.d);
                        executeFast.bindByteBuffer(5, nativeByteBuffer);
                        executeFast.bindInteger(6, kq6Var.f);
                        executeFast.step();
                        executeFast.dispose();
                        nativeByteBuffer.reuse();
                    } else {
                        return;
                    }
                    return;
                } catch (Exception e) {
                    mk4.g(e, true);
                    return;
                }
            case 6:
                q57 q57Var = (q57) this.c;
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
                    q57Var.getMessagesStorage().b.executeFast("DELETE FROM web_recent_v3 WHERE id = '" + document3.id + "' AND type = " + i4).stepThis().dispose();
                    return;
                } catch (Exception e2) {
                    mk4.g(e2, true);
                    return;
                }
            case 7:
                q57 q57Var2 = (q57) this.c;
                byte b5 = this.b;
                TL_account.TL_emojiStatuses tL_emojiStatuses = (TL_account.TL_emojiStatuses) this.d;
                try {
                    q57Var2.getMessagesStorage().b.executeFast("DELETE FROM emoji_statuses WHERE type = " + ((int) b5)).stepThis().dispose();
                    SQLitePreparedStatement executeFast2 = q57Var2.getMessagesStorage().b.executeFast("INSERT INTO emoji_statuses VALUES(?, ?)");
                    executeFast2.requery();
                    NativeByteBuffer nativeByteBuffer2 = new NativeByteBuffer(tL_emojiStatuses.getObjectSize());
                    tL_emojiStatuses.serializeToStream(nativeByteBuffer2);
                    executeFast2.bindByteBuffer(1, nativeByteBuffer2);
                    executeFast2.bindInteger(2, b5);
                    executeFast2.step();
                    nativeByteBuffer2.reuse();
                    executeFast2.dispose();
                } catch (Exception e3) {
                    mk4.g(e3, true);
                }
                q57Var2.L0[b5] = false;
                return;
            case 8:
                q57 q57Var3 = (q57) this.c;
                TLRPC.StickerSet stickerSet = (TLRPC.StickerSet) this.d;
                byte b6 = this.b;
                q57Var3.X.l(stickerSet.id);
                q57Var3.e1(b6, false, true, false, new l47(q57Var3, stickerSet, (byte) 1));
                return;
            case 9:
                Pair pair = (Pair) this.d;
                ((hd7) this.c).b.i.o(((Integer) pair.first).intValue(), (xc7) pair.second, this.b);
                return;
            case 10:
                kq7 kq7Var = (kq7) this.c;
                at2 at2Var = (at2) this.d;
                byte b7 = this.b;
                if (at2Var != null) {
                    at2Var.a(Integer.valueOf(b7), null);
                }
                kq7Var.getNotificationCenter().k(2, 8192);
                return;
            case 11:
                at7 at7Var = (at7) this.c;
                at7Var.j1((TLRPC.messages_Dialogs) this.d, this.b);
                try {
                    at7Var.a.b(new xq7(at7Var, (byte) 26));
                    return;
                } catch (Exception e4) {
                    at7Var.p(e4, true);
                    return;
                }
            case 12:
                byte b8 = this.b;
                ArrayList arrayList2 = (ArrayList) this.d;
                cx3 downloadController = ((at7) this.c).getDownloadController();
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
                        dx3 dx3Var = (dx3) arrayList2.get(i8);
                        TLObject tLObject = dx3Var.a;
                        if (tLObject instanceof TLRPC.Document) {
                            str2 = hk4.t(null, (TLRPC.Document) tLObject);
                            photoSize = null;
                        } else if (tLObject instanceof TLRPC.Photo) {
                            TLRPC.PhotoSize y = hk4.y(((TLRPC.Photo) tLObject).sizes, an.b1(false), false, null, false);
                            photoSize = y;
                            str2 = hk4.t(null, y);
                        } else {
                            str2 = null;
                            photoSize = null;
                        }
                        if (str2 != null && !hashMap2.containsKey(str2)) {
                            TLObject tLObject2 = dx3Var.a;
                            if (photoSize != null) {
                                TLRPC.Photo photo = (TLRPC.Photo) tLObject2;
                                if (dx3Var.d) {
                                    i3 = 2;
                                } else if (dx3Var.e) {
                                    i3 = 1;
                                } else {
                                    i3 = 0;
                                }
                                downloadController.getFileLoader().Y(oz5.i(photoSize, photo), dx3Var.f, null, 0, i3);
                            } else if (tLObject2 instanceof TLRPC.Document) {
                                TLRPC.Document document4 = (TLRPC.Document) tLObject2;
                                hk4 fileLoader = downloadController.getFileLoader();
                                String str5 = dx3Var.f;
                                if (dx3Var.d) {
                                    i2 = 2;
                                } else {
                                    i2 = 0;
                                }
                                fileLoader.a0(document4, str5, 0, i2);
                            }
                            arrayList.add(dx3Var);
                            hashMap2.put(str2, dx3Var);
                            downloadController.h.put(new Pair(Long.valueOf(dx3Var.c), Integer.valueOf(dx3Var.b)), dx3Var);
                        }
                    }
                    return;
                }
                return;
            case 13:
                ((rh8) this.c).F1((mga) this.d, this.b);
                return;
            case 14:
                jn0 jn0Var = (jn0) this.d;
                byte b9 = this.b;
                p3a p3aVar = ((k3a) this.c).a;
                if (p3aVar.H != null) {
                    p3a.c(jn0Var.b, "");
                    ((ez9) p3aVar.H).c(jn0Var, b9);
                    return;
                }
                return;
            default:
                c4b c4bVar = (c4b) this.c;
                final pw1 pw1Var = (pw1) this.d;
                byte b10 = this.b;
                if (!c4bVar.r()) {
                    an.h3(new Runnable() {
                        @Override
                        public final void run() {
                            byte b11 = r2;
                            pw1 pw1Var2 = pw1Var;
                            switch (b11) {
                                case 0:
                                    pw1Var2.a(Boolean.FALSE);
                                    return;
                                default:
                                    pw1Var2.a(Boolean.FALSE);
                                    return;
                            }
                        }
                    });
                    return;
                }
                TL_account.inputSimStatus inputsimstatus = h4b.d(c4bVar.d, a.b, c4bVar.a()).a;
                if (inputsimstatus == null) {
                    inputsimstatus = new TL_account.inputSimStatus();
                }
                if (b10 == 1) {
                    inputsimstatus.status = w8c.simMatchStatusSimMissing;
                    inputsimstatus.slots = null;
                    inputsimstatus.ambiguous = false;
                    inputsimstatus.active_subscription_count = 0;
                    inputsimstatus.flags = (inputsimstatus.flags & (-3)) | 16;
                } else if (b10 == 2) {
                    inputsimstatus.status = w8c.simMatchStatusNumberMismatch;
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
                    inputsimstatus.status = w8c.simMatchStatusMatched;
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
                            if (inputsimslot5.subscription_id == c4bVar.d) {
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
                    an.h3(new Runnable() {
                        @Override
                        public final void run() {
                            byte b11 = r2;
                            pw1 pw1Var2 = pw1Var;
                            switch (b11) {
                                case 0:
                                    pw1Var2.a(Boolean.FALSE);
                                    return;
                                default:
                                    pw1Var2.a(Boolean.FALSE);
                                    return;
                            }
                        }
                    });
                    return;
                }
                inputsimstatus.env = h4b.e(a.b);
                inputsimstatus.trigger = "recovery";
                inputsimstatus.seq = c4bVar.w();
                inputsimstatus.check_date = (int) (System.currentTimeMillis() / 1000);
                inputsimstatus.fresh = true;
                c4bVar.v("debug report: ".concat(c4b.f(inputsimstatus)));
                c4bVar.k(inputsimstatus, c4b.C(inputsimstatus));
                c4bVar.D();
                c4bVar.K = inputsimstatus.seq;
                c4bVar.L = new rx9(pw1Var, (byte) 10);
                c4bVar.w = 0;
                c4bVar.m();
                return;
        }
    }

    public ck4(Object obj, Object obj2, int i, byte b) {
        this.a = b;
        this.c = obj;
        this.d = obj2;
        this.b = i;
    }
}
