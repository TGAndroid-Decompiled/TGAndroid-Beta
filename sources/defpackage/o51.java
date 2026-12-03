package defpackage;

import android.text.TextUtils;
import android.util.Pair;
import android.util.SparseArray;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Locale;
import org.telegram.SQLite.SQLiteCursor;
import org.telegram.SQLite.SQLiteDatabase;
import org.telegram.SQLite.SQLitePreparedStatement;
import org.telegram.tgnet.NativeByteBuffer;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_account;
public final class o51 implements Runnable {
    public final byte a;
    public final oj7 b;
    public final ArrayList c;

    public o51(oj7 oj7Var, ArrayList arrayList, byte b) {
        this.a = b;
        this.b = oj7Var;
        this.c = arrayList;
    }

    @Override
    public final void run() {
        SQLiteDatabase sQLiteDatabase;
        SQLiteDatabase sQLiteDatabase2;
        SQLitePreparedStatement executeFast;
        int i;
        SQLiteCursor queryFinalized;
        TLRPC.PhotoSize x;
        s87 s87Var;
        boolean z;
        byte b = this.a;
        SQLitePreparedStatement sQLitePreparedStatement = null;
        r7 = null;
        r7 = null;
        SQLiteCursor sQLiteCursor = null;
        r7 = null;
        SQLitePreparedStatement sQLitePreparedStatement2 = null;
        sQLitePreparedStatement = null;
        sQLitePreparedStatement = null;
        sQLitePreparedStatement = null;
        int i2 = 0;
        oj7 oj7Var = this.b;
        ArrayList arrayList = this.c;
        try {
            switch (b) {
                case 0:
                    try {
                        try {
                            SQLiteDatabase sQLiteDatabase3 = oj7Var.b;
                            sQLiteDatabase3.executeFast("DELETE FROM business_links").stepThis().dispose();
                            sQLitePreparedStatement2 = sQLiteDatabase3.executeFast("REPLACE INTO business_links VALUES(?, ?)");
                            while (i2 < arrayList.size()) {
                                TL_account.TL_businessChatLink tL_businessChatLink = (TL_account.TL_businessChatLink) arrayList.get(i2);
                                NativeByteBuffer nativeByteBuffer = new NativeByteBuffer(tL_businessChatLink.getObjectSize());
                                tL_businessChatLink.serializeToStream(nativeByteBuffer);
                                sQLitePreparedStatement2.requery();
                                sQLitePreparedStatement2.bindByteBuffer(1, nativeByteBuffer);
                                sQLitePreparedStatement2.bindInteger(2, i2);
                                sQLitePreparedStatement2.step();
                                i2++;
                            }
                            if (sQLitePreparedStatement2 == null) {
                                return;
                            }
                        } catch (Throwable th) {
                            if (sQLitePreparedStatement2 != null) {
                                sQLitePreparedStatement2.dispose();
                            }
                            throw th;
                        }
                    } catch (Exception e) {
                        ue4.g(e, true);
                        if (sQLitePreparedStatement2 == null) {
                            return;
                        }
                    }
                    sQLitePreparedStatement2.dispose();
                    return;
                case 1:
                    try {
                        SQLiteDatabase sQLiteDatabase4 = oj7Var.b;
                        if (sQLiteDatabase4 != null) {
                            sQLiteDatabase4.executeFast("DELETE FROM story_drafts WHERE id IN (" + TextUtils.join(", ", arrayList) + ")").stepThis().dispose();
                            return;
                        }
                        return;
                    } catch (Exception e2) {
                        ue4.g(e2, true);
                        return;
                    }
                case 2:
                    if (oj7Var.getMessagesController().F1().p(arrayList)) {
                        oj7Var.getMessagesController().F1().k();
                        return;
                    }
                    return;
                case 3:
                    oj7 oj7Var2 = this.b;
                    try {
                        try {
                            String join = TextUtils.join(",", arrayList);
                            SQLiteDatabase sQLiteDatabase5 = oj7Var2.b;
                            Locale locale = Locale.US;
                            queryFinalized = sQLiteDatabase5.queryFinalized("SELECT mid, uid FROM randoms_v2 WHERE random_id IN(" + join + ")", new Object[0]);
                        } catch (Throwable th2) {
                            th = th2;
                        }
                        try {
                            zl6 zl6Var = new zl6();
                            while (queryFinalized.next()) {
                                long longValue = queryFinalized.longValue(1);
                                ArrayList arrayList2 = (ArrayList) zl6Var.f(longValue);
                                if (arrayList2 == null) {
                                    arrayList2 = new ArrayList();
                                    zl6Var.k(longValue, arrayList2);
                                }
                                arrayList2.add(Integer.valueOf(queryFinalized.intValue(0)));
                            }
                            queryFinalized.dispose();
                            if (!zl6Var.i()) {
                                int m = zl6Var.m();
                                while (i2 < m) {
                                    long j = zl6Var.j(i2);
                                    ArrayList arrayList3 = (ArrayList) zl6Var.n(i2);
                                    ol.d3(new o51(oj7Var2, arrayList3, (byte) 12));
                                    oj7 oj7Var3 = oj7Var2;
                                    try {
                                        oj7Var3.W1(arrayList3, null, null, null, null);
                                        oj7Var3.Q0(0, 0, j, arrayList3, true);
                                        oj7Var3.U1(j, 0L, arrayList3, null);
                                        oj7Var2 = oj7Var3;
                                        i2++;
                                    } catch (Exception e3) {
                                        e = e3;
                                        oj7Var2 = oj7Var3;
                                        oj7Var2.p(e, true);
                                        if (sQLiteCursor != null) {
                                            sQLiteCursor.dispose();
                                            return;
                                        }
                                        return;
                                    }
                                }
                                return;
                            }
                            return;
                        } catch (Exception e4) {
                            e = e4;
                            sQLiteCursor = queryFinalized;
                        } catch (Throwable th3) {
                            th = th3;
                            sQLiteCursor = queryFinalized;
                            if (sQLiteCursor != null) {
                                sQLiteCursor.dispose();
                            }
                            throw th;
                        }
                    } catch (Exception e5) {
                        e = e5;
                    }
                case 4:
                    int size = arrayList.size();
                    while (i2 < size) {
                        Object obj = arrayList.get(i2);
                        i2++;
                        oj7Var.getMessagesController().y3((s87) obj);
                    }
                    return;
                case 5:
                    HashSet hashSet = new HashSet();
                    zl6 zl6Var2 = new zl6();
                    zl6 zl6Var3 = new zl6();
                    int i3 = 0;
                    boolean z2 = false;
                    while (i3 < arrayList.size()) {
                        lj7 lj7Var = (lj7) arrayList.get(i3);
                        TLRPC.TL_messageReactions tL_messageReactions = lj7Var.b;
                        long j2 = lj7Var.a;
                        TLRPC.TL_messageReactions tL_messageReactions2 = lj7Var.c;
                        zl6Var2.b();
                        zl6Var3.b();
                        if (tL_messageReactions != null && tL_messageReactions.results != null && tL_messageReactions.reactions_as_tags) {
                            int i4 = 0;
                            while (i4 < tL_messageReactions.results.size()) {
                                ea9 d = ea9.d(tL_messageReactions.results.get(i4).reaction);
                                zl6Var2.k(d.h, d);
                                i4++;
                                oj7Var = oj7Var;
                            }
                        }
                        oj7 oj7Var4 = oj7Var;
                        if (tL_messageReactions2 != null && tL_messageReactions2.results != null && tL_messageReactions2.reactions_as_tags) {
                            for (int i5 = 0; i5 < tL_messageReactions2.results.size(); i5++) {
                                ea9 d2 = ea9.d(tL_messageReactions2.results.get(i5).reaction);
                                zl6Var3.k(d2.h, d2);
                            }
                        }
                        for (int i6 = 0; i6 < zl6Var2.m(); i6++) {
                            long j3 = zl6Var2.j(i6);
                            ea9 ea9Var = (ea9) zl6Var2.n(i6);
                            if (!zl6Var3.d(j3) && oj7Var4.getMessagesController().F5(j2, ea9Var, false)) {
                                hashSet.add(Long.valueOf(j2));
                                z2 = true;
                            }
                        }
                        for (int i7 = 0; i7 < zl6Var3.m(); i7++) {
                            long j4 = zl6Var3.j(i7);
                            ea9 ea9Var2 = (ea9) zl6Var3.n(i7);
                            if (!zl6Var2.d(j4) && oj7Var4.getMessagesController().F5(j2, ea9Var2, true)) {
                                hashSet.add(Long.valueOf(j2));
                                z2 = true;
                            }
                        }
                        i3++;
                        oj7Var = oj7Var4;
                    }
                    oj7 oj7Var5 = oj7Var;
                    if (z2 && !hashSet.isEmpty()) {
                        oj7Var5.getMessagesController().E5(hashSet);
                        return;
                    }
                    return;
                case 6:
                    ArrayList arrayList4 = oj7Var.I;
                    arrayList4.clear();
                    SparseArray sparseArray = oj7Var.J;
                    sparseArray.clear();
                    arrayList4.addAll(arrayList);
                    while (i2 < arrayList.size()) {
                        ((eg7) arrayList.get(i2)).f = i2;
                        sparseArray.put(((eg7) arrayList.get(i2)).a, (eg7) arrayList.get(i2));
                        i2++;
                    }
                    oj7Var.A1();
                    return;
                case 7:
                    oj7Var.getFileLoader().h(arrayList);
                    return;
                case 8:
                    oj7Var.getNotificationCenter().k(59, arrayList);
                    return;
                case 9:
                    ms3 downloadController = oj7Var.getDownloadController();
                    downloadController.getClass();
                    int size2 = arrayList.size();
                    for (int i8 = 0; i8 < size2; i8++) {
                        ns3 ns3Var = (ns3) downloadController.h.get((Pair) arrayList.get(i8));
                        if (ns3Var != null) {
                            TLObject tLObject = ns3Var.a;
                            if (tLObject instanceof TLRPC.Document) {
                                downloadController.getFileLoader().g((TLRPC.Document) tLObject);
                            } else if ((tLObject instanceof TLRPC.Photo) && (x = pe4.x(((TLRPC.Photo) tLObject).sizes, ol.Z0(false), false, null, false)) != null) {
                                downloadController.getFileLoader().f(x);
                            }
                        }
                    }
                    return;
                case 10:
                    oj7Var.getFileLoader().h(arrayList);
                    return;
                case 11:
                    HashSet hashSet2 = new HashSet();
                    long[] jArr = new long[1];
                    int i9 = 0;
                    boolean z3 = false;
                    while (i9 < arrayList.size()) {
                        gw6 mediaDataController = oj7Var.getMediaDataController();
                        int intValue = ((Integer) arrayList.get(i9)).intValue();
                        ArrayList arrayList5 = mediaDataController.d1;
                        int i10 = 0;
                        while (true) {
                            if (i10 < arrayList5.size()) {
                                if (((s87) arrayList5.get(i10)).e1() == intValue) {
                                    s87Var = (s87) arrayList5.get(i10);
                                } else {
                                    i10++;
                                }
                            } else {
                                s87Var = null;
                            }
                        }
                        if (s87Var != null && s87.B0(s87Var.k) == mediaDataController.getUserConfig().e()) {
                            z = mediaDataController.getMessagesController().P3(s87Var.k);
                            jArr[0] = s87.Q1(mediaDataController.getUserConfig().e(), s87Var.k);
                        } else {
                            z = false;
                        }
                        arrayList5.remove(s87Var);
                        if (z) {
                            hashSet2.add(Long.valueOf(jArr[0]));
                            z3 = true;
                        }
                        i9++;
                        z3 = z3;
                    }
                    if (z3) {
                        oj7Var.getMessagesController().E5(hashSet2);
                        return;
                    }
                    return;
                case 12:
                    oj7Var.getNotificationCenter().k(7, arrayList, 0L, Boolean.FALSE);
                    return;
                case 13:
                    for (int i11 = 0; i11 < arrayList.size(); i11++) {
                        oj7Var.getNotificationCenter().k(49, arrayList.get(i11));
                    }
                    return;
                case 14:
                    oj7Var.getFileLoader().h(arrayList);
                    return;
                case 15:
                    if (oj7Var.getMessagesController().F1().p(arrayList)) {
                        oj7Var.getMessagesController().F1().k();
                        return;
                    }
                    return;
                case 16:
                    try {
                        oj7Var.b.beginTransaction();
                        try {
                            executeFast = oj7Var.b.executeFast("UPDATE messages_v2 SET imp = ? WHERE mid = ? AND uid = ?");
                        } catch (Exception e6) {
                            e = e6;
                        } catch (Throwable th4) {
                            th = th4;
                        }
                    } catch (Exception e7) {
                        e = e7;
                    }
                    try {
                        int size3 = arrayList.size();
                        for (int i12 = 0; i12 < size3; i12++) {
                            TLRPC.Message message = (TLRPC.Message) arrayList.get(i12);
                            executeFast.requery();
                            int i13 = message.stickerVerified;
                            if (i13 == 0) {
                                i = 1;
                            } else if (i13 == 2) {
                                i = 2;
                            } else {
                                i = 0;
                            }
                            executeFast.bindInteger(1, i);
                            executeFast.bindInteger(2, message.id);
                            executeFast.bindLong(3, s87.B0(message));
                            executeFast.step();
                        }
                        executeFast.dispose();
                        oj7Var.b.commitTransaction();
                        return;
                    } catch (Exception e8) {
                        e = e8;
                        sQLitePreparedStatement = executeFast;
                        i2 = 1;
                        oj7Var.p(e, true);
                        if (i2 != 0 && (sQLiteDatabase2 = oj7Var.b) != null) {
                            sQLiteDatabase2.commitTransaction();
                        }
                        if (sQLitePreparedStatement != null) {
                            sQLitePreparedStatement.dispose();
                            return;
                        }
                        return;
                    } catch (Throwable th5) {
                        th = th5;
                        sQLitePreparedStatement = executeFast;
                        i2 = 1;
                        if (i2 != 0 && (sQLiteDatabase = oj7Var.b) != null) {
                            sQLiteDatabase.commitTransaction();
                        }
                        if (sQLitePreparedStatement != null) {
                            sQLitePreparedStatement.dispose();
                        }
                        throw th;
                    }
                case 17:
                    oj7Var.getFileLoader().h(arrayList);
                    return;
                case 18:
                    if (oj7Var.getMessagesController().F1().p(arrayList)) {
                        oj7Var.getMessagesController().F1().k();
                        return;
                    }
                    return;
                case 19:
                    oj7Var.getFileLoader().h(arrayList);
                    return;
                case 20:
                    try {
                        String join2 = TextUtils.join(",", arrayList);
                        oj7Var.b.executeFast("DELETE FROM contacts WHERE uid IN(" + join2 + ")").stepThis().dispose();
                        return;
                    } catch (Exception e9) {
                        oj7Var.p(e9, true);
                        return;
                    }
                case 21:
                    oj7Var.getMessagesController().b4(arrayList, true);
                    return;
                case 22:
                    oj7Var.getMessagesController().i4(arrayList, true);
                    return;
                case 23:
                    int size4 = arrayList.size();
                    int i14 = 0;
                    while (i14 < size4) {
                        Object obj2 = arrayList.get(i14);
                        i14++;
                        Pair pair = (Pair) obj2;
                        oj7Var.getMessagesController().x4(((Integer) pair.second).intValue(), ((Long) pair.first).longValue(), false);
                    }
                    return;
                default:
                    try {
                        oj7Var.b.executeFast("DELETE FROM quick_replies_messages WHERE topic_id IN (" + TextUtils.join(", ", arrayList) + ")").stepThis().dispose();
                        return;
                    } catch (Exception e10) {
                        ue4.g(e10, true);
                        return;
                    }
            }
        } catch (Throwable th6) {
            th = th6;
        }
    }
}
