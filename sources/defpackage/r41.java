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
public final class r41 implements Runnable {
    public final byte a;
    public final rg7 b;
    public final ArrayList c;

    public r41(rg7 rg7Var, ArrayList arrayList, byte b) {
        this.a = b;
        this.b = rg7Var;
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
        y57 y57Var;
        boolean z;
        byte b = this.a;
        SQLitePreparedStatement sQLitePreparedStatement = null;
        r7 = null;
        SQLiteCursor sQLiteCursor = null;
        SQLiteCursor sQLiteCursor2 = null;
        r7 = null;
        SQLitePreparedStatement sQLitePreparedStatement2 = null;
        sQLitePreparedStatement = null;
        sQLitePreparedStatement = null;
        sQLitePreparedStatement = null;
        int i2 = 0;
        rg7 rg7Var = this.b;
        ArrayList arrayList = this.c;
        switch (b) {
            case 0:
                try {
                    try {
                        SQLiteDatabase sQLiteDatabase3 = rg7Var.b;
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
                    yc4.g(e, true);
                    if (sQLitePreparedStatement2 == null) {
                        return;
                    }
                }
                sQLitePreparedStatement2.dispose();
                return;
            case 1:
                try {
                    SQLiteDatabase sQLiteDatabase4 = rg7Var.b;
                    if (sQLiteDatabase4 != null) {
                        sQLiteDatabase4.executeFast("DELETE FROM story_drafts WHERE id IN (" + TextUtils.join(", ", arrayList) + ")").stepThis().dispose();
                        return;
                    }
                    return;
                } catch (Exception e2) {
                    yc4.g(e2, true);
                    return;
                }
            case 2:
                if (rg7Var.getMessagesController().F1().p(arrayList)) {
                    rg7Var.getMessagesController().F1().k();
                    return;
                }
                return;
            case 3:
                rg7 rg7Var2 = this.b;
                try {
                    try {
                        String join = TextUtils.join(",", arrayList);
                        SQLiteDatabase sQLiteDatabase5 = rg7Var2.b;
                        Locale locale = Locale.US;
                        queryFinalized = sQLiteDatabase5.queryFinalized("SELECT mid, uid FROM randoms_v2 WHERE random_id IN(" + join + ")", new Object[0]);
                    } catch (Throwable th2) {
                        th = th2;
                    }
                    try {
                        ej6 ej6Var = new ej6();
                        while (queryFinalized.next()) {
                            long longValue = queryFinalized.longValue(1);
                            ArrayList arrayList2 = (ArrayList) ej6Var.f(longValue);
                            if (arrayList2 == null) {
                                arrayList2 = new ArrayList();
                                ej6Var.k(longValue, arrayList2);
                            }
                            arrayList2.add(Integer.valueOf(queryFinalized.intValue(0)));
                        }
                        queryFinalized.dispose();
                        if (!ej6Var.i()) {
                            int m = ej6Var.m();
                            while (i2 < m) {
                                long j = ej6Var.j(i2);
                                ArrayList arrayList3 = (ArrayList) ej6Var.n(i2);
                                gl.d3(new r41(rg7Var2, arrayList3, (byte) 10));
                                rg7Var2.W1(arrayList3, null, null, null, null);
                                rg7 rg7Var3 = rg7Var2;
                                try {
                                    rg7Var3.Q0(0, 0, j, arrayList3, true);
                                    rg7Var3.U1(j, 0L, arrayList3, null);
                                    rg7Var2 = rg7Var3;
                                    i2++;
                                } catch (Exception e3) {
                                    e = e3;
                                    rg7Var2 = rg7Var3;
                                    rg7Var2.p(e, true);
                                    if (sQLiteCursor2 != null) {
                                        sQLiteCursor2.dispose();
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
                        sQLiteCursor2 = queryFinalized;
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
                rg7Var.getFileLoader().h(arrayList);
                return;
            case 5:
                if (rg7Var.getMessagesController().F1().p(arrayList)) {
                    rg7Var.getMessagesController().F1().k();
                    return;
                }
                return;
            case 6:
                HashSet hashSet = new HashSet();
                ej6 ej6Var2 = new ej6();
                ej6 ej6Var3 = new ej6();
                int i3 = 0;
                boolean z2 = false;
                while (i3 < arrayList.size()) {
                    og7 og7Var = (og7) arrayList.get(i3);
                    TLRPC.TL_messageReactions tL_messageReactions = og7Var.b;
                    long j2 = og7Var.a;
                    TLRPC.TL_messageReactions tL_messageReactions2 = og7Var.c;
                    ej6Var2.b();
                    ej6Var3.b();
                    if (tL_messageReactions != null && tL_messageReactions.results != null && tL_messageReactions.reactions_as_tags) {
                        int i4 = 0;
                        while (i4 < tL_messageReactions.results.size()) {
                            e79 d = e79.d(tL_messageReactions.results.get(i4).reaction);
                            ej6Var2.k(d.h, d);
                            i4++;
                            rg7Var = rg7Var;
                        }
                    }
                    rg7 rg7Var4 = rg7Var;
                    if (tL_messageReactions2 != null && tL_messageReactions2.results != null && tL_messageReactions2.reactions_as_tags) {
                        for (int i5 = 0; i5 < tL_messageReactions2.results.size(); i5++) {
                            e79 d2 = e79.d(tL_messageReactions2.results.get(i5).reaction);
                            ej6Var3.k(d2.h, d2);
                        }
                    }
                    for (int i6 = 0; i6 < ej6Var2.m(); i6++) {
                        long j3 = ej6Var2.j(i6);
                        e79 e79Var = (e79) ej6Var2.n(i6);
                        if (!ej6Var3.d(j3) && rg7Var4.getMessagesController().G5(j2, e79Var, false)) {
                            hashSet.add(Long.valueOf(j2));
                            z2 = true;
                        }
                    }
                    for (int i7 = 0; i7 < ej6Var3.m(); i7++) {
                        long j4 = ej6Var3.j(i7);
                        e79 e79Var2 = (e79) ej6Var3.n(i7);
                        if (!ej6Var2.d(j4) && rg7Var4.getMessagesController().G5(j2, e79Var2, true)) {
                            hashSet.add(Long.valueOf(j2));
                            z2 = true;
                        }
                    }
                    i3++;
                    rg7Var = rg7Var4;
                }
                rg7 rg7Var5 = rg7Var;
                if (z2 && !hashSet.isEmpty()) {
                    rg7Var5.getMessagesController().F5(hashSet);
                    return;
                }
                return;
            case 7:
                ArrayList arrayList4 = rg7Var.I;
                arrayList4.clear();
                SparseArray sparseArray = rg7Var.J;
                sparseArray.clear();
                arrayList4.addAll(arrayList);
                while (i2 < arrayList.size()) {
                    ((id7) arrayList.get(i2)).f = i2;
                    sparseArray.put(((id7) arrayList.get(i2)).a, (id7) arrayList.get(i2));
                    i2++;
                }
                rg7Var.A1();
                return;
            case 8:
                rg7Var.getNotificationCenter().k(59, arrayList);
                return;
            case 9:
                rg7Var.getFileLoader().h(arrayList);
                return;
            case 10:
                rg7Var.getNotificationCenter().k(7, arrayList, 0L, Boolean.FALSE);
                return;
            case 11:
                vq3 downloadController = rg7Var.getDownloadController();
                downloadController.getClass();
                int size = arrayList.size();
                for (int i8 = 0; i8 < size; i8++) {
                    wq3 wq3Var = (wq3) downloadController.h.get((Pair) arrayList.get(i8));
                    if (wq3Var != null) {
                        TLObject tLObject = wq3Var.a;
                        if (tLObject instanceof TLRPC.Document) {
                            downloadController.getFileLoader().g((TLRPC.Document) tLObject);
                        } else if ((tLObject instanceof TLRPC.Photo) && (x = tc4.x(((TLRPC.Photo) tLObject).sizes, gl.Z0(false), false, null, false)) != null) {
                            downloadController.getFileLoader().f(x);
                        }
                    }
                }
                return;
            case 12:
                rg7Var.getFileLoader().h(arrayList);
                return;
            case 13:
                HashSet hashSet2 = new HashSet();
                long[] jArr = new long[1];
                int i9 = 0;
                boolean z3 = false;
                while (i9 < arrayList.size()) {
                    ot6 mediaDataController = rg7Var.getMediaDataController();
                    int intValue = ((Integer) arrayList.get(i9)).intValue();
                    ArrayList arrayList5 = mediaDataController.d1;
                    int i10 = 0;
                    while (true) {
                        if (i10 < arrayList5.size()) {
                            if (((y57) arrayList5.get(i10)).e1() == intValue) {
                                y57Var = (y57) arrayList5.get(i10);
                            } else {
                                i10++;
                            }
                        } else {
                            y57Var = null;
                        }
                    }
                    if (y57Var != null && y57.B0(y57Var.k) == mediaDataController.getUserConfig().e()) {
                        z = mediaDataController.getMessagesController().Q3(y57Var.k);
                        jArr[0] = y57.Q1(mediaDataController.getUserConfig().e(), y57Var.k);
                    } else {
                        z = false;
                    }
                    arrayList5.remove(y57Var);
                    if (z) {
                        hashSet2.add(Long.valueOf(jArr[0]));
                        z3 = true;
                    }
                    i9++;
                    z3 = z3;
                }
                if (z3) {
                    rg7Var.getMessagesController().F5(hashSet2);
                    return;
                }
                return;
            case 14:
                for (int i11 = 0; i11 < arrayList.size(); i11++) {
                    rg7Var.getNotificationCenter().k(49, arrayList.get(i11));
                }
                return;
            case 15:
                rg7Var.getFileLoader().h(arrayList);
                return;
            case 16:
                try {
                    try {
                        rg7Var.b.beginTransaction();
                        try {
                            executeFast = rg7Var.b.executeFast("UPDATE messages_v2 SET imp = ? WHERE mid = ? AND uid = ?");
                        } catch (Exception e6) {
                            e = e6;
                        } catch (Throwable th4) {
                            th = th4;
                        }
                    } catch (Exception e7) {
                        e = e7;
                    }
                } catch (Throwable th5) {
                    th = th5;
                }
                try {
                    int size2 = arrayList.size();
                    for (int i12 = 0; i12 < size2; i12++) {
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
                        executeFast.bindLong(3, y57.B0(message));
                        executeFast.step();
                    }
                    executeFast.dispose();
                    rg7Var.b.commitTransaction();
                    return;
                } catch (Exception e8) {
                    e = e8;
                    sQLitePreparedStatement = executeFast;
                    i2 = 1;
                    rg7Var.p(e, true);
                    if (i2 != 0 && (sQLiteDatabase2 = rg7Var.b) != null) {
                        sQLiteDatabase2.commitTransaction();
                    }
                    if (sQLitePreparedStatement != null) {
                        sQLitePreparedStatement.dispose();
                        return;
                    }
                    return;
                } catch (Throwable th6) {
                    th = th6;
                    sQLitePreparedStatement = executeFast;
                    i2 = 1;
                    if (i2 != 0 && (sQLiteDatabase = rg7Var.b) != null) {
                        sQLiteDatabase.commitTransaction();
                    }
                    if (sQLitePreparedStatement != null) {
                        sQLitePreparedStatement.dispose();
                    }
                    throw th;
                }
            case 17:
                if (rg7Var.getMessagesController().F1().p(arrayList)) {
                    rg7Var.getMessagesController().F1().k();
                    return;
                }
                return;
            case 18:
                try {
                    String join2 = TextUtils.join(",", arrayList);
                    rg7Var.b.executeFast("DELETE FROM contacts WHERE uid IN(" + join2 + ")").stepThis().dispose();
                    return;
                } catch (Exception e9) {
                    rg7Var.p(e9, true);
                    return;
                }
            case 19:
                rg7Var.getFileLoader().h(arrayList);
                return;
            case 20:
                rg7Var.getMessagesController().c4(arrayList, true);
                return;
            case 21:
                rg7Var.getMessagesController().j4(arrayList, true);
                return;
            case 22:
                int size3 = arrayList.size();
                while (i2 < size3) {
                    Object obj = arrayList.get(i2);
                    i2++;
                    rg7Var.getMessagesController().z3((y57) obj);
                }
                return;
            case 23:
                int size4 = arrayList.size();
                int i14 = 0;
                while (i14 < size4) {
                    Object obj2 = arrayList.get(i14);
                    i14++;
                    Pair pair = (Pair) obj2;
                    rg7Var.getMessagesController().y4(((Integer) pair.second).intValue(), ((Long) pair.first).longValue(), false);
                }
                return;
            default:
                try {
                    rg7Var.b.executeFast("DELETE FROM quick_replies_messages WHERE topic_id IN (" + TextUtils.join(", ", arrayList) + ")").stepThis().dispose();
                    return;
                } catch (Exception e10) {
                    yc4.g(e10, true);
                    return;
                }
        }
    }
}
