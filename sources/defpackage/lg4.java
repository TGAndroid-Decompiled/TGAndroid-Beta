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
public final class lg4 implements Runnable {
    public final byte a;
    public final byte b;
    public final Object c;
    public final Object d;

    public lg4(Object obj, int i, Object obj2, byte b) {
        this.a = b;
        this.c = obj;
        this.b = i;
        this.d = obj2;
    }

    @Override
    public final void run() {
        int R;
        int i;
        nt5 nt5Var;
        au5 au5Var;
        TLRPC.Document document;
        n8a n8aVar;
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
                pg4 pg4Var = (pg4) this.c;
                String str3 = (String) this.d;
                byte b = this.b;
                ag4 ag4Var = (ag4) pg4Var.w.get(str3);
                if (ag4Var != null && ag4Var.T0 != (R = pg4Var.R(b))) {
                    ag4Var.T0 = R;
                    rg4 rg4Var = ag4Var.b1;
                    ((ArrayList) rg4Var.d).remove(ag4Var);
                    rg4Var.a(ag4Var);
                    rg4Var.b(false);
                    StringBuilder p = nu8.p("update priority ", str3, " position in queue ");
                    p.append(((ArrayList) ag4Var.b1.d).indexOf(ag4Var));
                    p.append(" account=");
                    h50.q(pg4Var.currentAccount, p);
                    return;
                }
                return;
            case 1:
                ((u49) ((ji3) this.c).c).f(this.b, (Serializable) this.d);
                return;
            case 2:
                cv3 cv3Var = (cv3) this.c;
                ((dv3) this.d).n(cv3Var.a, cv3Var.b, this.b);
                return;
            case 3:
                zt5 zt5Var = (zt5) this.c;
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
                    if (z3 != 0 && (nt5Var = (nt5) zt5Var.k.get(z3)) != null && (au5Var = nt5Var.i) != null) {
                        TLRPC.TL_fileLocationToBeDeprecated tL_fileLocationToBeDeprecated2 = au5Var.f;
                        if (tL_fileLocationToBeDeprecated2 != null) {
                            str = nt5Var.g;
                            tL_fileLocationToBeDeprecated = tL_fileLocationToBeDeprecated2;
                            document = null;
                            n8aVar = null;
                            r15 = 0;
                        } else {
                            TLRPC.Document document2 = au5Var.i;
                            if (document2 != null) {
                                document = document2;
                                n8aVar = null;
                            } else {
                                n8a n8aVar2 = au5Var.h;
                                if (n8aVar2 != null) {
                                    n8aVar = n8aVar2;
                                    document = null;
                                    tLObject2 = null;
                                    tL_fileLocationToBeDeprecated = tLObject2;
                                    tLObject = tLObject2;
                                    str = tL_fileLocationToBeDeprecated;
                                    r15 = tLObject;
                                } else {
                                    TLObject tLObject3 = au5Var.v;
                                    if (tLObject3 != null) {
                                        tLObject = tLObject3;
                                        document = null;
                                        n8aVar = null;
                                        tL_fileLocationToBeDeprecated = null;
                                        str = tL_fileLocationToBeDeprecated;
                                        r15 = tLObject;
                                    } else {
                                        document = null;
                                        n8aVar = null;
                                    }
                                }
                            }
                            tLObject2 = n8aVar;
                            tL_fileLocationToBeDeprecated = tLObject2;
                            tLObject = tLObject2;
                            str = tL_fileLocationToBeDeprecated;
                            r15 = tLObject;
                        }
                        pg4.I(nt5Var.o).i(b2, document, n8aVar, r15, tL_fileLocationToBeDeprecated, str);
                    }
                }
                return;
            case 4:
                zt5 zt5Var2 = (zt5) this.c;
                qt5 qt5Var = (qt5) this.d;
                byte b3 = this.b;
                LinkedList linkedList = zt5Var2.B;
                HashMap hashMap = zt5Var2.C;
                if (qt5Var != null) {
                    File file2 = qt5Var.b;
                    zt5Var2.E--;
                    int i6 = qt5Var.h;
                    String str4 = qt5Var.a;
                    if (b3 == 1) {
                        if (qt5Var.f) {
                            va5 va5Var = new va5(zt5Var2, new qt5(zt5Var2, qt5Var.a, file2, qt5Var.c, qt5Var.h), (byte) 18);
                            zt5Var2.D.put(str4, va5Var);
                            nm.i3(va5Var, 1000L);
                        } else {
                            hashMap.remove(str4);
                            ex7.f(i6).k(139, str4, 0);
                        }
                    } else if (b3 == 2) {
                        hashMap.remove(str4);
                        File file3 = new File(pg4.B(4), Utilities.a(str4) + "." + qt5Var.c);
                        if (file2.renameTo(file3)) {
                            file = file3.toString();
                        } else {
                            file = file2.toString();
                        }
                        ex7.f(i6).k(138, str4, file);
                    }
                }
                while (zt5Var2.E < 2 && !linkedList.isEmpty()) {
                    ((qt5) linkedList.poll()).executeOnExecutor(AsyncTask.THREAD_POOL_EXECUTOR, null, null, null);
                    zt5Var2.E++;
                }
                return;
            case 5:
                zk6 zk6Var = (zk6) this.c;
                byte b4 = this.b;
                yk6 yk6Var = (yk6) this.d;
                try {
                    if (b4 == 2) {
                        zk6Var.getMessagesStorage().b.executeFast("DELETE FROM sharing_locations WHERE 1").stepThis().dispose();
                    } else if (b4 == 1) {
                        if (yk6Var != null) {
                            zk6Var.getMessagesStorage().b.executeFast("DELETE FROM sharing_locations WHERE uid = " + yk6Var.a).stepThis().dispose();
                        } else {
                            return;
                        }
                    } else if (yk6Var != null) {
                        SQLitePreparedStatement executeFast = zk6Var.getMessagesStorage().b.executeFast("REPLACE INTO sharing_locations VALUES(?, ?, ?, ?, ?, ?)");
                        executeFast.requery();
                        NativeByteBuffer nativeByteBuffer = new NativeByteBuffer(yk6Var.h.k.getObjectSize());
                        yk6Var.h.k.serializeToStream(nativeByteBuffer);
                        executeFast.bindLong(1, yk6Var.a);
                        executeFast.bindInteger(2, yk6Var.b);
                        executeFast.bindInteger(3, yk6Var.c);
                        executeFast.bindInteger(4, yk6Var.d);
                        executeFast.bindByteBuffer(5, nativeByteBuffer);
                        executeFast.bindInteger(6, yk6Var.f);
                        executeFast.step();
                        executeFast.dispose();
                        nativeByteBuffer.reuse();
                    } else {
                        return;
                    }
                    return;
                } catch (Exception e) {
                    ug4.g(e, true);
                    return;
                }
            case 6:
                zz6 zz6Var = (zz6) this.c;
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
                    zz6Var.getMessagesStorage().b.executeFast("DELETE FROM web_recent_v3 WHERE id = '" + document3.id + "' AND type = " + i4).stepThis().dispose();
                    return;
                } catch (Exception e2) {
                    ug4.g(e2, true);
                    return;
                }
            case 7:
                zz6 zz6Var2 = (zz6) this.c;
                byte b6 = this.b;
                e6d e6dVar = (e6d) this.d;
                try {
                    zz6Var2.getMessagesStorage().b.executeFast("DELETE FROM emoji_statuses WHERE type = " + ((int) b6)).stepThis().dispose();
                    SQLitePreparedStatement executeFast2 = zz6Var2.getMessagesStorage().b.executeFast("INSERT INTO emoji_statuses VALUES(?, ?)");
                    executeFast2.requery();
                    NativeByteBuffer nativeByteBuffer2 = new NativeByteBuffer(e6dVar.getObjectSize());
                    e6dVar.serializeToStream(nativeByteBuffer2);
                    executeFast2.bindByteBuffer(1, nativeByteBuffer2);
                    executeFast2.bindInteger(2, b6);
                    executeFast2.step();
                    nativeByteBuffer2.reuse();
                    executeFast2.dispose();
                } catch (Exception e3) {
                    ug4.g(e3, true);
                }
                zz6Var2.L0[b6] = false;
                return;
            case 8:
                zz6 zz6Var3 = (zz6) this.c;
                TLRPC.StickerSet stickerSet = (TLRPC.StickerSet) this.d;
                byte b7 = this.b;
                zz6Var3.X.l(stickerSet.id);
                zz6Var3.e1(b7, false, true, false, new vy6(zz6Var3, stickerSet, (byte) 1));
                return;
            case 9:
                Pair pair = (Pair) this.d;
                ((r77) this.c).b.i.n(((Integer) pair.first).intValue(), (h77) pair.second, this.b);
                return;
            case 10:
                mk7 mk7Var = (mk7) this.c;
                mq2 mq2Var = (mq2) this.d;
                byte b8 = this.b;
                if (mq2Var != null) {
                    mq2Var.a(Integer.valueOf(b8), null);
                }
                mk7Var.getNotificationCenter().k(2, 8192);
                return;
            case 11:
                byte b9 = this.b;
                ArrayList arrayList2 = (ArrayList) this.d;
                bu3 downloadController = ((cn7) this.c).getDownloadController();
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
                        cu3 cu3Var = (cu3) arrayList2.get(i7);
                        TLObject tLObject4 = cu3Var.a;
                        if (tLObject4 instanceof TLRPC.Document) {
                            str2 = pg4.t(null, (TLRPC.Document) tLObject4);
                            photoSize = null;
                        } else if (tLObject4 instanceof TLRPC.Photo) {
                            TLRPC.PhotoSize y = pg4.y(((TLRPC.Photo) tLObject4).sizes, nm.b1(false), false, null, false);
                            photoSize = y;
                            str2 = pg4.t(null, y);
                        } else {
                            str2 = null;
                            photoSize = null;
                        }
                        if (str2 != null && !hashMap2.containsKey(str2)) {
                            TLObject tLObject5 = cu3Var.a;
                            if (photoSize != null) {
                                TLRPC.Photo photo = (TLRPC.Photo) tLObject5;
                                if (cu3Var.d) {
                                    i3 = 2;
                                } else if (cu3Var.e) {
                                    i3 = 1;
                                } else {
                                    i3 = 0;
                                }
                                downloadController.getFileLoader().Y(au5.i(photoSize, photo), cu3Var.f, null, 0, i3);
                            } else if (tLObject5 instanceof TLRPC.Document) {
                                TLRPC.Document document4 = (TLRPC.Document) tLObject5;
                                pg4 fileLoader = downloadController.getFileLoader();
                                String str5 = cu3Var.f;
                                if (cu3Var.d) {
                                    i2 = 2;
                                } else {
                                    i2 = 0;
                                }
                                fileLoader.a0(document4, str5, 0, i2);
                            }
                            arrayList.add(cu3Var);
                            hashMap2.put(str2, cu3Var);
                            downloadController.h.put(new Pair(Long.valueOf(cu3Var.c), Integer.valueOf(cu3Var.b)), cu3Var);
                        }
                    }
                    return;
                }
                return;
            case 12:
                cn7 cn7Var = (cn7) this.c;
                cn7Var.k1((ydd) this.d, this.b);
                try {
                    cn7Var.a.b(new rk7(cn7Var, (byte) 26));
                    return;
                } catch (Exception e4) {
                    cn7Var.p(e4, true);
                    return;
                }
            case 13:
                ((mb8) this.c).F1((n8a) this.d, this.b);
                return;
            case 14:
                nm0 nm0Var = (nm0) this.d;
                byte b10 = this.b;
                bw9 bw9Var = ((wv9) this.c).a;
                if (bw9Var.H != null) {
                    bw9.c(nm0Var.b, "");
                    ((pr9) bw9Var.H).c(nm0Var, b10);
                    return;
                }
                return;
            default:
                yua yuaVar = (yua) this.c;
                final ox1 ox1Var = (ox1) this.d;
                byte b11 = this.b;
                if (!yuaVar.r()) {
                    nm.h3(new Runnable() {
                        @Override
                        public final void run() {
                            byte b12 = r2;
                            ox1 ox1Var2 = ox1Var;
                            switch (b12) {
                                case 0:
                                    ox1Var2.a(Boolean.FALSE);
                                    return;
                                default:
                                    ox1Var2.a(Boolean.FALSE);
                                    return;
                            }
                        }
                    });
                    return;
                }
                jac jacVar = (jac) t4.m(yuaVar.d, a.b, yuaVar.a()).c;
                jac jacVar2 = jacVar;
                if (jacVar == null) {
                    jacVar2 = new TLObject();
                }
                if (b11 == 1) {
                    jacVar2.status = src.simMatchStatusSimMissing;
                    jacVar2.slots = null;
                    jacVar2.ambiguous = false;
                    jacVar2.active_subscription_count = 0;
                    jacVar2.flags = (jacVar2.flags & (-3)) | 16;
                } else if (b11 == 2) {
                    jacVar2.status = src.simMatchStatusNumberMismatch;
                    ArrayList<iac> arrayList3 = jacVar2.slots;
                    if (arrayList3 != null) {
                        int size = arrayList3.size();
                        int i8 = 0;
                        while (i8 < size) {
                            iac iacVar = arrayList3.get(i8);
                            i8++;
                            iac iacVar2 = iacVar;
                            if ((iacVar2.flags & 1) != 0) {
                                z2 = true;
                            } else {
                                z2 = false;
                            }
                            iacVar2.number_readable = z2;
                            iacVar2.number_matches = false;
                        }
                    }
                } else {
                    jacVar2.status = src.simMatchStatusMatched;
                    ArrayList<iac> arrayList4 = jacVar2.slots;
                    if (arrayList4 != null && !arrayList4.isEmpty()) {
                        iac iacVar3 = jacVar2.slots.get(0);
                        ArrayList<iac> arrayList5 = jacVar2.slots;
                        int size2 = arrayList5.size();
                        int i9 = 0;
                        while (i9 < size2) {
                            iac iacVar4 = arrayList5.get(i9);
                            i9++;
                            iac iacVar5 = iacVar4;
                            if (iacVar5.subscription_id == yuaVar.d) {
                                iacVar3 = iacVar5;
                            }
                        }
                        if ((iacVar3.flags & 1) != 0) {
                            z = true;
                        } else {
                            z = false;
                        }
                        iacVar3.number_matches = z;
                        iacVar3.number_readable = z;
                        if (z) {
                            jacVar2.matched_subscription_id = iacVar3.subscription_id;
                            jacVar2.flags |= 2;
                            jacVar2.ambiguous = false;
                        }
                    }
                }
                if (jacVar2.status == null) {
                    nm.h3(new Runnable() {
                        @Override
                        public final void run() {
                            byte b12 = r2;
                            ox1 ox1Var2 = ox1Var;
                            switch (b12) {
                                case 0:
                                    ox1Var2.a(Boolean.FALSE);
                                    return;
                                default:
                                    ox1Var2.a(Boolean.FALSE);
                                    return;
                            }
                        }
                    });
                    return;
                }
                jacVar2.env = t4.n(a.b);
                jacVar2.trigger = "recovery";
                jacVar2.seq = yuaVar.w();
                jacVar2.check_date = (int) (System.currentTimeMillis() / 1000);
                jacVar2.fresh = true;
                yuaVar.v("debug report: ".concat(yua.f(jacVar2)));
                yuaVar.k(jacVar2, yua.C(jacVar2));
                yuaVar.D();
                yuaVar.K = jacVar2.seq;
                yuaVar.L = new fq9(ox1Var, (byte) 10);
                yuaVar.w = 0;
                yuaVar.m();
                return;
        }
    }

    public lg4(Object obj, Object obj2, int i, byte b) {
        this.a = b;
        this.c = obj;
        this.d = obj2;
        this.b = i;
    }
}
