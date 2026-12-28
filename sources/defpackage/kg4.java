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
public final class kg4 implements Runnable {
    public final byte a;
    public final byte b;
    public final Object c;
    public final Object d;

    public kg4(Object obj, int i, Object obj2, byte b) {
        this.a = b;
        this.c = obj;
        this.b = i;
        this.d = obj2;
    }

    @Override
    public final void run() {
        int R;
        int i;
        lt5 lt5Var;
        yt5 yt5Var;
        TLRPC.Document document;
        r6a r6aVar;
        TLObject tLObject;
        TLRPC.TL_fileLocationToBeDeprecated tL_fileLocationToBeDeprecated;
        TLObject tLObject2;
        String str;
        ?? r15;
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
                og4 og4Var = (og4) this.c;
                String str3 = (String) this.d;
                byte b = this.b;
                zf4 zf4Var = (zf4) og4Var.w.get(str3);
                if (zf4Var != null && zf4Var.T0 != (R = og4Var.R(b))) {
                    zf4Var.T0 = R;
                    qg4 qg4Var = zf4Var.b1;
                    ((ArrayList) qg4Var.d).remove(zf4Var);
                    qg4Var.a(zf4Var);
                    qg4Var.b(false);
                    StringBuilder p = vs8.p("update priority ", str3, " position in queue ");
                    p.append(((ArrayList) zf4Var.b1.d).indexOf(zf4Var));
                    p.append(" account=");
                    h50.q(og4Var.currentAccount, p);
                    return;
                }
                return;
            case 1:
                ((c39) ((ii3) this.c).c).f(this.b, (Serializable) this.d);
                return;
            case 2:
                bv3 bv3Var = (bv3) this.c;
                ((cv3) this.d).n(bv3Var.a, bv3Var.b, this.b);
                return;
            case 3:
                xt5 xt5Var = (xt5) this.c;
                ImageReceiver imageReceiver = (ImageReceiver) this.d;
                byte b2 = this.b;
                for (int i5 = 0; i5 < 3; i5++) {
                    if (i5 == 0) {
                        i = 1;
                    } else if (i5 == 1) {
                        i = 0;
                    } else {
                        i = 3;
                    }
                    int z3 = imageReceiver.z(i);
                    if (z3 != 0 && (lt5Var = (lt5) xt5Var.k.get(z3)) != null && (yt5Var = lt5Var.i) != null) {
                        TLRPC.TL_fileLocationToBeDeprecated tL_fileLocationToBeDeprecated2 = yt5Var.f;
                        if (tL_fileLocationToBeDeprecated2 != null) {
                            str = lt5Var.g;
                            tL_fileLocationToBeDeprecated = tL_fileLocationToBeDeprecated2;
                            document = null;
                            r6aVar = null;
                            r15 = 0;
                        } else {
                            TLRPC.Document document2 = yt5Var.i;
                            if (document2 != null) {
                                document = document2;
                                r6aVar = null;
                            } else {
                                r6a r6aVar2 = yt5Var.h;
                                if (r6aVar2 != null) {
                                    r6aVar = r6aVar2;
                                    document = null;
                                    tLObject2 = null;
                                    tL_fileLocationToBeDeprecated = tLObject2;
                                    tLObject = tLObject2;
                                    str = tL_fileLocationToBeDeprecated;
                                    r15 = tLObject;
                                } else {
                                    TLObject tLObject3 = yt5Var.v;
                                    if (tLObject3 != null) {
                                        tLObject = tLObject3;
                                        document = null;
                                        r6aVar = null;
                                        tL_fileLocationToBeDeprecated = null;
                                        str = tL_fileLocationToBeDeprecated;
                                        r15 = tLObject;
                                    } else {
                                        document = null;
                                        r6aVar = null;
                                    }
                                }
                            }
                            tLObject2 = r6aVar;
                            tL_fileLocationToBeDeprecated = tLObject2;
                            tLObject = tLObject2;
                            str = tL_fileLocationToBeDeprecated;
                            r15 = tLObject;
                        }
                        og4.I(lt5Var.o).i(b2, document, r6aVar, r15, tL_fileLocationToBeDeprecated, str);
                    }
                }
                return;
            case 4:
                xt5 xt5Var2 = (xt5) this.c;
                ot5 ot5Var = (ot5) this.d;
                byte b3 = this.b;
                LinkedList linkedList = xt5Var2.B;
                HashMap hashMap = xt5Var2.C;
                if (ot5Var != null) {
                    File file2 = ot5Var.b;
                    xt5Var2.E--;
                    int i6 = ot5Var.h;
                    String str4 = ot5Var.a;
                    if (b3 == 1) {
                        if (ot5Var.f) {
                            va5 va5Var = new va5(xt5Var2, new ot5(xt5Var2, ot5Var.a, file2, ot5Var.c, ot5Var.h), (byte) 18);
                            xt5Var2.D.put(str4, va5Var);
                            nm.i3(va5Var, 1000L);
                        } else {
                            hashMap.remove(str4);
                            yv7.f(i6).k(139, str4, 0);
                        }
                    } else if (b3 == 2) {
                        hashMap.remove(str4);
                        File file3 = new File(og4.B(4), Utilities.a(str4) + "." + ot5Var.c);
                        if (file2.renameTo(file3)) {
                            file = file3.toString();
                        } else {
                            file = file2.toString();
                        }
                        yv7.f(i6).k(138, str4, file);
                    }
                }
                while (xt5Var2.E < 2 && !linkedList.isEmpty()) {
                    ((ot5) linkedList.poll()).executeOnExecutor(AsyncTask.THREAD_POOL_EXECUTOR, null, null, null);
                    xt5Var2.E++;
                }
                return;
            case 5:
                ek6 ek6Var = (ek6) this.c;
                byte b4 = this.b;
                dk6 dk6Var = (dk6) this.d;
                try {
                    if (b4 == 2) {
                        ek6Var.getMessagesStorage().b.executeFast("DELETE FROM sharing_locations WHERE 1").stepThis().dispose();
                    } else if (b4 == 1) {
                        if (dk6Var != null) {
                            ek6Var.getMessagesStorage().b.executeFast("DELETE FROM sharing_locations WHERE uid = " + dk6Var.a).stepThis().dispose();
                        } else {
                            return;
                        }
                    } else if (dk6Var != null) {
                        SQLitePreparedStatement executeFast = ek6Var.getMessagesStorage().b.executeFast("REPLACE INTO sharing_locations VALUES(?, ?, ?, ?, ?, ?)");
                        executeFast.requery();
                        NativeByteBuffer nativeByteBuffer = new NativeByteBuffer(dk6Var.h.k.getObjectSize());
                        dk6Var.h.k.serializeToStream(nativeByteBuffer);
                        executeFast.bindLong(1, dk6Var.a);
                        executeFast.bindInteger(2, dk6Var.b);
                        executeFast.bindInteger(3, dk6Var.c);
                        executeFast.bindInteger(4, dk6Var.d);
                        executeFast.bindByteBuffer(5, nativeByteBuffer);
                        executeFast.bindInteger(6, dk6Var.f);
                        executeFast.step();
                        executeFast.dispose();
                        nativeByteBuffer.reuse();
                    } else {
                        return;
                    }
                    return;
                } catch (Exception e) {
                    tg4.g(e, true);
                    return;
                }
            case 6:
                sy6 sy6Var = (sy6) this.c;
                byte b5 = this.b;
                TLRPC.Document document3 = (TLRPC.Document) this.d;
                if (b5 == 0) {
                    i4 = 3;
                } else if (b5 == 1) {
                    i4 = 4;
                } else if (b5 == 5) {
                    i4 = 7;
                }
                try {
                    sy6Var.getMessagesStorage().b.executeFast("DELETE FROM web_recent_v3 WHERE id = '" + document3.id + "' AND type = " + i4).stepThis().dispose();
                    return;
                } catch (Exception e2) {
                    tg4.g(e2, true);
                    return;
                }
            case 7:
                sy6 sy6Var2 = (sy6) this.c;
                byte b6 = this.b;
                k3d k3dVar = (k3d) this.d;
                try {
                    sy6Var2.getMessagesStorage().b.executeFast("DELETE FROM emoji_statuses WHERE type = " + ((int) b6)).stepThis().dispose();
                    SQLitePreparedStatement executeFast2 = sy6Var2.getMessagesStorage().b.executeFast("INSERT INTO emoji_statuses VALUES(?, ?)");
                    executeFast2.requery();
                    NativeByteBuffer nativeByteBuffer2 = new NativeByteBuffer(k3dVar.getObjectSize());
                    k3dVar.serializeToStream(nativeByteBuffer2);
                    executeFast2.bindByteBuffer(1, nativeByteBuffer2);
                    executeFast2.bindInteger(2, b6);
                    executeFast2.step();
                    nativeByteBuffer2.reuse();
                    executeFast2.dispose();
                } catch (Exception e3) {
                    tg4.g(e3, true);
                }
                sy6Var2.L0[b6] = false;
                return;
            case 8:
                sy6 sy6Var3 = (sy6) this.c;
                TLRPC.StickerSet stickerSet = (TLRPC.StickerSet) this.d;
                byte b7 = this.b;
                sy6Var3.X.l(stickerSet.id);
                sy6Var3.e1(b7, false, true, false, new px6(sy6Var3, stickerSet, (byte) 1));
                return;
            case 9:
                Pair pair = (Pair) this.d;
                ((k67) this.c).b.i.n(((Integer) pair.first).intValue(), (a67) pair.second, this.b);
                return;
            case 10:
                gj7 gj7Var = (gj7) this.c;
                lq2 lq2Var = (lq2) this.d;
                byte b8 = this.b;
                if (lq2Var != null) {
                    lq2Var.a(Integer.valueOf(b8), null);
                }
                gj7Var.getNotificationCenter().k(2, 8192);
                return;
            case 11:
                byte b9 = this.b;
                ArrayList arrayList2 = (ArrayList) this.d;
                au3 downloadController = ((xl7) this.c).getDownloadController();
                HashMap hashMap2 = downloadController.f;
                if (!arrayList2.isEmpty()) {
                    if (b9 == 1) {
                        arrayList = downloadController.b;
                    } else if (b9 == 2) {
                        arrayList = downloadController.c;
                    } else if (b9 == 4) {
                        arrayList = downloadController.e;
                    } else {
                        arrayList = downloadController.d;
                    }
                    for (int i7 = 0; i7 < arrayList2.size(); i7++) {
                        bu3 bu3Var = (bu3) arrayList2.get(i7);
                        TLObject tLObject4 = bu3Var.a;
                        if (tLObject4 instanceof TLRPC.Document) {
                            str2 = og4.t(null, (TLRPC.Document) tLObject4);
                            photoSize = null;
                        } else if (tLObject4 instanceof TLRPC.Photo) {
                            TLRPC.PhotoSize y = og4.y(((TLRPC.Photo) tLObject4).sizes, nm.b1(false), false, null, false);
                            photoSize = y;
                            str2 = og4.t(null, y);
                        } else {
                            str2 = null;
                            photoSize = null;
                        }
                        if (str2 != null && !hashMap2.containsKey(str2)) {
                            TLObject tLObject5 = bu3Var.a;
                            if (photoSize != null) {
                                TLRPC.Photo photo = (TLRPC.Photo) tLObject5;
                                if (bu3Var.d) {
                                    i3 = 2;
                                } else if (bu3Var.e) {
                                    i3 = 1;
                                } else {
                                    i3 = 0;
                                }
                                downloadController.getFileLoader().Y(yt5.i(photoSize, photo), bu3Var.f, null, 0, i3);
                            } else if (tLObject5 instanceof TLRPC.Document) {
                                TLRPC.Document document4 = (TLRPC.Document) tLObject5;
                                og4 fileLoader = downloadController.getFileLoader();
                                String str5 = bu3Var.f;
                                if (bu3Var.d) {
                                    i2 = 2;
                                } else {
                                    i2 = 0;
                                }
                                fileLoader.a0(document4, str5, 0, i2);
                            }
                            arrayList.add(bu3Var);
                            hashMap2.put(str2, bu3Var);
                            downloadController.h.put(new Pair(Long.valueOf(bu3Var.c), Integer.valueOf(bu3Var.b)), bu3Var);
                        }
                    }
                    return;
                }
                return;
            case 12:
                xl7 xl7Var = (xl7) this.c;
                xl7Var.j1((ebd) this.d, this.b);
                try {
                    xl7Var.a.b(new lj7(xl7Var, (byte) 26));
                    return;
                } catch (Exception e4) {
                    xl7Var.p(e4, true);
                    return;
                }
            case 13:
                ((u98) this.c).F1((r6a) this.d, this.b);
                return;
            case 14:
                nm0 nm0Var = (nm0) this.d;
                byte b10 = this.b;
                hu9 hu9Var = ((cu9) this.c).a;
                if (hu9Var.H != null) {
                    hu9.c(nm0Var.b, "");
                    ((wp9) hu9Var.H).c(nm0Var, b10);
                    return;
                }
                return;
            default:
                eta etaVar = (eta) this.c;
                final av1 av1Var = (av1) this.d;
                byte b11 = this.b;
                if (!etaVar.r()) {
                    nm.h3(new Runnable() {
                        @Override
                        public final void run() {
                            byte b12 = r2;
                            av1 av1Var2 = av1Var;
                            switch (b12) {
                                case 0:
                                    av1Var2.a(Boolean.FALSE);
                                    return;
                                default:
                                    av1Var2.a(Boolean.FALSE);
                                    return;
                            }
                        }
                    });
                    return;
                }
                s7c s7cVar = (s7c) t4.m(etaVar.d, a.b, etaVar.a()).c;
                s7c s7cVar2 = s7cVar;
                if (s7cVar == null) {
                    s7cVar2 = new TLObject();
                }
                if (b11 == 1) {
                    s7cVar2.status = apc.simMatchStatusSimMissing;
                    s7cVar2.slots = null;
                    s7cVar2.ambiguous = false;
                    s7cVar2.active_subscription_count = 0;
                    s7cVar2.flags = (s7cVar2.flags & (-3)) | 16;
                } else if (b11 == 2) {
                    s7cVar2.status = apc.simMatchStatusNumberMismatch;
                    ArrayList<r7c> arrayList3 = s7cVar2.slots;
                    if (arrayList3 != null) {
                        int size = arrayList3.size();
                        int i8 = 0;
                        while (i8 < size) {
                            r7c r7cVar = arrayList3.get(i8);
                            i8++;
                            r7c r7cVar2 = r7cVar;
                            if ((r7cVar2.flags & 1) != 0) {
                                z2 = true;
                            } else {
                                z2 = false;
                            }
                            r7cVar2.number_readable = z2;
                            r7cVar2.number_matches = false;
                        }
                    }
                } else {
                    s7cVar2.status = apc.simMatchStatusMatched;
                    ArrayList<r7c> arrayList4 = s7cVar2.slots;
                    if (arrayList4 != null && !arrayList4.isEmpty()) {
                        r7c r7cVar3 = s7cVar2.slots.get(0);
                        ArrayList<r7c> arrayList5 = s7cVar2.slots;
                        int size2 = arrayList5.size();
                        int i9 = 0;
                        while (i9 < size2) {
                            r7c r7cVar4 = arrayList5.get(i9);
                            i9++;
                            r7c r7cVar5 = r7cVar4;
                            if (r7cVar5.subscription_id == etaVar.d) {
                                r7cVar3 = r7cVar5;
                            }
                        }
                        if ((r7cVar3.flags & 1) != 0) {
                            z = true;
                        } else {
                            z = false;
                        }
                        r7cVar3.number_matches = z;
                        r7cVar3.number_readable = z;
                        if (z) {
                            s7cVar2.matched_subscription_id = r7cVar3.subscription_id;
                            s7cVar2.flags |= 2;
                            s7cVar2.ambiguous = false;
                        }
                    }
                }
                if (s7cVar2.status == null) {
                    nm.h3(new Runnable() {
                        @Override
                        public final void run() {
                            byte b12 = r2;
                            av1 av1Var2 = av1Var;
                            switch (b12) {
                                case 0:
                                    av1Var2.a(Boolean.FALSE);
                                    return;
                                default:
                                    av1Var2.a(Boolean.FALSE);
                                    return;
                            }
                        }
                    });
                    return;
                }
                s7cVar2.env = t4.n(a.b);
                s7cVar2.trigger = "recovery";
                s7cVar2.seq = etaVar.w();
                s7cVar2.check_date = (int) (System.currentTimeMillis() / 1000);
                s7cVar2.fresh = true;
                etaVar.v("debug report: ".concat(eta.f(s7cVar2)));
                etaVar.k(s7cVar2, eta.C(s7cVar2));
                etaVar.D();
                etaVar.K = s7cVar2.seq;
                etaVar.L = new mo9(av1Var, (byte) 10);
                etaVar.w = 0;
                etaVar.m();
                return;
        }
    }

    public kg4(Object obj, Object obj2, int i, byte b) {
        this.a = b;
        this.c = obj;
        this.d = obj2;
        this.b = i;
    }
}
