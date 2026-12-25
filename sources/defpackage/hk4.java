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
public final class hk4 implements Runnable {
    public final byte a;
    public final byte b;
    public final Object c;
    public final Object d;

    public hk4(Object obj, int i, Object obj2, byte b) {
        this.a = b;
        this.c = obj;
        this.b = i;
        this.d = obj2;
    }

    @Override
    public final void run() {
        int R;
        int i;
        gz5 gz5Var;
        tz5 tz5Var;
        TLRPC.Document document;
        ufa ufaVar;
        bkd bkdVar;
        TLRPC.FileLocation fileLocation;
        ufa ufaVar2;
        String str;
        bkd bkdVar2;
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
                mk4 mk4Var = (mk4) this.c;
                String str3 = (String) this.d;
                byte b = this.b;
                wj4 wj4Var = (wj4) mk4Var.w.get(str3);
                if (wj4Var != null && wj4Var.X0 != (R = mk4Var.R(b))) {
                    wj4Var.X0 = R;
                    ok4 ok4Var = wj4Var.f1;
                    ((ArrayList) ok4Var.d).remove(wj4Var);
                    ok4Var.a(wj4Var);
                    ok4Var.b(false);
                    StringBuilder p = k09.p("update priority ", str3, " position in queue ");
                    p.append(((ArrayList) wj4Var.f1.d).indexOf(wj4Var));
                    p.append(" account=");
                    y50.q(mk4Var.currentAccount, p);
                    return;
                }
                return;
            case 1:
                ((cb9) ((kl3) this.c).c).g(this.b, (Serializable) this.d);
                return;
            case 2:
                gy3 gy3Var = (gy3) this.c;
                ((hy3) this.d).o(gy3Var.a, gy3Var.b, this.b);
                return;
            case 3:
                sz5 sz5Var = (sz5) this.c;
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
                    if (z3 != 0 && (gz5Var = (gz5) sz5Var.k.get(z3)) != null && (tz5Var = gz5Var.i) != null) {
                        TLRPC.TL_fileLocationToBeDeprecated tL_fileLocationToBeDeprecated = tz5Var.f;
                        if (tL_fileLocationToBeDeprecated != null) {
                            str = gz5Var.g;
                            fileLocation = tL_fileLocationToBeDeprecated;
                            document = null;
                            ufaVar = null;
                            bkdVar2 = null;
                        } else {
                            TLRPC.Document document2 = tz5Var.i;
                            if (document2 != null) {
                                document = document2;
                                ufaVar = null;
                            } else {
                                ufa ufaVar3 = tz5Var.h;
                                if (ufaVar3 != null) {
                                    ufaVar = ufaVar3;
                                    document = null;
                                    ufaVar2 = null;
                                    fileLocation = ufaVar2;
                                    bkdVar = ufaVar2;
                                    str = fileLocation;
                                    bkdVar2 = bkdVar;
                                } else {
                                    bkd bkdVar3 = tz5Var.v;
                                    if (bkdVar3 != null) {
                                        bkdVar = bkdVar3;
                                        document = null;
                                        ufaVar = null;
                                        fileLocation = null;
                                        str = fileLocation;
                                        bkdVar2 = bkdVar;
                                    } else {
                                        document = null;
                                        ufaVar = null;
                                    }
                                }
                            }
                            ufaVar2 = ufaVar;
                            fileLocation = ufaVar2;
                            bkdVar = ufaVar2;
                            str = fileLocation;
                            bkdVar2 = bkdVar;
                        }
                        mk4.I(gz5Var.o).i(i5, document, ufaVar, bkdVar2, fileLocation, str);
                    }
                }
                return;
            case 4:
                sz5 sz5Var2 = (sz5) this.c;
                jz5 jz5Var = (jz5) this.d;
                byte b2 = this.b;
                LinkedList linkedList = sz5Var2.B;
                HashMap hashMap = sz5Var2.C;
                if (jz5Var != null) {
                    File file2 = jz5Var.b;
                    sz5Var2.E--;
                    int i7 = jz5Var.h;
                    String str4 = jz5Var.a;
                    if (b2 == 1) {
                        if (jz5Var.f) {
                            af5 af5Var = new af5(sz5Var2, new jz5(sz5Var2, jz5Var.a, file2, jz5Var.c, jz5Var.h), (byte) 18);
                            sz5Var2.D.put(str4, af5Var);
                            cn.h3(af5Var, 1000L);
                        } else {
                            hashMap.remove(str4);
                            v28.f(i7).k(139, str4, 0);
                        }
                    } else if (b2 == 2) {
                        hashMap.remove(str4);
                        File file3 = new File(mk4.B(4), Utilities.a(str4) + "." + jz5Var.c);
                        if (file2.renameTo(file3)) {
                            file = file3.toString();
                        } else {
                            file = file2.toString();
                        }
                        v28.f(i7).k(138, str4, file);
                    }
                }
                while (sz5Var2.E < 2 && !linkedList.isEmpty()) {
                    ((jz5) linkedList.poll()).executeOnExecutor(AsyncTask.THREAD_POOL_EXECUTOR, null, null, null);
                    sz5Var2.E++;
                }
                return;
            case 5:
                pq6 pq6Var = (pq6) this.c;
                byte b3 = this.b;
                oq6 oq6Var = (oq6) this.d;
                try {
                    if (b3 == 2) {
                        pq6Var.getMessagesStorage().b.executeFast("DELETE FROM sharing_locations WHERE 1").stepThis().dispose();
                    } else if (b3 == 1) {
                        if (oq6Var != null) {
                            pq6Var.getMessagesStorage().b.executeFast("DELETE FROM sharing_locations WHERE uid = " + oq6Var.a).stepThis().dispose();
                        } else {
                            return;
                        }
                    } else if (oq6Var != null) {
                        SQLitePreparedStatement executeFast = pq6Var.getMessagesStorage().b.executeFast("REPLACE INTO sharing_locations VALUES(?, ?, ?, ?, ?, ?)");
                        executeFast.requery();
                        NativeByteBuffer nativeByteBuffer = new NativeByteBuffer(oq6Var.h.k.getObjectSize());
                        oq6Var.h.k.serializeToStream(nativeByteBuffer);
                        executeFast.bindLong(1, oq6Var.a);
                        executeFast.bindInteger(2, oq6Var.b);
                        executeFast.bindInteger(3, oq6Var.c);
                        executeFast.bindInteger(4, oq6Var.d);
                        executeFast.bindByteBuffer(5, nativeByteBuffer);
                        executeFast.bindInteger(6, oq6Var.f);
                        executeFast.step();
                        executeFast.dispose();
                        nativeByteBuffer.reuse();
                    } else {
                        return;
                    }
                    return;
                } catch (Exception e) {
                    rk4.g(e, true);
                    return;
                }
            case 6:
                i57 i57Var = (i57) this.c;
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
                    i57Var.getMessagesStorage().b.executeFast("DELETE FROM web_recent_v3 WHERE id = '" + document3.id + "' AND type = " + i4).stepThis().dispose();
                    return;
                } catch (Exception e2) {
                    rk4.g(e2, true);
                    return;
                }
            case 7:
                i57 i57Var2 = (i57) this.c;
                byte b5 = this.b;
                TL_account.TL_emojiStatuses tL_emojiStatuses = (TL_account.TL_emojiStatuses) this.d;
                try {
                    i57Var2.getMessagesStorage().b.executeFast("DELETE FROM emoji_statuses WHERE type = " + ((int) b5)).stepThis().dispose();
                    SQLitePreparedStatement executeFast2 = i57Var2.getMessagesStorage().b.executeFast("INSERT INTO emoji_statuses VALUES(?, ?)");
                    executeFast2.requery();
                    NativeByteBuffer nativeByteBuffer2 = new NativeByteBuffer(tL_emojiStatuses.getObjectSize());
                    tL_emojiStatuses.serializeToStream(nativeByteBuffer2);
                    executeFast2.bindByteBuffer(1, nativeByteBuffer2);
                    executeFast2.bindInteger(2, b5);
                    executeFast2.step();
                    nativeByteBuffer2.reuse();
                    executeFast2.dispose();
                } catch (Exception e3) {
                    rk4.g(e3, true);
                }
                i57Var2.L0[b5] = false;
                return;
            case 8:
                i57 i57Var3 = (i57) this.c;
                TLRPC.StickerSet stickerSet = (TLRPC.StickerSet) this.d;
                byte b6 = this.b;
                i57Var3.X.l(stickerSet.id);
                i57Var3.e1(b6, false, true, false, new e47(i57Var3, stickerSet, (byte) 1));
                return;
            case 9:
                Pair pair = (Pair) this.d;
                ((ad7) this.c).b.i.o(((Integer) pair.first).intValue(), (qc7) pair.second, this.b);
                return;
            case 10:
                cq7 cq7Var = (cq7) this.c;
                gt2 gt2Var = (gt2) this.d;
                byte b7 = this.b;
                if (gt2Var != null) {
                    gt2Var.a(Integer.valueOf(b7), null);
                }
                cq7Var.getNotificationCenter().k(2, 8192);
                return;
            case 11:
                qs7 qs7Var = (qs7) this.c;
                qs7Var.i1((TLRPC.messages_Dialogs) this.d, this.b);
                try {
                    qs7Var.a.b(new oq7(qs7Var, (byte) 26));
                    return;
                } catch (Exception e4) {
                    qs7Var.p(e4, true);
                    return;
                }
            case 12:
                byte b8 = this.b;
                ArrayList arrayList2 = (ArrayList) this.d;
                gx3 downloadController = ((qs7) this.c).getDownloadController();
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
                        hx3 hx3Var = (hx3) arrayList2.get(i8);
                        TLObject tLObject = hx3Var.a;
                        if (tLObject instanceof TLRPC.Document) {
                            str2 = mk4.t(null, (TLRPC.Document) tLObject);
                            photoSize = null;
                        } else if (tLObject instanceof TLRPC.Photo) {
                            TLRPC.PhotoSize y = mk4.y(((TLRPC.Photo) tLObject).sizes, cn.b1(false), false, null, false);
                            photoSize = y;
                            str2 = mk4.t(null, y);
                        } else {
                            str2 = null;
                            photoSize = null;
                        }
                        if (str2 != null && !hashMap2.containsKey(str2)) {
                            TLObject tLObject2 = hx3Var.a;
                            if (photoSize != null) {
                                TLRPC.Photo photo = (TLRPC.Photo) tLObject2;
                                if (hx3Var.d) {
                                    i3 = 2;
                                } else if (hx3Var.e) {
                                    i3 = 1;
                                } else {
                                    i3 = 0;
                                }
                                downloadController.getFileLoader().Y(tz5.i(photoSize, photo), hx3Var.f, null, 0, i3);
                            } else if (tLObject2 instanceof TLRPC.Document) {
                                TLRPC.Document document4 = (TLRPC.Document) tLObject2;
                                mk4 fileLoader = downloadController.getFileLoader();
                                String str5 = hx3Var.f;
                                if (hx3Var.d) {
                                    i2 = 2;
                                } else {
                                    i2 = 0;
                                }
                                fileLoader.a0(document4, str5, 0, i2);
                            }
                            arrayList.add(hx3Var);
                            hashMap2.put(str2, hx3Var);
                            downloadController.h.put(new Pair(Long.valueOf(hx3Var.c), Integer.valueOf(hx3Var.b)), hx3Var);
                        }
                    }
                    return;
                }
                return;
            case 13:
                ((wg8) this.c).F1((ufa) this.d, this.b);
                return;
            case 14:
                mn0 mn0Var = (mn0) this.d;
                byte b9 = this.b;
                v2a v2aVar = ((q2a) this.c).a;
                if (v2aVar.H != null) {
                    v2a.c(mn0Var.b, "");
                    ((jy9) v2aVar.H).c(mn0Var, b9);
                    return;
                }
                return;
            default:
                k3b k3bVar = (k3b) this.c;
                final uw1 uw1Var = (uw1) this.d;
                byte b10 = this.b;
                if (!k3bVar.r()) {
                    cn.g3(new Runnable() {
                        @Override
                        public final void run() {
                            byte b11 = r2;
                            uw1 uw1Var2 = uw1Var;
                            switch (b11) {
                                case 0:
                                    uw1Var2.a(Boolean.FALSE);
                                    return;
                                default:
                                    uw1Var2.a(Boolean.FALSE);
                                    return;
                            }
                        }
                    });
                    return;
                }
                TL_account.inputSimStatus inputsimstatus = p3b.d(k3bVar.d, a.b, k3bVar.a()).a;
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
                            if (inputsimslot5.subscription_id == k3bVar.d) {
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
                            uw1 uw1Var2 = uw1Var;
                            switch (b11) {
                                case 0:
                                    uw1Var2.a(Boolean.FALSE);
                                    return;
                                default:
                                    uw1Var2.a(Boolean.FALSE);
                                    return;
                            }
                        }
                    });
                    return;
                }
                inputsimstatus.env = p3b.e(a.b);
                inputsimstatus.trigger = "recovery";
                inputsimstatus.seq = k3bVar.w();
                inputsimstatus.check_date = (int) (System.currentTimeMillis() / 1000);
                inputsimstatus.fresh = true;
                k3bVar.v("debug report: ".concat(k3b.f(inputsimstatus)));
                k3bVar.k(inputsimstatus, k3b.C(inputsimstatus));
                k3bVar.D();
                k3bVar.K = inputsimstatus.seq;
                k3bVar.L = new yw9(uw1Var, (byte) 10);
                k3bVar.w = 0;
                k3bVar.m();
                return;
        }
    }

    public hk4(Object obj, Object obj2, int i, byte b) {
        this.a = b;
        this.c = obj;
        this.d = obj2;
        this.b = i;
    }
}
