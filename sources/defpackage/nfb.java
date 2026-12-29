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
public final class nfb implements Runnable {
    public final byte a;
    public final pfb b;
    public final cn7 c;

    public nfb(pfb pfbVar, cn7 cn7Var, byte b) {
        this.a = b;
        this.b = pfbVar;
        this.c = cn7Var;
    }

    @Override
    public final void run() {
        pfb pfbVar;
        long j;
        long j2;
        ukc ukcVar;
        byte b = this.a;
        boolean z = true;
        cn7 cn7Var = this.c;
        switch (b) {
            case 0:
                pfb pfbVar2 = this.b;
                long j3 = pfbVar2.d;
                ArrayList arrayList = new ArrayList();
                HashSet hashSet = new HashSet();
                HashSet hashSet2 = new HashSet();
                HashSet hashSet3 = new HashSet();
                ArrayList arrayList2 = new ArrayList();
                ArrayList arrayList3 = new ArrayList();
                ArrayList arrayList4 = new ArrayList();
                SQLiteCursor sQLiteCursor = null;
                try {
                    sQLiteCursor = cn7Var.z(pfbVar2.f, pfbVar2.e, j3);
                    while (sQLiteCursor.next()) {
                        NativeByteBuffer byteBufferValue = sQLiteCursor.byteBufferValue(0);
                        if (byteBufferValue != null) {
                            TL_stories.StoryItem TLdeserialize = TL_stories.StoryItem.TLdeserialize(byteBufferValue, byteBufferValue.readInt32(z), z);
                            TLdeserialize.dialogId = j3;
                            TLdeserialize.messageId = TLdeserialize.id;
                            dc7 dc7Var = new dc7(pfbVar2.c, TLdeserialize);
                            ArrayList<cnc> arrayList5 = TLdeserialize.privacy;
                            pfbVar = pfbVar2;
                            try {
                                int size = arrayList5.size();
                                j = j3;
                                int i = 0;
                                while (i < size) {
                                    cnc cncVar = arrayList5.get(i);
                                    i++;
                                    cnc cncVar2 = cncVar;
                                    int i2 = size;
                                    if (cncVar2 instanceof onc) {
                                        hashSet2.addAll(((onc) cncVar2).users);
                                    } else if (cncVar2 instanceof jnc) {
                                        hashSet2.addAll(((jnc) cncVar2).users);
                                    }
                                    size = i2;
                                }
                                quc qucVar = TLdeserialize.fwd_from;
                                if (qucVar != null && (ukcVar = qucVar.from) != null) {
                                    j2 = 0;
                                    long n = gj3.n(ukcVar);
                                    if (n >= 0) {
                                        hashSet2.add(Long.valueOf(n));
                                    } else {
                                        hashSet3.add(Long.valueOf(-n));
                                    }
                                } else {
                                    j2 = 0;
                                }
                                for (int i3 = 0; i3 < TLdeserialize.media_areas.size(); i3++) {
                                    if (TLdeserialize.media_areas.get(i3) instanceof sdc) {
                                        hashSet3.add(Long.valueOf(((sdc) TLdeserialize.media_areas.get(i3)).channel_id));
                                    }
                                }
                                ukc ukcVar2 = TLdeserialize.from_id;
                                if (ukcVar2 != null) {
                                    long n2 = gj3.n(ukcVar2);
                                    if (n2 >= j2) {
                                        hashSet2.add(Long.valueOf(n2));
                                    } else {
                                        hashSet3.add(Long.valueOf(-n2));
                                    }
                                }
                                dc7Var.s0(false);
                                arrayList2.add(dc7Var);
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
                                    cn7Var.p(th, true);
                                    break;
                                } finally {
                                    if (sQLiteCursor != null) {
                                        sQLiteCursor.dispose();
                                    }
                                }
                            }
                        } else {
                            pfbVar = pfbVar2;
                            j = j3;
                        }
                        pfbVar2 = pfbVar;
                        j3 = j;
                        z = true;
                    }
                    pfbVar = pfbVar2;
                    sQLiteCursor.dispose();
                    if (!hashSet2.isEmpty()) {
                        cn7Var.p0(arrayList3, hashSet2);
                    }
                    if (!hashSet3.isEmpty()) {
                        cn7Var.T(TextUtils.join(",", hashSet3), arrayList4);
                    }
                } catch (Throwable th2) {
                    th = th2;
                    pfbVar = pfbVar2;
                }
                nm.h3(new i3a(pfbVar, arrayList2, arrayList, arrayList3, arrayList4, hashSet, (byte) 15));
                return;
            default:
                pfb pfbVar3 = this.b;
                try {
                    SQLiteDatabase sQLiteDatabase = cn7Var.b;
                    Locale locale = Locale.US;
                    long j4 = pfbVar3.d;
                    byte b2 = pfbVar3.e;
                    sQLiteDatabase.executeFast("DELETE FROM profile_stories WHERE dialog_id = " + j4 + " AND type = " + ((int) b2)).stepThis().dispose();
                } catch (Throwable th3) {
                    cn7Var.p(th3, true);
                }
                nm.h3(new mfb(pfbVar3, (byte) 2));
                return;
        }
    }
}
