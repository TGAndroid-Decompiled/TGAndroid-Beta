package defpackage;

import android.media.MediaMetadataRetriever;
import android.support.v4.media.MediaDescriptionCompat;
import android.support.v4.media.session.MediaSessionCompat$QueueItem;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Locale;
import org.telegram.SQLite.SQLiteCursor;
import org.telegram.SQLite.SQLiteDatabase;
import org.telegram.messenger.Utilities;
import org.telegram.tgnet.NativeByteBuffer;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.TLObject;
public final class bb7 implements Runnable {
    public final byte a;
    public final Object b;
    public final long c;
    public final int d;
    public final Object e;

    public bb7(fx1 fx1Var, int i, MediaMetadataRetriever mediaMetadataRetriever, long j) {
        this.a = (byte) 21;
        this.b = fx1Var;
        this.d = i;
        this.e = mediaMetadataRetriever;
        this.c = j;
    }

    private final void a() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.bb7.a():void");
    }

    private final void b() {
        iqb S;
        s8d l0;
        hba hbaVar = (hba) this.b;
        byte[] bArr = (byte[]) this.e;
        StringBuilder sb = new StringBuilder();
        long j = this.c;
        sb.append(j);
        sb.append("_");
        int i = this.d;
        sb.append(i);
        sb.append("_");
        sb.append(Utilities.f(bArr));
        sb.append("_0");
        String sb2 = sb.toString();
        hbaVar.r.put(sb2, Boolean.TRUE);
        HashMap hashMap = hbaVar.s;
        List list = (List) hashMap.get(j + "_" + i);
        if (list == null) {
            list = new ArrayList();
            hashMap.put(j + "_" + i, list);
        }
        list.add(sb2);
        if (nth.D(j)) {
            if (hbaVar.getMessagesController().b2(Long.valueOf(j)) == null && (l0 = hbaVar.getMessagesStorage().l0(j)) != null) {
                hbaVar.getMessagesController().n4(l0, true, false);
            }
        } else {
            long j2 = -j;
            if (hbaVar.getMessagesController().O0(Long.valueOf(j2)) == null && (S = hbaVar.getMessagesStorage().S(j2)) != null) {
                hbaVar.getMessagesController().f4(true, S);
            }
        }
        ?? tLMethod = new TLMethod();
        tLMethod.peer = hbaVar.getMessagesController().n1(j);
        tLMethod.msg_id = i;
        tLMethod.game = false;
        if (bArr != null) {
            tLMethod.data = bArr;
        }
        hbaVar.getConnectionsManager().sendRequest(tLMethod, new z78(hbaVar, sb2, list, (byte) 14), 2);
        hbaVar.getMessagesController().u3(j, i, i, 0, false, 0L, 0, true, 0);
    }

    private final void c() {
        bre breVar = (bre) this.b;
        wi7 wi7Var = (wi7) this.e;
        long j = this.c;
        int i = this.d;
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        try {
            SQLiteDatabase sQLiteDatabase = wi7Var.b;
            Locale locale = Locale.US;
            SQLiteCursor queryFinalized = sQLiteDatabase.queryFinalized("SELECT data, mid FROM media_v4 WHERE uid = " + j + " AND +mid > 0 AND type = 4 ORDER BY date DESC, mid DESC", new Object[0]);
            while (queryFinalized.next()) {
                NativeByteBuffer byteBufferValue = queryFinalized.byteBufferValue(0);
                if (byteBufferValue != null) {
                    fac TLdeserialize = fac.TLdeserialize(byteBufferValue, byteBufferValue.readInt32(false), false);
                    kvd.b(TLdeserialize, byteBufferValue, zhf.h(i).n);
                    byteBufferValue.reuse();
                    if (z77.Y3(TLdeserialize)) {
                        TLdeserialize.id = queryFinalized.intValue(1);
                        TLdeserialize.dialog_id = j;
                        z77 z77Var = new z77(i, TLdeserialize, false, true);
                        arrayList.add(z77Var);
                        arrayList2.add(new MediaSessionCompat$QueueItem(null, new MediaDescriptionCompat(j + "_" + arrayList.size(), z77Var.D1(true), z77Var.B1(true), null, null, null, null, null), arrayList2.size()));
                    }
                }
            }
            queryFinalized.dispose();
            Collections.reverse(arrayList);
            Collections.reverse(arrayList2);
        } catch (Exception e) {
            qe4.g(e, true);
        }
        pm.h3(new t00(breVar, i, j, arrayList, arrayList2, (byte) 14));
    }

    private final void d() {
        ecf ecfVar = (ecf) this.b;
        z77 z77Var = (z77) this.e;
        z77Var.k.originalLanguage = "und";
        ecfVar.getMessagesStorage().e2(this.c, z77Var.k);
        ecfVar.y.remove(Integer.valueOf(this.d));
    }

    private final void e() {
        fx1 fx1Var = (fx1) this.b;
        int i = this.d;
        MediaMetadataRetriever mediaMetadataRetriever = (MediaMetadataRetriever) this.e;
        long j = this.c;
        if (i != fx1Var.k0) {
            try {
                mediaMetadataRetriever.release();
                return;
            } catch (Exception unused) {
                return;
            }
        }
        synchronized (opf.m0) {
            fx1Var.r = mediaMetadataRetriever;
        }
        if (j > 0) {
            fx1Var.a = j;
        }
        fx1Var.invalidate();
    }

    @Override
    public final void run() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.bb7.run():void");
    }

    public bb7(wi7 wi7Var, int i, long j, TLObject tLObject, byte b) {
        this.a = b;
        this.b = wi7Var;
        this.d = i;
        this.c = j;
        this.e = tLObject;
    }

    public bb7(Object obj, long j, int i, Object obj2, byte b) {
        this.a = b;
        this.b = obj;
        this.c = j;
        this.d = i;
        this.e = obj2;
    }

    public bb7(Object obj, long j, Object obj2, int i, byte b) {
        this.a = b;
        this.b = obj;
        this.c = j;
        this.e = obj2;
        this.d = i;
    }

    public bb7(Object obj, Object obj2, int i, long j, byte b) {
        this.a = b;
        this.b = obj;
        this.e = obj2;
        this.d = i;
        this.c = j;
    }

    public bb7(Object obj, Object obj2, long j, int i, byte b) {
        this.a = b;
        this.b = obj;
        this.e = obj2;
        this.c = j;
        this.d = i;
    }
}
