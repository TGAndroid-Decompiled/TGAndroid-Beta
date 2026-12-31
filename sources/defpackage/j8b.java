package defpackage;

import android.text.TextUtils;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Locale;
import org.telegram.SQLite.SQLiteCursor;
import org.telegram.SQLite.SQLiteDatabase;
import org.telegram.messenger.Utilities;
import org.telegram.tgnet.NativeByteBuffer;
public final class j8b implements Runnable {
    public final byte a;
    public final l8b b;
    public final wi7 c;

    public j8b(l8b l8bVar, wi7 wi7Var, byte b) {
        this.a = b;
        this.b = l8bVar;
        this.c = wi7Var;
    }

    @Override
    public final void run() {
        l8b l8bVar;
        long j;
        long j2;
        bnc bncVar;
        byte b = this.a;
        boolean z = true;
        wi7 wi7Var = this.c;
        switch (b) {
            case 0:
                l8b l8bVar2 = this.b;
                long j3 = l8bVar2.d;
                ArrayList arrayList = new ArrayList();
                HashSet hashSet = new HashSet();
                HashSet hashSet2 = new HashSet();
                HashSet hashSet3 = new HashSet();
                ArrayList arrayList2 = new ArrayList();
                ArrayList arrayList3 = new ArrayList();
                ArrayList arrayList4 = new ArrayList();
                SQLiteCursor sQLiteCursor = null;
                try {
                    sQLiteCursor = wi7Var.z(l8bVar2.f, l8bVar2.e, j3);
                    while (sQLiteCursor.next()) {
                        NativeByteBuffer byteBufferValue = sQLiteCursor.byteBufferValue(0);
                        if (byteBufferValue != null) {
                            e0d a = e0d.a(byteBufferValue, byteBufferValue.readInt32(z), z);
                            a.dialogId = j3;
                            a.messageId = a.id;
                            z77 z77Var = new z77(l8bVar2.c, a);
                            ArrayList<ypc> arrayList5 = a.privacy;
                            l8bVar = l8bVar2;
                            try {
                                int size = arrayList5.size();
                                j = j3;
                                int i = 0;
                                while (i < size) {
                                    ypc ypcVar = arrayList5.get(i);
                                    i++;
                                    ypc ypcVar2 = ypcVar;
                                    int i2 = size;
                                    if (ypcVar2 instanceof kqc) {
                                        hashSet2.addAll(((kqc) ypcVar2).users);
                                    } else if (ypcVar2 instanceof fqc) {
                                        hashSet2.addAll(((fqc) ypcVar2).users);
                                    }
                                    size = i2;
                                }
                                d0d d0dVar = a.fwd_from;
                                if (d0dVar != null && (bncVar = d0dVar.from) != null) {
                                    j2 = 0;
                                    long n = nth.n(bncVar);
                                    if (n >= 0) {
                                        hashSet2.add(Long.valueOf(n));
                                    } else {
                                        hashSet3.add(Long.valueOf(-n));
                                    }
                                } else {
                                    j2 = 0;
                                }
                                for (int i3 = 0; i3 < a.media_areas.size(); i3++) {
                                    if (a.media_areas.get(i3) instanceof x9c) {
                                        hashSet3.add(Long.valueOf(((x9c) a.media_areas.get(i3)).channel_id));
                                    }
                                }
                                bnc bncVar2 = a.from_id;
                                if (bncVar2 != null) {
                                    long n2 = nth.n(bncVar2);
                                    if (n2 >= j2) {
                                        hashSet2.add(Long.valueOf(n2));
                                    } else {
                                        hashSet3.add(Long.valueOf(-n2));
                                    }
                                }
                                z77Var.s0(false);
                                arrayList2.add(z77Var);
                                byteBufferValue.reuse();
                                if (sQLiteCursor.intValue(1) == 1) {
                                    hashSet.add(Integer.valueOf(a.id));
                                }
                                int intValue = sQLiteCursor.intValue(2);
                                if (intValue > 0) {
                                    arrayList.add(Utilities.j(intValue, arrayList.size() - 1, 0), Integer.valueOf(a.id));
                                }
                            } catch (Throwable th) {
                                th = th;
                                try {
                                    wi7Var.p(th, true);
                                    break;
                                } finally {
                                    if (sQLiteCursor != null) {
                                        sQLiteCursor.dispose();
                                    }
                                }
                            }
                        } else {
                            l8bVar = l8bVar2;
                            j = j3;
                        }
                        l8bVar2 = l8bVar;
                        j3 = j;
                        z = true;
                    }
                    l8bVar = l8bVar2;
                    sQLiteCursor.dispose();
                    if (!hashSet2.isEmpty()) {
                        wi7Var.p0(arrayList3, hashSet2);
                    }
                    if (!hashSet3.isEmpty()) {
                        wi7Var.T(TextUtils.join(",", hashSet3), arrayList4);
                    }
                } catch (Throwable th2) {
                    th = th2;
                    l8bVar = l8bVar2;
                }
                pm.h3(new kx9(l8bVar, arrayList2, arrayList, arrayList3, arrayList4, hashSet, (byte) 15));
                return;
            default:
                l8b l8bVar3 = this.b;
                try {
                    SQLiteDatabase sQLiteDatabase = wi7Var.b;
                    Locale locale = Locale.US;
                    long j4 = l8bVar3.d;
                    byte b2 = l8bVar3.e;
                    sQLiteDatabase.executeFast("DELETE FROM profile_stories WHERE dialog_id = " + j4 + " AND type = " + ((int) b2)).stepThis().dispose();
                } catch (Throwable th3) {
                    wi7Var.p(th3, true);
                }
                pm.h3(new i8b(l8bVar3, (byte) 2));
                return;
        }
    }
}
