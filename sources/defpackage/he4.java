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
public final class he4 implements Runnable {
    public final byte a;
    public final byte b;
    public final Object c;
    public final Object d;

    public he4(Object obj, int i, Object obj2, byte b) {
        this.a = b;
        this.c = obj;
        this.b = i;
        this.d = obj2;
    }

    @Override
    public final void run() {
        int R;
        int i;
        gq5 gq5Var;
        tq5 tq5Var;
        TLRPC.Document document;
        m2a m2aVar;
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
                le4 le4Var = (le4) this.c;
                String str3 = (String) this.d;
                byte b = this.b;
                wd4 wd4Var = (wd4) le4Var.w.get(str3);
                if (wd4Var != null && wd4Var.T0 != (R = le4Var.R(b))) {
                    wd4Var.T0 = R;
                    ne4 ne4Var = wd4Var.b1;
                    ((ArrayList) ne4Var.d).remove(wd4Var);
                    ne4Var.a(wd4Var);
                    ne4Var.b(false);
                    StringBuilder p = qp8.p("update priority ", str3, " position in queue ");
                    p.append(((ArrayList) wd4Var.b1.d).indexOf(wd4Var));
                    p.append(" account=");
                    c50.q(le4Var.currentAccount, p);
                    return;
                }
                return;
            case 1:
                ((oz8) ((rg3) this.c).c).r(this.b, (Serializable) this.d);
                return;
            case 2:
                mt3 mt3Var = (mt3) this.c;
                ((nt3) this.d).n(mt3Var.a, mt3Var.b, this.b);
                return;
            case 3:
                sq5 sq5Var = (sq5) this.c;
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
                    if (z3 != 0 && (gq5Var = (gq5) sq5Var.k.get(z3)) != null && (tq5Var = gq5Var.i) != null) {
                        TLRPC.TL_fileLocationToBeDeprecated tL_fileLocationToBeDeprecated2 = tq5Var.f;
                        if (tL_fileLocationToBeDeprecated2 != null) {
                            str = gq5Var.g;
                            tL_fileLocationToBeDeprecated = tL_fileLocationToBeDeprecated2;
                            document = null;
                            m2aVar = null;
                            r15 = 0;
                        } else {
                            TLRPC.Document document2 = tq5Var.i;
                            if (document2 != null) {
                                document = document2;
                                m2aVar = null;
                            } else {
                                m2a m2aVar2 = tq5Var.h;
                                if (m2aVar2 != null) {
                                    m2aVar = m2aVar2;
                                    document = null;
                                    tLObject2 = null;
                                    tL_fileLocationToBeDeprecated = tLObject2;
                                    tLObject = tLObject2;
                                    str = tL_fileLocationToBeDeprecated;
                                    r15 = tLObject;
                                } else {
                                    TLObject tLObject3 = tq5Var.v;
                                    if (tLObject3 != null) {
                                        tLObject = tLObject3;
                                        document = null;
                                        m2aVar = null;
                                        tL_fileLocationToBeDeprecated = null;
                                        str = tL_fileLocationToBeDeprecated;
                                        r15 = tLObject;
                                    } else {
                                        document = null;
                                        m2aVar = null;
                                    }
                                }
                            }
                            tLObject2 = m2aVar;
                            tL_fileLocationToBeDeprecated = tLObject2;
                            tLObject = tLObject2;
                            str = tL_fileLocationToBeDeprecated;
                            r15 = tLObject;
                        }
                        le4.I(gq5Var.o).i(b2, document, m2aVar, r15, tL_fileLocationToBeDeprecated, str);
                    }
                }
                return;
            case 4:
                sq5 sq5Var2 = (sq5) this.c;
                jq5 jq5Var = (jq5) this.d;
                byte b3 = this.b;
                LinkedList linkedList = sq5Var2.B;
                HashMap hashMap = sq5Var2.C;
                if (jq5Var != null) {
                    File file2 = jq5Var.b;
                    sq5Var2.E--;
                    int i6 = jq5Var.h;
                    String str4 = jq5Var.a;
                    if (b3 == 1) {
                        if (jq5Var.f) {
                            b85 b85Var = new b85(sq5Var2, new jq5(sq5Var2, jq5Var.a, file2, jq5Var.c, jq5Var.h), (byte) 18);
                            sq5Var2.D.put(str4, b85Var);
                            pm.i3(b85Var, 1000L);
                        } else {
                            hashMap.remove(str4);
                            ws7.f(i6).k(139, str4, 0);
                        }
                    } else if (b3 == 2) {
                        hashMap.remove(str4);
                        File file3 = new File(le4.B(4), Utilities.a(str4) + "." + jq5Var.c);
                        if (file2.renameTo(file3)) {
                            file = file3.toString();
                        } else {
                            file = file2.toString();
                        }
                        ws7.f(i6).k(138, str4, file);
                    }
                }
                while (sq5Var2.E < 2 && !linkedList.isEmpty()) {
                    ((jq5) linkedList.poll()).executeOnExecutor(AsyncTask.THREAD_POOL_EXECUTOR, null, null, null);
                    sq5Var2.E++;
                }
                return;
            case 5:
                ih6 ih6Var = (ih6) this.c;
                byte b4 = this.b;
                hh6 hh6Var = (hh6) this.d;
                try {
                    if (b4 == 2) {
                        ih6Var.getMessagesStorage().b.executeFast("DELETE FROM sharing_locations WHERE 1").stepThis().dispose();
                    } else if (b4 == 1) {
                        if (hh6Var != null) {
                            ih6Var.getMessagesStorage().b.executeFast("DELETE FROM sharing_locations WHERE uid = " + hh6Var.a).stepThis().dispose();
                        } else {
                            return;
                        }
                    } else if (hh6Var != null) {
                        SQLitePreparedStatement executeFast = ih6Var.getMessagesStorage().b.executeFast("REPLACE INTO sharing_locations VALUES(?, ?, ?, ?, ?, ?)");
                        executeFast.requery();
                        NativeByteBuffer nativeByteBuffer = new NativeByteBuffer(hh6Var.h.k.getObjectSize());
                        hh6Var.h.k.serializeToStream(nativeByteBuffer);
                        executeFast.bindLong(1, hh6Var.a);
                        executeFast.bindInteger(2, hh6Var.b);
                        executeFast.bindInteger(3, hh6Var.c);
                        executeFast.bindInteger(4, hh6Var.d);
                        executeFast.bindByteBuffer(5, nativeByteBuffer);
                        executeFast.bindInteger(6, hh6Var.f);
                        executeFast.step();
                        executeFast.dispose();
                        nativeByteBuffer.reuse();
                    } else {
                        return;
                    }
                    return;
                } catch (Exception e) {
                    qe4.g(e, true);
                    return;
                }
            case 6:
                cw6 cw6Var = (cw6) this.c;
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
                    cw6Var.getMessagesStorage().b.executeFast("DELETE FROM web_recent_v3 WHERE id = '" + document3.id + "' AND type = " + i4).stepThis().dispose();
                    return;
                } catch (Exception e2) {
                    qe4.g(e2, true);
                    return;
                }
            case 7:
                cw6 cw6Var2 = (cw6) this.c;
                byte b6 = this.b;
                ged gedVar = (ged) this.d;
                try {
                    cw6Var2.getMessagesStorage().b.executeFast("DELETE FROM emoji_statuses WHERE type = " + ((int) b6)).stepThis().dispose();
                    SQLitePreparedStatement executeFast2 = cw6Var2.getMessagesStorage().b.executeFast("INSERT INTO emoji_statuses VALUES(?, ?)");
                    executeFast2.requery();
                    NativeByteBuffer nativeByteBuffer2 = new NativeByteBuffer(gedVar.getObjectSize());
                    gedVar.serializeToStream(nativeByteBuffer2);
                    executeFast2.bindByteBuffer(1, nativeByteBuffer2);
                    executeFast2.bindInteger(2, b6);
                    executeFast2.step();
                    nativeByteBuffer2.reuse();
                    executeFast2.dispose();
                } catch (Exception e3) {
                    qe4.g(e3, true);
                }
                cw6Var2.L0[b6] = false;
                return;
            case 8:
                cw6 cw6Var3 = (cw6) this.c;
                rzc rzcVar = (rzc) this.d;
                byte b7 = this.b;
                cw6Var3.X.l(rzcVar.id);
                cw6Var3.e1(b7, false, true, false, new zu6(cw6Var3, rzcVar, (byte) 0));
                return;
            case 9:
                Pair pair = (Pair) this.d;
                ((u37) this.c).b.i.n(((Integer) pair.first).intValue(), (k37) pair.second, this.b);
                return;
            case 10:
                gg7 gg7Var = (gg7) this.c;
                xo2 xo2Var = (xo2) this.d;
                byte b8 = this.b;
                if (xo2Var != null) {
                    xo2Var.a(Integer.valueOf(b8), null);
                }
                gg7Var.getNotificationCenter().k(2, 8192);
                return;
            case 11:
                byte b9 = this.b;
                ArrayList arrayList2 = (ArrayList) this.d;
                ls3 downloadController = ((wi7) this.c).getDownloadController();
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
                        ms3 ms3Var = (ms3) arrayList2.get(i7);
                        TLObject tLObject4 = ms3Var.a;
                        if (tLObject4 instanceof TLRPC.Document) {
                            str2 = le4.t(null, (TLRPC.Document) tLObject4);
                            photoSize = null;
                        } else if (tLObject4 instanceof TLRPC.Photo) {
                            TLRPC.PhotoSize y = le4.y(((TLRPC.Photo) tLObject4).sizes, pm.b1(false), false, null, false);
                            photoSize = y;
                            str2 = le4.t(null, y);
                        } else {
                            str2 = null;
                            photoSize = null;
                        }
                        if (str2 != null && !hashMap2.containsKey(str2)) {
                            TLObject tLObject5 = ms3Var.a;
                            if (photoSize != null) {
                                TLRPC.Photo photo = (TLRPC.Photo) tLObject5;
                                if (ms3Var.d) {
                                    i3 = 2;
                                } else if (ms3Var.e) {
                                    i3 = 1;
                                } else {
                                    i3 = 0;
                                }
                                downloadController.getFileLoader().Y(tq5.j(photoSize, photo), ms3Var.f, null, 0, i3);
                            } else if (tLObject5 instanceof TLRPC.Document) {
                                TLRPC.Document document4 = (TLRPC.Document) tLObject5;
                                le4 fileLoader = downloadController.getFileLoader();
                                String str5 = ms3Var.f;
                                if (ms3Var.d) {
                                    i2 = 2;
                                } else {
                                    i2 = 0;
                                }
                                fileLoader.a0(document4, str5, 0, i2);
                            }
                            arrayList.add(ms3Var);
                            hashMap2.put(str2, ms3Var);
                            downloadController.h.put(new Pair(Long.valueOf(ms3Var.c), Integer.valueOf(ms3Var.b)), ms3Var);
                        }
                    }
                    return;
                }
                return;
            case 12:
                wi7 wi7Var = (wi7) this.c;
                wi7Var.k1((fmd) this.d, this.b);
                try {
                    wi7Var.a.b(new sg7(wi7Var, (byte) 26));
                    return;
                } catch (Exception e4) {
                    wi7Var.p(e4, true);
                    return;
                }
            case 13:
                ((x68) this.c).F1((m2a) this.d, this.b);
                return;
            case 14:
                hm0 hm0Var = (hm0) this.d;
                byte b10 = this.b;
                cq9 cq9Var = (cq9) ((fx6) this.c).b;
                if (cq9Var.H != null) {
                    cq9.c(hm0Var.b, "");
                    cq9Var.H.c(hm0Var, b10);
                    return;
                }
                return;
            default:
                hoa hoaVar = (hoa) this.c;
                final mw1 mw1Var = (mw1) this.d;
                byte b11 = this.b;
                if (!hoaVar.r()) {
                    pm.h3(new Runnable() {
                        @Override
                        public final void run() {
                            byte b12 = r2;
                            mw1 mw1Var2 = mw1Var;
                            switch (b12) {
                                case 0:
                                    mw1Var2.a(Boolean.FALSE);
                                    return;
                                default:
                                    mw1Var2.a(Boolean.FALSE);
                                    return;
                            }
                        }
                    });
                    return;
                }
                l6c l6cVar = (l6c) v4.m(hoaVar.d, a.b, hoaVar.a()).c;
                l6c l6cVar2 = l6cVar;
                if (l6cVar == null) {
                    l6cVar2 = new TLObject();
                }
                if (b11 == 1) {
                    l6cVar2.status = bwc.simMatchStatusSimMissing;
                    l6cVar2.slots = null;
                    l6cVar2.ambiguous = false;
                    l6cVar2.active_subscription_count = 0;
                    l6cVar2.flags = (l6cVar2.flags & (-3)) | 16;
                } else if (b11 == 2) {
                    l6cVar2.status = bwc.simMatchStatusNumberMismatch;
                    ArrayList<k6c> arrayList3 = l6cVar2.slots;
                    if (arrayList3 != null) {
                        int size = arrayList3.size();
                        int i8 = 0;
                        while (i8 < size) {
                            k6c k6cVar = arrayList3.get(i8);
                            i8++;
                            k6c k6cVar2 = k6cVar;
                            if ((k6cVar2.flags & 1) != 0) {
                                z2 = true;
                            } else {
                                z2 = false;
                            }
                            k6cVar2.number_readable = z2;
                            k6cVar2.number_matches = false;
                        }
                    }
                } else {
                    l6cVar2.status = bwc.simMatchStatusMatched;
                    ArrayList<k6c> arrayList4 = l6cVar2.slots;
                    if (arrayList4 != null && !arrayList4.isEmpty()) {
                        k6c k6cVar3 = l6cVar2.slots.get(0);
                        ArrayList<k6c> arrayList5 = l6cVar2.slots;
                        int size2 = arrayList5.size();
                        int i9 = 0;
                        while (i9 < size2) {
                            k6c k6cVar4 = arrayList5.get(i9);
                            i9++;
                            k6c k6cVar5 = k6cVar4;
                            if (k6cVar5.subscription_id == hoaVar.d) {
                                k6cVar3 = k6cVar5;
                            }
                        }
                        if ((k6cVar3.flags & 1) != 0) {
                            z = true;
                        } else {
                            z = false;
                        }
                        k6cVar3.number_matches = z;
                        k6cVar3.number_readable = z;
                        if (z) {
                            l6cVar2.matched_subscription_id = k6cVar3.subscription_id;
                            l6cVar2.flags |= 2;
                            l6cVar2.ambiguous = false;
                        }
                    }
                }
                if (l6cVar2.status == null) {
                    pm.h3(new Runnable() {
                        @Override
                        public final void run() {
                            byte b12 = r2;
                            mw1 mw1Var2 = mw1Var;
                            switch (b12) {
                                case 0:
                                    mw1Var2.a(Boolean.FALSE);
                                    return;
                                default:
                                    mw1Var2.a(Boolean.FALSE);
                                    return;
                            }
                        }
                    });
                    return;
                }
                l6cVar2.env = v4.n(a.b);
                l6cVar2.trigger = "recovery";
                l6cVar2.seq = hoaVar.w();
                l6cVar2.check_date = (int) (System.currentTimeMillis() / 1000);
                l6cVar2.fresh = true;
                hoaVar.v("debug report: ".concat(hoa.f(l6cVar2)));
                hoaVar.k(l6cVar2, hoa.C(l6cVar2));
                hoaVar.D();
                hoaVar.K = l6cVar2.seq;
                hoaVar.L = new pk9(mw1Var, (byte) 10);
                hoaVar.w = 0;
                hoaVar.m();
                return;
        }
    }

    public he4(Object obj, Object obj2, int i, byte b) {
        this.a = b;
        this.c = obj;
        this.d = obj2;
        this.b = i;
    }
}
