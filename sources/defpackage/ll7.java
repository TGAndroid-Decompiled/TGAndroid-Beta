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
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tlgen.TLMethod_messages_getBotCallbackAnswer;
public final class ll7 implements Runnable {
    public final byte a;
    public final Object b;
    public final long c;
    public final int d;
    public final Object e;

    public ll7(h02 h02Var, int i, MediaMetadataRetriever mediaMetadataRetriever, long j) {
        this.a = (byte) 21;
        this.b = h02Var;
        this.d = i;
        this.e = mediaMetadataRetriever;
        this.c = j;
    }

    private final void a() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ll7.a():void");
    }

    private final void b() {
        TLRPC.Chat Q;
        TLRPC.User j0;
        eqa eqaVar = (eqa) this.b;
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
        eqaVar.r.put(sb2, Boolean.TRUE);
        HashMap hashMap = eqaVar.s;
        List list = (List) hashMap.get(j + "_" + i);
        if (list == null) {
            list = new ArrayList();
            hashMap.put(j + "_" + i, list);
        }
        list.add(sb2);
        if (km3.D(j)) {
            if (eqaVar.getMessagesController().a2(Long.valueOf(j)) == null && (j0 = eqaVar.getMessagesStorage().j0(j)) != null) {
                eqaVar.getMessagesController().n4(j0, true, false);
            }
        } else {
            long j2 = -j;
            if (eqaVar.getMessagesController().N0(Long.valueOf(j2)) == null && (Q = eqaVar.getMessagesStorage().Q(j2)) != null) {
                eqaVar.getMessagesController().f4(Q, true);
            }
        }
        TLMethod_messages_getBotCallbackAnswer tLMethod_messages_getBotCallbackAnswer = new TLMethod_messages_getBotCallbackAnswer();
        tLMethod_messages_getBotCallbackAnswer.peer = eqaVar.getMessagesController().m1(j);
        tLMethod_messages_getBotCallbackAnswer.msg_id = i;
        tLMethod_messages_getBotCallbackAnswer.game = false;
        if (bArr != null) {
            tLMethod_messages_getBotCallbackAnswer.data = bArr;
        }
        eqaVar.getConnectionsManager().sendRequest(tLMethod_messages_getBotCallbackAnswer, new zi8(eqaVar, sb2, list, (byte) 15), 2);
        eqaVar.getMessagesController().v3(j, i, i, 0, false, 0L, 0, true, 0);
    }

    private final void c() {
        l4c l4cVar = (l4c) this.b;
        et7 et7Var = (et7) this.e;
        long j = this.c;
        int i = this.d;
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        try {
            SQLiteDatabase sQLiteDatabase = et7Var.b;
            Locale locale = Locale.US;
            SQLiteCursor queryFinalized = sQLiteDatabase.queryFinalized("SELECT data, mid FROM media_v4 WHERE uid = " + j + " AND +mid > 0 AND type = 4 ORDER BY date DESC, mid DESC", new Object[0]);
            while (queryFinalized.next()) {
                NativeByteBuffer byteBufferValue = queryFinalized.byteBufferValue(0);
                if (byteBufferValue != null) {
                    TLRPC.Message TLdeserialize = TLRPC.Message.TLdeserialize(byteBufferValue, byteBufferValue.readInt32(false), false);
                    TLdeserialize.readAttachPath(byteBufferValue, hwc.h(i).n);
                    byteBufferValue.reuse();
                    if (fi7.W3(TLdeserialize)) {
                        TLdeserialize.id = queryFinalized.intValue(1);
                        TLdeserialize.dialog_id = j;
                        fi7 fi7Var = new fi7(i, TLdeserialize, false, true);
                        arrayList.add(fi7Var);
                        arrayList2.add(new MediaSessionCompat$QueueItem(null, new MediaDescriptionCompat(j + "_" + arrayList.size(), fi7Var.C1(true), fi7Var.A1(true), null, null, null, null, null), arrayList2.size()));
                    }
                }
            }
            queryFinalized.dispose();
            Collections.reverse(arrayList);
            Collections.reverse(arrayList2);
        } catch (Exception e) {
            tk4.g(e, true);
        }
        cn.g3(new m10(l4cVar, i, j, arrayList, arrayList2, (byte) 13));
    }

    private final void d() {
        hqc hqcVar = (hqc) this.b;
        fi7 fi7Var = (fi7) this.e;
        fi7Var.k.originalLanguage = "und";
        hqcVar.getMessagesStorage().c2(this.c, fi7Var.k);
        hqcVar.x.remove(Integer.valueOf(this.d));
    }

    private final void e() {
        h02 h02Var = (h02) this.b;
        int i = this.d;
        MediaMetadataRetriever mediaMetadataRetriever = (MediaMetadataRetriever) this.e;
        long j = this.c;
        if (i != h02Var.k0) {
            try {
                mediaMetadataRetriever.release();
                return;
            } catch (Exception unused) {
                return;
            }
        }
        synchronized (v3d.m0) {
            h02Var.r = mediaMetadataRetriever;
        }
        if (j > 0) {
            h02Var.a = j;
        }
        h02Var.invalidate();
    }

    @Override
    public final void run() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ll7.run():void");
    }

    public ll7(et7 et7Var, int i, long j, TLObject tLObject, byte b) {
        this.a = b;
        this.b = et7Var;
        this.d = i;
        this.c = j;
        this.e = tLObject;
    }

    public ll7(Object obj, long j, int i, Object obj2, byte b) {
        this.a = b;
        this.b = obj;
        this.c = j;
        this.d = i;
        this.e = obj2;
    }

    public ll7(Object obj, long j, Object obj2, int i, byte b) {
        this.a = b;
        this.b = obj;
        this.c = j;
        this.e = obj2;
        this.d = i;
    }

    public ll7(Object obj, Object obj2, int i, long j, byte b) {
        this.a = b;
        this.b = obj;
        this.e = obj2;
        this.d = i;
        this.c = j;
    }

    public ll7(Object obj, Object obj2, long j, int i, byte b) {
        this.a = b;
        this.b = obj;
        this.e = obj2;
        this.c = j;
        this.d = i;
    }
}
