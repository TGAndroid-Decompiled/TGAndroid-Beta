package defpackage;

import android.text.TextUtils;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Locale;
import org.telegram.SQLite.SQLiteCursor;
import org.telegram.SQLite.SQLiteDatabase;
import org.telegram.messenger.Utilities;
import org.telegram.tgnet.NativeByteBuffer;
import org.telegram.tgnet.tl.TL_stories;
public final class udb implements Runnable {
    public final byte a;
    public final wdb b;
    public final xl7 c;

    public udb(wdb wdbVar, xl7 xl7Var, byte b) {
        this.a = b;
        this.b = wdbVar;
        this.c = xl7Var;
    }

    @Override
    public final void run() {
        wdb wdbVar;
        long j;
        long j2;
        cic cicVar;
        byte b = this.a;
        boolean z = true;
        xl7 xl7Var = this.c;
        switch (b) {
            case 0:
                wdb wdbVar2 = this.b;
                long j3 = wdbVar2.d;
                ArrayList arrayList = new ArrayList();
                HashSet hashSet = new HashSet();
                HashSet hashSet2 = new HashSet();
                HashSet hashSet3 = new HashSet();
                ArrayList arrayList2 = new ArrayList();
                ArrayList arrayList3 = new ArrayList();
                ArrayList arrayList4 = new ArrayList();
                SQLiteCursor sQLiteCursor = null;
                try {
                    sQLiteCursor = xl7Var.z(wdbVar2.f, wdbVar2.e, j3);
                    while (sQLiteCursor.next()) {
                        NativeByteBuffer byteBufferValue = sQLiteCursor.byteBufferValue(0);
                        if (byteBufferValue != null) {
                            TL_stories.StoryItem TLdeserialize = TL_stories.StoryItem.TLdeserialize(byteBufferValue, byteBufferValue.readInt32(z), z);
                            TLdeserialize.dialogId = j3;
                            TLdeserialize.messageId = TLdeserialize.id;
                            xa7 xa7Var = new xa7(wdbVar2.c, TLdeserialize);
                            ArrayList<kkc> arrayList5 = TLdeserialize.privacy;
                            wdbVar = wdbVar2;
                            try {
                                int size = arrayList5.size();
                                j = j3;
                                int i = 0;
                                while (i < size) {
                                    kkc kkcVar = arrayList5.get(i);
                                    i++;
                                    kkc kkcVar2 = kkcVar;
                                    int i2 = size;
                                    if (kkcVar2 instanceof wkc) {
                                        hashSet2.addAll(((wkc) kkcVar2).users);
                                    } else if (kkcVar2 instanceof rkc) {
                                        hashSet2.addAll(((rkc) kkcVar2).users);
                                    }
                                    size = i2;
                                }
                                yrc yrcVar = TLdeserialize.fwd_from;
                                if (yrcVar != null && (cicVar = yrcVar.from) != null) {
                                    j2 = 0;
                                    long n = fj3.n(cicVar);
                                    if (n >= 0) {
                                        hashSet2.add(Long.valueOf(n));
                                    } else {
                                        hashSet3.add(Long.valueOf(-n));
                                    }
                                } else {
                                    j2 = 0;
                                }
                                for (int i3 = 0; i3 < TLdeserialize.media_areas.size(); i3++) {
                                    if (TLdeserialize.media_areas.get(i3) instanceof abc) {
                                        hashSet3.add(Long.valueOf(((abc) TLdeserialize.media_areas.get(i3)).channel_id));
                                    }
                                }
                                cic cicVar2 = TLdeserialize.from_id;
                                if (cicVar2 != null) {
                                    long n2 = fj3.n(cicVar2);
                                    if (n2 >= j2) {
                                        hashSet2.add(Long.valueOf(n2));
                                    } else {
                                        hashSet3.add(Long.valueOf(-n2));
                                    }
                                }
                                xa7Var.s0(false);
                                arrayList2.add(xa7Var);
                                byteBufferValue.reuse();
                                if (sQLiteCursor.intValue(1) == 1) {
                                    hashSet.add(Integer.valueOf(TLdeserialize.id));
                                }
                                int intValue = sQLiteCursor.intValue(2);
                                if (intValue > 0) {
                                    arrayList.add(Utilities.j(intValue, arrayList.size() - 1, 0), Integer.valueOf(TLdeserialize.id));
                                }
                            } catch (Throwable th) {
                                th = th;
                                try {
                                    xl7Var.p(th, true);
                                    break;
                                } finally {
                                    if (sQLiteCursor != null) {
                                        sQLiteCursor.dispose();
                                    }
                                }
                            }
                        } else {
                            wdbVar = wdbVar2;
                            j = j3;
                        }
                        wdbVar2 = wdbVar;
                        j3 = j;
                        z = true;
                    }
                    wdbVar = wdbVar2;
                    sQLiteCursor.dispose();
                    if (!hashSet2.isEmpty()) {
                        xl7Var.o0(arrayList3, hashSet2);
                    }
                    if (!hashSet3.isEmpty()) {
                        xl7Var.S(TextUtils.join(",", hashSet3), arrayList4);
                    }
                } catch (Throwable th2) {
                    th = th2;
                    wdbVar = wdbVar2;
                }
                nm.h3(new p1a(wdbVar, arrayList2, arrayList, arrayList3, arrayList4, hashSet, (byte) 15));
                return;
            default:
                wdb wdbVar3 = this.b;
                try {
                    SQLiteDatabase sQLiteDatabase = xl7Var.b;
                    Locale locale = Locale.US;
                    long j4 = wdbVar3.d;
                    byte b2 = wdbVar3.e;
                    sQLiteDatabase.executeFast("DELETE FROM profile_stories WHERE dialog_id = " + j4 + " AND type = " + ((int) b2)).stepThis().dispose();
                } catch (Throwable th3) {
                    xl7Var.p(th3, true);
                }
                nm.h3(new tdb(wdbVar3, (byte) 2));
                return;
        }
    }
}
