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
public final class q61 implements Runnable {
    public final byte a;
    public final sr7 b;
    public final ArrayList c;

    public q61(sr7 sr7Var, ArrayList arrayList, byte b) {
        this.a = b;
        this.b = sr7Var;
        this.c = arrayList;
    }

    @Override
    public final void run() {
        SQLiteDatabase sQLiteDatabase;
        SQLiteDatabase sQLiteDatabase2;
        SQLitePreparedStatement executeFast;
        int i;
        sr7 sr7Var;
        SQLiteCursor queryFinalized;
        TLRPC.PhotoSize x;
        ug7 ug7Var;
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
        sr7 sr7Var2 = this.b;
        ArrayList arrayList = this.c;
        try {
            switch (b) {
                case 0:
                    try {
                        try {
                            SQLiteDatabase sQLiteDatabase3 = sr7Var2.b;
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
                        pj4.g(e, true);
                        if (sQLitePreparedStatement2 == null) {
                            return;
                        }
                    }
                    sQLitePreparedStatement2.dispose();
                    return;
                case 1:
                    try {
                        SQLiteDatabase sQLiteDatabase4 = sr7Var2.b;
                        if (sQLiteDatabase4 != null) {
                            sQLiteDatabase4.executeFast("DELETE FROM story_drafts WHERE id IN (" + TextUtils.join(", ", arrayList) + ")").stepThis().dispose();
                            return;
                        }
                        return;
                    } catch (Exception e2) {
                        pj4.g(e2, true);
                        return;
                    }
                case 2:
                    if (sr7Var2.getMessagesController().F1().p(arrayList)) {
                        sr7Var2.getMessagesController().F1().k();
                        return;
                    }
                    return;
                case 3:
                    sr7 sr7Var3 = this.b;
                    try {
                        try {
                            String join = TextUtils.join(",", arrayList);
                            SQLiteDatabase sQLiteDatabase5 = sr7Var3.b;
                            Locale locale = Locale.US;
                            queryFinalized = sQLiteDatabase5.queryFinalized("SELECT mid, uid FROM randoms_v2 WHERE random_id IN(" + join + ")", new Object[0]);
                        } catch (Throwable th2) {
                            th = th2;
                        }
                        try {
                            cu6 cu6Var = new cu6();
                            while (queryFinalized.next()) {
                                long longValue = queryFinalized.longValue(1);
                                ArrayList arrayList2 = (ArrayList) cu6Var.f(longValue);
                                if (arrayList2 == null) {
                                    arrayList2 = new ArrayList();
                                    cu6Var.k(longValue, arrayList2);
                                }
                                arrayList2.add(Integer.valueOf(queryFinalized.intValue(0)));
                            }
                            queryFinalized.dispose();
                            if (!cu6Var.i()) {
                                int m = cu6Var.m();
                                int i3 = 0;
                                while (i3 < m) {
                                    long j = cu6Var.j(i3);
                                    ArrayList arrayList3 = (ArrayList) cu6Var.n(i3);
                                    cm.f3(new q61(sr7Var3, arrayList3, (byte) 8));
                                    sr7Var = sr7Var3;
                                    try {
                                        sr7Var.Z1(arrayList3, null, null, null, null);
                                        sr7Var.T0(0, 0, j, arrayList3, true);
                                        sr7Var.X1(j, 0L, arrayList3, null);
                                        i3++;
                                        sr7Var3 = sr7Var;
                                    } catch (Exception e3) {
                                        e = e3;
                                        sr7Var.p(e, true);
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
                            sr7Var = sr7Var3;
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
                        sr7Var = sr7Var3;
                    }
                case 4:
                    HashSet hashSet = new HashSet();
                    cu6 cu6Var2 = new cu6();
                    cu6 cu6Var3 = new cu6();
                    int i4 = 0;
                    boolean z2 = false;
                    while (i4 < arrayList.size()) {
                        pr7 pr7Var = (pr7) arrayList.get(i4);
                        TLRPC.TL_messageReactions tL_messageReactions = pr7Var.b;
                        long j2 = pr7Var.a;
                        TLRPC.TL_messageReactions tL_messageReactions2 = pr7Var.c;
                        cu6Var2.b();
                        cu6Var3.b();
                        if (tL_messageReactions != null && tL_messageReactions.results != null && tL_messageReactions.reactions_as_tags) {
                            int i5 = 0;
                            while (i5 < tL_messageReactions.results.size()) {
                                vk9 d = vk9.d(tL_messageReactions.results.get(i5).reaction);
                                cu6Var2.k(d.h, d);
                                i5++;
                                sr7Var2 = sr7Var2;
                            }
                        }
                        sr7 sr7Var4 = sr7Var2;
                        if (tL_messageReactions2 != null && tL_messageReactions2.results != null && tL_messageReactions2.reactions_as_tags) {
                            for (int i6 = 0; i6 < tL_messageReactions2.results.size(); i6++) {
                                vk9 d2 = vk9.d(tL_messageReactions2.results.get(i6).reaction);
                                cu6Var3.k(d2.h, d2);
                            }
                        }
                        for (int i7 = 0; i7 < cu6Var2.m(); i7++) {
                            long j3 = cu6Var2.j(i7);
                            vk9 vk9Var = (vk9) cu6Var2.n(i7);
                            if (!cu6Var3.d(j3) && sr7Var4.getMessagesController().H5(j2, vk9Var, false)) {
                                hashSet.add(Long.valueOf(j2));
                                z2 = true;
                            }
                        }
                        for (int i8 = 0; i8 < cu6Var3.m(); i8++) {
                            long j4 = cu6Var3.j(i8);
                            vk9 vk9Var2 = (vk9) cu6Var3.n(i8);
                            if (!cu6Var2.d(j4) && sr7Var4.getMessagesController().H5(j2, vk9Var2, true)) {
                                hashSet.add(Long.valueOf(j2));
                                z2 = true;
                            }
                        }
                        i4++;
                        sr7Var2 = sr7Var4;
                    }
                    sr7 sr7Var5 = sr7Var2;
                    if (z2 && !hashSet.isEmpty()) {
                        sr7Var5.getMessagesController().G5(hashSet);
                        return;
                    }
                    return;
                case 5:
                    sr7Var2.getFileLoader().h(arrayList);
                    return;
                case 6:
                    ArrayList arrayList4 = sr7Var2.L;
                    arrayList4.clear();
                    SparseArray sparseArray = sr7Var2.M;
                    sparseArray.clear();
                    arrayList4.addAll(arrayList);
                    while (i2 < arrayList.size()) {
                        ((ko7) arrayList.get(i2)).f = i2;
                        sparseArray.put(((ko7) arrayList.get(i2)).a, (ko7) arrayList.get(i2));
                        i2++;
                    }
                    sr7Var2.D1();
                    return;
                case 7:
                    bw3 downloadController = sr7Var2.getDownloadController();
                    downloadController.getClass();
                    int size = arrayList.size();
                    for (int i9 = 0; i9 < size; i9++) {
                        cw3 cw3Var = (cw3) downloadController.h.get((Pair) arrayList.get(i9));
                        if (cw3Var != null) {
                            TLObject tLObject = cw3Var.a;
                            if (tLObject instanceof TLRPC.Document) {
                                downloadController.getFileLoader().g((TLRPC.Document) tLObject);
                            } else if ((tLObject instanceof TLRPC.Photo) && (x = kj4.x(((TLRPC.Photo) tLObject).sizes, cm.a1(false), false, null, false)) != null) {
                                downloadController.getFileLoader().f(x);
                            }
                        }
                    }
                    return;
                case 8:
                    sr7Var2.getNotificationCenter().k(7, arrayList, 0L, Boolean.FALSE);
                    return;
                case 9:
                    sr7Var2.getNotificationCenter().k(61, arrayList);
                    return;
                case 10:
                    sr7Var2.getFileLoader().h(arrayList);
                    return;
                case 11:
                    HashSet hashSet2 = new HashSet();
                    long[] jArr = new long[1];
                    int i10 = 0;
                    boolean z3 = false;
                    while (i10 < arrayList.size()) {
                        l47 mediaDataController = sr7Var2.getMediaDataController();
                        int intValue = ((Integer) arrayList.get(i10)).intValue();
                        ArrayList arrayList5 = mediaDataController.g1;
                        int i11 = 0;
                        while (true) {
                            if (i11 < arrayList5.size()) {
                                if (((ug7) arrayList5.get(i11)).f1() == intValue) {
                                    ug7Var = (ug7) arrayList5.get(i11);
                                } else {
                                    i11++;
                                }
                            } else {
                                ug7Var = null;
                            }
                        }
                        if (ug7Var != null && ug7.B0(ug7Var.k) == mediaDataController.getUserConfig().e()) {
                            z = mediaDataController.getMessagesController().R3(ug7Var.k);
                            jArr[0] = ug7.T1(mediaDataController.getUserConfig().e(), ug7Var.k);
                        } else {
                            z = false;
                        }
                        arrayList5.remove(ug7Var);
                        if (z) {
                            hashSet2.add(Long.valueOf(jArr[0]));
                            z3 = true;
                        }
                        i10++;
                        z3 = z3;
                    }
                    if (z3) {
                        sr7Var2.getMessagesController().G5(hashSet2);
                        return;
                    }
                    return;
                case 12:
                    for (int i12 = 0; i12 < arrayList.size(); i12++) {
                        sr7Var2.getNotificationCenter().k(51, arrayList.get(i12));
                    }
                    return;
                case 13:
                    sr7Var2.getFileLoader().h(arrayList);
                    return;
                case 14:
                    if (sr7Var2.getMessagesController().F1().p(arrayList)) {
                        sr7Var2.getMessagesController().F1().k();
                        return;
                    }
                    return;
                case 15:
                    try {
                        sr7Var2.b.beginTransaction();
                        try {
                            executeFast = sr7Var2.b.executeFast("UPDATE messages_v2 SET imp = ? WHERE mid = ? AND uid = ?");
                        } catch (Exception e6) {
                            e = e6;
                        } catch (Throwable th4) {
                            th = th4;
                        }
                    } catch (Exception e7) {
                        e = e7;
                    }
                    try {
                        int size2 = arrayList.size();
                        for (int i13 = 0; i13 < size2; i13++) {
                            TLRPC.Message message = (TLRPC.Message) arrayList.get(i13);
                            executeFast.requery();
                            int i14 = message.stickerVerified;
                            if (i14 == 0) {
                                i = 1;
                            } else if (i14 == 2) {
                                i = 2;
                            } else {
                                i = 0;
                            }
                            executeFast.bindInteger(1, i);
                            executeFast.bindInteger(2, message.id);
                            executeFast.bindLong(3, ug7.B0(message));
                            executeFast.step();
                        }
                        executeFast.dispose();
                        sr7Var2.b.commitTransaction();
                        return;
                    } catch (Exception e8) {
                        e = e8;
                        sQLitePreparedStatement = executeFast;
                        i2 = 1;
                        sr7Var2.p(e, true);
                        if (i2 != 0 && (sQLiteDatabase2 = sr7Var2.b) != null) {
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
                        if (i2 != 0 && (sQLiteDatabase = sr7Var2.b) != null) {
                            sQLiteDatabase.commitTransaction();
                        }
                        if (sQLitePreparedStatement != null) {
                            sQLitePreparedStatement.dispose();
                        }
                        throw th;
                    }
                case 16:
                    sr7Var2.getFileLoader().h(arrayList);
                    return;
                case 17:
                    if (sr7Var2.getMessagesController().F1().p(arrayList)) {
                        sr7Var2.getMessagesController().F1().k();
                        return;
                    }
                    return;
                case 18:
                    sr7Var2.getFileLoader().h(arrayList);
                    return;
                case 19:
                    int size3 = arrayList.size();
                    while (i2 < size3) {
                        Object obj = arrayList.get(i2);
                        i2++;
                        sr7Var2.getMessagesController().z3((ug7) obj);
                    }
                    return;
                case 20:
                    sr7Var2.getMessagesController().d4(arrayList, true);
                    return;
                case 21:
                    sr7Var2.getMessagesController().k4(arrayList, true);
                    return;
                case 22:
                    try {
                        String join2 = TextUtils.join(",", arrayList);
                        sr7Var2.b.executeFast("DELETE FROM contacts WHERE uid IN(" + join2 + ")").stepThis().dispose();
                        return;
                    } catch (Exception e9) {
                        sr7Var2.p(e9, true);
                        return;
                    }
                case 23:
                    int size4 = arrayList.size();
                    int i15 = 0;
                    while (i15 < size4) {
                        Object obj2 = arrayList.get(i15);
                        i15++;
                        Pair pair = (Pair) obj2;
                        sr7Var2.getMessagesController().z4(((Integer) pair.second).intValue(), ((Long) pair.first).longValue(), false);
                    }
                    return;
                default:
                    try {
                        sr7Var2.b.executeFast("DELETE FROM quick_replies_messages WHERE topic_id IN (" + TextUtils.join(", ", arrayList) + ")").stepThis().dispose();
                        return;
                    } catch (Exception e10) {
                        pj4.g(e10, true);
                        return;
                    }
            }
        } catch (Throwable th6) {
            th = th6;
        }
    }
}
