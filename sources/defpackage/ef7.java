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
import org.telegram.tgnet.TLRPC;
public final class ef7 implements Runnable {
    public final byte a;
    public final Object b;
    public final long c;
    public final int d;
    public final Object e;

    public ef7(gy1 gy1Var, int i, MediaMetadataRetriever mediaMetadataRetriever, long j) {
        this.a = (byte) 21;
        this.b = gy1Var;
        this.d = i;
        this.e = mediaMetadataRetriever;
        this.c = j;
    }

    private final void a() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ef7.a():void");
    }

    private final void b() {
        bxb S;
        k2d l0;
        oha ohaVar = (oha) this.b;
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
        ohaVar.r.put(sb2, Boolean.TRUE);
        HashMap hashMap = ohaVar.s;
        List list = (List) hashMap.get(j + "_" + i);
        if (list == null) {
            list = new ArrayList();
            hashMap.put(j + "_" + i, list);
        }
        list.add(sb2);
        if (gj3.D(j)) {
            if (ohaVar.getMessagesController().b2(Long.valueOf(j)) == null && (l0 = ohaVar.getMessagesStorage().l0(j)) != null) {
                ohaVar.getMessagesController().n4(l0, true, false);
            }
        } else {
            long j2 = -j;
            if (ohaVar.getMessagesController().O0(Long.valueOf(j2)) == null && (S = ohaVar.getMessagesStorage().S(j2)) != null) {
                ohaVar.getMessagesController().f4(S, true);
            }
        }
        ?? tLMethod = new TLMethod();
        tLMethod.peer = ohaVar.getMessagesController().n1(j);
        tLMethod.msg_id = i;
        tLMethod.game = false;
        if (bArr != null) {
            tLMethod.data = bArr;
        }
        ohaVar.getConnectionsManager().sendRequest(tLMethod, new pc8(ohaVar, sb2, list, (byte) 14), 2);
        ohaVar.getMessagesController().u3(j, i, i, 0, false, 0L, 0, true, 0);
    }

    private final void c() {
        zhe zheVar = (zhe) this.b;
        cn7 cn7Var = (cn7) this.e;
        long j = this.c;
        int i = this.d;
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        try {
            SQLiteDatabase sQLiteDatabase = cn7Var.b;
            Locale locale = Locale.US;
            SQLiteCursor queryFinalized = sQLiteDatabase.queryFinalized("SELECT data, mid FROM media_v4 WHERE uid = " + j + " AND +mid > 0 AND type = 4 ORDER BY date DESC, mid DESC", new Object[0]);
            while (queryFinalized.next()) {
                NativeByteBuffer byteBufferValue = queryFinalized.byteBufferValue(0);
                if (byteBufferValue != null) {
                    TLRPC.Message TLdeserialize = TLRPC.Message.TLdeserialize(byteBufferValue, byteBufferValue.readInt32(false), false);
                    TLdeserialize.readAttachPath(byteBufferValue, t9f.h(i).n);
                    byteBufferValue.reuse();
                    if (dc7.Y3(TLdeserialize)) {
                        TLdeserialize.id = queryFinalized.intValue(1);
                        TLdeserialize.dialog_id = j;
                        dc7 dc7Var = new dc7(i, TLdeserialize, false, true);
                        arrayList.add(dc7Var);
                        arrayList2.add(new MediaSessionCompat$QueueItem(null, new MediaDescriptionCompat(j + "_" + arrayList.size(), dc7Var.D1(true), dc7Var.B1(true), null, null, null, null, null), arrayList2.size()));
                    }
                }
            }
            queryFinalized.dispose();
            Collections.reverse(arrayList);
            Collections.reverse(arrayList2);
        } catch (Exception e) {
            ug4.g(e, true);
        }
        nm.h3(new v00(zheVar, i, j, arrayList, arrayList2, (byte) 14));
    }

    private final void d() {
        x3f x3fVar = (x3f) this.b;
        dc7 dc7Var = (dc7) this.e;
        dc7Var.k.originalLanguage = "und";
        x3fVar.getMessagesStorage().e2(this.c, dc7Var.k);
        x3fVar.y.remove(Integer.valueOf(this.d));
    }

    private final void e() {
        gy1 gy1Var = (gy1) this.b;
        int i = this.d;
        MediaMetadataRetriever mediaMetadataRetriever = (MediaMetadataRetriever) this.e;
        long j = this.c;
        if (i != gy1Var.k0) {
            try {
                mediaMetadataRetriever.release();
                return;
            } catch (Exception unused) {
                return;
            }
        }
        synchronized (khf.m0) {
            gy1Var.r = mediaMetadataRetriever;
        }
        if (j > 0) {
            gy1Var.a = j;
        }
        gy1Var.invalidate();
    }

    @Override
    public final void run() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ef7.run():void");
    }

    public ef7(cn7 cn7Var, int i, long j, TLObject tLObject, byte b) {
        this.a = b;
        this.b = cn7Var;
        this.d = i;
        this.c = j;
        this.e = tLObject;
    }

    public ef7(Object obj, long j, int i, Object obj2, byte b) {
        this.a = b;
        this.b = obj;
        this.c = j;
        this.d = i;
        this.e = obj2;
    }

    public ef7(Object obj, long j, Object obj2, int i, byte b) {
        this.a = b;
        this.b = obj;
        this.c = j;
        this.e = obj2;
        this.d = i;
    }

    public ef7(Object obj, Object obj2, int i, long j, byte b) {
        this.a = b;
        this.b = obj;
        this.e = obj2;
        this.d = i;
        this.c = j;
    }

    public ef7(Object obj, Object obj2, long j, int i, byte b) {
        this.a = b;
        this.b = obj;
        this.e = obj2;
        this.c = j;
        this.d = i;
    }
}
