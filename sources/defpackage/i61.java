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
public final class i61 implements Runnable {
    public final byte a;
    public final cn7 b;
    public final ArrayList c;

    public i61(cn7 cn7Var, ArrayList arrayList, byte b) {
        this.a = b;
        this.b = cn7Var;
        this.c = arrayList;
    }

    @Override
    public final void run() {
        SQLiteDatabase sQLiteDatabase;
        SQLiteDatabase sQLiteDatabase2;
        SQLitePreparedStatement executeFast;
        int i;
        SQLiteCursor queryFinalized;
        TLRPC.PhotoSize y;
        dc7 dc7Var;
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
        cn7 cn7Var = this.b;
        ArrayList arrayList = this.c;
        switch (b) {
            case 0:
                try {
                    try {
                        SQLiteDatabase sQLiteDatabase3 = cn7Var.b;
                        sQLiteDatabase3.executeFast("DELETE FROM business_links").stepThis().dispose();
                        sQLitePreparedStatement2 = sQLiteDatabase3.executeFast("REPLACE INTO business_links VALUES(?, ?)");
                        while (i2 < arrayList.size()) {
                            eub eubVar = (eub) arrayList.get(i2);
                            NativeByteBuffer nativeByteBuffer = new NativeByteBuffer(eubVar.getObjectSize());
                            eubVar.serializeToStream(nativeByteBuffer);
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
                    ug4.g(e, true);
                    if (sQLitePreparedStatement2 == null) {
                        return;
                    }
                }
                sQLitePreparedStatement2.dispose();
                return;
            case 1:
                try {
                    SQLiteDatabase sQLiteDatabase4 = cn7Var.b;
                    if (sQLiteDatabase4 != null) {
                        sQLiteDatabase4.executeFast("DELETE FROM story_drafts WHERE id IN (" + TextUtils.join(", ", arrayList) + ")").stepThis().dispose();
                        return;
                    }
                    return;
                } catch (Exception e2) {
                    ug4.g(e2, true);
                    return;
                }
            case 2:
                cn7 cn7Var2 = this.b;
                try {
                    try {
                        String join = TextUtils.join(",", arrayList);
                        SQLiteDatabase sQLiteDatabase5 = cn7Var2.b;
                        Locale locale = Locale.US;
                        queryFinalized = sQLiteDatabase5.queryFinalized("SELECT mid, uid FROM randoms_v2 WHERE random_id IN(" + join + ")", new Object[0]);
                    } catch (Throwable th2) {
                        th = th2;
                    }
                    try {
                        sp6 sp6Var = new sp6();
                        while (queryFinalized.next()) {
                            long longValue = queryFinalized.longValue(1);
                            ArrayList arrayList2 = (ArrayList) sp6Var.f(longValue);
                            if (arrayList2 == null) {
                                arrayList2 = new ArrayList();
                                sp6Var.k(longValue, arrayList2);
                            }
                            arrayList2.add(Integer.valueOf(queryFinalized.intValue(0)));
                        }
                        queryFinalized.dispose();
                        if (!sp6Var.i()) {
                            int m = sp6Var.m();
                            while (i2 < m) {
                                long j = sp6Var.j(i2);
                                ArrayList arrayList3 = (ArrayList) sp6Var.n(i2);
                                nm.h3(new i61(cn7Var2, arrayList3, (byte) 9));
                                cn7Var2.b2(arrayList3, null, null, null, null);
                                cn7 cn7Var3 = cn7Var2;
                                try {
                                    cn7Var3.V0(0, 0, j, arrayList3, true);
                                    cn7Var3.Z1(j, 0L, arrayList3, null);
                                    cn7Var2 = cn7Var3;
                                    i2++;
                                } catch (Exception e3) {
                                    e = e3;
                                    cn7Var2 = cn7Var3;
                                    cn7Var2.p(e, true);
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
            case 3:
                cn7Var.getFileLoader().h(arrayList);
                return;
            case 4:
                if (cn7Var.getMessagesController().J1().p(arrayList)) {
                    cn7Var.getMessagesController().J1().k();
                    return;
                }
                return;
            case 5:
                HashSet hashSet = new HashSet();
                sp6 sp6Var2 = new sp6();
                sp6 sp6Var3 = new sp6();
                int i3 = 0;
                boolean z2 = false;
                while (i3 < arrayList.size()) {
                    zm7 zm7Var = (zm7) arrayList.get(i3);
                    iic iicVar = zm7Var.b;
                    long j2 = zm7Var.a;
                    iic iicVar2 = zm7Var.c;
                    sp6Var2.b();
                    sp6Var3.b();
                    if (iicVar != null && iicVar.results != null && iicVar.reactions_as_tags) {
                        int i4 = 0;
                        while (i4 < iicVar.results.size()) {
                            af9 e6 = af9.e(iicVar.results.get(i4).reaction);
                            sp6Var2.k(e6.h, e6);
                            i4++;
                            cn7Var = cn7Var;
                        }
                    }
                    cn7 cn7Var4 = cn7Var;
                    if (iicVar2 != null && iicVar2.results != null && iicVar2.reactions_as_tags) {
                        for (int i5 = 0; i5 < iicVar2.results.size(); i5++) {
                            af9 e7 = af9.e(iicVar2.results.get(i5).reaction);
                            sp6Var3.k(e7.h, e7);
                        }
                    }
                    for (int i6 = 0; i6 < sp6Var2.m(); i6++) {
                        long j3 = sp6Var2.j(i6);
                        af9 af9Var = (af9) sp6Var2.n(i6);
                        if (!sp6Var3.d(j3) && cn7Var4.getMessagesController().L5(j2, af9Var, false)) {
                            hashSet.add(Long.valueOf(j2));
                            z2 = true;
                        }
                    }
                    for (int i7 = 0; i7 < sp6Var3.m(); i7++) {
                        long j4 = sp6Var3.j(i7);
                        af9 af9Var2 = (af9) sp6Var3.n(i7);
                        if (!sp6Var2.d(j4) && cn7Var4.getMessagesController().L5(j2, af9Var2, true)) {
                            hashSet.add(Long.valueOf(j2));
                            z2 = true;
                        }
                    }
                    i3++;
                    cn7Var = cn7Var4;
                }
                cn7 cn7Var5 = cn7Var;
                if (z2 && !hashSet.isEmpty()) {
                    cn7Var5.getMessagesController().K5(hashSet);
                    return;
                }
                return;
            case 6:
                cn7Var.getFileLoader().h(arrayList);
                return;
            case 7:
                ArrayList arrayList4 = cn7Var.L;
                arrayList4.clear();
                SparseArray sparseArray = cn7Var.M;
                sparseArray.clear();
                arrayList4.addAll(arrayList);
                while (i2 < arrayList.size()) {
                    ((sj7) arrayList.get(i2)).f = i2;
                    sparseArray.put(((sj7) arrayList.get(i2)).a, (sj7) arrayList.get(i2));
                    i2++;
                }
                cn7Var.F1();
                return;
            case 8:
                bu3 downloadController = cn7Var.getDownloadController();
                downloadController.getClass();
                int size = arrayList.size();
                for (int i8 = 0; i8 < size; i8++) {
                    cu3 cu3Var = (cu3) downloadController.h.get((Pair) arrayList.get(i8));
                    if (cu3Var != null) {
                        TLObject tLObject = cu3Var.a;
                        if (tLObject instanceof TLRPC.Document) {
                            downloadController.getFileLoader().g((TLRPC.Document) tLObject);
                        } else if ((tLObject instanceof TLRPC.Photo) && (y = pg4.y(((TLRPC.Photo) tLObject).sizes, nm.b1(false), false, null, false)) != null) {
                            downloadController.getFileLoader().f(y);
                        }
                    }
                }
                return;
            case 9:
                cn7Var.getNotificationCenter().k(7, arrayList, 0L, Boolean.FALSE);
                return;
            case 10:
                cn7Var.getNotificationCenter().k(61, arrayList);
                return;
            case 11:
                cn7Var.getFileLoader().h(arrayList);
                return;
            case 12:
                HashSet hashSet2 = new HashSet();
                long[] jArr = new long[1];
                int i9 = 0;
                boolean z3 = false;
                while (i9 < arrayList.size()) {
                    zz6 mediaDataController = cn7Var.getMediaDataController();
                    int intValue = ((Integer) arrayList.get(i9)).intValue();
                    ArrayList arrayList5 = mediaDataController.g1;
                    int i10 = 0;
                    while (true) {
                        if (i10 < arrayList5.size()) {
                            if (((dc7) arrayList5.get(i10)).j1() == intValue) {
                                dc7Var = (dc7) arrayList5.get(i10);
                            } else {
                                i10++;
                            }
                        } else {
                            dc7Var = null;
                        }
                    }
                    if (dc7Var != null && dc7.E0(dc7Var.k) == mediaDataController.getUserConfig().e()) {
                        z = mediaDataController.getMessagesController().V3(dc7Var.k);
                        jArr[0] = dc7.Y1(mediaDataController.getUserConfig().e(), dc7Var.k);
                    } else {
                        z = false;
                    }
                    arrayList5.remove(dc7Var);
                    if (z) {
                        hashSet2.add(Long.valueOf(jArr[0]));
                        z3 = true;
                    }
                    i9++;
                    z3 = z3;
                }
                if (z3) {
                    cn7Var.getMessagesController().K5(hashSet2);
                    return;
                }
                return;
            case 13:
                for (int i11 = 0; i11 < arrayList.size(); i11++) {
                    cn7Var.getNotificationCenter().k(51, arrayList.get(i11));
                }
                return;
            case 14:
                cn7Var.getFileLoader().h(arrayList);
                return;
            case 15:
                if (cn7Var.getMessagesController().J1().p(arrayList)) {
                    cn7Var.getMessagesController().J1().k();
                    return;
                }
                return;
            case 16:
                try {
                    try {
                        cn7Var.b.beginTransaction();
                        try {
                            executeFast = cn7Var.b.executeFast("UPDATE messages_v2 SET imp = ? WHERE mid = ? AND uid = ?");
                        } catch (Exception e8) {
                            e = e8;
                        } catch (Throwable th4) {
                            th = th4;
                        }
                    } catch (Exception e9) {
                        e = e9;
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
                        executeFast.bindLong(3, dc7.E0(message));
                        executeFast.step();
                    }
                    executeFast.dispose();
                    cn7Var.b.commitTransaction();
                    return;
                } catch (Exception e10) {
                    e = e10;
                    sQLitePreparedStatement = executeFast;
                    i2 = 1;
                    cn7Var.p(e, true);
                    if (i2 != 0 && (sQLiteDatabase2 = cn7Var.b) != null) {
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
                    if (i2 != 0 && (sQLiteDatabase = cn7Var.b) != null) {
                        sQLiteDatabase.commitTransaction();
                    }
                    if (sQLitePreparedStatement != null) {
                        sQLitePreparedStatement.dispose();
                    }
                    throw th;
                }
            case 17:
                cn7Var.getMessagesController().h4(arrayList, true);
                return;
            case 18:
                cn7Var.getMessagesController().o4(arrayList, true);
                return;
            case 19:
                cn7Var.getFileLoader().h(arrayList);
                return;
            case 20:
                int size3 = arrayList.size();
                while (i2 < size3) {
                    Object obj = arrayList.get(i2);
                    i2++;
                    cn7Var.getMessagesController().C3((dc7) obj);
                }
                return;
            case 21:
                try {
                    String join2 = TextUtils.join(",", arrayList);
                    cn7Var.b.executeFast("DELETE FROM contacts WHERE uid IN(" + join2 + ")").stepThis().dispose();
                    return;
                } catch (Exception e11) {
                    cn7Var.p(e11, true);
                    return;
                }
            case 22:
                int size4 = arrayList.size();
                int i14 = 0;
                while (i14 < size4) {
                    Object obj2 = arrayList.get(i14);
                    i14++;
                    Pair pair = (Pair) obj2;
                    cn7Var.getMessagesController().D4(((Integer) pair.second).intValue(), ((Long) pair.first).longValue(), false);
                }
                return;
            case 23:
                if (cn7Var.getMessagesController().J1().p(arrayList)) {
                    cn7Var.getMessagesController().J1().k();
                    return;
                }
                return;
            default:
                try {
                    cn7Var.b.executeFast("DELETE FROM quick_replies_messages WHERE topic_id IN (" + TextUtils.join(", ", arrayList) + ")").stepThis().dispose();
                    return;
                } catch (Exception e12) {
                    ug4.g(e12, true);
                    return;
                }
        }
    }
}
