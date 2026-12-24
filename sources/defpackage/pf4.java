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
public final class pf4 implements Runnable {
    public final byte a;
    public final byte b;
    public final Object c;
    public final Object d;

    public pf4(Object obj, int i, Object obj2, byte b) {
        this.a = b;
        this.c = obj;
        this.b = i;
        this.d = obj2;
    }

    @Override
    public final void run() {
        int R;
        int i;
        tt5 tt5Var;
        gu5 gu5Var;
        TLRPC.Document document;
        i9a i9aVar;
        vbd vbdVar;
        TLRPC.FileLocation fileLocation;
        i9a i9aVar2;
        String str;
        vbd vbdVar2;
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
                uf4 uf4Var = (uf4) this.c;
                String str3 = (String) this.d;
                byte b = this.b;
                ef4 ef4Var = (ef4) uf4Var.w.get(str3);
                if (ef4Var != null && ef4Var.X0 != (R = uf4Var.R(b))) {
                    ef4Var.X0 = R;
                    wf4 wf4Var = ef4Var.f1;
                    ((ArrayList) wf4Var.d).remove(ef4Var);
                    wf4Var.a(ef4Var);
                    wf4Var.b(false);
                    StringBuilder p = vu8.p("update priority ", str3, " position in queue ");
                    p.append(((ArrayList) ef4Var.f1.d).indexOf(ef4Var));
                    p.append(" account=");
                    o40.q(uf4Var.currentAccount, p);
                    return;
                }
                return;
            case 1:
                ((l59) ((qh3) this.c).c).e(this.b, (Serializable) this.d);
                return;
            case 2:
                nu3 nu3Var = (nu3) this.c;
                ((ou3) this.d).n(nu3Var.a, nu3Var.b, this.b);
                return;
            case 3:
                fu5 fu5Var = (fu5) this.c;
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
                    if (z3 != 0 && (tt5Var = (tt5) fu5Var.k.get(z3)) != null && (gu5Var = tt5Var.i) != null) {
                        TLRPC.TL_fileLocationToBeDeprecated tL_fileLocationToBeDeprecated = gu5Var.f;
                        if (tL_fileLocationToBeDeprecated != null) {
                            str = tt5Var.g;
                            fileLocation = tL_fileLocationToBeDeprecated;
                            document = null;
                            i9aVar = null;
                            vbdVar2 = null;
                        } else {
                            TLRPC.Document document2 = gu5Var.i;
                            if (document2 != null) {
                                document = document2;
                                i9aVar = null;
                            } else {
                                i9a i9aVar3 = gu5Var.h;
                                if (i9aVar3 != null) {
                                    i9aVar = i9aVar3;
                                    document = null;
                                    i9aVar2 = null;
                                    fileLocation = i9aVar2;
                                    vbdVar = i9aVar2;
                                    str = fileLocation;
                                    vbdVar2 = vbdVar;
                                } else {
                                    vbd vbdVar3 = gu5Var.v;
                                    if (vbdVar3 != null) {
                                        vbdVar = vbdVar3;
                                        document = null;
                                        i9aVar = null;
                                        fileLocation = null;
                                        str = fileLocation;
                                        vbdVar2 = vbdVar;
                                    } else {
                                        document = null;
                                        i9aVar = null;
                                    }
                                }
                            }
                            i9aVar2 = i9aVar;
                            fileLocation = i9aVar2;
                            vbdVar = i9aVar2;
                            str = fileLocation;
                            vbdVar2 = vbdVar;
                        }
                        uf4.I(tt5Var.o).i(i5, document, i9aVar, vbdVar2, fileLocation, str);
                    }
                }
                return;
            case 4:
                fu5 fu5Var2 = (fu5) this.c;
                wt5 wt5Var = (wt5) this.d;
                byte b2 = this.b;
                LinkedList linkedList = fu5Var2.B;
                HashMap hashMap = fu5Var2.C;
                if (wt5Var != null) {
                    File file2 = wt5Var.b;
                    fu5Var2.E--;
                    int i7 = wt5Var.h;
                    String str4 = wt5Var.a;
                    if (b2 == 1) {
                        if (wt5Var.f) {
                            ek5 ek5Var = new ek5(fu5Var2, new wt5(fu5Var2, wt5Var.a, file2, wt5Var.c, wt5Var.h), (byte) 10);
                            fu5Var2.D.put(str4, ek5Var);
                            bm.h3(ek5Var, 1000L);
                        } else {
                            hashMap.remove(str4);
                            xw7.f(i7).k(139, str4, 0);
                        }
                    } else if (b2 == 2) {
                        hashMap.remove(str4);
                        File file3 = new File(uf4.B(4), Utilities.a(str4) + "." + wt5Var.c);
                        if (file2.renameTo(file3)) {
                            file = file3.toString();
                        } else {
                            file = file2.toString();
                        }
                        xw7.f(i7).k(138, str4, file);
                    }
                }
                while (fu5Var2.E < 2 && !linkedList.isEmpty()) {
                    ((wt5) linkedList.poll()).executeOnExecutor(AsyncTask.THREAD_POOL_EXECUTOR, null, null, null);
                    fu5Var2.E++;
                }
                return;
            case 5:
                qk6 qk6Var = (qk6) this.c;
                byte b3 = this.b;
                pk6 pk6Var = (pk6) this.d;
                try {
                    if (b3 == 2) {
                        qk6Var.getMessagesStorage().b.executeFast("DELETE FROM sharing_locations WHERE 1").stepThis().dispose();
                    } else if (b3 == 1) {
                        if (pk6Var != null) {
                            qk6Var.getMessagesStorage().b.executeFast("DELETE FROM sharing_locations WHERE uid = " + pk6Var.a).stepThis().dispose();
                        } else {
                            return;
                        }
                    } else if (pk6Var != null) {
                        SQLitePreparedStatement executeFast = qk6Var.getMessagesStorage().b.executeFast("REPLACE INTO sharing_locations VALUES(?, ?, ?, ?, ?, ?)");
                        executeFast.requery();
                        NativeByteBuffer nativeByteBuffer = new NativeByteBuffer(pk6Var.h.k.getObjectSize());
                        pk6Var.h.k.serializeToStream(nativeByteBuffer);
                        executeFast.bindLong(1, pk6Var.a);
                        executeFast.bindInteger(2, pk6Var.b);
                        executeFast.bindInteger(3, pk6Var.c);
                        executeFast.bindInteger(4, pk6Var.d);
                        executeFast.bindByteBuffer(5, nativeByteBuffer);
                        executeFast.bindInteger(6, pk6Var.f);
                        executeFast.step();
                        executeFast.dispose();
                        nativeByteBuffer.reuse();
                    } else {
                        return;
                    }
                    return;
                } catch (Exception e) {
                    zf4.g(e, true);
                    return;
                }
            case 6:
                uz6 uz6Var = (uz6) this.c;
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
                    uz6Var.getMessagesStorage().b.executeFast("DELETE FROM web_recent_v3 WHERE id = '" + document3.id + "' AND type = " + i4).stepThis().dispose();
                    return;
                } catch (Exception e2) {
                    zf4.g(e2, true);
                    return;
                }
            case 7:
                uz6 uz6Var2 = (uz6) this.c;
                byte b5 = this.b;
                TL_account.TL_emojiStatuses tL_emojiStatuses = (TL_account.TL_emojiStatuses) this.d;
                try {
                    uz6Var2.getMessagesStorage().b.executeFast("DELETE FROM emoji_statuses WHERE type = " + ((int) b5)).stepThis().dispose();
                    SQLitePreparedStatement executeFast2 = uz6Var2.getMessagesStorage().b.executeFast("INSERT INTO emoji_statuses VALUES(?, ?)");
                    executeFast2.requery();
                    NativeByteBuffer nativeByteBuffer2 = new NativeByteBuffer(tL_emojiStatuses.getObjectSize());
                    tL_emojiStatuses.serializeToStream(nativeByteBuffer2);
                    executeFast2.bindByteBuffer(1, nativeByteBuffer2);
                    executeFast2.bindInteger(2, b5);
                    executeFast2.step();
                    nativeByteBuffer2.reuse();
                    executeFast2.dispose();
                } catch (Exception e3) {
                    zf4.g(e3, true);
                }
                uz6Var2.I0[b5] = false;
                return;
            case 8:
                uz6 uz6Var3 = (uz6) this.c;
                TLRPC.StickerSet stickerSet = (TLRPC.StickerSet) this.d;
                byte b6 = this.b;
                uz6Var3.U.l(stickerSet.id);
                uz6Var3.e1(b6, false, true, false, new qy6(uz6Var3, stickerSet, (byte) 1));
                return;
            case 9:
                Pair pair = (Pair) this.d;
                ((p77) this.c).b.i.n(((Integer) pair.first).intValue(), (f77) pair.second, this.b);
                return;
            case 10:
                pk7 pk7Var = (pk7) this.c;
                xq2 xq2Var = (xq2) this.d;
                byte b7 = this.b;
                if (xq2Var != null) {
                    xq2Var.a(Integer.valueOf(b7), null);
                }
                pk7Var.getNotificationCenter().k(2, 8192);
                return;
            case 11:
                en7 en7Var = (en7) this.c;
                en7Var.i1((TLRPC.messages_Dialogs) this.d, this.b);
                try {
                    en7Var.a.b(new bl7(en7Var, (byte) 26));
                    return;
                } catch (Exception e4) {
                    en7Var.p(e4, true);
                    return;
                }
            case 12:
                byte b8 = this.b;
                ArrayList arrayList2 = (ArrayList) this.d;
                ot3 downloadController = ((en7) this.c).getDownloadController();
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
                        pt3 pt3Var = (pt3) arrayList2.get(i8);
                        TLObject tLObject = pt3Var.a;
                        if (tLObject instanceof TLRPC.Document) {
                            str2 = uf4.t(null, (TLRPC.Document) tLObject);
                            photoSize = null;
                        } else if (tLObject instanceof TLRPC.Photo) {
                            TLRPC.PhotoSize y = uf4.y(((TLRPC.Photo) tLObject).sizes, bm.b1(false), false, null, false);
                            photoSize = y;
                            str2 = uf4.t(null, y);
                        } else {
                            str2 = null;
                            photoSize = null;
                        }
                        if (str2 != null && !hashMap2.containsKey(str2)) {
                            TLObject tLObject2 = pt3Var.a;
                            if (photoSize != null) {
                                TLRPC.Photo photo = (TLRPC.Photo) tLObject2;
                                if (pt3Var.d) {
                                    i3 = 2;
                                } else if (pt3Var.e) {
                                    i3 = 1;
                                } else {
                                    i3 = 0;
                                }
                                downloadController.getFileLoader().Y(gu5.i(photoSize, photo), pt3Var.f, null, 0, i3);
                            } else if (tLObject2 instanceof TLRPC.Document) {
                                TLRPC.Document document4 = (TLRPC.Document) tLObject2;
                                uf4 fileLoader = downloadController.getFileLoader();
                                String str5 = pt3Var.f;
                                if (pt3Var.d) {
                                    i2 = 2;
                                } else {
                                    i2 = 0;
                                }
                                fileLoader.a0(document4, str5, 0, i2);
                            }
                            arrayList.add(pt3Var);
                            hashMap2.put(str2, pt3Var);
                            downloadController.h.put(new Pair(Long.valueOf(pt3Var.c), Integer.valueOf(pt3Var.b)), pt3Var);
                        }
                    }
                    return;
                }
                return;
            case 13:
                ((jb8) this.c).y1((i9a) this.d, this.b);
                return;
            case 14:
                vl0 vl0Var = (vl0) this.d;
                byte b9 = this.b;
                dx9 dx9Var = ((yw9) this.c).a;
                if (dx9Var.E != null) {
                    dx9.c(vl0Var.b, "");
                    ((rs9) dx9Var.E).c(vl0Var, b9);
                    return;
                }
                return;
            default:
                swa swaVar = (swa) this.c;
                final nx1 nx1Var = (nx1) this.d;
                byte b10 = this.b;
                if (!swaVar.r()) {
                    bm.g3(new Runnable() {
                        @Override
                        public final void run() {
                            byte b11 = r2;
                            nx1 nx1Var2 = nx1Var;
                            switch (b11) {
                                case 0:
                                    nx1Var2.a(Boolean.FALSE);
                                    return;
                                default:
                                    nx1Var2.a(Boolean.FALSE);
                                    return;
                            }
                        }
                    });
                    return;
                }
                TL_account.inputSimStatus inputsimstatus = xwa.d(swaVar.d, a.b, swaVar.a()).a;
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
                            if (inputsimslot5.subscription_id == swaVar.d) {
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
                    bm.g3(new Runnable() {
                        @Override
                        public final void run() {
                            byte b11 = r2;
                            nx1 nx1Var2 = nx1Var;
                            switch (b11) {
                                case 0:
                                    nx1Var2.a(Boolean.FALSE);
                                    return;
                                default:
                                    nx1Var2.a(Boolean.FALSE);
                                    return;
                            }
                        }
                    });
                    return;
                }
                inputsimstatus.env = xwa.e(a.b);
                inputsimstatus.trigger = "recovery";
                inputsimstatus.seq = swaVar.w();
                inputsimstatus.check_date = (int) (System.currentTimeMillis() / 1000);
                inputsimstatus.fresh = true;
                swaVar.v("debug report: ".concat(swa.f(inputsimstatus)));
                swaVar.k(inputsimstatus, swa.C(inputsimstatus));
                swaVar.D();
                swaVar.H = inputsimstatus.seq;
                swaVar.I = new gr9(nx1Var, (byte) 11);
                swaVar.w = 0;
                swaVar.m();
                return;
        }
    }

    public pf4(Object obj, Object obj2, int i, byte b) {
        this.a = b;
        this.c = obj;
        this.d = obj2;
        this.b = i;
    }
}
